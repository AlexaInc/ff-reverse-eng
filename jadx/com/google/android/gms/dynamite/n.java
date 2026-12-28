package com.google.android.gms.dynamite;

import P3.a;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import f4.AbstractC1484a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class n extends AbstractC1484a implements IInterface {
    n(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader");
    }

    public final int M1(P3.a aVar, String str, boolean z5) {
        Parcel g5 = g();
        f4.o.d(g5, aVar);
        g5.writeString(str);
        g5.writeInt(z5 ? 1 : 0);
        Parcel f5 = f(3, g5);
        int readInt = f5.readInt();
        f5.recycle();
        return readInt;
    }

    public final P3.a N1(P3.a aVar, String str, int i5) {
        Parcel g5 = g();
        f4.o.d(g5, aVar);
        g5.writeString(str);
        g5.writeInt(i5);
        Parcel f5 = f(4, g5);
        P3.a g6 = a.AbstractBinderC0038a.g(f5.readStrongBinder());
        f5.recycle();
        return g6;
    }

    public final int O1(P3.a aVar, String str, boolean z5) {
        Parcel g5 = g();
        f4.o.d(g5, aVar);
        g5.writeString(str);
        g5.writeInt(z5 ? 1 : 0);
        Parcel f5 = f(5, g5);
        int readInt = f5.readInt();
        f5.recycle();
        return readInt;
    }

    public final int P1() {
        Parcel f5 = f(6, g());
        int readInt = f5.readInt();
        f5.recycle();
        return readInt;
    }

    public final P3.a Q1(P3.a aVar, String str, boolean z5, long j5) {
        Parcel g5 = g();
        f4.o.d(g5, aVar);
        g5.writeString(str);
        g5.writeInt(z5 ? 1 : 0);
        g5.writeLong(j5);
        Parcel f5 = f(7, g5);
        P3.a g6 = a.AbstractBinderC0038a.g(f5.readStrongBinder());
        f5.recycle();
        return g6;
    }

    public final P3.a R1(P3.a aVar, String str, int i5, P3.a aVar2) {
        Parcel g5 = g();
        f4.o.d(g5, aVar);
        g5.writeString(str);
        g5.writeInt(i5);
        f4.o.d(g5, aVar2);
        Parcel f5 = f(8, g5);
        P3.a g6 = a.AbstractBinderC0038a.g(f5.readStrongBinder());
        f5.recycle();
        return g6;
    }

    public final P3.a k(P3.a aVar, String str, int i5) {
        Parcel g5 = g();
        f4.o.d(g5, aVar);
        g5.writeString(str);
        g5.writeInt(i5);
        Parcel f5 = f(2, g5);
        P3.a g6 = a.AbstractBinderC0038a.g(f5.readStrongBinder());
        f5.recycle();
        return g6;
    }
}
