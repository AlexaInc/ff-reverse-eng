package l4;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class X5 extends P5 {

    /* renamed from: f, reason: collision with root package name */
    static final P5 f21254f = new X5(null, new Object[0], 0);

    /* renamed from: d, reason: collision with root package name */
    final transient Object[] f21255d;

    /* renamed from: e, reason: collision with root package name */
    private final transient int f21256e;

    private X5(Object obj, Object[] objArr, int i5) {
        this.f21255d = objArr;
        this.f21256e = i5;
    }

    static X5 i(int i5, Object[] objArr, O5 o5) {
        Object obj = objArr[0];
        obj.getClass();
        Object obj2 = objArr[1];
        obj2.getClass();
        AbstractC2052j3.a(obj, obj2);
        return new X5(null, objArr, 1);
    }

    @Override // l4.P5
    final M4 c() {
        return new W5(this.f21255d, 1, this.f21256e);
    }

    @Override // l4.P5
    final Q5 f() {
        return new U5(this, this.f21255d, 0, this.f21256e);
    }

    @Override // l4.P5
    final Q5 g() {
        return new V5(this, new W5(this.f21255d, 0, this.f21256e));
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
            java.lang.Object[] r0 = r4.f21255d
            int r1 = r4.f21256e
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
        return this.f21256e;
    }
}
