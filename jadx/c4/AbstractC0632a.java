package c4;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: c4.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC0632a implements IInterface {

    /* renamed from: g, reason: collision with root package name */
    private final IBinder f9390g;

    /* renamed from: h, reason: collision with root package name */
    private final String f9391h;

    protected AbstractC0632a(IBinder iBinder, String str) {
        this.f9390g = iBinder;
        this.f9391h = str;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f9390g;
    }

    protected final Parcel f() {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.f9391h);
        return obtain;
    }

    protected final void g(int i5, Parcel parcel) {
        Parcel obtain = Parcel.obtain();
        try {
            this.f9390g.transact(i5, parcel, obtain, 0);
            obtain.readException();
        } finally {
            parcel.recycle();
            obtain.recycle();
        }
    }
}
