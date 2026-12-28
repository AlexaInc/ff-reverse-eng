package com.google.android.gms.internal.drive;

/* renamed from: com.google.android.gms.internal.drive.s0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class AbstractC0882s0 implements InterfaceC0894w0 {
    AbstractC0882s0() {
    }

    @Override // java.util.Iterator
    public /* synthetic */ Object next() {
        return Byte.valueOf(nextByte());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
