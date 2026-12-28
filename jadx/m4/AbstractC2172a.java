package m4;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: m4.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC2172a implements IInterface {

    /* renamed from: g, reason: collision with root package name */
    private final IBinder f21876g;

    /* renamed from: h, reason: collision with root package name */
    private final String f21877h;

    protected AbstractC2172a(IBinder iBinder, String str) {
        this.f21876g = iBinder;
        this.f21877h = str;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f21876g;
    }

    protected final Parcel f() {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.f21877h);
        return obtain;
    }

    protected final void g(int i5, Parcel parcel) {
        try {
            this.f21876g.transact(i5, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }
}
