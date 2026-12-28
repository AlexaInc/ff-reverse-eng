package com.google.android.gms.internal.play_billing;

/* renamed from: com.google.android.gms.internal.play_billing.e, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC1506e implements android.os.IInterface {

    /* renamed from: g, reason: collision with root package name */
    private final android.os.IBinder f18545g;

    /* renamed from: h, reason: collision with root package name */
    private final java.lang.String f18546h;

    protected AbstractC1506e(android.os.IBinder iBinder, java.lang.String str) {
        this.f18545g = iBinder;
        this.f18546h = str;
    }

    @Override // android.os.IInterface
    public final android.os.IBinder asBinder() {
        return this.f18545g;
    }

    protected final android.os.Parcel f() {
        android.os.Parcel obtain = android.os.Parcel.obtain();
        obtain.writeInterfaceToken(this.f18546h);
        return obtain;
    }

    protected final android.os.Parcel g(int i9, android.os.Parcel parcel) {
        android.os.Parcel obtain = android.os.Parcel.obtain();
        try {
            try {
                this.f18545g.transact(i9, parcel, obtain, 0);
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
        try {
            this.f18545g.transact(i9, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }
}
