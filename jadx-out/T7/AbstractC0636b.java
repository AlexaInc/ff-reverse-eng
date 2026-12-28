package T7;

/* renamed from: T7.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class AbstractC0636b extends T7.z {

    /* renamed from: a, reason: collision with root package name */
    private static final /* synthetic */ java.util.concurrent.atomic.AtomicReferenceFieldUpdater f4635a = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(T7.AbstractC0636b.class, java.lang.Object.class, "_consensus$volatile");
    private volatile /* synthetic */ java.lang.Object _consensus$volatile = T7.AbstractC0635a.f4634a;

    private final java.lang.Object c(java.lang.Object obj) {
        java.lang.Object obj2 = f4635a.get(this);
        java.lang.Object obj3 = T7.AbstractC0635a.f4634a;
        return obj2 != obj3 ? obj2 : androidx.concurrent.futures.b.a(f4635a, this, obj3, obj) ? obj : f4635a.get(this);
    }

    @Override // T7.z
    public final java.lang.Object a(java.lang.Object obj) {
        java.lang.Object obj2 = f4635a.get(this);
        if (obj2 == T7.AbstractC0635a.f4634a) {
            obj2 = c(e(obj));
        }
        b(obj, obj2);
        return obj2;
    }

    public abstract void b(java.lang.Object obj, java.lang.Object obj2);

    public abstract java.lang.Object e(java.lang.Object obj);
}
