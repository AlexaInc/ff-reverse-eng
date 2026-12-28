package com.google.android.gms.common.internal;

/* renamed from: com.google.android.gms.common.internal.e, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public interface InterfaceC1179e extends android.os.IInterface {

    /* renamed from: com.google.android.gms.common.internal.e$a */
    public static abstract class a extends f4.n implements com.google.android.gms.common.internal.InterfaceC1179e {
        public static com.google.android.gms.common.internal.InterfaceC1179e g(android.os.IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            android.os.IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            return queryLocalInterface instanceof com.google.android.gms.common.internal.InterfaceC1179e ? (com.google.android.gms.common.internal.InterfaceC1179e) queryLocalInterface : new com.google.android.gms.common.internal.E(iBinder);
        }
    }

    android.accounts.Account zzb();
}
