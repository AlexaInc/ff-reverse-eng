package f4;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: f4.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC1484a implements IInterface {

    /* renamed from: g, reason: collision with root package name */
    private final IBinder f18717g;

    /* renamed from: h, reason: collision with root package name */
    private final String f18718h;

    protected AbstractC1484a(IBinder iBinder, String str) {
        this.f18717g = iBinder;
        this.f18718h = str;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f18717g;
    }

    protected final Parcel f(int i5, Parcel parcel) {
        Parcel obtain = Parcel.obtain();
        try {
            try {
                this.f18717g.transact(i5, parcel, obtain, 0);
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

    protected final Parcel g() {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.f18718h);
        return obtain;
    }
}
