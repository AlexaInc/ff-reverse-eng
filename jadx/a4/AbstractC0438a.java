package a4;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: a4.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC0438a implements IInterface {

    /* renamed from: g, reason: collision with root package name */
    private final IBinder f3982g;

    /* renamed from: h, reason: collision with root package name */
    private final String f3983h = "com.google.android.gms.ads.identifier.internal.IAdvertisingIdService";

    protected AbstractC0438a(IBinder iBinder, String str) {
        this.f3982g = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f3982g;
    }

    protected final Parcel f() {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.f3983h);
        return obtain;
    }

    protected final Parcel g(int i5, Parcel parcel) {
        Parcel obtain = Parcel.obtain();
        try {
            try {
                this.f3982g.transact(i5, parcel, obtain, 0);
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
