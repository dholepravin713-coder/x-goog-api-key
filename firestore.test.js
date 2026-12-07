const {
  initializeTestEnvironment,
  assertFails,
  assertSucceeds,
} = require("@firebase/rules-unit-testing");
const { test, before, after, beforeEach } = require("node:test");
const fs = require("node:fs");

let testEnv;
const PROJECT_ID = process.env.GCP_PROJECT || "demo-no-project";
const ALICE_UID = "alice_user_123";
const BOB_UID = "bob_user_456";
const ADMIN_UID = "admin_user_789";
const ADMIN_EMAIL = "dholepravin713@gmail.com";

const [emulatorHost, emulatorPortStr] = (process.env.FIRESTORE_EMULATOR_HOST || "127.0.0.1:8085").split(":");
const emulatorPort = parseInt(emulatorPortStr, 10);

before(async () => {
  const rules = fs.readFileSync("./firestore.rules", "utf8");
  testEnv = await initializeTestEnvironment({
    projectId: PROJECT_ID,
    firestore: {
      rules,
      host: emulatorHost,
      port: emulatorPort,
    },
  });
});

after(async () => {
  if (testEnv) {
    await testEnv.cleanup();
  }
});

beforeEach(async () => {
  if (testEnv) {
    await testEnv.clearFirestore();
  }
});

function validTimestamp() {
  return new Date(Date.now() - 2000);
}

test("Unauthenticated users cannot read or write any collection", async () => {
  const db = testEnv.unauthenticatedContext().firestore();
  await assertFails(db.collection("users").doc(ALICE_UID).get());
  await assertFails(db.collection("users").doc(ALICE_UID).collection("reminders").get());
  await assertFails(db.collection("custom_entries").where("published", "==", true).get());
  await assertFails(db.collection("app_config").doc("global").get());
  await assertFails(db.collection("audit_logs").get());
});

test("User profile: owner create, partial update, cross-user denial, and shadow update rejection", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  const created = validTimestamp();

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).set({
      userId: ALICE_UID,
      displayName: "Aarav Kulkarni",
      languageCode: "mr",
      cityId: "pune",
      stateCode: "MH",
      calendarViewStyle: "TRADITIONAL",
      reducedMotion: false,
      quizScoreTotal: 0,
      createdAt: created,
      updatedAt: created,
    })
  );

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).update({
      languageCode: "hi",
      quizScoreTotal: 5,
      updatedAt: validTimestamp(),
    })
  );

  // Shadow update with ghost field rejected
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      isAdmin: true,
      updatedAt: validTimestamp(),
    })
  );

  // Immutable createdAt change rejected
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      createdAt: validTimestamp(),
      updatedAt: validTimestamp(),
    })
  );

  // Future timestamp rejected
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      languageCode: "en",
      updatedAt: new Date(Date.now() + 60000),
    })
  );

  // Cross-user read/write rejected
  await assertFails(bobDb.collection("users").doc(ALICE_UID).get());
  await assertFails(bobDb.collection("users").doc(ALICE_UID).update({ displayName: "Hacked", updatedAt: validTimestamp() }));
});

test("User reminders subcollection: owner CRUD and cross-user isolation", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  const created = validTimestamp();

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("reminders").doc("rem_1").set({
      userId: ALICE_UID,
      title: "Mokshada Ekadashi Vrat",
      dateIso: "2026-12-20",
      timeText: "06:30",
      category: "EKADASHI",
      note: "Morning Puja",
      active: true,
      createdAt: created,
      updatedAt: created,
    })
  );

  // Owner list works even on subcollection without extra filter
  await assertSucceeds(aliceDb.collection("users").doc(ALICE_UID).collection("reminders").get());

  // Partial update without note
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("reminders").doc("rem_1").update({
      active: false,
      updatedAt: validTimestamp(),
    })
  );

  // Extra @DocumentId 'id' field rejected on create
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).collection("reminders").doc("rem_2").set({
      id: "rem_2",
      userId: ALICE_UID,
      title: "Bad Reminder",
      dateIso: "2026-12-21",
      timeText: "07:00",
      category: "FESTIVAL",
      active: true,
      createdAt: created,
      updatedAt: created,
    })
  );

  // Cross-user list/read/delete denied
  await assertFails(bobDb.collection("users").doc(ALICE_UID).collection("reminders").get());
  await assertFails(bobDb.collection("users").doc(ALICE_UID).collection("reminders").doc("rem_1").delete());
});

