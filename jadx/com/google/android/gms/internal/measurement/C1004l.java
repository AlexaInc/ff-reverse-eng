package com.google.android.gms.internal.measurement;

import java.util.Iterator;

/* renamed from: com.google.android.gms.internal.measurement.l, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1004l implements Iterator {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ Iterator f14710a;

    C1004l(Iterator it) {
        this.f14710a = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f14710a.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return new C1078u((String) this.f14710a.next());
    }
}
