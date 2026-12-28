package d6;

/* renamed from: d6.e, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class AbstractC1910e {

    /* renamed from: a, reason: collision with root package name */
    private final java.util.Map f23332a = new java.util.HashMap();

    protected abstract java.lang.Object a(java.lang.Object obj);

    public java.lang.Object b(java.lang.Object obj) {
        synchronized (this.f23332a) {
            try {
                if (this.f23332a.containsKey(obj)) {
                    return this.f23332a.get(obj);
                }
                java.lang.Object a9 = a(obj);
                this.f23332a.put(obj, a9);
                return a9;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }
}
