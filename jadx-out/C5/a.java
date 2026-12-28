package C5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private final java.io.File f406a;

    public a(com.google.firebase.crashlytics.internal.persistence.FileStore fileStore) {
        this.f406a = fileStore.g("com.crashlytics.settings.json");
    }

    private java.io.File a() {
        return this.f406a;
    }

    public org.json.JSONObject b() {
        java.lang.Throwable th;
        java.io.FileInputStream fileInputStream;
        org.json.JSONObject jSONObject;
        s5.f.f().b("Checking for cached settings...");
        java.io.FileInputStream fileInputStream2 = null;
        try {
            try {
                java.io.File a9 = a();
                if (a9.exists()) {
                    fileInputStream = new java.io.FileInputStream(a9);
                    try {
                        jSONObject = new org.json.JSONObject(com.google.firebase.crashlytics.internal.common.AbstractC1843h.B(fileInputStream));
                        fileInputStream2 = fileInputStream;
                    } catch (java.lang.Exception e9) {
                        e = e9;
                        s5.f.f().e("Failed to fetch cached settings", e);
                        com.google.firebase.crashlytics.internal.common.AbstractC1843h.f(fileInputStream, "Error while closing settings cache file.");
                        return null;
                    }
                } else {
                    s5.f.f().i("Settings file does not exist.");
                    jSONObject = null;
                }
                com.google.firebase.crashlytics.internal.common.AbstractC1843h.f(fileInputStream2, "Error while closing settings cache file.");
                return jSONObject;
            } catch (java.lang.Throwable th2) {
                th = th2;
                com.google.firebase.crashlytics.internal.common.AbstractC1843h.f(null, "Error while closing settings cache file.");
                throw th;
            }
        } catch (java.lang.Exception e10) {
            e = e10;
            fileInputStream = null;
        } catch (java.lang.Throwable th3) {
            th = th3;
            com.google.firebase.crashlytics.internal.common.AbstractC1843h.f(null, "Error while closing settings cache file.");
            throw th;
        }
    }

    public void c(long j9, org.json.JSONObject jSONObject) {
        java.io.FileWriter fileWriter;
        s5.f.f().i("Writing settings to cache file...");
        if (jSONObject != null) {
            java.io.FileWriter fileWriter2 = null;
            try {
                try {
                    jSONObject.put("expires_at", j9);
                    fileWriter = new java.io.FileWriter(a());
                } catch (java.lang.Throwable th) {
                    th = th;
                }
            } catch (java.lang.Exception e9) {
                e = e9;
            }
            try {
                fileWriter.write(jSONObject.toString());
                fileWriter.flush();
                com.google.firebase.crashlytics.internal.common.AbstractC1843h.f(fileWriter, "Failed to close settings writer.");
            } catch (java.lang.Exception e10) {
                e = e10;
                fileWriter2 = fileWriter;
                s5.f.f().e("Failed to cache settings", e);
                com.google.firebase.crashlytics.internal.common.AbstractC1843h.f(fileWriter2, "Failed to close settings writer.");
            } catch (java.lang.Throwable th2) {
                th = th2;
                fileWriter2 = fileWriter;
                com.google.firebase.crashlytics.internal.common.AbstractC1843h.f(fileWriter2, "Failed to close settings writer.");
                throw th;
            }
        }
    }
}
