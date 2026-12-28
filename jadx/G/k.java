package G;

import G.e;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class k {

    /* renamed from: a, reason: collision with root package name */
    static boolean[] f730a = new boolean[3];

    static void a(f fVar, F.d dVar, e eVar) {
        eVar.f619j = -1;
        eVar.f621k = -1;
        e.b bVar = fVar.f587M[0];
        e.b bVar2 = e.b.WRAP_CONTENT;
        if (bVar != bVar2 && eVar.f587M[0] == e.b.MATCH_PARENT) {
            int i5 = eVar.f576B.f560e;
            int P5 = fVar.P() - eVar.f578D.f560e;
            d dVar2 = eVar.f576B;
            dVar2.f562g = dVar.q(dVar2);
            d dVar3 = eVar.f578D;
            dVar3.f562g = dVar.q(dVar3);
            dVar.f(eVar.f576B.f562g, i5);
            dVar.f(eVar.f578D.f562g, P5);
            eVar.f619j = 2;
            eVar.k0(i5, P5);
        }
        if (fVar.f587M[1] == bVar2 || eVar.f587M[1] != e.b.MATCH_PARENT) {
            return;
        }
        int i6 = eVar.f577C.f560e;
        int v5 = fVar.v() - eVar.f579E.f560e;
        d dVar4 = eVar.f577C;
        dVar4.f562g = dVar.q(dVar4);
        d dVar5 = eVar.f579E;
        dVar5.f562g = dVar.q(dVar5);
        dVar.f(eVar.f577C.f562g, i6);
        dVar.f(eVar.f579E.f562g, v5);
        if (eVar.f599Y > 0 || eVar.O() == 8) {
            d dVar6 = eVar.f580F;
            dVar6.f562g = dVar.q(dVar6);
            dVar.f(eVar.f580F.f562g, eVar.f599Y + i6);
        }
        eVar.f621k = 2;
        eVar.z0(i6, v5);
    }

    public static final boolean b(int i5, int i6) {
        return (i5 & i6) == i6;
    }
}
