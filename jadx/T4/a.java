package T4;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class a implements IInterface {

    /* renamed from: g, reason: collision with root package name */
    private final IBinder f2587g;

    /* renamed from: h, reason: collision with root package name */
    private final String f2588h = "com.google.android.play.core.inappreview.protocol.IInAppReviewService";

    protected a(IBinder iBinder, String str) {
        this.f2587g = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f2587g;
    }

    protected final Parcel f() {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.f2588h);
        return obtain;
    }

    protected final void g(int i5, Parcel parcel) {
        try {
            this.f2587g.transact(2, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }
}
