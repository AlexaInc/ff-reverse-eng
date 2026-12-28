package y3;

import com.google.android.gms.common.data.DataHolder;
import java.util.Iterator;

/* renamed from: y3.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC2512a implements AutoCloseable, InterfaceC2513b {

    /* renamed from: a, reason: collision with root package name */
    protected final DataHolder f24067a;

    protected AbstractC2512a(DataHolder dataHolder) {
        this.f24067a = dataHolder;
    }

    @Override // java.lang.AutoCloseable, java.io.Closeable
    public final void close() {
        release();
    }

    @Override // y3.InterfaceC2513b
    public int getCount() {
        DataHolder dataHolder = this.f24067a;
        if (dataHolder == null) {
            return 0;
        }
        return dataHolder.getCount();
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new C2514c(this);
    }

    @Override // w3.g
    public void release() {
        DataHolder dataHolder = this.f24067a;
        if (dataHolder != null) {
            dataHolder.close();
        }
    }
}
