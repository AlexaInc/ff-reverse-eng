package k4;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: k4.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC1689a implements IInterface {

    /* renamed from: g, reason: collision with root package name */
    private final IBinder f20334g;

    /* renamed from: h, reason: collision with root package name */
    private final String f20335h;

    protected AbstractC1689a(IBinder iBinder, String str) {
        this.f20334g = iBinder;
        this.f20335h = str;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f20334g;
    }

    protected final Parcel f() {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.f20335h);
        return obtain;
    }

    protected final Parcel g(int i5, Parcel parcel) {
        Parcel obtain = Parcel.obtain();
        try {
            try {
                this.f20334g.transact(i5, parcel, obtain, 0);
                obtain.readException();
                return obtain;
            } catch (RuntimeException e5) {
                obtain.recycle();
                throw e5;
            }
        } finally {
            parcel.recycle();
        }
    }

    protected final void k(int i5, Parcel parcel) {
        Parcel obtain = Parcel.obtain();
        try {
            this.f20334g.transact(i5, parcel, obtain, 0);
            obtain.readException();
        } finally {
            parcel.recycle();
            obtain.recycle();
        }
    }
}
