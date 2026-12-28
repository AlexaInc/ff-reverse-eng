package com.google.android.play.deku;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class c implements IInterface {

    /* renamed from: g, reason: collision with root package name */
    private final IBinder f18235g;

    /* renamed from: h, reason: collision with root package name */
    private final String f18236h;

    protected c(IBinder iBinder, String str) {
        this.f18235g = iBinder;
        this.f18236h = str;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f18235g;
    }

    protected final Parcel f() {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.f18236h);
        return obtain;
    }

    protected final void g(int i5, Parcel parcel) {
        try {
            this.f18235g.transact(i5, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }
}