test("Feedback: owner create & filtered list; admin review; unfiltered list denied for normal user", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const adminDb = testEnv.authenticatedContext(ADMIN_UID, { email: ADMIN_EMAIL, email_verified: true }).firestore();
  const spoofAdminDb = testEnv.authenticatedContext(BOB_UID, { email: ADMIN_EMAIL, email_verified: false }).firestore();
  const created = validTimestamp();

  await assertSucceeds(
    aliceDb.collection("feedback").doc("fb_1").set({
      userId: ALICE_UID,
      category: "PANCHANG_CORRECTION",
      message: "Sunrise time looks accurate for Pune.",
      rating: 5,
      status: "OPEN",
      createdAt: created,
      updatedAt: created,
    })
  );

  // Owner filtered query succeeds; unfiltered fails
  await assertSucceeds(aliceDb.collection("feedback").where("userId", "==", ALICE_UID).get());
  await assertFails(aliceDb.collection("feedback").get());

  // Spoofed unverified admin email rejected
  await assertFails(spoofAdminDb.collection("feedback").get());
  await assertFails(spoofAdminDb.collection("feedback").doc("fb_1").update({ status: "RESOLVED", updatedAt: validTimestamp() }));

  // Verified bootstrapped admin can list and resolve
  await assertSucceeds(adminDb.collection("feedback").get());
  await assertSucceeds(adminDb.collection("feedback").doc("fb_1").update({ status: "RESOLVED", updatedAt: validTimestamp() }));
});

test("Custom entries, app config, and audit logs: RBAC & query alignment", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const adminDb = testEnv.authenticatedContext(ADMIN_UID, { email: ADMIN_EMAIL, email_verified: true }).firestore();
  const created = validTimestamp();

  const entryPayload = {
    entryType: "FESTIVAL",
    dateIso: "2027-01-14",
    titleEn: "Makar Sankranti",
    titleMr: "मकर संक्रांत",
    titleHi: "मकर संक्रांति",
    titleGu: "મકર સંક્રાંતિ",
    summaryEn: "Harvest festival marking Sun entry into Makara Rashi.",
    summaryMr: "सूर्याच्या मकर राशीतील संक्रमणाचा सण.",
    summaryHi: "सूर्य के मकर राशि में प्रवेश का पर्व।",
    summaryGu: "સૂર્યના મકર રાશિમાં પ્રવેશનો તહેવાર.",
    sourceRef: "Rashtriya Panchang",
    published: true,
    updatedBy: ADMIN_UID,
    createdAt: created,
    updatedAt: created,
  };

  // Non-admin cannot create custom entries
  await assertFails(aliceDb.collection("custom_entries").doc("e_1").set({ ...entryPayload, updatedBy: ALICE_UID }));

  // Admin can create custom entries
  await assertSucceeds(adminDb.collection("custom_entries").doc("e_1").set(entryPayload));

  // Signed-in users can query published entries, but cannot run unfiltered list
  await assertSucceeds(aliceDb.collection("custom_entries").where("published", "==", true).get());
  await assertFails(aliceDb.collection("custom_entries").get());

  // App config: admin write with AdMob & sponsor fields, signed-in user read, non-admin write & unsafe URL denied
  const cfgPayload = {
    adsEnabled: true,
    homeBannerEnabled: true,
    calendarAdEnabled: true,
    panchangAdEnabled: true,
    articlesAdEnabled: true,
    adMode: "BOTH",
    admobBannerUnitId: "ca-app-pub-3940256099942544/6300978111",
    sponsorTitle: "Shree Siddhivinayak Jewellers",
    sponsorSubtitle: "Festive Gold & Silver Collection",
    sponsorCtaLabel: "Visit Store",
    sponsorTargetUrl: "https://example.com/offer",
    minYear: 2020,
    maxYear: 2035,
    appVersionLabel: "1.0.0",
    bannerNotice: "Shubh Dipawali",
    updatedBy: ADMIN_UID,
    createdAt: created,
    updatedAt: created,
  };
  await assertFails(aliceDb.collection("app_config").doc("global").set({ ...cfgPayload, updatedBy: ALICE_UID }));
  await assertFails(adminDb.collection("app_config").doc("global").set({ ...cfgPayload, sponsorTargetUrl: "javascript:alert(1)" }));
  await assertSucceeds(adminDb.collection("app_config").doc("global").set(cfgPayload));
  await assertSucceeds(aliceDb.collection("app_config").doc("global").get());

  // Audit logs: admin create & list, immutable (no update/delete), non-admin denied
  const logPayload = {
    actorUid: ADMIN_UID,
    actorEmail: ADMIN_EMAIL,
    action: "CREATE_ENTRY",
    targetCollection: "custom_entries",
    targetId: "e_1",
    summary: "Added Makar Sankranti entry",
    createdAt: created,
  };
  await assertSucceeds(adminDb.collection("audit_logs").doc("log_1").set(logPayload));
  await assertSucceeds(adminDb.collection("audit_logs").get());
  await assertFails(adminDb.collection("audit_logs").doc("log_1").delete());
  await assertFails(aliceDb.collection("audit_logs").get());
});
