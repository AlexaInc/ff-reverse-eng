package k4;

import java.util.Iterator;
import java.util.Map;

/* renamed from: k4.p0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class AbstractC1855p0 extends B0 {

    /* renamed from: a, reason: collision with root package name */
    final Map f20485a;

    AbstractC1855p0(Map map) {
        this.f20485a = map;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f20485a.containsKey(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f20485a.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public abstract Iterator iterator();

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f20485a.size();
    }
}
