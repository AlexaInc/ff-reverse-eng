package com.google.android.gms.internal.play_billing;

import android.os.Parcel;

/* renamed from: com.google.android.gms.internal.play_billing.k, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractBinderC1176k extends AbstractBinderC1151f implements InterfaceC1181l {
    public AbstractBinderC1176k() {
        super("com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideServiceCallback");
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractBinderC1151f
    protected final boolean f(int i5, Parcel parcel, Parcel parcel2, int i6) {
        if (i5 != 1) {
            return false;
        }
        int readInt = parcel.readInt();
        AbstractC1156g.b(parcel);
        i(readInt);
        return true;
    }
}
