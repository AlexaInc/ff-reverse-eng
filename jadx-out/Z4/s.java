package Z4;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class s {

    /* renamed from: a, reason: collision with root package name */
    private static final java.util.concurrent.CopyOnWriteArrayList f5992a = new java.util.concurrent.CopyOnWriteArrayList();

    public static Z4.r a(java.lang.String str) {
        java.util.Iterator it = f5992a.iterator();
        while (it.hasNext()) {
            Z4.r rVar = (Z4.r) it.next();
            if (rVar.a(str)) {
                return rVar;
            }
        }
        throw new java.security.GeneralSecurityException("No KMS client does support: " + str);
    }
}
