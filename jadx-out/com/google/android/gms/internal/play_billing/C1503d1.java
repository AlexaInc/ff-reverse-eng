package com.google.android.gms.internal.play_billing;

/* renamed from: com.google.android.gms.internal.play_billing.d1, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C1503d1 extends com.google.android.gms.internal.play_billing.AbstractC1508e1 {

    /* renamed from: a, reason: collision with root package name */
    private int f18541a;

    /* renamed from: b, reason: collision with root package name */
    private final int f18542b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.internal.play_billing.AbstractC1538k1 f18543c;

    C1503d1(com.google.android.gms.internal.play_billing.AbstractC1538k1 abstractC1538k1) {
        j$.util.Objects.requireNonNull(abstractC1538k1);
        this.f18543c = abstractC1538k1;
        this.f18541a = 0;
        this.f18542b = abstractC1538k1.d();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f18541a < this.f18542b;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1518g1
    public final byte zza() {
        int i9 = this.f18541a;
        if (i9 >= this.f18542b) {
            throw new java.util.NoSuchElementException();
        }
        this.f18541a = i9 + 1;
        return this.f18543c.c(i9);
    }
}
