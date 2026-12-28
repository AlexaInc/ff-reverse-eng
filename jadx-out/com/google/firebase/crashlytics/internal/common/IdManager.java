package com.google.firebase.crashlytics.internal.common;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class IdManager implements com.google.firebase.crashlytics.internal.common.H {

    /* renamed from: g, reason: collision with root package name */
    private static final java.util.regex.Pattern f22027g = java.util.regex.Pattern.compile("[^\\p{Alnum}]");

    /* renamed from: h, reason: collision with root package name */
    private static final java.lang.String f22028h = java.util.regex.Pattern.quote("/");

    /* renamed from: a, reason: collision with root package name */
    private final com.google.firebase.crashlytics.internal.common.I f22029a;

    /* renamed from: b, reason: collision with root package name */
    private final android.content.Context f22030b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f22031c;

    /* renamed from: d, reason: collision with root package name */
    private final com.google.firebase.installations.FirebaseInstallationsApi f22032d;

    /* renamed from: e, reason: collision with root package name */
    private final com.google.firebase.crashlytics.internal.common.DataCollectionArbiter f22033e;

    /* renamed from: f, reason: collision with root package name */
    private com.google.firebase.crashlytics.internal.common.H.a f22034f;

    public IdManager(android.content.Context context, java.lang.String str, com.google.firebase.installations.FirebaseInstallationsApi firebaseInstallationsApi, com.google.firebase.crashlytics.internal.common.DataCollectionArbiter dataCollectionArbiter) {
        if (context == null) {
            throw new java.lang.IllegalArgumentException("appContext must not be null");
        }
        if (str == null) {
            throw new java.lang.IllegalArgumentException("appIdentifier must not be null");
        }
        this.f22030b = context;
        this.f22031c = str;
        this.f22032d = firebaseInstallationsApi;
        this.f22033e = dataCollectionArbiter;
        this.f22029a = new com.google.firebase.crashlytics.internal.common.I();
    }

    private synchronized java.lang.String b(java.lang.String str, android.content.SharedPreferences sharedPreferences) {
        java.lang.String e9;
        e9 = e(java.util.UUID.randomUUID().toString());
        s5.f.f().i("Created new Crashlytics installation ID: " + e9 + " for FID: " + str);
        sharedPreferences.edit().putString("crashlytics.installation.id", e9).putString("firebase.installation.id", str).apply();
        return e9;
    }

    static java.lang.String c() {
        return "SYN_" + java.util.UUID.randomUUID().toString();
    }

    private static java.lang.String e(java.lang.String str) {
        return f22027g.matcher(str).replaceAll("").toLowerCase(java.util.Locale.US);
    }

    static boolean k(java.lang.String str) {
        return str != null && str.startsWith("SYN_");
    }

    private java.lang.String l(android.content.SharedPreferences sharedPreferences) {
        return sharedPreferences.getString("crashlytics.installation.id", null);
    }

    private java.lang.String m(java.lang.String str) {
        return str.replaceAll(f22028h, "");
    }

    private boolean n() {
        com.google.firebase.crashlytics.internal.common.H.a aVar = this.f22034f;
        if (aVar != null) {
            return aVar.e() == null && this.f22033e.isAutomaticDataCollectionEnabled();
        }
        return true;
    }

    @Override // com.google.firebase.crashlytics.internal.common.H
    public synchronized com.google.firebase.crashlytics.internal.common.H.a a() {
        if (!n()) {
            return this.f22034f;
        }
        s5.f.f().i("Determining Crashlytics installation ID...");
        android.content.SharedPreferences q9 = com.google.firebase.crashlytics.internal.common.AbstractC1843h.q(this.f22030b);
        java.lang.String string = q9.getString("firebase.installation.id", null);
        s5.f.f().i("Cached Firebase Installation ID: " + string);
        if (this.f22033e.isAutomaticDataCollectionEnabled()) {
            com.google.firebase.crashlytics.internal.common.G d9 = d(false);
            s5.f.f().i("Fetched Firebase Installation ID: " + d9.b());
            if (d9.b() == null) {
                d9 = new com.google.firebase.crashlytics.internal.common.G(string == null ? c() : string, null);
            }
            if (j$.util.Objects.equals(d9.b(), string)) {
                this.f22034f = com.google.firebase.crashlytics.internal.common.H.a.a(l(q9), d9);
            } else {
                this.f22034f = com.google.firebase.crashlytics.internal.common.H.a.a(b(d9.b(), q9), d9);
            }
        } else if (k(string)) {
            this.f22034f = com.google.firebase.crashlytics.internal.common.H.a.b(l(q9));
        } else {
            this.f22034f = com.google.firebase.crashlytics.internal.common.H.a.b(b(c(), q9));
        }
        s5.f.f().i("Install IDs: " + this.f22034f);
        return this.f22034f;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|1|(7:13|14|4|5|6|7|8)|3|4|5|6|7|8) */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0037, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0038, code lost:
    
        s5.f.f().l("Error getting Firebase installation id.", r0);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.google.firebase.crashlytics.internal.common.G d(boolean r6) {
        /*
            r5 = this;
            com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers.e()
            r0 = 10000(0x2710, double:4.9407E-320)
            r2 = 0
            if (r6 == 0) goto L26
            com.google.firebase.installations.FirebaseInstallationsApi r6 = r5.f22032d     // Catch: java.lang.Exception -> L1c
            r3 = 0
            com.google.android.gms.tasks.Task r6 = r6.a(r3)     // Catch: java.lang.Exception -> L1c
            java.util.concurrent.TimeUnit r3 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.Exception -> L1c
            java.lang.Object r6 = com.google.android.gms.tasks.AbstractC1789c.b(r6, r0, r3)     // Catch: java.lang.Exception -> L1c
            com.google.firebase.installations.g r6 = (com.google.firebase.installations.g) r6     // Catch: java.lang.Exception -> L1c
            java.lang.String r6 = r6.b()     // Catch: java.lang.Exception -> L1c
            goto L27
        L1c:
            r6 = move-exception
            s5.f r3 = s5.f.f()
            java.lang.String r4 = "Error getting Firebase authentication token."
            r3.l(r4, r6)
        L26:
            r6 = r2
        L27:
            com.google.firebase.installations.FirebaseInstallationsApi r3 = r5.f22032d     // Catch: java.lang.Exception -> L37
            com.google.android.gms.tasks.Task r3 = r3.getId()     // Catch: java.lang.Exception -> L37
            java.util.concurrent.TimeUnit r4 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.Exception -> L37
            java.lang.Object r0 = com.google.android.gms.tasks.AbstractC1789c.b(r3, r0, r4)     // Catch: java.lang.Exception -> L37
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Exception -> L37
            r2 = r0
            goto L41
        L37:
            r0 = move-exception
            s5.f r1 = s5.f.f()
            java.lang.String r3 = "Error getting Firebase installation id."
            r1.l(r3, r0)
        L41:
            com.google.firebase.crashlytics.internal.common.G r0 = new com.google.firebase.crashlytics.internal.common.G
            r0.<init>(r2, r6)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.crashlytics.internal.common.IdManager.d(boolean):com.google.firebase.crashlytics.internal.common.G");
    }

    public java.lang.String f() {
        return this.f22031c;
    }

    public java.lang.String g() {
        return this.f22029a.a(this.f22030b);
    }

    public java.lang.String h() {
        return java.lang.String.format(java.util.Locale.US, "%s/%s", m(android.os.Build.MANUFACTURER), m(android.os.Build.MODEL));
    }

    public java.lang.String i() {
        return m(android.os.Build.VERSION.INCREMENTAL);
    }

    public java.lang.String j() {
        return m(android.os.Build.VERSION.RELEASE);
    }
}
