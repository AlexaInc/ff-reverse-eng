package com.google.android.gms.internal.play_billing;

/* renamed from: com.google.android.gms.internal.play_billing.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractBinderC1496c extends com.google.android.gms.internal.play_billing.AbstractBinderC1511f implements com.google.android.gms.internal.play_billing.InterfaceC1501d {
    public static com.google.android.gms.internal.play_billing.InterfaceC1501d g(android.os.IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        android.os.IInterface queryLocalInterface = iBinder.queryLocalInterface("com.android.vending.billing.IInAppBillingService");
        return queryLocalInterface instanceof com.google.android.gms.internal.play_billing.InterfaceC1501d ? (com.google.android.gms.internal.play_billing.InterfaceC1501d) queryLocalInterface : new com.google.android.gms.internal.play_billing.C1491b(iBinder);
    }
}
