package V4;

/* renamed from: V4.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC0653a implements android.os.IInterface {

    /* renamed from: g, reason: collision with root package name */
    private final android.os.IBinder f5078g;

    /* renamed from: h, reason: collision with root package name */
    private final java.lang.String f5079h;

    protected AbstractC0653a(android.os.IBinder iBinder, java.lang.String str) {
        this.f5078g = iBinder;
        this.f5079h = str;
    }

    @Override // android.os.IInterface
    public final android.os.IBinder asBinder() {
        return this.f5078g;
    }

    protected final android.os.Parcel f() {
        android.os.Parcel obtain = android.os.Parcel.obtain();
        obtain.writeInterfaceToken(this.f5079h);
        return obtain;
    }

    protected final void g(int i9, android.os.Parcel parcel) {
        try {
            this.f5078g.transact(i9, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }
}
