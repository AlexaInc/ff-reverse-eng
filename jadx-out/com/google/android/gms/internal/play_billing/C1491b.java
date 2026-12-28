package com.google.android.gms.internal.play_billing;

/* renamed from: com.google.android.gms.internal.play_billing.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1491b extends com.google.android.gms.internal.play_billing.AbstractC1506e implements com.google.android.gms.internal.play_billing.InterfaceC1501d {
    C1491b(android.os.IBinder iBinder) {
        super(iBinder, "com.android.vending.billing.IInAppBillingService");
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1501d
    public final int G1(int i9, java.lang.String str, java.lang.String str2) {
        android.os.Parcel f9 = f();
        f9.writeInt(i9);
        f9.writeString(str);
        f9.writeString(str2);
        android.os.Parcel g9 = g(1, f9);
        int readInt = g9.readInt();
        g9.recycle();
        return readInt;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1501d
    public final android.os.Bundle L0(int i9, java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, android.os.Bundle bundle) {
        android.os.Parcel f9 = f();
        f9.writeInt(i9);
        f9.writeString(str);
        f9.writeString(str2);
        f9.writeString(str3);
        f9.writeString(null);
        com.google.android.gms.internal.play_billing.AbstractC1516g.c(f9, bundle);
        android.os.Parcel g9 = g(8, f9);
        android.os.Bundle bundle2 = (android.os.Bundle) com.google.android.gms.internal.play_billing.AbstractC1516g.a(g9, android.os.Bundle.CREATOR);
        g9.recycle();
        return bundle2;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1501d
    public final android.os.Bundle b1(int i9, java.lang.String str, java.lang.String str2, java.lang.String str3, android.os.Bundle bundle) {
        android.os.Parcel f9 = f();
        f9.writeInt(i9);
        f9.writeString(str);
        f9.writeString(str2);
        f9.writeString(str3);
        com.google.android.gms.internal.play_billing.AbstractC1516g.c(f9, bundle);
        android.os.Parcel g9 = g(11, f9);
        android.os.Bundle bundle2 = (android.os.Bundle) com.google.android.gms.internal.play_billing.AbstractC1516g.a(g9, android.os.Bundle.CREATOR);
        g9.recycle();
        return bundle2;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1501d
    public final android.os.Bundle i0(int i9, java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4) {
        android.os.Parcel f9 = f();
        f9.writeInt(3);
        f9.writeString(str);
        f9.writeString(str2);
        f9.writeString(str3);
        f9.writeString(null);
        android.os.Parcel g9 = g(3, f9);
        android.os.Bundle bundle = (android.os.Bundle) com.google.android.gms.internal.play_billing.AbstractC1516g.a(g9, android.os.Bundle.CREATOR);
        g9.recycle();
        return bundle;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1501d
    public final int i1(int i9, java.lang.String str, java.lang.String str2, android.os.Bundle bundle) {
        android.os.Parcel f9 = f();
        f9.writeInt(i9);
        f9.writeString(str);
        f9.writeString(str2);
        com.google.android.gms.internal.play_billing.AbstractC1516g.c(f9, bundle);
        android.os.Parcel g9 = g(10, f9);
        int readInt = g9.readInt();
        g9.recycle();
        return readInt;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1501d
    public final android.os.Bundle j(int i9, java.lang.String str, java.lang.String str2, android.os.Bundle bundle) {
        android.os.Parcel f9 = f();
        f9.writeInt(9);
        f9.writeString(str);
        f9.writeString(str2);
        com.google.android.gms.internal.play_billing.AbstractC1516g.c(f9, bundle);
        android.os.Parcel g9 = g(902, f9);
        android.os.Bundle bundle2 = (android.os.Bundle) com.google.android.gms.internal.play_billing.AbstractC1516g.a(g9, android.os.Bundle.CREATOR);
        g9.recycle();
        return bundle2;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1501d
    public final android.os.Bundle k1(int i9, java.lang.String str, java.lang.String str2, android.os.Bundle bundle, android.os.Bundle bundle2) {
        android.os.Parcel f9 = f();
        f9.writeInt(i9);
        f9.writeString(str);
        f9.writeString(str2);
        com.google.android.gms.internal.play_billing.AbstractC1516g.c(f9, bundle);
        com.google.android.gms.internal.play_billing.AbstractC1516g.c(f9, bundle2);
        android.os.Parcel g9 = g(901, f9);
        android.os.Bundle bundle3 = (android.os.Bundle) com.google.android.gms.internal.play_billing.AbstractC1516g.a(g9, android.os.Bundle.CREATOR);
        g9.recycle();
        return bundle3;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1501d
    public final int u(int i9, java.lang.String str, java.lang.String str2) {
        android.os.Parcel f9 = f();
        f9.writeInt(3);
        f9.writeString(str);
        f9.writeString(str2);
        android.os.Parcel g9 = g(5, f9);
        int readInt = g9.readInt();
        g9.recycle();
        return readInt;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1501d
    public final android.os.Bundle v0(int i9, java.lang.String str, java.lang.String str2, java.lang.String str3) {
        android.os.Parcel f9 = f();
        f9.writeInt(3);
        f9.writeString(str);
        f9.writeString(str2);
        f9.writeString(str3);
        android.os.Parcel g9 = g(4, f9);
        android.os.Bundle bundle = (android.os.Bundle) com.google.android.gms.internal.play_billing.AbstractC1516g.a(g9, android.os.Bundle.CREATOR);
        g9.recycle();
        return bundle;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1501d
    public final android.os.Bundle y(int i9, java.lang.String str, java.lang.String str2, android.os.Bundle bundle) {
        android.os.Parcel f9 = f();
        f9.writeInt(9);
        f9.writeString(str);
        f9.writeString(str2);
        com.google.android.gms.internal.play_billing.AbstractC1516g.c(f9, bundle);
        android.os.Parcel g9 = g(12, f9);
        android.os.Bundle bundle2 = (android.os.Bundle) com.google.android.gms.internal.play_billing.AbstractC1516g.a(g9, android.os.Bundle.CREATOR);
        g9.recycle();
        return bundle2;
    }
}
