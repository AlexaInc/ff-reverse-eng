package com.google.android.gms.internal.drive;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class N1 implements Iterator {

    /* renamed from: a, reason: collision with root package name */
    private int f13818a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f13819b;

    /* renamed from: c, reason: collision with root package name */
    private Iterator f13820c;

    /* renamed from: d, reason: collision with root package name */
    private final /* synthetic */ F1 f13821d;

    private N1(F1 f12) {
        this.f13821d = f12;
        this.f13818a = -1;
    }

    private final Iterator a() {
        Map map;
        if (this.f13820c == null) {
            map = this.f13821d.f13749c;
            this.f13820c = map.entrySet().iterator();
        }
        return this.f13820c;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        List list;
        Map map;
        int i5 = this.f13818a + 1;
        list = this.f13821d.f13748b;
        if (i5 >= list.size()) {
            map = this.f13821d.f13749c;
            if (map.isEmpty() || !a().hasNext()) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        List list;
        List list2;
        this.f13819b = true;
        int i5 = this.f13818a + 1;
        this.f13818a = i5;
        list = this.f13821d.f13748b;
        if (i5 >= list.size()) {
            return (Map.Entry) a().next();
        }
        list2 = this.f13821d.f13748b;
        return (Map.Entry) list2.get(this.f13818a);
    }

    @Override // java.util.Iterator
    public final void remove() {
        List list;
        if (!this.f13819b) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.f13819b = false;
        this.f13821d.r();
        int i5 = this.f13818a;
        list = this.f13821d.f13748b;
        if (i5 >= list.size()) {
            a().remove();
            return;
        }
        F1 f12 = this.f13821d;
        int i6 = this.f13818a;
        this.f13818a = i6 - 1;
        f12.j(i6);
    }

    /* synthetic */ N1(F1 f12, G1 g12) {
        this(f12);
    }
}
