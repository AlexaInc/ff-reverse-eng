package com.google.android.gms.dynamite;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class o extends f4.AbstractC1954a implements android.os.IInterface {
    o(android.os.IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoaderV2");
    }

    public final P3.a M1(P3.a aVar, java.lang.String str, int i9, P3.a aVar2) {
        android.os.Parcel g9 = g();
        f4.o.d(g9, aVar);
        g9.writeString(str);
        g9.writeInt(i9);
        f4.o.d(g9, aVar2);
        android.os.Parcel f9 = f(3, g9);
        P3.a g10 = P3.a.AbstractBinderC0061a.g(f9.readStrongBinder());
        f9.recycle();
        return g10;
    }

    public final P3.a k(P3.a aVar, java.lang.String str, int i9, P3.a aVar2) {
        android.os.Parcel g9 = g();
        f4.o.d(g9, aVar);
        g9.writeString(str);
        g9.writeInt(i9);
        f4.o.d(g9, aVar2);
        android.os.Parcel f9 = f(2, g9);
        P3.a g10 = P3.a.AbstractBinderC0061a.g(f9.readStrongBinder());
        f9.recycle();
        return g10;
    }
}
