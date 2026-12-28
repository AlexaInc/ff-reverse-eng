package com.google.firebase.messaging;

/* loaded from: /home/user/ff_apk/classes3.dex */
class GmsRpc {

    /* renamed from: a, reason: collision with root package name */
    private final com.google.firebase.FirebaseApp f22289a;

    /* renamed from: b, reason: collision with root package name */
    private final com.google.firebase.messaging.Metadata f22290b;

    /* renamed from: c, reason: collision with root package name */
    private final com.google.android.gms.cloudmessaging.a f22291c;

    /* renamed from: d, reason: collision with root package name */
    private final com.google.firebase.inject.Provider f22292d;

    /* renamed from: e, reason: collision with root package name */
    private final com.google.firebase.inject.Provider f22293e;

    /* renamed from: f, reason: collision with root package name */
    private final com.google.firebase.installations.FirebaseInstallationsApi f22294f;

    GmsRpc(com.google.firebase.FirebaseApp firebaseApp, com.google.firebase.messaging.Metadata metadata, com.google.firebase.inject.Provider provider, com.google.firebase.inject.Provider provider2, com.google.firebase.installations.FirebaseInstallationsApi firebaseInstallationsApi) {
        this(firebaseApp, metadata, new com.google.android.gms.cloudmessaging.a(firebaseApp.getApplicationContext()), provider, provider2, firebaseInstallationsApi);
    }

    public static /* synthetic */ java.lang.String a(com.google.firebase.messaging.GmsRpc gmsRpc, com.google.android.gms.tasks.Task task) {
        gmsRpc.getClass();
        return gmsRpc.h((android.os.Bundle) task.getResult(java.io.IOException.class));
    }

    private static java.lang.String b(byte[] bArr) {
        return android.util.Base64.encodeToString(bArr, 11);
    }

    private com.google.android.gms.tasks.Task d(com.google.android.gms.tasks.Task task) {
        return task.continueWith(new androidx.privacysandbox.ads.adservices.measurement.l(), new com.google.android.gms.tasks.Continuation() { // from class: com.google.firebase.messaging.I
            @Override // com.google.android.gms.tasks.Continuation
            public final java.lang.Object then(com.google.android.gms.tasks.Task task2) {
                return com.google.firebase.messaging.GmsRpc.a(com.google.firebase.messaging.GmsRpc.this, task2);
            }
        });
    }

    private java.lang.String e() {
        try {
            return b(java.security.MessageDigest.getInstance("SHA-1").digest(this.f22289a.getName().getBytes()));
        } catch (java.security.NoSuchAlgorithmException unused) {
            return "[HASH-ERROR]";
        }
    }

    private java.lang.String h(android.os.Bundle bundle) {
        if (bundle == null) {
            throw new java.io.IOException("SERVICE_NOT_AVAILABLE");
        }
        java.lang.String string = bundle.getString("registration_id");
        if (string != null) {
            return string;
        }
        java.lang.String string2 = bundle.getString("unregistered");
        if (string2 != null) {
            return string2;
        }
        java.lang.String string3 = bundle.getString("error");
        if ("RST".equals(string3)) {
            throw new java.io.IOException("INSTANCE_ID_RESET");
        }
        if (string3 != null) {
            throw new java.io.IOException(string3);
        }
        android.util.Log.w("FirebaseMessaging", "Unexpected response: " + bundle, new java.lang.Throwable());
        throw new java.io.IOException("SERVICE_NOT_AVAILABLE");
    }

