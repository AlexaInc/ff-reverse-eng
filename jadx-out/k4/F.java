package k4;

/* loaded from: /home/user/ff_apk/classes.dex */
class F extends k4.D implements java.util.List {

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ k4.G f26254f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    F(k4.G g9, java.lang.Object obj, java.util.List list, k4.D d9) {
        super(g9, obj, list, d9);
        this.f26254f = g9;
    }

    @Override // java.util.List
    public final void add(int i9, java.lang.Object obj) {
        int i10;
        zzb();
        boolean isEmpty = this.f26239b.isEmpty();
        ((java.util.List) this.f26239b).add(i9, obj);
        k4.G g9 = this.f26254f;
        i10 = g9.f26391d;
        g9.f26391d = i10 + 1;
        if (isEmpty) {
            b();
        }
    }

    @Override // java.util.List
    public final boolean addAll(int i9, java.util.Collection collection) {
        int i10;
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean addAll = ((java.util.List) this.f26239b).addAll(i9, collection);
        if (!addAll) {
            return addAll;
        }
        int size2 = this.f26239b.size();
        k4.G g9 = this.f26254f;
        i10 = g9.f26391d;
        g9.f26391d = i10 + (size2 - size);
        if (size != 0) {
            return addAll;
        }
        b();
        return true;
    }

    @Override // java.util.List
    public final java.lang.Object get(int i9) {
        zzb();
        return ((java.util.List) this.f26239b).get(i9);
    }

    @Override // java.util.List
    public final int indexOf(java.lang.Object obj) {
        zzb();
        return ((java.util.List) this.f26239b).indexOf(obj);
    }

    @Override // java.util.List
    public final int lastIndexOf(java.lang.Object obj) {
        zzb();
        return ((java.util.List) this.f26239b).lastIndexOf(obj);
    }

    @Override // java.util.List
    public final java.util.ListIterator listIterator() {
        zzb();
        return new k4.E(this);
    }

    @Override // java.util.List
    public final java.lang.Object remove(int i9) {
        int i10;
        zzb();
        java.lang.Object remove = ((java.util.List) this.f26239b).remove(i9);
        k4.G g9 = this.f26254f;
        i10 = g9.f26391d;
        g9.f26391d = i10 - 1;
        c();
        return remove;
    }

    @Override // java.util.List
    public final java.lang.Object set(int i9, java.lang.Object obj) {
        zzb();
        return ((java.util.List) this.f26239b).set(i9, obj);
    }

    @Override // java.util.List
    public final java.util.List subList(int i9, int i10) {
        zzb();
        java.util.List subList = ((java.util.List) this.f26239b).subList(i9, i10);
        k4.D d9 = this.f26240c;
        if (d9 == null) {
            d9 = this;
        }
        return this.f26254f.j(this.f26238a, subList, d9);
    }

    @Override // java.util.List
    public final java.util.ListIterator listIterator(int i9) {
        zzb();
        return new k4.E(this, i9);
    }
}
