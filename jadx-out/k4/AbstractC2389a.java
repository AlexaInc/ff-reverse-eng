package k4;

/* renamed from: k4.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC2389a implements android.os.IInterface {

    /* renamed from: g, reason: collision with root package name */
    private final android.os.IBinder f26972g;

    /* renamed from: h, reason: collision with root package name */
    private final java.lang.String f26973h;

    protected AbstractC2389a(android.os.IBinder iBinder, java.lang.String str) {
        this.f26972g = iBinder;
        this.f26973h = str;
    }

    @Override // android.os.IInterface
    public final android.os.IBinder asBinder() {
        return this.f26972g;
    }

    protected final android.os.Parcel f() {
        android.os.Parcel obtain = android.os.Parcel.obtain();
        obtain.writeInterfaceToken(this.f26973h);
        return obtain;
    }

    protected final android.os.Parcel g(int i9, android.os.Parcel parcel) {
        android.os.Parcel obtain = android.os.Parcel.obtain();
        try {
            try {
                this.f26972g.transact(i9, parcel, obtain, 0);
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

    protected final void k(int i9, android.os.Parcel parcel) {
        android.os.Parcel obtain = android.os.Parcel.obtain();
        try {
            this.f26972g.transact(i9, parcel, obtain, 0);
            obtain.readException();
        } finally {
            parcel.recycle();
            obtain.recycle();
        }
    }
}
