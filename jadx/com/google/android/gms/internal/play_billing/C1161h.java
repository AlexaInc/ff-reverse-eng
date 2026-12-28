package com.google.android.gms.internal.play_billing;

import android.os.IBinder;
import android.os.Parcel;

/* renamed from: com.google.android.gms.internal.play_billing.h, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1161h extends AbstractC1146e implements InterfaceC1171j {
    C1161h(IBinder iBinder) {
        super(iBinder, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.play_billing.InterfaceC1171j
    public final void j1(String str, String str2, InterfaceC1181l interfaceC1181l) {
        Parcel f5 = f();
        f5.writeString(str);
        f5.writeString(str2);
        int i5 = AbstractC1156g.f15486a;
        f5.writeStrongBinder(interfaceC1181l);
        k(1, f5);
    }
}
