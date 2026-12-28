package com.google.android.gms.internal.drive;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class H1 implements Iterator {

    /* renamed from: a, reason: collision with root package name */
    private int f13758a;

    /* renamed from: b, reason: collision with root package name */
    private Iterator f13759b;

    /* renamed from: c, reason: collision with root package name */
    private final /* synthetic */ F1 f13760c;

    private H1(F1 f12) {
        List list;
        this.f13760c = f12;
        list = f12.f13748b;
        this.f13758a = list.size();
    }

    private final Iterator a() {
        Map map;
        if (this.f13759b == null) {
            map = this.f13760c.f13752f;
            this.f13759b = map.entrySet().iterator();
        }
        return this.f13759b;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        List list;
        int i5 = this.f13758a;
        if (i5 > 0) {
            list = this.f13760c.f13748b;
            if (i5 <= list.size()) {
                return true;
            }
        }
        return a().hasNext();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        List list;
        if (a().hasNext()) {
            return (Map.Entry) a().next();
        }
        list = this.f13760c.f13748b;
        int i5 = this.f13758a - 1;
        this.f13758a = i5;
        return (Map.Entry) list.get(i5);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    /* synthetic */ H1(F1 f12, G1 g12) {
        this(f12);
    }
}
