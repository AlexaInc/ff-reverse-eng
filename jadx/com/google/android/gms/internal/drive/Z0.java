package com.google.android.gms.internal.drive;

import java.util.Iterator;
import java.util.Map;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class Z0 implements Iterator {

    /* renamed from: a, reason: collision with root package name */
    private Iterator f13942a;

    public Z0(Iterator it) {
        this.f13942a = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f13942a.hasNext();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        Map.Entry entry = (Map.Entry) this.f13942a.next();
        entry.getValue();
        return entry;
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f13942a.remove();
    }
}
