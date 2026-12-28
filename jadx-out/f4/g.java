package f4;

/* loaded from: /home/user/ff_apk/classes.dex */
final class g extends f4.i {

    /* renamed from: d, reason: collision with root package name */
    private final transient f4.i f23881d;

    g(f4.i iVar) {
        this.f23881d = iVar;
    }

    private final int p(int i9) {
        return (this.f23881d.size() - 1) - i9;
    }

    @Override // f4.i, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(java.lang.Object obj) {
        return this.f23881d.contains(obj);
    }

    @Override // f4.i
    public final f4.i f() {
        return this.f23881d;
    }

    @Override // f4.i
    /* renamed from: g */
    public final f4.i subList(int i9, int i10) {
        f4.i iVar = this.f23881d;
        f4.s.d(i9, i10, iVar.size());
        return iVar.subList(iVar.size() - i10, iVar.size() - i9).f();
    }

    @Override // java.util.List
    public final java.lang.Object get(int i9) {
        f4.i iVar = this.f23881d;
        f4.s.b(i9, iVar.size(), "index");
        return iVar.get(p(i9));
    }

    @Override // f4.i, java.util.List
    public final int indexOf(java.lang.Object obj) {
        int lastIndexOf = this.f23881d.lastIndexOf(obj);
        if (lastIndexOf >= 0) {
            return p(lastIndexOf);
        }
        return -1;
    }

    @Override // f4.i, java.util.List
    public final int lastIndexOf(java.lang.Object obj) {
        int indexOf = this.f23881d.indexOf(obj);
        if (indexOf >= 0) {
            return p(indexOf);
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f23881d.size();
    }

    @Override // f4.i, java.util.List
    public final /* bridge */ /* synthetic */ java.util.List subList(int i9, int i10) {
        return subList(i9, i10);
    }
}
