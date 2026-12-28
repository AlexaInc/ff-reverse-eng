package s5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    private final android.content.Context f30654a;

    /* renamed from: b, reason: collision with root package name */
    private s5.e.b f30655b = null;

    private class b {

        /* renamed from: a, reason: collision with root package name */
        private final java.lang.String f30656a;

        /* renamed from: b, reason: collision with root package name */
        private final java.lang.String f30657b;

        private b() {
            int p9 = com.google.firebase.crashlytics.internal.common.AbstractC1843h.p(s5.e.this.f30654a, "com.google.firebase.crashlytics.unity_version", "string");
            if (p9 == 0) {
                if (!s5.e.this.c("flutter_assets/NOTICES.Z")) {
                    this.f30656a = null;
                    this.f30657b = null;
                    return;
                } else {
                    this.f30656a = "Flutter";
                    this.f30657b = null;
                    s5.f.f().i("Development platform is: Flutter");
                    return;
                }
            }
            this.f30656a = "Unity";
            java.lang.String string = s5.e.this.f30654a.getResources().getString(p9);
            this.f30657b = string;
            s5.f.f().i("Unity Editor version is: " + string);
        }
    }

    public e(android.content.Context context) {
        this.f30654a = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean c(java.lang.String str) {
        if (this.f30654a.getAssets() == null) {
            return false;
        }
        try {
            java.io.InputStream open = this.f30654a.getAssets().open(str);
            if (open != null) {
                open.close();
            }
            return true;
        } catch (java.io.IOException unused) {
            return false;
        }
    }

    private s5.e.b f() {
        if (this.f30655b == null) {
            this.f30655b = new s5.e.b();
        }
        return this.f30655b;
    }

    public static boolean g(android.content.Context context) {
        return com.google.firebase.crashlytics.internal.common.AbstractC1843h.p(context, "com.google.firebase.crashlytics.unity_version", "string") != 0;
    }

    public java.lang.String d() {
        return f().f30656a;
    }

    public java.lang.String e() {
        return f().f30657b;
    }
}
