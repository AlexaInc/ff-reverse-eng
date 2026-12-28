package O7;

/* renamed from: O7.l, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public interface InterfaceC0538l extends v7.InterfaceC3351c {

    /* renamed from: O7.l$a */
    public static final class a {
        public static /* synthetic */ boolean a(O7.InterfaceC0538l interfaceC0538l, java.lang.Throwable th, int i9, java.lang.Object obj) {
            if (obj != null) {
                throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
            }
            if ((i9 & 1) != 0) {
                th = null;
            }
            return interfaceC0538l.w(th);
        }
    }

    void I(java.lang.Object obj);

    boolean a();

    void l(O7.E e9, java.lang.Object obj);

    void p(kotlin.jvm.functions.Function1 function1);

    java.lang.Object q(java.lang.Object obj, java.lang.Object obj2, kotlin.jvm.functions.Function1 function1);

    void v(java.lang.Object obj, kotlin.jvm.functions.Function1 function1);

    boolean w(java.lang.Throwable th);
}
