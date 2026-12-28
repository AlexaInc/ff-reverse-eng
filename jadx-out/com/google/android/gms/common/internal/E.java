package com.google.android.gms.common.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class E extends f4.AbstractC1954a implements com.google.android.gms.common.internal.InterfaceC1179e {
    E(android.os.IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.IAccountAccessor");
    }

    @Override // com.google.android.gms.common.internal.InterfaceC1179e
    public final android.accounts.Account zzb() {
        android.os.Parcel f9 = f(2, g());
        android.accounts.Account account = (android.accounts.Account) f4.o.b(f9, android.accounts.Account.CREATOR);
        f9.recycle();
        return account;
    }
}
