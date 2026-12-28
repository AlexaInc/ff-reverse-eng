package Q7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public interface u {

    public static final class a {
        public static /* synthetic */ boolean a(Q7.u uVar, java.lang.Throwable th, int i9, java.lang.Object obj) {
            if (obj != null) {
                throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: close");
            }
            if ((i9 & 1) != 0) {
                th = null;
            }
            return uVar.s(th);
        }
    }

    java.lang.Object B(java.lang.Object obj);

    boolean F();

    java.lang.Object d(java.lang.Object obj, v7.InterfaceC3351c interfaceC3351c);

    boolean s(java.lang.Throwable th);

    void y(kotlin.jvm.functions.Function1 function1);
}
