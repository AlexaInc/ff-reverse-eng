package Y2;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class a implements android.os.IInterface {

    /* renamed from: g, reason: collision with root package name */
    private final android.os.IBinder f5837g;

    /* renamed from: h, reason: collision with root package name */
    private final java.lang.String f5838h = "com.google.android.finsky.externalreferrer.IGetInstallReferrerService";

    protected a(android.os.IBinder iBinder) {
        this.f5837g = iBinder;
    }

    @Override // android.os.IInterface
    public final android.os.IBinder asBinder() {
        return this.f5837g;
    }

    protected final android.os.Parcel f() {
        android.os.Parcel obtain = android.os.Parcel.obtain();
        obtain.writeInterfaceToken(this.f5838h);
        return obtain;
    }

    protected final android.os.Parcel g(android.os.Parcel parcel) {
        android.os.Parcel obtain = android.os.Parcel.obtain();
        try {
            try {
                this.f5837g.transact(1, parcel, obtain, 0);
                obtain.readException();
                return obtain;
            } catch (java.lang.RuntimeException e9) {
                obtain.recycle();
                throw e9;
            }
        } finally {
            parcel.recycle();
        }
    }
}
