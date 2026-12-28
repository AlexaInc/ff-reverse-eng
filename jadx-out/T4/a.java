package T4;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class a implements android.os.IInterface {

    /* renamed from: g, reason: collision with root package name */
    private final android.os.IBinder f4378g;

    /* renamed from: h, reason: collision with root package name */
    private final java.lang.String f4379h = "com.google.android.play.core.inappreview.protocol.IInAppReviewService";

    protected a(android.os.IBinder iBinder, java.lang.String str) {
        this.f4378g = iBinder;
    }

    @Override // android.os.IInterface
    public final android.os.IBinder asBinder() {
        return this.f4378g;
    }

    protected final android.os.Parcel f() {
        android.os.Parcel obtain = android.os.Parcel.obtain();
        obtain.writeInterfaceToken(this.f4379h);
        return obtain;
    }

    protected final void g(int i9, android.os.Parcel parcel) {
        try {
            this.f4378g.transact(2, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }
}
