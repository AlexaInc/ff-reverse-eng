package N5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class b {

    /* renamed from: c, reason: collision with root package name */
    private static final java.lang.String[] f2809c = {"*", com.google.firebase.messaging.FirebaseMessaging.INSTANCE_ID_SCOPE, "GCM", ""};

    /* renamed from: a, reason: collision with root package name */
    private final android.content.SharedPreferences f2810a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f2811b;

    public b(com.google.firebase.FirebaseApp firebaseApp) {
        this.f2810a = firebaseApp.getApplicationContext().getSharedPreferences("com.google.android.gms.appid", 0);
        this.f2811b = b(firebaseApp);
    }

    private java.lang.String a(java.lang.String str, java.lang.String str2) {
        return "|T|" + str + "|" + str2;
    }

    private static java.lang.String b(com.google.firebase.FirebaseApp firebaseApp) {
        java.lang.String gcmSenderId = firebaseApp.getOptions().getGcmSenderId();
        if (gcmSenderId != null) {
            return gcmSenderId;
        }
        java.lang.String applicationId = firebaseApp.getOptions().getApplicationId();
        if (!applicationId.startsWith("1:") && !applicationId.startsWith("2:")) {
            return applicationId;
        }
        java.lang.String[] split = applicationId.split(":");
        if (split.length != 4) {
            return null;
        }
        java.lang.String str = split[1];
        if (str.isEmpty()) {
            return null;
        }
        return str;
    }

    private static java.lang.String c(java.security.PublicKey publicKey) {
        try {
            byte[] digest = java.security.MessageDigest.getInstance("SHA1").digest(publicKey.getEncoded());
            digest[0] = (byte) (((digest[0] & 15) + 112) & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE);
            return android.util.Base64.encodeToString(digest, 0, 8, 11);
        } catch (java.security.NoSuchAlgorithmException unused) {
            android.util.Log.w("ContentValues", "Unexpected error, device missing required algorithms");
            return null;
        }
    }

    private java.lang.String d(java.lang.String str) {
        try {
            return new org.json.JSONObject(str).getString("token");
        } catch (org.json.JSONException unused) {
            return null;
        }
    }

    private java.security.PublicKey e(java.lang.String str) {
        try {
            return java.security.KeyFactory.getInstance("RSA").generatePublic(new java.security.spec.X509EncodedKeySpec(android.util.Base64.decode(str, 8)));
        } catch (java.lang.IllegalArgumentException | java.security.NoSuchAlgorithmException | java.security.spec.InvalidKeySpecException e9) {
            android.util.Log.w("ContentValues", "Invalid key stored " + e9);
            return null;
        }
    }

    private java.lang.String g() {
        java.lang.String string;
        synchronized (this.f2810a) {
            string = this.f2810a.getString("|S|id", null);
        }
        return string;
    }

    private java.lang.String h() {
        synchronized (this.f2810a) {
            try {
                java.lang.String string = this.f2810a.getString("|S||P|", null);
                if (string == null) {
                    return null;
                }
                java.security.PublicKey e9 = e(string);
                if (e9 == null) {
                    return null;
                }
                return c(e9);
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public java.lang.String f() {
        synchronized (this.f2810a) {
            try {
                java.lang.String g9 = g();
                if (g9 != null) {
                    return g9;
                }
                return h();
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public java.lang.String i() {
        synchronized (this.f2810a) {
            try {
                for (java.lang.String str : f2809c) {
                    java.lang.String string = this.f2810a.getString(a(this.f2811b, str), null);
                    if (string != null && !string.isEmpty()) {
                        if (string.startsWith("{")) {
                            string = d(string);
                        }
                        return string;
                    }
                }
                return null;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }
}
