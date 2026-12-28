package k4;

import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.Map;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class W extends AbstractCollection {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ X f20268a;

    W(X x5) {
        this.f20268a = x5;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.f20268a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        X x5 = this.f20268a;
        Map q5 = x5.q();
        return q5 != null ? q5.values().iterator() : new P(x5);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f20268a.size();
    }
}
