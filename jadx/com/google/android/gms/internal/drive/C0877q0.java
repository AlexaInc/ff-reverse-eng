package com.google.android.gms.internal.drive;

import java.util.NoSuchElementException;

/* renamed from: com.google.android.gms.internal.drive.q0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C0877q0 extends AbstractC0882s0 {

    /* renamed from: a, reason: collision with root package name */
    private int f14033a = 0;

    /* renamed from: b, reason: collision with root package name */
    private final int f14034b;

    /* renamed from: c, reason: collision with root package name */
    private final /* synthetic */ AbstractC0874p0 f14035c;

    C0877q0(AbstractC0874p0 abstractC0874p0) {
        this.f14035c = abstractC0874p0;
        this.f14034b = abstractC0874p0.size();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f14033a < this.f14034b;
    }

    @Override // com.google.android.gms.internal.drive.InterfaceC0894w0
    public final byte nextByte() {
        int i5 = this.f14033a;
        if (i5 >= this.f14034b) {
            throw new NoSuchElementException();
        }
        this.f14033a = i5 + 1;
        return this.f14035c.p(i5);
    }
}
