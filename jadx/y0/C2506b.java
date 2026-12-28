package y0;

import android.os.Build;
import android.os.ext.SdkExtensions;

/* renamed from: y0.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C2506b {

    /* renamed from: a, reason: collision with root package name */
    public static final C2506b f24062a = new C2506b();

    /* renamed from: y0.b$a */
    private static final class a {

        /* renamed from: a, reason: collision with root package name */
        public static final a f24063a = new a();

        private a() {
        }

        public final int a() {
            int extensionVersion;
            extensionVersion = SdkExtensions.getExtensionVersion(31);
            return extensionVersion;
        }
    }

    /* renamed from: y0.b$b, reason: collision with other inner class name */
    private static final class C0264b {

        /* renamed from: a, reason: collision with root package name */
        public static final C0264b f24064a = new C0264b();

        private C0264b() {
        }

        public final int a() {
            int extensionVersion;
            extensionVersion = SdkExtensions.getExtensionVersion(1000000);
            return extensionVersion;
        }
    }

    private C2506b() {
    }

    public final int a() {
        if (Build.VERSION.SDK_INT >= 33) {
            return C0264b.f24064a.a();
        }
        return 0;
    }

    public final int b() {
        int i5 = Build.VERSION.SDK_INT;
        if (i5 == 31 || i5 == 32) {
            return a.f24063a.a();
        }
        return 0;
    }
}
