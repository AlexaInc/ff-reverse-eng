package N5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private java.io.File f2812a;

    /* renamed from: b, reason: collision with root package name */
    private final com.google.firebase.FirebaseApp f2813b;

    public enum a {
        ATTEMPT_MIGRATION,
        NOT_GENERATED,
        UNREGISTERED,
        REGISTERED,
        REGISTER_ERROR
    }

    public c(com.google.firebase.FirebaseApp firebaseApp) {
        this.f2813b = firebaseApp;
    }

    private java.io.File a() {
        if (this.f2812a == null) {
            synchronized (this) {
                try {
                    if (this.f2812a == null) {
                        this.f2812a = new java.io.File(this.f2813b.getApplicationContext().getFilesDir(), "PersistedInstallation." + this.f2813b.getPersistenceKey() + ".json");
                    }
                } finally {
                }
            }
        }
        return this.f2812a;
    }

    private org.json.JSONObject c() {
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        byte[] bArr = new byte[16384];
        try {
            java.io.FileInputStream fileInputStream = new java.io.FileInputStream(a());
            while (true) {
                try {
                    int read = fileInputStream.read(bArr, 0, 16384);
                    if (read < 0) {
                        org.json.JSONObject jSONObject = new org.json.JSONObject(byteArrayOutputStream.toString());
                        fileInputStream.close();
                        return jSONObject;
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                } catch (java.lang.Throwable th) {
                    try {
                        fileInputStream.close();
                    } catch (java.lang.Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
        } catch (java.io.IOException | org.json.JSONException unused) {
            return new org.json.JSONObject();
        }
    }

    public N5.d b(N5.d dVar) {
        java.io.File createTempFile;
        try {
            org.json.JSONObject jSONObject = new org.json.JSONObject();
            jSONObject.put("Fid", dVar.d());
            jSONObject.put("Status", dVar.g().ordinal());
            jSONObject.put("AuthToken", dVar.b());
            jSONObject.put("RefreshToken", dVar.f());
            jSONObject.put("TokenCreationEpochInSecs", dVar.h());
            jSONObject.put("ExpiresInSecs", dVar.c());
            jSONObject.put("FisError", dVar.e());
            createTempFile = java.io.File.createTempFile("PersistedInstallation", "tmp", this.f2813b.getApplicationContext().getFilesDir());
            java.io.FileOutputStream fileOutputStream = new java.io.FileOutputStream(createTempFile);
            fileOutputStream.write(jSONObject.toString().getBytes("UTF-8"));
            fileOutputStream.close();
        } catch (java.io.IOException | org.json.JSONException unused) {
        }
        if (createTempFile.renameTo(a())) {
            return dVar;
        }
        throw new java.io.IOException("unable to rename the tmpfile to PersistedInstallation");
    }

    public N5.d d() {
        org.json.JSONObject c9 = c();
        java.lang.String optString = c9.optString("Fid", null);
        int optInt = c9.optInt("Status", N5.c.a.ATTEMPT_MIGRATION.ordinal());
        java.lang.String optString2 = c9.optString("AuthToken", null);
        java.lang.String optString3 = c9.optString("RefreshToken", null);
        long optLong = c9.optLong("TokenCreationEpochInSecs", 0L);
        long optLong2 = c9.optLong("ExpiresInSecs", 0L);
        return N5.d.a().d(optString).g(N5.c.a.values()[optInt]).b(optString2).f(optString3).h(optLong).c(optLong2).e(c9.optString("FisError", null)).a();
    }
}
