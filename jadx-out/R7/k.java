package R7;

/* loaded from: /home/user/ff_apk/classes3.dex */
abstract /* synthetic */ class k {
    public static final R7.e a(R7.e eVar, int i9, Q7.a aVar) {
        int i10;
        if (i9 < 0 && i9 != -2 && i9 != -1) {
            throw new java.lang.IllegalArgumentException(("Buffer size should be non-negative, BUFFERED, or CONFLATED, but was " + i9).toString());
        }
        if (i9 == -1 && aVar != Q7.a.f3600a) {
            throw new java.lang.IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
        }
        if (i9 == -1) {
            aVar = Q7.a.f3601b;
            i10 = 0;
        } else {
            i10 = i9;
        }
        Q7.a aVar2 = aVar;
        return eVar instanceof S7.n ? S7.n.a.a((S7.n) eVar, null, i10, aVar2, 1, null) : new S7.h(eVar, null, i10, aVar2, 2, null);
    }

    public static /* synthetic */ R7.e b(R7.e eVar, int i9, Q7.a aVar, int i10, java.lang.Object obj) {
        if ((i10 & 1) != 0) {
            i9 = -2;
        }
        if ((i10 & 2) != 0) {
            aVar = Q7.a.f3600a;
        }
        return R7.g.a(eVar, i9, aVar);
    }

    public static final R7.e c(R7.e eVar) {
        R7.e b9;
        b9 = b(eVar, -1, null, 2, null);
        return b9;
    }
}
