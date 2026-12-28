package com.google.android.gms.internal.drive;

/* renamed from: com.google.android.gms.internal.drive.k0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC1219k0 implements com.google.android.gms.internal.drive.InterfaceC1240r1 {
    protected abstract com.google.android.gms.internal.drive.AbstractC1219k0 f(com.google.android.gms.internal.drive.AbstractC1216j0 abstractC1216j0);

    @Override // com.google.android.gms.internal.drive.InterfaceC1240r1
    public final /* synthetic */ com.google.android.gms.internal.drive.InterfaceC1240r1 m(com.google.android.gms.internal.drive.InterfaceC1238q1 interfaceC1238q1) {
        if (a().getClass().isInstance(interfaceC1238q1)) {
            return f((com.google.android.gms.internal.drive.AbstractC1216j0) interfaceC1238q1);
        }
        throw new java.lang.IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
    }
}
