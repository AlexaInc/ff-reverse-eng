package k4;

import j$.util.Objects;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: k4.w, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1930w extends AbstractC1844o0 {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ C1952y f20574a;

    C1930w(C1952y c1952y) {
        this.f20574a = c1952y;
    }

    @Override // k4.AbstractC1844o0
    final Map b() {
        return this.f20574a;
    }

    @Override // k4.AbstractC1844o0, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        Set entrySet = this.f20574a.f20616c.entrySet();
        entrySet.getClass();
        try {
            return entrySet.contains(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new C1941x(this.f20574a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        if (!contains(obj)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Objects.requireNonNull(entry);
        C1952y c1952y = this.f20574a;
        G.n(c1952y.f20617d, entry.getKey());
        return true;
    }
}
