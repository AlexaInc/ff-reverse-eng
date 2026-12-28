package A7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class a extends z7.C3526a {

    /* renamed from: A7.a$a, reason: collision with other inner class name */
    private static final class C0008a {

        /* renamed from: a, reason: collision with root package name */
        @org.jetbrains.annotations.NotNull
        public static final A7.a.C0008a f87a = new A7.a.C0008a();

        /* renamed from: b, reason: collision with root package name */
        public static final java.lang.Integer f88b;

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
                f88b = num2;
            }
            num = null;
            if (num != null) {
                num2 = num;
            }
            f88b = num2;
        }

        private C0008a() {
        }
    }

    private final boolean c(int i9) {
        java.lang.Integer num = A7.a.C0008a.f88b;
        return num == null || num.intValue() >= i9;
    }

    @Override // z7.C3526a
    public void a(java.lang.Throwable cause, java.lang.Throwable exception) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(cause, "cause");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(exception, "exception");
        if (c(19)) {
            cause.addSuppressed(exception);
        } else {
            super.a(cause, exception);
        }
    }
}
