package com.google.android.gms.common.internal;

/* renamed from: com.google.android.gms.common.internal.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractBinderC1175a extends com.google.android.gms.common.internal.InterfaceC1179e.a {
    public static android.accounts.Account k(com.google.android.gms.common.internal.InterfaceC1179e interfaceC1179e) {
        if (interfaceC1179e == null) {
            return null;
        }
        long clearCallingIdentity = android.os.Binder.clearCallingIdentity();
        try {
            return interfaceC1179e.zzb();
        } catch (android.os.RemoteException unused) {
            android.util.Log.w("AccountAccessor", "Remote account accessor probably died");
            return null;
        } finally {
            android.os.Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }
}
