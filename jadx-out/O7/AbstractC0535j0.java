package O7;

/* renamed from: O7.j0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class AbstractC0535j0 {
    public static final java.util.concurrent.Executor a(O7.E e9) {
        java.util.concurrent.Executor Q8;
        O7.AbstractC0531h0 abstractC0531h0 = e9 instanceof O7.AbstractC0531h0 ? (O7.AbstractC0531h0) e9 : null;
        return (abstractC0531h0 == null || (Q8 = abstractC0531h0.Q()) == null) ? new O7.W(e9) : Q8;
    }

    public static final O7.E b(java.util.concurrent.Executor executor) {
        O7.E e9;
        O7.W w9 = executor instanceof O7.W ? (O7.W) executor : null;
        return (w9 == null || (e9 = w9.f3112a) == null) ? new O7.C0533i0(executor) : e9;
    }
}
