package H;

import java.util.ArrayList;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class k {

    /* renamed from: h, reason: collision with root package name */
    public static int f817h;

    /* renamed from: c, reason: collision with root package name */
    m f820c;

    /* renamed from: d, reason: collision with root package name */
    m f821d;

    /* renamed from: f, reason: collision with root package name */
    int f823f;

    /* renamed from: g, reason: collision with root package name */
    int f824g;

    /* renamed from: a, reason: collision with root package name */
    public int f818a = 0;

    /* renamed from: b, reason: collision with root package name */
    public boolean f819b = false;

    /* renamed from: e, reason: collision with root package name */
    ArrayList f822e = new ArrayList();

    public k(m mVar, int i5) {
        this.f820c = null;
        this.f821d = null;
        int i6 = f817h;
        this.f823f = i6;
        f817h = i6 + 1;
        this.f820c = mVar;
        this.f821d = mVar;
        this.f824g = i5;
    }

    private long c(f fVar, long j5) {
        m mVar = fVar.f796d;
        if (mVar instanceof i) {
            return j5;
        }
        int size = fVar.f803k.size();
        long j6 = j5;
        for (int i5 = 0; i5 < size; i5++) {
            d dVar = (d) fVar.f803k.get(i5);
            if (dVar instanceof f) {
                f fVar2 = (f) dVar;
                if (fVar2.f796d != mVar) {
                    j6 = Math.min(j6, c(fVar2, fVar2.f798f + j5));
                }
            }
        }
        if (fVar != mVar.f836i) {
            return j6;
        }
        long j7 = j5 - mVar.j();
        return Math.min(Math.min(j6, c(mVar.f835h, j7)), j7 - mVar.f835h.f798f);
    }

    private long d(f fVar, long j5) {
        m mVar = fVar.f796d;
        if (mVar instanceof i) {
            return j5;
        }
        int size = fVar.f803k.size();
        long j6 = j5;
        for (int i5 = 0; i5 < size; i5++) {
            d dVar = (d) fVar.f803k.get(i5);
            if (dVar instanceof f) {
                f fVar2 = (f) dVar;
                if (fVar2.f796d != mVar) {
                    j6 = Math.max(j6, d(fVar2, fVar2.f798f + j5));
                }
            }
        }
        if (fVar != mVar.f835h) {
            return j6;
        }
        long j7 = j5 + mVar.j();
        return Math.max(Math.max(j6, d(mVar.f836i, j7)), j7 - mVar.f836i.f798f);
    }

    public void a(m mVar) {
        this.f822e.add(mVar);
        this.f821d = mVar;
    }

    public long b(G.f fVar, int i5) {
        long j5;
        int i6;
        m mVar = this.f820c;
        if (mVar instanceof c) {
            if (((c) mVar).f833f != i5) {
                return 0L;
            }
        } else if (i5 == 0) {
            if (!(mVar instanceof j)) {
                return 0L;
            }
        } else if (!(mVar instanceof l)) {
            return 0L;
        }
        f fVar2 = (i5 == 0 ? fVar.f609e : fVar.f611f).f835h;
        f fVar3 = (i5 == 0 ? fVar.f609e : fVar.f611f).f836i;
        boolean contains = mVar.f835h.f804l.contains(fVar2);
        boolean contains2 = this.f820c.f836i.f804l.contains(fVar3);
        long j6 = this.f820c.j();
        if (contains && contains2) {
            long d5 = d(this.f820c.f835h, 0L);
            long c5 = c(this.f820c.f836i, 0L);
            long j7 = d5 - j6;
            m mVar2 = this.f820c;
            int i7 = mVar2.f836i.f798f;
            if (j7 >= (-i7)) {
                j7 += i7;
            }
            int i8 = mVar2.f835h.f798f;
            long j8 = ((-c5) - j6) - i8;
            if (j8 >= i8) {
                j8 -= i8;
            }
            float o5 = mVar2.f829b.o(i5);
            float f5 = o5 > 0.0f ? (long) ((j8 / o5) + (j7 / (1.0f - o5))) : 0L;
            long j9 = ((long) ((f5 * o5) + 0.5f)) + j6 + ((long) ((f5 * (1.0f - o5)) + 0.5f));
            j5 = r13.f835h.f798f + j9;
            i6 = this.f820c.f836i.f798f;
        } else {
            if (contains) {
                return Math.max(d(this.f820c.f835h, r13.f798f), this.f820c.f835h.f798f + j6);
            }
            if (contains2) {
                return Math.max(-c(this.f820c.f836i, r13.f798f), (-this.f820c.f836i.f798f) + j6);
            }
            j5 = r13.f835h.f798f + this.f820c.j();
            i6 = this.f820c.f836i.f798f;
        }
        return j5 - i6;
    }
}
