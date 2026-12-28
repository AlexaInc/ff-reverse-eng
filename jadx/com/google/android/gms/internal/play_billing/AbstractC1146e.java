package com.google.android.gms.internal.play_billing;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: com.google.android.gms.internal.play_billing.e, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC1146e implements IInterface {

    /* renamed from: g, reason: collision with root package name */
    private final IBinder f15462g;

    /* renamed from: h, reason: collision with root package name */
    private final String f15463h;

    protected AbstractC1146e(IBinder iBinder, String str) {
        this.f15462g = iBinder;
        this.f15463h = str;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f15462g;
    }

    protected final Parcel f() {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.f15463h);
        return obtain;
    }

    protected final Parcel g(int i5, Parcel parcel) {
        Parcel obtain = Parcel.obtain();
        try {
            try {
                this.f15462g.transact(i5, parcel, obtain, 0);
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
        try {
            this.f15462g.transact(i5, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }
}
