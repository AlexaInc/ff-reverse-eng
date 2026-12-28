package com.google.android.gms.internal.play_billing;

import j$.util.Objects;
import java.util.NoSuchElementException;

/* renamed from: com.google.android.gms.internal.play_billing.d1, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1143d1 extends AbstractC1148e1 {

    /* renamed from: a, reason: collision with root package name */
    private int f15458a;

    /* renamed from: b, reason: collision with root package name */
    private final int f15459b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ AbstractC1178k1 f15460c;

    C1143d1(AbstractC1178k1 abstractC1178k1) {
        Objects.requireNonNull(abstractC1178k1);
        this.f15460c = abstractC1178k1;
        this.f15458a = 0;
        this.f15459b = abstractC1178k1.d();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f15458a < this.f15459b;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1158g1
    public final byte zza() {
        int i5 = this.f15458a;
        if (i5 >= this.f15459b) {
            throw new NoSuchElementException();
        }
        this.f15458a = i5 + 1;
        return this.f15460c.c(i5);
    }
}
