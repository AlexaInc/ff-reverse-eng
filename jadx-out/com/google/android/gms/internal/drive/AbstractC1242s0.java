package com.google.android.gms.internal.drive;

/* renamed from: com.google.android.gms.internal.drive.s0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
abstract class AbstractC1242s0 implements com.google.android.gms.internal.drive.InterfaceC1254w0 {
    AbstractC1242s0() {
    }

    @Override // java.util.Iterator
    public /* synthetic */ java.lang.Object next() {
        return java.lang.Byte.valueOf(nextByte());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new java.lang.UnsupportedOperationException();
    }
}
