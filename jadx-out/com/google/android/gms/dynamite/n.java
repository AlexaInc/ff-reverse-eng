package com.google.android.gms.dynamite;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class n extends f4.AbstractC1954a implements android.os.IInterface {
    n(android.os.IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader");
    }

    public final int M1(P3.a aVar, java.lang.String str, boolean z9) {
        android.os.Parcel g9 = g();
        f4.o.d(g9, aVar);
        g9.writeString(str);
        g9.writeInt(z9 ? 1 : 0);
        android.os.Parcel f9 = f(3, g9);
        int readInt = f9.readInt();
        f9.recycle();
        return readInt;
    }

    public final P3.a N1(P3.a aVar, java.lang.String str, int i9) {
        android.os.Parcel g9 = g();
        f4.o.d(g9, aVar);
        g9.writeString(str);
        g9.writeInt(i9);
        android.os.Parcel f9 = f(4, g9);
        P3.a g10 = P3.a.AbstractBinderC0061a.g(f9.readStrongBinder());
        f9.recycle();
        return g10;
    }

    public final int O1(P3.a aVar, java.lang.String str, boolean z9) {
        android.os.Parcel g9 = g();
        f4.o.d(g9, aVar);
        g9.writeString(str);
        g9.writeInt(z9 ? 1 : 0);
        android.os.Parcel f9 = f(5, g9);
        int readInt = f9.readInt();
        f9.recycle();
        return readInt;
    }

    public final int P1() {
        android.os.Parcel f9 = f(6, g());
        int readInt = f9.readInt();
        f9.recycle();
        return readInt;
    }

    public final P3.a Q1(P3.a aVar, java.lang.String str, boolean z9, long j9) {
        android.os.Parcel g9 = g();
        f4.o.d(g9, aVar);
        g9.writeString(str);
        g9.writeInt(z9 ? 1 : 0);
        g9.writeLong(j9);
        android.os.Parcel f9 = f(7, g9);
        P3.a g10 = P3.a.AbstractBinderC0061a.g(f9.readStrongBinder());
        f9.recycle();
        return g10;
    }

    public final P3.a R1(P3.a aVar, java.lang.String str, int i9, P3.a aVar2) {
        android.os.Parcel g9 = g();
        f4.o.d(g9, aVar);
        g9.writeString(str);
        g9.writeInt(i9);
        f4.o.d(g9, aVar2);
        android.os.Parcel f9 = f(8, g9);
        P3.a g10 = P3.a.AbstractBinderC0061a.g(f9.readStrongBinder());
        f9.recycle();
        return g10;
    }

    public final P3.a k(P3.a aVar, java.lang.String str, int i9) {
        android.os.Parcel g9 = g();
        f4.o.d(g9, aVar);
        g9.writeString(str);
        g9.writeInt(i9);
        android.os.Parcel f9 = f(2, g9);
        P3.a g10 = P3.a.AbstractBinderC0061a.g(f9.readStrongBinder());
        f9.recycle();
        return g10;
    }
}
