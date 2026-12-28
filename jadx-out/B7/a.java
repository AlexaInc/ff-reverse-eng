package B7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class a extends A7.a {

    /* renamed from: B7.a$a, reason: collision with other inner class name */
    private static final class C0011a {

        /* renamed from: a, reason: collision with root package name */
        @org.jetbrains.annotations.NotNull
        public static final B7.a.C0011a f184a = new B7.a.C0011a();

        /* renamed from: b, reason: collision with root package name */
        public static final java.lang.Integer f185b;

        static {
            java.lang.Integer num;
            java.lang.Object obj;
            java.lang.Integer num2 = null;
            try {
                obj = java.lang.Class.forName("android.os.Build$VERSION").getField(com.dts.freefireth.network.FFNetworkConnectionManager.BindSocketErrors.SDK_INT).get(null);
            } catch (java.lang.Throwable unused) {
            }
            if (obj instanceof java.lang.Integer) {
                num = (java.lang.Integer) obj;
                if (num != null && num.intValue() > 0) {
                    num2 = num;
                }
                f185b = num2;
            }
            num = null;
            if (num != null) {
                num2 = num;
            }
            f185b = num2;
        }

        private C0011a() {
        }
    }

    private final boolean c(int i9) {
        java.lang.Integer num = B7.a.C0011a.f185b;
        return num == null || num.intValue() >= i9;
    }

    @Override // z7.C3526a
    public kotlin.random.c b() {
        return c(34) ? new J7.a() : super.b();
    }
}
