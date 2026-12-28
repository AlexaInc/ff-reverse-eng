package t7;

/* renamed from: t7.j, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class C3307j extends kotlin.collections.AbstractC2698g implements java.util.Set, java.io.Serializable, H7.a {

    /* renamed from: b, reason: collision with root package name */
    @org.jetbrains.annotations.NotNull
    private static final t7.C3307j.a f30910b = new t7.C3307j.a(null);

    /* renamed from: c, reason: collision with root package name */
    private static final t7.C3307j f30911c = new t7.C3307j(t7.C3301d.f30880w.e());

    /* renamed from: a, reason: collision with root package name */
    private final t7.C3301d f30912a;

    /* renamed from: t7.j$a */
    private static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C3307j(t7.C3301d backing) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(backing, "backing");
        this.f30912a = backing;
    }

    private final java.lang.Object writeReplace() {
        if (this.f30912a.E()) {
            return new t7.C3305h(this, 1);
        }
        throw new java.io.NotSerializableException("The set cannot be serialized while it is being built.");
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(java.lang.Object obj) {
        return this.f30912a.k(obj) >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean addAll(java.util.Collection elements) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(elements, "elements");
        this.f30912a.n();
        return super.addAll(elements);
    }

    @Override // kotlin.collections.AbstractC2698g
    public int b() {
        return this.f30912a.size();
    }

    public final java.util.Set c() {
        this.f30912a.m();
        return size() > 0 ? this : f30911c;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.f30912a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(java.lang.Object obj) {
        return this.f30912a.containsKey(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.f30912a.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public java.util.Iterator iterator() {
        return this.f30912a.F();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(java.lang.Object obj) {
        return this.f30912a.O(obj);
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean removeAll(java.util.Collection elements) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(elements, "elements");
        this.f30912a.n();
        return super.removeAll(elements);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean retainAll(java.util.Collection elements) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(elements, "elements");
        this.f30912a.n();
        return super.retainAll(elements);
    }

    public C3307j() {
        this(new t7.C3301d());
    }

    public C3307j(int i9) {
        this(new t7.C3301d(i9));
    }
}
