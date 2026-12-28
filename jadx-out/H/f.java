package H;

/* loaded from: /home/user/ff_apk/classes.dex */
public class f implements H.d {

    /* renamed from: d, reason: collision with root package name */
    H.m f1290d;

    /* renamed from: f, reason: collision with root package name */
    int f1292f;

    /* renamed from: g, reason: collision with root package name */
    public int f1293g;

    /* renamed from: a, reason: collision with root package name */
    public H.d f1287a = null;

    /* renamed from: b, reason: collision with root package name */
    public boolean f1288b = false;

    /* renamed from: c, reason: collision with root package name */
    public boolean f1289c = false;

    /* renamed from: e, reason: collision with root package name */
    H.f.a f1291e = H.f.a.UNKNOWN;

    /* renamed from: h, reason: collision with root package name */
    int f1294h = 1;

    /* renamed from: i, reason: collision with root package name */
    H.g f1295i = null;

    /* renamed from: j, reason: collision with root package name */
    public boolean f1296j = false;

    /* renamed from: k, reason: collision with root package name */
    java.util.List f1297k = new java.util.ArrayList();

    /* renamed from: l, reason: collision with root package name */
    java.util.List f1298l = new java.util.ArrayList();

    enum a {
        UNKNOWN,
        HORIZONTAL_DIMENSION,
        VERTICAL_DIMENSION,
        LEFT,
        RIGHT,
        TOP,
        BOTTOM,
        BASELINE
    }

    public f(H.m mVar) {
        this.f1290d = mVar;
    }

    @Override // H.d
    public void a(H.d dVar) {
        java.util.Iterator it = this.f1298l.iterator();
        while (it.hasNext()) {
            if (!((H.f) it.next()).f1296j) {
                return;
            }
        }
        this.f1289c = true;
        H.d dVar2 = this.f1287a;
        if (dVar2 != null) {
            dVar2.a(this);
        }
        if (this.f1288b) {
            this.f1290d.a(this);
            return;
        }
        H.f fVar = null;
        int i9 = 0;
        for (H.f fVar2 : this.f1298l) {
            if (!(fVar2 instanceof H.g)) {
                i9++;
                fVar = fVar2;
            }
        }
        if (fVar != null && i9 == 1 && fVar.f1296j) {
            H.g gVar = this.f1295i;
            if (gVar != null) {
                if (!gVar.f1296j) {
                    return;
                } else {
                    this.f1292f = this.f1294h * gVar.f1293g;
                }
            }
            d(fVar.f1293g + this.f1292f);
        }
        H.d dVar3 = this.f1287a;
        if (dVar3 != null) {
            dVar3.a(this);
        }
    }

    public void b(H.d dVar) {
        this.f1297k.add(dVar);
        if (this.f1296j) {
            dVar.a(dVar);
        }
    }

    public void c() {
        this.f1298l.clear();
        this.f1297k.clear();
        this.f1296j = false;
        this.f1293g = 0;
        this.f1289c = false;
        this.f1288b = false;
    }

    public void d(int i9) {
        if (this.f1296j) {
            return;
        }
        this.f1296j = true;
        this.f1293g = i9;
        for (H.d dVar : this.f1297k) {
            dVar.a(dVar);
        }
    }

    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append(this.f1290d.f1323b.r());
        sb.append(":");
        sb.append(this.f1291e);
        sb.append("(");
        sb.append(this.f1296j ? java.lang.Integer.valueOf(this.f1293g) : "unresolved");
        sb.append(") <t=");
        sb.append(this.f1298l.size());
        sb.append(":d=");
        sb.append(this.f1297k.size());
        sb.append(">");
        return sb.toString();
    }
}
