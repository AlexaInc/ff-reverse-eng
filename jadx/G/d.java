package G;

import F.i;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class d {

    /* renamed from: b, reason: collision with root package name */
    public final e f557b;

    /* renamed from: c, reason: collision with root package name */
    public final b f558c;

    /* renamed from: d, reason: collision with root package name */
    public d f559d;

    /* renamed from: g, reason: collision with root package name */
    F.i f562g;

    /* renamed from: a, reason: collision with root package name */
    private HashSet f556a = null;

    /* renamed from: e, reason: collision with root package name */
    public int f560e = 0;

    /* renamed from: f, reason: collision with root package name */
    int f561f = -1;

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f563a;

        static {
            int[] iArr = new int[b.values().length];
            f563a = iArr;
            try {
                iArr[b.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f563a[b.LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f563a[b.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f563a[b.TOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f563a[b.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f563a[b.BASELINE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f563a[b.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f563a[b.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f563a[b.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public enum b {
        NONE,
        LEFT,
        TOP,
        RIGHT,
        BOTTOM,
        BASELINE,
        CENTER,
        CENTER_X,
        CENTER_Y
    }

    public d(e eVar, b bVar) {
        this.f557b = eVar;
        this.f558c = bVar;
    }

    public boolean a(d dVar, int i5) {
        return b(dVar, i5, -1, false);
    }

    public boolean b(d dVar, int i5, int i6, boolean z5) {
        if (dVar == null) {
            l();
            return true;
        }
        if (!z5 && !k(dVar)) {
            return false;
        }
        this.f559d = dVar;
        if (dVar.f556a == null) {
            dVar.f556a = new HashSet();
        }
        this.f559d.f556a.add(this);
        if (i5 > 0) {
            this.f560e = i5;
        } else {
            this.f560e = 0;
        }
        this.f561f = i6;
        return true;
    }

    public int c() {
        d dVar;
        if (this.f557b.O() == 8) {
            return 0;
        }
        return (this.f561f <= -1 || (dVar = this.f559d) == null || dVar.f557b.O() != 8) ? this.f560e : this.f561f;
    }

    public final d d() {
        switch (a.f563a[this.f558c.ordinal()]) {
            case 1:
            case 6:
            case 7:
            case 8:
            case 9:
                return null;
            case 2:
                return this.f557b.f578D;
            case 3:
                return this.f557b.f576B;
            case 4:
                return this.f557b.f579E;
            case 5:
                return this.f557b.f577C;
            default:
                throw new AssertionError(this.f558c.name());
        }
    }

    public e e() {
        return this.f557b;
    }

    public F.i f() {
        return this.f562g;
    }

    public d g() {
        return this.f559d;
    }

    public b h() {
        return this.f558c;
    }

    public boolean i() {
        HashSet hashSet = this.f556a;
        if (hashSet == null) {
            return false;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (((d) it.next()).d().j()) {
                return true;
            }
        }
        return false;
    }

    public boolean j() {
        return this.f559d != null;
    }

    public boolean k(d dVar) {
        if (dVar == null) {
            return false;
        }
        b h5 = dVar.h();
        b bVar = this.f558c;
        if (h5 == bVar) {
            return bVar != b.BASELINE || (dVar.e().S() && e().S());
        }
        switch (a.f563a[bVar.ordinal()]) {
            case 1:
                return (h5 == b.BASELINE || h5 == b.CENTER_X || h5 == b.CENTER_Y) ? false : true;
            case 2:
            case 3:
                boolean z5 = h5 == b.LEFT || h5 == b.RIGHT;
                return dVar.e() instanceof h ? z5 || h5 == b.CENTER_X : z5;
            case 4:
            case 5:
                boolean z6 = h5 == b.TOP || h5 == b.BOTTOM;
                return dVar.e() instanceof h ? z6 || h5 == b.CENTER_Y : z6;
            case 6:
            case 7:
            case 8:
            case 9:
                return false;
            default:
                throw new AssertionError(this.f558c.name());
        }
    }

    public void l() {
        HashSet hashSet;
        d dVar = this.f559d;
        if (dVar != null && (hashSet = dVar.f556a) != null) {
            hashSet.remove(this);
        }
        this.f559d = null;
        this.f560e = 0;
        this.f561f = -1;
    }

    public void m(F.c cVar) {
        F.i iVar = this.f562g;
        if (iVar == null) {
            this.f562g = new F.i(i.a.UNRESTRICTED, null);
        } else {
            iVar.d();
        }
    }

    public void n(int i5) {
        if (j()) {
            this.f561f = i5;
        }
    }

    public String toString() {
        return this.f557b.r() + ":" + this.f558c.toString();
    }
}
