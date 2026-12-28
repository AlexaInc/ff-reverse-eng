package j$.util.concurrent;

/* loaded from: /home/user/ff_apk/classes2.dex */
public final class g extends j$.util.concurrent.l {

    /* renamed from: e, reason: collision with root package name */
    public final j$.util.concurrent.l[] f25360e;

    public g(j$.util.concurrent.l[] lVarArr) {
        super(-1, null, null);
        this.f25360e = lVarArr;
    }

    @Override // j$.util.concurrent.l
    public final j$.util.concurrent.l a(int i9, java.lang.Object obj) {
        j$.util.concurrent.l k9;
        java.lang.Object obj2;
        j$.util.concurrent.l[] lVarArr = this.f25360e;
        loop0: while (true) {
            int length = lVarArr.length;
            if (length == 0 || (k9 = j$.util.concurrent.ConcurrentHashMap.k(lVarArr, (length - 1) & i9)) == null) {
                return null;
            }
            do {
                int i10 = k9.f25367a;
                if (i10 != i9 || ((obj2 = k9.f25368b) != obj && (obj2 == null || !obj.equals(obj2)))) {
                    if (i10 < 0) {
                        if (k9 instanceof j$.util.concurrent.g) {
                            lVarArr = ((j$.util.concurrent.g) k9).f25360e;
                        } else {
                            return k9.a(i9, obj);
                        }
                    } else {
                        k9 = k9.f25370d;
                    }
                }
            } while (k9 != null);
            return null;
        }
        return k9;
    }
}
