package com.google.android.gms.internal.play_billing;

/* renamed from: com.google.android.gms.internal.play_billing.k, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractBinderC1536k extends com.google.android.gms.internal.play_billing.AbstractBinderC1511f implements com.google.android.gms.internal.play_billing.InterfaceC1541l {
    public AbstractBinderC1536k() {
        super("com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideServiceCallback");
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractBinderC1511f
    protected final boolean f(int i9, android.os.Parcel parcel, android.os.Parcel parcel2, int i10) {
        if (i9 != 1) {
            return false;
        }
        int readInt = parcel.readInt();
        com.google.android.gms.internal.play_billing.AbstractC1516g.b(parcel);
        i(readInt);
        return true;
    }
}
