package X7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public interface a {

    /* renamed from: X7.a$a, reason: collision with other inner class name */
    public static final class C0121a {
        public static /* synthetic */ java.lang.Object a(X7.a aVar, java.lang.Object obj, v7.InterfaceC3351c interfaceC3351c, int i9, java.lang.Object obj2) {
            if (obj2 != null) {
                throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: lock");
            }
            if ((i9 & 1) != 0) {
                obj = null;
            }
            return aVar.d(obj, interfaceC3351c);
        }

        public static /* synthetic */ boolean b(X7.a aVar, java.lang.Object obj, int i9, java.lang.Object obj2) {
            if (obj2 != null) {
                throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: tryLock");
            }
            if ((i9 & 1) != 0) {
                obj = null;
            }
            return aVar.a(obj);
        }

        public static /* synthetic */ void c(X7.a aVar, java.lang.Object obj, int i9, java.lang.Object obj2) {
            if (obj2 != null) {
                throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: unlock");
            }
            if ((i9 & 1) != 0) {
                obj = null;
            }
            aVar.c(obj);
        }
    }

    boolean a(java.lang.Object obj);

    boolean b();

    void c(java.lang.Object obj);

    java.lang.Object d(java.lang.Object obj, v7.InterfaceC3351c interfaceC3351c);
}
