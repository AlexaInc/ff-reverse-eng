package k4;

import j$.util.Objects;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class A0 extends AbstractC1789j0 {

    /* renamed from: d, reason: collision with root package name */
    final transient Object[] f19637d;

    private A0(Object obj, Object[] objArr, int i5) {
        this.f19637d = objArr;
    }

    static A0 i(int i5, Object[] objArr, AbstractC1778i0 abstractC1778i0) {
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[1];
        Objects.requireNonNull(obj2);
        L.b(obj, obj2);
        return new A0(null, objArr, 1);
    }

    @Override // k4.AbstractC1789j0
    final AbstractC1712c0 c() {
        return new C1964z0(this.f19637d, 1, 1);
    }

    @Override // k4.AbstractC1789j0
    final AbstractC1800k0 f() {
        return new C1942x0(this, this.f19637d, 0, 1);
    }

    @Override // k4.AbstractC1789j0
    final AbstractC1800k0 g() {
        return new C1953y0(this, new C1964z0(this.f19637d, 0, 1));
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x001b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001c A[RETURN] */
    @Override // k4.AbstractC1789j0, java.util.Map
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
            java.lang.Object[] r1 = r3.f19637d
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
