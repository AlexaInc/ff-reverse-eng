package j$.util.concurrent;

/* loaded from: /home/user/ff_apk/classes2.dex */
public final class r extends j$.util.concurrent.l {

    /* renamed from: e, reason: collision with root package name */
    public j$.util.concurrent.r f25388e;

    /* renamed from: f, reason: collision with root package name */
    public j$.util.concurrent.r f25389f;

    /* renamed from: g, reason: collision with root package name */
    public j$.util.concurrent.r f25390g;

    /* renamed from: h, reason: collision with root package name */
    public j$.util.concurrent.r f25391h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f25392i;

    public r(int i9, java.lang.Object obj, java.lang.Object obj2, j$.util.concurrent.l lVar, j$.util.concurrent.r rVar) {
        super(i9, obj, obj2, lVar);
        this.f25388e = rVar;
    }

    @Override // j$.util.concurrent.l
    public final j$.util.concurrent.l a(int i9, java.lang.Object obj) {
        return b(i9, obj, null);
    }

    public final j$.util.concurrent.r b(int i9, java.lang.Object obj, java.lang.Class cls) {
        if (obj == null) {
            return null;
        }
        j$.util.concurrent.r rVar = this;
        do {
            j$.util.concurrent.r rVar2 = rVar.f25389f;
            j$.util.concurrent.r rVar3 = rVar.f25390g;
            int i10 = rVar.f25367a;
            if (i10 <= i9) {
                if (i10 >= i9) {
                    java.lang.Object obj2 = rVar.f25368b;
                    if (obj2 == obj || (obj2 != null && obj.equals(obj2))) {
                        return rVar;
                    }
                    if (rVar2 != null) {
                        if (rVar3 != null) {
                            if (cls != null || (cls = j$.util.concurrent.ConcurrentHashMap.c(obj)) != null) {
                                int i11 = j$.util.concurrent.ConcurrentHashMap.f25333g;
                                int compareTo = (obj2 == null || obj2.getClass() != cls) ? 0 : ((java.lang.Comparable) obj).compareTo(obj2);
                                if (compareTo != 0) {
                                    if (compareTo >= 0) {
                                        rVar2 = rVar3;
                                    }
                                }
                            }
                            j$.util.concurrent.r b9 = rVar3.b(i9, obj, cls);
                            if (b9 != null) {
                                return b9;
                            }
                        }
                    }
                }
                rVar = rVar3;
            }
            rVar = rVar2;
        } while (rVar != null);
        return null;
    }
}
