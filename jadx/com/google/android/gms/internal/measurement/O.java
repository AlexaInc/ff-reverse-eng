package com.google.android.gms.internal.measurement;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class O implements IInterface {

    /* renamed from: g, reason: collision with root package name */
    private final IBinder f14403g;

    /* renamed from: h, reason: collision with root package name */
    private final String f14404h;

    protected O(IBinder iBinder, String str) {
        this.f14403g = iBinder;
        this.f14404h = str;
    }

    protected final void M1(int i5, Parcel parcel) {
        try {
            this.f14403g.transact(2, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f14403g;
    }

    protected final Parcel f() {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.f14404h);
        return obtain;
    }

    protected final Parcel g(int i5, Parcel parcel) {
        Parcel obtain = Parcel.obtain();
        try {
            try {
                this.f14403g.transact(i5, parcel, obtain, 0);
                obtain.readException();
                return obtain;
            } catch (RuntimeException e5) {
                obtain.recycle();
                throw e5;
            }
        } finally {
            parcel.recycle();
        }
    }

    protected final void k(int i5, Parcel parcel) {
        Parcel obtain = Parcel.obtain();
        try {
            this.f14403g.transact(i5, parcel, obtain, 0);
            obtain.readException();
        } finally {
            parcel.recycle();
            obtain.recycle();
        }
    }
}
