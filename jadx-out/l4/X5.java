package l4;

/* loaded from: /home/user/ff_apk/classes.dex */
final class X5 extends l4.P5 {

    /* renamed from: f, reason: collision with root package name */
    static final l4.P5 f28069f = new l4.X5(null, new java.lang.Object[0], 0);

    /* renamed from: d, reason: collision with root package name */
    final transient java.lang.Object[] f28070d;

    /* renamed from: e, reason: collision with root package name */
    private final transient int f28071e;

    private X5(java.lang.Object obj, java.lang.Object[] objArr, int i9) {
        this.f28070d = objArr;
        this.f28071e = i9;
    }

    static l4.X5 i(int i9, java.lang.Object[] objArr, l4.O5 o52) {
        java.lang.Object obj = objArr[0];
        obj.getClass();
        java.lang.Object obj2 = objArr[1];
        obj2.getClass();
        l4.AbstractC2785j3.a(obj, obj2);
        return new l4.X5(null, objArr, 1);
    }

    @Override // l4.P5
    final l4.M4 c() {
        return new l4.W5(this.f28070d, 1, this.f28071e);
    }

    @Override // l4.P5
    final l4.Q5 f() {
        return new l4.U5(this, this.f28070d, 0, this.f28071e);
    }

    @Override // l4.P5
    final l4.Q5 g() {
        return new l4.V5(this, new l4.W5(this.f28070d, 0, this.f28071e));
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x001f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0020 A[RETURN] */
    @Override // l4.P5, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object get(java.lang.Object r5) {
        /*
            r4 = this;
            java.lang.Object[] r0 = r4.f28070d
            int r1 = r4.f28071e
            r2 = 0
            if (r5 != 0) goto L9
        L7:
            r5 = r2
            goto L1d
        L9:
            r3 = 1
            if (r1 != r3) goto L7
            r1 = 0
            r1 = r0[r1]
            r1.getClass()
            boolean r5 = r1.equals(r5)
            if (r5 == 0) goto L7
            r5 = r0[r3]
            r5.getClass()
        L1d:
            if (r5 != 0) goto L20
            return r2
        L20:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: l4.X5.get(java.lang.Object):java.lang.Object");
    }

    @Override // java.util.Map
    public final int size() {
        return this.f28071e;
    }
}
