package H;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class f implements d {

    /* renamed from: d, reason: collision with root package name */
    m f796d;

    /* renamed from: f, reason: collision with root package name */
    int f798f;

    /* renamed from: g, reason: collision with root package name */
    public int f799g;

    /* renamed from: a, reason: collision with root package name */
    public d f793a = null;

    /* renamed from: b, reason: collision with root package name */
    public boolean f794b = false;

    /* renamed from: c, reason: collision with root package name */
    public boolean f795c = false;

    /* renamed from: e, reason: collision with root package name */
    a f797e = a.UNKNOWN;

    /* renamed from: h, reason: collision with root package name */
    int f800h = 1;

    /* renamed from: i, reason: collision with root package name */
    g f801i = null;

    /* renamed from: j, reason: collision with root package name */
    public boolean f802j = false;

    /* renamed from: k, reason: collision with root package name */
    List f803k = new ArrayList();

    /* renamed from: l, reason: collision with root package name */
    List f804l = new ArrayList();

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

    public f(m mVar) {
        this.f796d = mVar;
    }

    @Override // H.d
    public void a(d dVar) {
        Iterator it = this.f804l.iterator();
        while (it.hasNext()) {
            if (!((f) it.next()).f802j) {
                return;
            }
        }
        this.f795c = true;
        d dVar2 = this.f793a;
        if (dVar2 != null) {
            dVar2.a(this);
        }
        if (this.f794b) {
            this.f796d.a(this);
            return;
        }
        f fVar = null;
        int i5 = 0;
        for (f fVar2 : this.f804l) {
            if (!(fVar2 instanceof g)) {
                i5++;
                fVar = fVar2;
            }
        }
        if (fVar != null && i5 == 1 && fVar.f802j) {
            g gVar = this.f801i;
            if (gVar != null) {
                if (!gVar.f802j) {
                    return;
                } else {
                    this.f798f = this.f800h * gVar.f799g;
                }
            }
            d(fVar.f799g + this.f798f);
        }
        d dVar3 = this.f793a;
        if (dVar3 != null) {
            dVar3.a(this);
        }
    }

    public void b(d dVar) {
        this.f803k.add(dVar);
        if (this.f802j) {
            dVar.a(dVar);
        }
    }

    public void c() {
        this.f804l.clear();
        this.f803k.clear();
        this.f802j = false;
        this.f799g = 0;
        this.f795c = false;
        this.f794b = false;
    }

    public void d(int i5) {
        if (this.f802j) {
            return;
        }
        this.f802j = true;
        this.f799g = i5;
        for (d dVar : this.f803k) {
            dVar.a(dVar);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f796d.f829b.r());
        sb.append(":");
        sb.append(this.f797e);
        sb.append("(");
        sb.append(this.f802j ? Integer.valueOf(this.f799g) : "unresolved");
        sb.append(") <t=");
        sb.append(this.f804l.size());
        sb.append(":d=");
        sb.append(this.f803k.size());
        sb.append(">");
        return sb.toString();
    }
}
