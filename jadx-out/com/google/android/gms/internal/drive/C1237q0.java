package com.google.android.gms.internal.drive;

/* renamed from: com.google.android.gms.internal.drive.q0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C1237q0 extends com.google.android.gms.internal.drive.AbstractC1242s0 {

    /* renamed from: a, reason: collision with root package name */
    private int f17116a = 0;

    /* renamed from: b, reason: collision with root package name */
    private final int f17117b;

    /* renamed from: c, reason: collision with root package name */
    private final /* synthetic */ com.google.android.gms.internal.drive.AbstractC1234p0 f17118c;

    C1237q0(com.google.android.gms.internal.drive.AbstractC1234p0 abstractC1234p0) {
        this.f17118c = abstractC1234p0;
        this.f17117b = abstractC1234p0.size();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f17116a < this.f17117b;
    }

    @Override // com.google.android.gms.internal.drive.InterfaceC1254w0
    public final byte nextByte() {
        int i9 = this.f17116a;
        if (i9 >= this.f17117b) {
            throw new java.util.NoSuchElementException();
        }
        this.f17116a = i9 + 1;
        return this.f17118c.p(i9);
    }
}
