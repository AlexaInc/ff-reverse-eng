package s8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class k extends s8.j implements java.lang.Iterable {

    /* renamed from: a, reason: collision with root package name */
    protected java.util.Vector f30758a = new java.util.Vector();

    protected k() {
    }

    private s8.b g(java.util.Enumeration enumeration) {
        return (s8.b) enumeration.nextElement();
    }

    @Override // s8.j
    boolean c(s8.j jVar) {
        if (!(jVar instanceof s8.k)) {
            return false;
        }
        s8.k kVar = (s8.k) jVar;
        if (size() != kVar.size()) {
            return false;
        }
        java.util.Enumeration j9 = j();
        java.util.Enumeration j10 = kVar.j();
        while (j9.hasMoreElements()) {
            s8.b g9 = g(j9);
            s8.b g10 = g(j10);
            s8.j b9 = g9.b();
            s8.j b10 = g10.b();
            if (b9 != b10 && !b9.equals(b10)) {
                return false;
            }
        }
        return true;
    }

    @Override // s8.j
    s8.j f() {
        s8.o oVar = new s8.o();
        oVar.f30758a = this.f30758a;
        return oVar;
    }

    public s8.b h(int i9) {
        return (s8.b) this.f30758a.elementAt(i9);
    }

    @Override // s8.j, s8.e
    public int hashCode() {
        java.util.Enumeration j9 = j();
        int size = size();
        while (j9.hasMoreElements()) {
            size = (size * 17) ^ g(j9).hashCode();
        }
        return size;
    }

    @Override // java.lang.Iterable
    public java.util.Iterator iterator() {
        return new J8.a.C0038a(k());
    }

    public java.util.Enumeration j() {
        return this.f30758a.elements();
    }

    public s8.b[] k() {
        s8.b[] bVarArr = new s8.b[size()];
        for (int i9 = 0; i9 != size(); i9++) {
            bVarArr[i9] = h(i9);
        }
        return bVarArr;
    }

    public int size() {
        return this.f30758a.size();
    }

    public java.lang.String toString() {
        return this.f30758a.toString();
    }

    protected k(s8.c cVar) {
        for (int i9 = 0; i9 != cVar.c(); i9++) {
            this.f30758a.addElement(cVar.b(i9));
        }
    }
}
