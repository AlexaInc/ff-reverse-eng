package m4;

/* renamed from: m4.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC2934a implements android.os.IInterface {

    /* renamed from: g, reason: collision with root package name */
    private final android.os.IBinder f28794g;

    /* renamed from: h, reason: collision with root package name */
    private final java.lang.String f28795h;

    protected AbstractC2934a(android.os.IBinder iBinder, java.lang.String str) {
        this.f28794g = iBinder;
        this.f28795h = str;
    }

    @Override // android.os.IInterface
    public final android.os.IBinder asBinder() {
        return this.f28794g;
    }

    protected final android.os.Parcel f() {
        android.os.Parcel obtain = android.os.Parcel.obtain();
        obtain.writeInterfaceToken(this.f28795h);
        return obtain;
    }

    protected final void g(int i9, android.os.Parcel parcel) {
        try {
            this.f28794g.transact(i9, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }
}
