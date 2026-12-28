package Y2;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class a implements IInterface {

    /* renamed from: g, reason: collision with root package name */
    private final IBinder f3583g;

    /* renamed from: h, reason: collision with root package name */
    private final String f3584h = "com.google.android.finsky.externalreferrer.IGetInstallReferrerService";

    protected a(IBinder iBinder) {
        this.f3583g = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f3583g;
    }

    protected final Parcel f() {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.f3584h);
        return obtain;
    }

    protected final Parcel g(Parcel parcel) {
        Parcel obtain = Parcel.obtain();
        try {
            try {
                this.f3583g.transact(1, parcel, obtain, 0);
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
}
