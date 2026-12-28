package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.IBinder;
import android.os.IInterface;

/* renamed from: com.google.android.gms.common.internal.e, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public interface InterfaceC0819e extends IInterface {

    /* renamed from: com.google.android.gms.common.internal.e$a */
    public static abstract class a extends f4.n implements InterfaceC0819e {
        public static InterfaceC0819e g(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            return queryLocalInterface instanceof InterfaceC0819e ? (InterfaceC0819e) queryLocalInterface : new E(iBinder);
        }
    }

    Account zzb();
}
