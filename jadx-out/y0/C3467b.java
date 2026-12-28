package y0;

/* renamed from: y0.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C3467b {

    /* renamed from: a, reason: collision with root package name */
    public static final y0.C3467b f32859a = new y0.C3467b();

    /* renamed from: y0.b$a */
    private static final class a {

        /* renamed from: a, reason: collision with root package name */
        public static final y0.C3467b.a f32860a = new y0.C3467b.a();

        private a() {
        }

        public final int a() {
            int extensionVersion;
            extensionVersion = android.os.ext.SdkExtensions.getExtensionVersion(31);
            return extensionVersion;
        }
    }

    /* renamed from: y0.b$b, reason: collision with other inner class name */
    private static final class C0427b {

        /* renamed from: a, reason: collision with root package name */
        public static final y0.C3467b.C0427b f32861a = new y0.C3467b.C0427b();

        private C0427b() {
        }

        public final int a() {
            int extensionVersion;
            extensionVersion = android.os.ext.SdkExtensions.getExtensionVersion(1000000);
            return extensionVersion;
        }
    }

    private C3467b() {
    }

    public final int a() {
        if (android.os.Build.VERSION.SDK_INT >= 33) {
            return y0.C3467b.C0427b.f32861a.a();
        }
        return 0;
    }

    public final int b() {
        int i9 = android.os.Build.VERSION.SDK_INT;
        if (i9 == 31 || i9 == 32) {
            return y0.C3467b.a.f32860a.a();
        }
        return 0;
    }
}