    static boolean i(java.lang.String str) {
        return "SERVICE_NOT_AVAILABLE".equals(str) || "INTERNAL_SERVER_ERROR".equals(str) || "InternalServerError".equals(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00c0 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void j(java.lang.String r3, java.lang.String r4, android.os.Bundle r5) {
        /*
            r2 = this;
            java.lang.String r0 = "FirebaseMessaging"
            java.lang.String r1 = "scope"
            r5.putString(r1, r4)
            java.lang.String r4 = "sender"
            r5.putString(r4, r3)
            java.lang.String r4 = "subtype"
            r5.putString(r4, r3)
            com.google.firebase.FirebaseApp r3 = r2.f22289a
            com.google.firebase.FirebaseOptions r3 = r3.getOptions()
            java.lang.String r3 = r3.getApplicationId()
            java.lang.String r4 = "gmp_app_id"
            r5.putString(r4, r3)
            com.google.firebase.messaging.Metadata r3 = r2.f22290b
            int r3 = r3.d()
            java.lang.String r3 = java.lang.Integer.toString(r3)
            java.lang.String r4 = "gmsv"
            r5.putString(r4, r3)
            int r3 = android.os.Build.VERSION.SDK_INT
            java.lang.String r3 = java.lang.Integer.toString(r3)
            java.lang.String r4 = "osv"
            r5.putString(r4, r3)
            com.google.firebase.messaging.Metadata r3 = r2.f22290b
            java.lang.String r3 = r3.a()
            java.lang.String r4 = "app_ver"
            r5.putString(r4, r3)
            com.google.firebase.messaging.Metadata r3 = r2.f22290b
            java.lang.String r3 = r3.b()
            java.lang.String r4 = "app_ver_name"
            r5.putString(r4, r3)
            java.lang.String r3 = "firebase-app-name-hash"
            java.lang.String r4 = r2.e()
            r5.putString(r3, r4)
            com.google.firebase.installations.FirebaseInstallationsApi r3 = r2.f22294f     // Catch: java.lang.InterruptedException -> L76 java.util.concurrent.ExecutionException -> L78
            r4 = 0
            com.google.android.gms.tasks.Task r3 = r3.a(r4)     // Catch: java.lang.InterruptedException -> L76 java.util.concurrent.ExecutionException -> L78
            java.lang.Object r3 = com.google.android.gms.tasks.AbstractC1789c.a(r3)     // Catch: java.lang.InterruptedException -> L76 java.util.concurrent.ExecutionException -> L78
            com.google.firebase.installations.g r3 = (com.google.firebase.installations.g) r3     // Catch: java.lang.InterruptedException -> L76 java.util.concurrent.ExecutionException -> L78
            java.lang.String r3 = r3.b()     // Catch: java.lang.InterruptedException -> L76 java.util.concurrent.ExecutionException -> L78
            boolean r4 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.InterruptedException -> L76 java.util.concurrent.ExecutionException -> L78
            if (r4 != 0) goto L7a
            java.lang.String r4 = "Goog-Firebase-Installations-Auth"
            r5.putString(r4, r3)     // Catch: java.lang.InterruptedException -> L76 java.util.concurrent.ExecutionException -> L78
            goto L85
        L76:
            r3 = move-exception
            goto L80
        L78:
            r3 = move-exception
            goto L80
        L7a:
            java.lang.String r3 = "FIS auth token is empty"
            android.util.Log.w(r0, r3)     // Catch: java.lang.InterruptedException -> L76 java.util.concurrent.ExecutionException -> L78
            goto L85
        L80:
            java.lang.String r4 = "Failed to get FIS auth token"
            android.util.Log.e(r0, r4, r3)
        L85:
            com.google.firebase.installations.FirebaseInstallationsApi r3 = r2.f22294f
            com.google.android.gms.tasks.Task r3 = r3.getId()
            java.lang.Object r3 = com.google.android.gms.tasks.AbstractC1789c.a(r3)
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r4 = "appid"
            r5.putString(r4, r3)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "fcm-"
            r3.append(r4)
            java.lang.String r4 = "24.1.1"
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            java.lang.String r4 = "cliv"
            r5.putString(r4, r3)
            com.google.firebase.inject.Provider r3 = r2.f22293e
            java.lang.Object r3 = r3.get()
            L5.j r3 = (L5.j) r3
            com.google.firebase.inject.Provider r4 = r2.f22292d
            java.lang.Object r4 = r4.get()
            com.google.firebase.platforminfo.h r4 = (com.google.firebase.platforminfo.h) r4
            if (r3 == 0) goto Le2
            if (r4 == 0) goto Le2
            java.lang.String r0 = "fire-iid"
            L5.j$a r3 = r3.b(r0)
            L5.j$a r0 = L5.j.a.NONE
            if (r3 == r0) goto Le2
            int r3 = r3.b()
            java.lang.String r3 = java.lang.Integer.toString(r3)
            java.lang.String r0 = "Firebase-Client-Log-Type"
            r5.putString(r0, r3)
            java.lang.String r3 = "Firebase-Client"
            java.lang.String r4 = r4.a()
            r5.putString(r3, r4)
        Le2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.messaging.GmsRpc.j(java.lang.String, java.lang.String, android.os.Bundle):void");
    }

    private com.google.android.gms.tasks.Task l(java.lang.String str, java.lang.String str2, android.os.Bundle bundle) {
        try {
            j(str, str2, bundle);
            return this.f22291c.c(bundle);
        } catch (java.lang.InterruptedException | java.util.concurrent.ExecutionException e9) {
            return com.google.android.gms.tasks.AbstractC1789c.e(e9);
        }
    }

    com.google.android.gms.tasks.Task c() {
        android.os.Bundle bundle = new android.os.Bundle();
        bundle.putString("delete", "1");
        return d(l(com.google.firebase.messaging.Metadata.c(this.f22289a), "*", bundle));
    }

    com.google.android.gms.tasks.Task f() {
        return this.f22291c.a();
    }

    com.google.android.gms.tasks.Task g() {
        return d(l(com.google.firebase.messaging.Metadata.c(this.f22289a), "*", new android.os.Bundle()));
    }

    com.google.android.gms.tasks.Task k(boolean z9) {
        return this.f22291c.d(z9);
    }

    com.google.android.gms.tasks.Task m(java.lang.String str, java.lang.String str2) {
        android.os.Bundle bundle = new android.os.Bundle();
        bundle.putString("gcm.topic", "/topics/" + str2);
        return d(l(str, "/topics/" + str2, bundle));
    }

    com.google.android.gms.tasks.Task n(java.lang.String str, java.lang.String str2) {
        android.os.Bundle bundle = new android.os.Bundle();
        bundle.putString("gcm.topic", "/topics/" + str2);
        bundle.putString("delete", "1");
        return d(l(str, "/topics/" + str2, bundle));
    }

    GmsRpc(com.google.firebase.FirebaseApp firebaseApp, com.google.firebase.messaging.Metadata metadata, com.google.android.gms.cloudmessaging.a aVar, com.google.firebase.inject.Provider provider, com.google.firebase.inject.Provider provider2, com.google.firebase.installations.FirebaseInstallationsApi firebaseInstallationsApi) {
        this.f22289a = firebaseApp;
        this.f22290b = metadata;
        this.f22291c = aVar;
        this.f22292d = provider;
        this.f22293e = provider2;
        this.f22294f = firebaseInstallationsApi;
    }
}
