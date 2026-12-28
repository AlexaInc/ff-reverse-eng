package com.google.android.gms.internal.play_billing;

/* renamed from: com.google.android.gms.internal.play_billing.i, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractBinderC1526i extends com.google.android.gms.internal.play_billing.AbstractBinderC1511f implements com.google.android.gms.internal.play_billing.InterfaceC1531j {
    public static com.google.android.gms.internal.play_billing.InterfaceC1531j g(android.os.IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        android.os.IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
        return queryLocalInterface instanceof com.google.android.gms.internal.play_billing.InterfaceC1531j ? (com.google.android.gms.internal.play_billing.InterfaceC1531j) queryLocalInterface : new com.google.android.gms.internal.play_billing.C1521h(iBinder);
    }
}
