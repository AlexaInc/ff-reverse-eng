package j0;

/* renamed from: j0.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C2295c extends j0.f {

    /* renamed from: a, reason: collision with root package name */
    private final java.util.Map f25899a;

    /* renamed from: b, reason: collision with root package name */
    private final j0.C2294b f25900b;

    /* renamed from: j0.c$a */
    static final class a extends G7.n implements kotlin.jvm.functions.Function1 {

        /* renamed from: b, reason: collision with root package name */
        public static final j0.C2295c.a f25901b = new j0.C2295c.a();

        a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final java.lang.CharSequence invoke(java.util.Map.Entry entry) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(entry, "entry");
            java.lang.Object value = entry.getValue();
            return "  " + ((j0.f.a) entry.getKey()).a() + " = " + (value instanceof byte[] ? kotlin.collections.AbstractC2701j.K((byte[]) value, ", ", "[", "]", 0, null, null, 56, null) : java.lang.String.valueOf(entry.getValue()));
        }
    }

    public /* synthetic */ C2295c(java.util.Map map, boolean z9, int i9, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? new java.util.LinkedHashMap() : map, (i9 & 2) != 0 ? true : z9);
    }

    @Override // j0.f
    public java.util.Map a() {
        kotlin.Pair pair;
        java.util.Set<java.util.Map.Entry> entrySet = this.f25899a.entrySet();
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap(kotlin.ranges.d.b(kotlin.collections.F.e(kotlin.collections.CollectionsKt.v(entrySet, 10)), 16));
        for (java.util.Map.Entry entry : entrySet) {
            java.lang.Object value = entry.getValue();
            if (value instanceof byte[]) {
                java.lang.Object key = entry.getKey();
                byte[] bArr = (byte[]) value;
                byte[] copyOf = java.util.Arrays.copyOf(bArr, bArr.length);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(this, size)");
                pair = new kotlin.Pair(key, copyOf);
            } else {
                pair = new kotlin.Pair(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(pair.c(), pair.d());
        }
        return j0.AbstractC2293a.b(linkedHashMap);
    }

    @Override // j0.f
    public java.lang.Object b(j0.f.a key) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
        java.lang.Object obj = this.f25899a.get(key);
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] copyOf = java.util.Arrays.copyOf(bArr, bArr.length);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(this, size)");
        return copyOf;
    }

    public final void e() {
        if (this.f25900b.a()) {
            throw new java.lang.IllegalStateException("Do mutate preferences once returned to DataStore.");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0066 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[LOOP:0: B:15:0x002e->B:30:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean equals(java.lang.Object r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof j0.C2295c
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            j0.c r6 = (j0.C2295c) r6
            java.util.Map r0 = r6.f25899a
            java.util.Map r2 = r5.f25899a
            r3 = 1
            if (r0 != r2) goto L10
            return r3
        L10:
            int r0 = r0.size()
            java.util.Map r2 = r5.f25899a
            int r2 = r2.size()
            if (r0 == r2) goto L1d
            return r1
        L1d:
            java.util.Map r6 = r6.f25899a
            boolean r0 = r6.isEmpty()
            if (r0 == 0) goto L26
            return r3
        L26:
            java.util.Set r6 = r6.entrySet()
            java.util.Iterator r6 = r6.iterator()
        L2e:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L67
            java.lang.Object r0 = r6.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.util.Map r2 = r5.f25899a
            java.lang.Object r4 = r0.getKey()
            java.lang.Object r2 = r2.get(r4)
            if (r2 == 0) goto L63
            java.lang.Object r0 = r0.getValue()
            boolean r4 = r0 instanceof byte[]
            if (r4 == 0) goto L5e
            boolean r4 = r2 instanceof byte[]
            if (r4 == 0) goto L63
            byte[] r0 = (byte[]) r0
            byte[] r2 = (byte[]) r2
            boolean r0 = java.util.Arrays.equals(r0, r2)
            if (r0 == 0) goto L63
            r0 = 1
            goto L64
        L5e:
            boolean r0 = kotlin.jvm.internal.Intrinsics.a(r0, r2)
            goto L64
        L63:
            r0 = 0
        L64:
            if (r0 != 0) goto L2e
            return r1
        L67:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: j0.C2295c.equals(java.lang.Object):boolean");
    }

    public final void f() {
        this.f25900b.b(true);
    }

    public final void g(j0.f.b... pairs) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(pairs, "pairs");
        e();
        if (pairs.length <= 0) {
            return;
        }
        j0.f.b bVar = pairs[0];
        throw null;
    }

    public final java.lang.Object h(j0.f.a key) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
        e();
        return this.f25899a.remove(key);
    }

    public int hashCode() {
        java.util.Iterator it = this.f25899a.entrySet().iterator();
        int i9 = 0;
        while (it.hasNext()) {
            java.lang.Object value = ((java.util.Map.Entry) it.next()).getValue();
            i9 += value instanceof byte[] ? java.util.Arrays.hashCode((byte[]) value) : value.hashCode();
        }
        return i9;
    }

    public final void i(j0.f.a key, java.lang.Object obj) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
        j(key, obj);
    }

    public final void j(j0.f.a key, java.lang.Object obj) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
        e();
        if (obj == null) {
            h(key);
            return;
        }
        if (obj instanceof java.util.Set) {
            this.f25899a.put(key, j0.AbstractC2293a.a((java.util.Set) obj));
            return;
        }
        if (!(obj instanceof byte[])) {
            this.f25899a.put(key, obj);
            return;
        }
        java.util.Map map = this.f25899a;
        byte[] bArr = (byte[]) obj;
        byte[] copyOf = java.util.Arrays.copyOf(bArr, bArr.length);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(this, size)");
        map.put(key, copyOf);
    }

    public java.lang.String toString() {
        return kotlin.collections.CollectionsKt.V(this.f25899a.entrySet(), ",\n", "{\n", "\n}", 0, null, j0.C2295c.a.f25901b, 24, null);
    }

    public C2295c(java.util.Map preferencesMap, boolean z9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(preferencesMap, "preferencesMap");
        this.f25899a = preferencesMap;
        this.f25900b = new j0.C2294b(z9);
    }
}
