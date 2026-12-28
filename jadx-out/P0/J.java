package P0;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class J {
    public static final java.lang.Object a(P0.I i9, java.lang.String label, kotlin.jvm.functions.Function0 block) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(i9, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(label, "label");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(block, "block");
        boolean isEnabled = i9.isEnabled();
        if (isEnabled) {
            try {
                i9.a(label);
            } catch (java.lang.Throwable th) {
                G7.l.b(1);
                if (isEnabled) {
                    i9.b();
                }
                G7.l.a(1);
                throw th;
            }
        }
        java.lang.Object invoke = block.invoke();
        G7.l.b(1);
        if (isEnabled) {
            i9.b();
        }
        G7.l.a(1);
        return invoke;
    }
}
