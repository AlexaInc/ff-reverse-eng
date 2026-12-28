package k4;

/* loaded from: /home/user/ff_apk/classes.dex */
final class A0 extends k4.AbstractC2489j0 {

    /* renamed from: d, reason: collision with root package name */
    final transient java.lang.Object[] f26213d;

    private A0(java.lang.Object obj, java.lang.Object[] objArr, int i9) {
        this.f26213d = objArr;
    }

    static k4.A0 i(int i9, java.lang.Object[] objArr, k4.AbstractC2478i0 abstractC2478i0) {
        java.lang.Object obj = objArr[0];
        j$.util.Objects.requireNonNull(obj);
        java.lang.Object obj2 = objArr[1];
        j$.util.Objects.requireNonNull(obj2);
        k4.L.b(obj, obj2);
        return new k4.A0(null, objArr, 1);
    }

    @Override // k4.AbstractC2489j0
    final k4.AbstractC2412c0 c() {
        return new k4.C2664z0(this.f26213d, 1, 1);
    }

    @Override // k4.AbstractC2489j0
    final k4.AbstractC2500k0 f() {
        return new k4.C2642x0(this, this.f26213d, 0, 1);
    }

    @Override // k4.AbstractC2489j0
    final k4.AbstractC2500k0 g() {
        return new k4.C2653y0(this, new k4.C2664z0(this.f26213d, 0, 1));
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x001b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001c A[RETURN] */
    @Override // k4.AbstractC2489j0, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object get(java.lang.Object r4) {
        /*
            r3 = this;
            r0 = 0
            if (r4 != 0) goto L5
        L3:
            r4 = r0
            goto L19
        L5:
            java.lang.Object[] r1 = r3.f26213d
            r2 = 0
            r2 = r1[r2]
            j$.util.Objects.requireNonNull(r2)
            boolean r4 = r2.equals(r4)
            if (r4 == 0) goto L3
            r4 = 1
            r4 = r1[r4]
            j$.util.Objects.requireNonNull(r4)
        L19:
            if (r4 != 0) goto L1c
            return r0
        L1c:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: k4.A0.get(java.lang.Object):java.lang.Object");
    }

    @Override // java.util.Map
    public final int size() {
        return 1;
    }
}
