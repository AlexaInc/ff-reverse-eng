package f4;

import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class g extends i {

    /* renamed from: d, reason: collision with root package name */
    private final transient i f18724d;

    g(i iVar) {
        this.f18724d = iVar;
    }

    private final int p(int i5) {
        return (this.f18724d.size() - 1) - i5;
    }

    @Override // f4.i, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.f18724d.contains(obj);
    }

    @Override // f4.i
    public final i f() {
        return this.f18724d;
    }

    @Override // f4.i
    /* renamed from: g */
    public final i subList(int i5, int i6) {
        i iVar = this.f18724d;
        s.d(i5, i6, iVar.size());
        return iVar.subList(iVar.size() - i6, iVar.size() - i5).f();
    }

    @Override // java.util.List
    public final Object get(int i5) {
        i iVar = this.f18724d;
        s.b(i5, iVar.size(), "index");
        return iVar.get(p(i5));
    }

    @Override // f4.i, java.util.List
    public final int indexOf(Object obj) {
        int lastIndexOf = this.f18724d.lastIndexOf(obj);
        if (lastIndexOf >= 0) {
            return p(lastIndexOf);
        }
        return -1;
    }

    @Override // f4.i, java.util.List
    public final int lastIndexOf(Object obj) {
        int indexOf = this.f18724d.indexOf(obj);
        if (indexOf >= 0) {
            return p(indexOf);
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f18724d.size();
    }

    @Override // f4.i, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i5, int i6) {
        return subList(i5, i6);
    }
}
