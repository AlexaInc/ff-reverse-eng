package d4;

/* renamed from: d4.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC1900a implements android.os.IInterface {

    /* renamed from: g, reason: collision with root package name */
    private final android.os.IBinder f23311g;

    /* renamed from: h, reason: collision with root package name */
    private final java.lang.String f23312h;

    protected AbstractC1900a(android.os.IBinder iBinder, java.lang.String str) {
        this.f23311g = iBinder;
        this.f23312h = str;
    }

    @Override // android.os.IInterface
    public final android.os.IBinder asBinder() {
        return this.f23311g;
    }

    protected final android.os.Parcel f() {
        android.os.Parcel obtain = android.os.Parcel.obtain();
        obtain.writeInterfaceToken(this.f23312h);
        return obtain;
    }

    protected final void g(int i9, android.os.Parcel parcel) {
        android.os.Parcel obtain = android.os.Parcel.obtain();
        try {
            this.f23311g.transact(i9, parcel, obtain, 0);
            obtain.readException();
        } finally {
            parcel.recycle();
            obtain.recycle();
        }
    }

    protected final void k(int i9, android.os.Parcel parcel) {
        try {
            this.f23311g.transact(1, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }
}
