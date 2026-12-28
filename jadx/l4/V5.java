package l4;

import java.util.Iterator;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class V5 extends Q5 {

    /* renamed from: c, reason: collision with root package name */
    private final transient P5 f21220c;

    /* renamed from: d, reason: collision with root package name */
    private final transient N5 f21221d;

    V5(P5 p5, N5 n5) {
        this.f21220c = p5;
        this.f21221d = n5;
    }

    @Override // l4.M4
    final int b(Object[] objArr, int i5) {
        return this.f21221d.b(objArr, 0);
    }

    @Override // l4.M4, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f21220c.get(obj) != null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.f21221d.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f21220c.size();
    }
}
