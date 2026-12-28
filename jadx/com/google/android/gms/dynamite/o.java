package com.google.android.gms.dynamite;

import P3.a;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import f4.AbstractC1484a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class o extends AbstractC1484a implements IInterface {
    o(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoaderV2");
    }

    public final P3.a M1(P3.a aVar, String str, int i5, P3.a aVar2) {
        Parcel g5 = g();
        f4.o.d(g5, aVar);
        g5.writeString(str);
        g5.writeInt(i5);
        f4.o.d(g5, aVar2);
        Parcel f5 = f(3, g5);
        P3.a g6 = a.AbstractBinderC0038a.g(f5.readStrongBinder());
        f5.recycle();
        return g6;
    }

    public final P3.a k(P3.a aVar, String str, int i5, P3.a aVar2) {
        Parcel g5 = g();
        f4.o.d(g5, aVar);
        g5.writeString(str);
        g5.writeInt(i5);
        f4.o.d(g5, aVar2);
        Parcel f5 = f(2, g5);
        P3.a g6 = a.AbstractBinderC0038a.g(f5.readStrongBinder());
        f5.recycle();
        return g6;
    }
}
