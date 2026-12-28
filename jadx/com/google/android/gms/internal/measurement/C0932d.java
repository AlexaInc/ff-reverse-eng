package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: com.google.android.gms.internal.measurement.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C0932d implements Iterator {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ Iterator f14597a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ Iterator f14598b;

    C0932d(C0950f c0950f, Iterator it, Iterator it2) {
        this.f14597a = it;
        this.f14598b = it2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f14597a.hasNext()) {
            return true;
        }
        return this.f14598b.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        Iterator it = this.f14597a;
        if (it.hasNext()) {
            return new C1078u(((Integer) it.next()).toString());
        }
        Iterator it2 = this.f14598b;
        if (it2.hasNext()) {
            return new C1078u((String) it2.next());
        }
        throw new NoSuchElementException();
    }
}
