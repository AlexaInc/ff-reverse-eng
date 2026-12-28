package K6;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v3 K6.a, still in use, count: 1, list:
  (r0v3 K6.a) from 0x0040: SPUT (r0v3 K6.a) (LINE:65) K6.a.b K6.a
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:252)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:180)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class a {
    INPUT,
    FULLSCREEN,
    ALERT,
    CUSTOM,
    SKIP;


    /* renamed from: b, reason: collision with root package name */
    private static final K6.a f1976b = new K6.a();

    /* renamed from: a, reason: collision with root package name */
    public static final K6.a.C0042a f1975a = new K6.a.C0042a(null);

    /* renamed from: K6.a$a, reason: collision with other inner class name */
    public static final class C0042a {
        public /* synthetic */ C0042a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final K6.a a(java.lang.String errorType) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(errorType, "errorType");
            if (kotlin.text.StringsKt.b0(errorType)) {
                android.util.Log.d("VkApiErrorViewType", "Empty error view type");
                return null;
            }
            try {
                java.lang.String upperCase = errorType.toUpperCase(java.util.Locale.ROOT);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
                return K6.a.valueOf(upperCase);
            } catch (java.lang.IllegalArgumentException e9) {
                android.util.Log.e("VkApiErrorViewType", "Unknown error view type: " + errorType, e9);
                return K6.a.f1976b;
            }
        }

        private C0042a() {
        }
    }

    static {
    }

    private a() {
    }

    public static K6.a valueOf(java.lang.String str) {
        return (K6.a) java.lang.Enum.valueOf(K6.a.class, str);
    }

    public static K6.a[] values() {
        return (K6.a[]) f1982h.clone();
    }
}
