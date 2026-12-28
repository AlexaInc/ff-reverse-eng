package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.IBinder;
import android.os.Parcel;
import f4.AbstractC1484a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class E extends AbstractC1484a implements InterfaceC0819e {
    E(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.IAccountAccessor");
    }

    @Override // com.google.android.gms.common.internal.InterfaceC0819e
    public final Account zzb() {
        Parcel f5 = f(2, g());
        Account account = (Account) f4.o.b(f5, Account.CREATOR);
        f5.recycle();
        return account;
    }
}
