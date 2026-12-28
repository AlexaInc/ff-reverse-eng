package c4;

/* renamed from: c4.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC0978a implements android.os.IInterface {

    /* renamed from: g, reason: collision with root package name */
    private final android.os.IBinder f12382g;

    /* renamed from: h, reason: collision with root package name */
    private final java.lang.String f12383h;

    protected AbstractC0978a(android.os.IBinder iBinder, java.lang.String str) {
        this.f12382g = iBinder;
        this.f12383h = str;
    }

    @Override // android.os.IInterface
    public final android.os.IBinder asBinder() {
        return this.f12382g;
    }

    protected final android.os.Parcel f() {
        android.os.Parcel obtain = android.os.Parcel.obtain();
        obtain.writeInterfaceToken(this.f12383h);
        return obtain;
    }

    protected final void g(int i9, android.os.Parcel parcel) {
        android.os.Parcel obtain = android.os.Parcel.obtain();
        try {
            this.f12382g.transact(i9, parcel, obtain, 0);
            obtain.readException();
        } finally {
            parcel.recycle();
            obtain.recycle();
        }
    }
}
