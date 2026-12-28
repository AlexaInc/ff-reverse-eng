package y3;

/* renamed from: y3.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC3473a implements java.lang.AutoCloseable, y3.InterfaceC3474b {

    /* renamed from: a, reason: collision with root package name */
    protected final com.google.android.gms.common.data.DataHolder f32864a;

    protected AbstractC3473a(com.google.android.gms.common.data.DataHolder dataHolder) {
        this.f32864a = dataHolder;
    }

    @Override // java.lang.AutoCloseable, java.io.Closeable
    public final void close() {
        release();
    }

    @Override // y3.InterfaceC3474b
    public int getCount() {
        com.google.android.gms.common.data.DataHolder dataHolder = this.f32864a;
        if (dataHolder == null) {
            return 0;
        }
        return dataHolder.getCount();
    }

    @Override // java.lang.Iterable
    public java.util.Iterator iterator() {
        return new y3.C3475c(this);
    }

    @Override // w3.g
    public void release() {
        com.google.android.gms.common.data.DataHolder dataHolder = this.f32864a;
        if (dataHolder != null) {
            dataHolder.close();
        }
    }
}
