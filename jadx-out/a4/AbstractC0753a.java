package a4;

/* renamed from: a4.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC0753a implements android.os.IInterface {

    /* renamed from: g, reason: collision with root package name */
    private final android.os.IBinder f6781g;

    /* renamed from: h, reason: collision with root package name */
    private final java.lang.String f6782h = "com.google.android.gms.ads.identifier.internal.IAdvertisingIdService";

    protected AbstractC0753a(android.os.IBinder iBinder, java.lang.String str) {
        this.f6781g = iBinder;
    }

    @Override // android.os.IInterface
    public final android.os.IBinder asBinder() {
        return this.f6781g;
    }

    protected final android.os.Parcel f() {
        android.os.Parcel obtain = android.os.Parcel.obtain();
        obtain.writeInterfaceToken(this.f6782h);
        return obtain;
    }

    protected final android.os.Parcel g(int i9, android.os.Parcel parcel) {
        android.os.Parcel obtain = android.os.Parcel.obtain();
        try {
            try {
                this.f6781g.transact(i9, parcel, obtain, 0);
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
