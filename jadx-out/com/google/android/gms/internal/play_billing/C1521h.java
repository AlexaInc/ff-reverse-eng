package com.google.android.gms.internal.play_billing;

/* renamed from: com.google.android.gms.internal.play_billing.h, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1521h extends com.google.android.gms.internal.play_billing.AbstractC1506e implements com.google.android.gms.internal.play_billing.InterfaceC1531j {
    C1521h(android.os.IBinder iBinder) {
        super(iBinder, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.play_billing.InterfaceC1531j
    public final void j1(java.lang.String str, java.lang.String str2, com.google.android.gms.internal.play_billing.InterfaceC1541l interfaceC1541l) {
        android.os.Parcel f9 = f();
        f9.writeString(str);
        f9.writeString(str2);
        int i9 = com.google.android.gms.internal.play_billing.AbstractC1516g.f18569a;
        f9.writeStrongBinder(interfaceC1541l);
        k(1, f9);
    }
}
