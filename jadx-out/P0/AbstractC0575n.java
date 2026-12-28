package P0;

/* renamed from: P0.n, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC0575n {

    /* renamed from: a, reason: collision with root package name */
    private static final java.lang.String f3260a;

    static {
        java.lang.String i9 = P0.AbstractC0581u.i("InputMerger");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(i9, "tagWithPrefix(\"InputMerger\")");
        f3260a = i9;
    }

    public static final P0.AbstractC0573l a(java.lang.String className) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(className, "className");
        try {
            java.lang.Object newInstance = java.lang.Class.forName(className).getDeclaredConstructor(null).newInstance(null);
            kotlin.jvm.internal.Intrinsics.d(newInstance, "null cannot be cast to non-null type androidx.work.InputMerger");
            return (P0.AbstractC0573l) newInstance;
        } catch (java.lang.Exception e9) {
            P0.AbstractC0581u.e().d(f3260a, "Trouble instantiating " + className, e9);
            return null;
        }
    }
}
