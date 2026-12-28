package com.google.android.gms.internal.play_billing;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* renamed from: com.google.android.gms.internal.play_billing.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1131b extends AbstractC1146e implements InterfaceC1141d {
    C1131b(IBinder iBinder) {
        super(iBinder, "com.android.vending.billing.IInAppBillingService");
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1141d
    public final int G1(int i5, String str, String str2) {
        Parcel f5 = f();
        f5.writeInt(i5);
        f5.writeString(str);
        f5.writeString(str2);
        Parcel g5 = g(1, f5);
        int readInt = g5.readInt();
        g5.recycle();
        return readInt;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1141d
    public final Bundle L0(int i5, String str, String str2, String str3, String str4, Bundle bundle) {
        Parcel f5 = f();
        f5.writeInt(i5);
        f5.writeString(str);
        f5.writeString(str2);
        f5.writeString(str3);
        f5.writeString(null);
        AbstractC1156g.c(f5, bundle);
        Parcel g5 = g(8, f5);
        Bundle bundle2 = (Bundle) AbstractC1156g.a(g5, Bundle.CREATOR);
        g5.recycle();
        return bundle2;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1141d
    public final Bundle b1(int i5, String str, String str2, String str3, Bundle bundle) {
        Parcel f5 = f();
        f5.writeInt(i5);
        f5.writeString(str);
        f5.writeString(str2);
        f5.writeString(str3);
        AbstractC1156g.c(f5, bundle);
        Parcel g5 = g(11, f5);
        Bundle bundle2 = (Bundle) AbstractC1156g.a(g5, Bundle.CREATOR);
        g5.recycle();
        return bundle2;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1141d
    public final Bundle i0(int i5, String str, String str2, String str3, String str4) {
        Parcel f5 = f();
        f5.writeInt(3);
        f5.writeString(str);
        f5.writeString(str2);
        f5.writeString(str3);
        f5.writeString(null);
        Parcel g5 = g(3, f5);
        Bundle bundle = (Bundle) AbstractC1156g.a(g5, Bundle.CREATOR);
        g5.recycle();
        return bundle;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1141d
    public final int i1(int i5, String str, String str2, Bundle bundle) {
        Parcel f5 = f();
        f5.writeInt(i5);
        f5.writeString(str);
        f5.writeString(str2);
        AbstractC1156g.c(f5, bundle);
        Parcel g5 = g(10, f5);
        int readInt = g5.readInt();
        g5.recycle();
        return readInt;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1141d
    public final Bundle j(int i5, String str, String str2, Bundle bundle) {
        Parcel f5 = f();
        f5.writeInt(9);
        f5.writeString(str);
        f5.writeString(str2);
        AbstractC1156g.c(f5, bundle);
        Parcel g5 = g(902, f5);
        Bundle bundle2 = (Bundle) AbstractC1156g.a(g5, Bundle.CREATOR);
        g5.recycle();
        return bundle2;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1141d
    public final Bundle k1(int i5, String str, String str2, Bundle bundle, Bundle bundle2) {
        Parcel f5 = f();
        f5.writeInt(i5);
        f5.writeString(str);
        f5.writeString(str2);
        AbstractC1156g.c(f5, bundle);
        AbstractC1156g.c(f5, bundle2);
        Parcel g5 = g(901, f5);
        Bundle bundle3 = (Bundle) AbstractC1156g.a(g5, Bundle.CREATOR);
        g5.recycle();
        return bundle3;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1141d
    public final int u(int i5, String str, String str2) {
        Parcel f5 = f();
        f5.writeInt(3);
        f5.writeString(str);
        f5.writeString(str2);
        Parcel g5 = g(5, f5);
        int readInt = g5.readInt();
        g5.recycle();
        return readInt;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1141d
    public final Bundle v0(int i5, String str, String str2, String str3) {
        Parcel f5 = f();
        f5.writeInt(3);
        f5.writeString(str);
        f5.writeString(str2);
        f5.writeString(str3);
        Parcel g5 = g(4, f5);
        Bundle bundle = (Bundle) AbstractC1156g.a(g5, Bundle.CREATOR);
        g5.recycle();
        return bundle;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1141d
    public final Bundle y(int i5, String str, String str2, Bundle bundle) {
        Parcel f5 = f();
        f5.writeInt(9);
        f5.writeString(str);
        f5.writeString(str2);
        AbstractC1156g.c(f5, bundle);
        Parcel g5 = g(12, f5);
        Bundle bundle2 = (Bundle) AbstractC1156g.a(g5, Bundle.CREATOR);
        g5.recycle();
        return bundle2;
    }
}
