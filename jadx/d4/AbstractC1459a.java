package d4;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: d4.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC1459a implements IInterface {

    /* renamed from: g, reason: collision with root package name */
    private final IBinder f18370g;

    /* renamed from: h, reason: collision with root package name */
    private final String f18371h;

    protected AbstractC1459a(IBinder iBinder, String str) {
        this.f18370g = iBinder;
        this.f18371h = str;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f18370g;
    }

    protected final Parcel f() {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.f18371h);
        return obtain;
    }

    protected final void g(int i5, Parcel parcel) {
        Parcel obtain = Parcel.obtain();
        try {
            this.f18370g.transact(i5, parcel, obtain, 0);
            obtain.readException();
        } finally {
            parcel.recycle();
            obtain.recycle();
        }
    }

    protected final void k(int i5, Parcel parcel) {
        try {
            this.f18370g.transact(1, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }
}
