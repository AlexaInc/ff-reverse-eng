package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import java.util.Iterator;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class B implements Iterator {

    /* renamed from: a, reason: collision with root package name */
    final Iterator f15722a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ zzbf f15723b;

    B(zzbf zzbfVar) {
        Bundle bundle;
        this.f15723b = zzbfVar;
        bundle = zzbfVar.f16718a;
        this.f15722a = bundle.keySet().iterator();
    }

    @Override // java.util.Iterator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final String next() {
        return (String) this.f15722a.next();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f15722a.hasNext();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Remove not supported");
    }
}
