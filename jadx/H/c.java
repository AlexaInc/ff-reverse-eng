package H;

import java.util.ArrayList;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class c extends m {

    /* renamed from: k, reason: collision with root package name */
    ArrayList f782k;

    /* renamed from: l, reason: collision with root package name */
    private int f783l;

    public c(G.e eVar, int i5) {
        super(eVar);
        this.f782k = new ArrayList();
        this.f833f = i5;
        q();
    }

    private void q() {
        G.e eVar;
        G.e eVar2 = this.f829b;
        G.e H5 = eVar2.H(this.f833f);
        while (true) {
            G.e eVar3 = H5;
            eVar = eVar2;
            eVar2 = eVar3;
            if (eVar2 == null) {
                break;
            } else {
                H5 = eVar2.H(this.f833f);
            }
        }
        this.f829b = eVar;
        this.f782k.add(eVar.J(this.f833f));
        G.e F5 = eVar.F(this.f833f);
        while (F5 != null) {
            this.f782k.add(F5.J(this.f833f));
            F5 = F5.F(this.f833f);
        }
        ArrayList arrayList = this.f782k;
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList.get(i5);
            i5++;
            m mVar = (m) obj;
            int i6 = this.f833f;
            if (i6 == 0) {
                mVar.f829b.f605c = this;
            } else if (i6 == 1) {
                mVar.f829b.f607d = this;
            }
        }
        if (this.f833f == 0 && ((G.f) this.f829b.G()).a1() && this.f782k.size() > 1) {
            ArrayList arrayList2 = this.f782k;
            this.f829b = ((m) arrayList2.get(arrayList2.size() - 1)).f829b;
        }
        this.f783l = this.f833f == 0 ? this.f829b.x() : this.f829b.L();
    }

    private G.e r() {
        for (int i5 = 0; i5 < this.f782k.size(); i5++) {
            m mVar = (m) this.f782k.get(i5);
            if (mVar.f829b.O() != 8) {
                return mVar.f829b;
            }
        }
        return null;
    }

    private G.e s() {
        for (int size = this.f782k.size() - 1; size >= 0; size--) {
            m mVar = (m) this.f782k.get(size);
            if (mVar.f829b.O() != 8) {
                return mVar.f829b;
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:116:0x01b9, code lost:
    
        if (r2 != r7) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x01e5, code lost:
    
        r12 = r25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x01e1, code lost:
    
        r12 = r25 + 1;
        r7 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x01df, code lost:
    
        if (r2 != r7) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:297:0x0416, code lost:
    
        r1 = r1 - r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x00d6, code lost:
    
        if (r2.f802j != false) goto L58;
     */
    @Override // H.m, H.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(H.d r27) {
        /*
            Method dump skipped, instructions count: 1086
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: H.c.a(H.d):void");
    }

    @Override // H.m
    void d() {
        ArrayList arrayList = this.f782k;
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList.get(i5);
            i5++;
            ((m) obj).d();
        }
        int size2 = this.f782k.size();
        if (size2 < 1) {
            return;
        }
        G.e eVar = ((m) this.f782k.get(0)).f829b;
        G.e eVar2 = ((m) this.f782k.get(size2 - 1)).f829b;
        if (this.f833f == 0) {
            G.d dVar = eVar.f576B;
            G.d dVar2 = eVar2.f578D;
            f i6 = i(dVar, 0);
            int c5 = dVar.c();
            G.e r5 = r();
            if (r5 != null) {
                c5 = r5.f576B.c();
            }
            if (i6 != null) {
                b(this.f835h, i6, c5);
            }
            f i7 = i(dVar2, 0);
            int c6 = dVar2.c();
            G.e s5 = s();
            if (s5 != null) {
                c6 = s5.f578D.c();
            }
            if (i7 != null) {
                b(this.f836i, i7, -c6);
            }
        } else {
            G.d dVar3 = eVar.f577C;
            G.d dVar4 = eVar2.f579E;
            f i8 = i(dVar3, 1);
            int c7 = dVar3.c();
            G.e r6 = r();
            if (r6 != null) {
                c7 = r6.f577C.c();
            }
            if (i8 != null) {
                b(this.f835h, i8, c7);
            }
            f i9 = i(dVar4, 1);
            int c8 = dVar4.c();
            G.e s6 = s();
            if (s6 != null) {
                c8 = s6.f579E.c();
            }
            if (i9 != null) {
                b(this.f836i, i9, -c8);
            }
        }
        this.f835h.f793a = this;
        this.f836i.f793a = this;
    }

    @Override // H.m
    public void e() {
        for (int i5 = 0; i5 < this.f782k.size(); i5++) {
            ((m) this.f782k.get(i5)).e();
        }
    }

    @Override // H.m
    void f() {
        this.f830c = null;
        ArrayList arrayList = this.f782k;
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList.get(i5);
            i5++;
            ((m) obj).f();
        }
    }

    @Override // H.m
    public long j() {
        int size = this.f782k.size();
        long j5 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            j5 = j5 + r4.f835h.f798f + ((m) this.f782k.get(i5)).j() + r4.f836i.f798f;
        }
        return j5;
    }

    @Override // H.m
    boolean m() {
        int size = this.f782k.size();
        for (int i5 = 0; i5 < size; i5++) {
            if (!((m) this.f782k.get(i5)).m()) {
                return false;
            }
        }
        return true;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ChainRun ");
        sb.append(this.f833f == 0 ? "horizontal : " : "vertical : ");
        String sb2 = sb.toString();
        ArrayList arrayList = this.f782k;
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList.get(i5);
            i5++;
            sb2 = ((sb2 + "<") + ((m) obj)) + "> ";
        }
        return sb2;
    }
}
