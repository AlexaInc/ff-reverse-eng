package V4;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: V4.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC0345a implements IInterface {

    /* renamed from: g, reason: collision with root package name */
    private final IBinder f2997g;

    /* renamed from: h, reason: collision with root package name */
    private final String f2998h;

    protected AbstractC0345a(IBinder iBinder, String str) {
        this.f2997g = iBinder;
        this.f2998h = str;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f2997g;
    }

    protected final Parcel f() {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.f2998h);
        return obtain;
    }

    protected final void g(int i5, Parcel parcel) {
        try {
            this.f2997g.transact(i5, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }
}
