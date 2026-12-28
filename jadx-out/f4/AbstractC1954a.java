package f4;

/* renamed from: f4.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC1954a implements android.os.IInterface {

    /* renamed from: g, reason: collision with root package name */
    private final android.os.IBinder f23874g;

    /* renamed from: h, reason: collision with root package name */
    private final java.lang.String f23875h;

    protected AbstractC1954a(android.os.IBinder iBinder, java.lang.String str) {
        this.f23874g = iBinder;
        this.f23875h = str;
    }

    @Override // android.os.IInterface
    public final android.os.IBinder asBinder() {
        return this.f23874g;
    }

    protected final android.os.Parcel f(int i9, android.os.Parcel parcel) {
        android.os.Parcel obtain = android.os.Parcel.obtain();
        try {
            try {
                this.f23874g.transact(i9, parcel, obtain, 0);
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

    protected final android.os.Parcel g() {
        android.os.Parcel obtain = android.os.Parcel.obtain();
        obtain.writeInterfaceToken(this.f23875h);
        return obtain;
    }
}
