package com.google.android.gms.internal.drive;

/* renamed from: com.google.android.gms.internal.drive.k0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC0859k0 implements InterfaceC0880r1 {
    protected abstract AbstractC0859k0 f(AbstractC0856j0 abstractC0856j0);

    @Override // com.google.android.gms.internal.drive.InterfaceC0880r1
    public final /* synthetic */ InterfaceC0880r1 m(InterfaceC0878q1 interfaceC0878q1) {
        if (a().getClass().isInstance(interfaceC0878q1)) {
            return f((AbstractC0856j0) interfaceC0878q1);
        }
        throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
    }
}
