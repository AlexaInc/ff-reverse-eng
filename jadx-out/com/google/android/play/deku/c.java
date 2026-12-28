package com.google.android.play.deku;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class c implements android.os.IInterface {

    /* renamed from: g, reason: collision with root package name */
    private final android.os.IBinder f21318g;

    /* renamed from: h, reason: collision with root package name */
    private final java.lang.String f21319h;

    protected c(android.os.IBinder iBinder, java.lang.String str) {
        this.f21318g = iBinder;
        this.f21319h = str;
    }

    @Override // android.os.IInterface
    public final android.os.IBinder asBinder() {
        return this.f21318g;
    }

    protected final android.os.Parcel f() {
        android.os.Parcel obtain = android.os.Parcel.obtain();
        obtain.writeInterfaceToken(this.f21319h);
        return obtain;
    }

    protected final void g(int i9, android.os.Parcel parcel) {
        try {
            this.f21318g.transact(i9, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }
}
