package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class O implements android.os.IInterface {

    /* renamed from: g, reason: collision with root package name */
    private final android.os.IBinder f17486g;

    /* renamed from: h, reason: collision with root package name */
    private final java.lang.String f17487h;

    protected O(android.os.IBinder iBinder, java.lang.String str) {
        this.f17486g = iBinder;
        this.f17487h = str;
    }

    protected final void M1(int i9, android.os.Parcel parcel) {
        try {
            this.f17486g.transact(2, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }

    @Override // android.os.IInterface
    public final android.os.IBinder asBinder() {
        return this.f17486g;
    }

    protected final android.os.Parcel f() {
        android.os.Parcel obtain = android.os.Parcel.obtain();
        obtain.writeInterfaceToken(this.f17487h);
        return obtain;
    }

    protected final android.os.Parcel g(int i9, android.os.Parcel parcel) {
        android.os.Parcel obtain = android.os.Parcel.obtain();
        try {
            try {
                this.f17486g.transact(i9, parcel, obtain, 0);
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
            this.f17486g.transact(i9, parcel, obtain, 0);
            obtain.readException();
        } finally {
            parcel.recycle();
            obtain.recycle();
        }
    }
}
