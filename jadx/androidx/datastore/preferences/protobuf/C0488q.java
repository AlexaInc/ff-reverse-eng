package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.k0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: androidx.datastore.preferences.protobuf.q, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C0488q {

    /* renamed from: d, reason: collision with root package name */
    private static final C0488q f6628d = new C0488q(true);

    /* renamed from: a, reason: collision with root package name */
    private final b0 f6629a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f6630b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f6631c;

    /* renamed from: androidx.datastore.preferences.protobuf.q$a */
    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f6632a;

        /* renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f6633b;

        static {
            int[] iArr = new int[k0.b.values().length];
            f6633b = iArr;
            try {
                iArr[k0.b.f6590c.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6633b[k0.b.f6591d.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6633b[k0.b.f6592e.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6633b[k0.b.f6593f.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f6633b[k0.b.f6594g.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f6633b[k0.b.f6595h.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f6633b[k0.b.f6596i.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f6633b[k0.b.f6597j.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f6633b[k0.b.f6599l.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f6633b[k0.b.f6600v.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f6633b[k0.b.f6598k.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f6633b[k0.b.f6601w.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f6633b[k0.b.f6602x.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f6633b[k0.b.f6586X.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f6633b[k0.b.f6588Y.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f6633b[k0.b.f6589Z.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f6633b[k0.b.f6585W0.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f6633b[k0.b.f6603y.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[k0.c.values().length];
            f6632a = iArr2;
            try {
                iArr2[k0.c.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f6632a[k0.c.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f6632a[k0.c.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f6632a[k0.c.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f6632a[k0.c.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f6632a[k0.c.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f6632a[k0.c.BYTE_STRING.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f6632a[k0.c.ENUM.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f6632a[k0.c.MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    /* renamed from: androidx.datastore.preferences.protobuf.q$b */
    public interface b extends Comparable {
        k0.b getLiteType();

        int getNumber();

        boolean isPacked();

        boolean isRepeated();
    }

    private C0488q() {
        this.f6629a = b0.s();
    }

    static int b(k0.b bVar, int i5, Object obj) {
        int O5 = AbstractC0480i.O(i5);
        if (bVar == k0.b.f6599l) {
            O5 *= 2;
        }
        return O5 + c(bVar, obj);
    }

    static int c(k0.b bVar, Object obj) {
        switch (a.f6633b[bVar.ordinal()]) {
            case 1:
                return AbstractC0480i.i(((Double) obj).doubleValue());
            case 2:
                return AbstractC0480i.q(((Float) obj).floatValue());
            case 3:
                return AbstractC0480i.x(((Long) obj).longValue());
            case 4:
                return AbstractC0480i.S(((Long) obj).longValue());
            case 5:
                return AbstractC0480i.v(((Integer) obj).intValue());
            case 6:
                return AbstractC0480i.o(((Long) obj).longValue());
            case 7:
                return AbstractC0480i.m(((Integer) obj).intValue());
            case 8:
                return AbstractC0480i.d(((Boolean) obj).booleanValue());
            case 9:
                return AbstractC0480i.s((J) obj);
            case 10:
                return AbstractC0480i.A((J) obj);
            case 11:
                return obj instanceof AbstractC0477f ? AbstractC0480i.g((AbstractC0477f) obj) : AbstractC0480i.N((String) obj);
            case 12:
                return obj instanceof AbstractC0477f ? AbstractC0480i.g((AbstractC0477f) obj) : AbstractC0480i.e((byte[]) obj);
            case 13:
                return AbstractC0480i.Q(((Integer) obj).intValue());
            case 14:
                return AbstractC0480i.F(((Integer) obj).intValue());
            case 15:
                return AbstractC0480i.H(((Long) obj).longValue());
            case 16:
                return AbstractC0480i.J(((Integer) obj).intValue());
            case 17:
                return AbstractC0480i.L(((Long) obj).longValue());
            case 18:
                return AbstractC0480i.k(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static int d(b bVar, Object obj) {
        k0.b liteType = bVar.getLiteType();
        int number = bVar.getNumber();
        if (!bVar.isRepeated()) {
            return b(liteType, number, obj);
        }
        List list = (List) obj;
        int size = list.size();
        int i5 = 0;
        if (!bVar.isPacked()) {
            int i6 = 0;
            while (i5 < size) {
                i6 += b(liteType, number, list.get(i5));
                i5++;
            }
            return i6;
        }
        if (list.isEmpty()) {
            return 0;
        }
        int i7 = 0;
        while (i5 < size) {
            i7 += c(liteType, list.get(i5));
            i5++;
        }
        return AbstractC0480i.O(number) + i7 + AbstractC0480i.Q(i7);
    }

    private int g(Map.Entry entry) {
        android.support.v4.media.session.b.a(entry.getKey());
        entry.getValue();
        throw null;
    }

    static int i(k0.b bVar, boolean z5) {
        if (z5) {
            return 2;
        }
        return bVar.b();
    }

    private static boolean l(Map.Entry entry) {
        android.support.v4.media.session.b.a(entry.getKey());
        throw null;
    }

    private static boolean m(k0.b bVar, Object obj) {
        AbstractC0491u.a(obj);
        switch (a.f6632a[bVar.a().ordinal()]) {
            case 7:
                if ((obj instanceof AbstractC0477f) || (obj instanceof byte[])) {
                }
                break;
            case 8:
                if (!(obj instanceof Integer)) {
                }
                break;
            case 9:
                if (!(obj instanceof J)) {
                }
                break;
        }
        return false;
    }

    private void q(Map.Entry entry) {
        android.support.v4.media.session.b.a(entry.getKey());
        entry.getValue();
        throw null;
    }

    public static C0488q r() {
        return new C0488q();
    }

    private void t(b bVar, Object obj) {
        if (!m(bVar.getLiteType(), obj)) {
            throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(bVar.getNumber()), bVar.getLiteType().a(), obj.getClass().getName()));
        }
    }

    static void u(AbstractC0480i abstractC0480i, k0.b bVar, int i5, Object obj) {
        if (bVar == k0.b.f6599l) {
            abstractC0480i.q0(i5, (J) obj);
        } else {
            abstractC0480i.M0(i5, i(bVar, false));
            v(abstractC0480i, bVar, obj);
        }
    }

    static void v(AbstractC0480i abstractC0480i, k0.b bVar, Object obj) {
        switch (a.f6633b[bVar.ordinal()]) {
            case 1:
                abstractC0480i.h0(((Double) obj).doubleValue());
                break;
            case 2:
                abstractC0480i.p0(((Float) obj).floatValue());
                break;
            case 3:
                abstractC0480i.x0(((Long) obj).longValue());
                break;
            case 4:
                abstractC0480i.Q0(((Long) obj).longValue());
                break;
            case 5:
                abstractC0480i.v0(((Integer) obj).intValue());
                break;
            case 6:
                abstractC0480i.n0(((Long) obj).longValue());
                break;
            case 7:
                abstractC0480i.l0(((Integer) obj).intValue());
                break;
            case 8:
                abstractC0480i.b0(((Boolean) obj).booleanValue());
                break;
            case 9:
                abstractC0480i.s0((J) obj);
                break;
            case 10:
                abstractC0480i.z0((J) obj);
                break;
            case 11:
                if (!(obj instanceof AbstractC0477f)) {
                    abstractC0480i.L0((String) obj);
                    break;
                } else {
                    abstractC0480i.f0((AbstractC0477f) obj);
                    break;
                }
            case 12:
                if (!(obj instanceof AbstractC0477f)) {
                    abstractC0480i.c0((byte[]) obj);
                    break;
                } else {
                    abstractC0480i.f0((AbstractC0477f) obj);
                    break;
                }
            case 13:
                abstractC0480i.O0(((Integer) obj).intValue());
                break;
            case 14:
                abstractC0480i.D0(((Integer) obj).intValue());
                break;
            case 15:
                abstractC0480i.F0(((Long) obj).longValue());
                break;
            case 16:
                abstractC0480i.H0(((Integer) obj).intValue());
                break;
            case 17:
                abstractC0480i.J0(((Long) obj).longValue());
                break;
            case 18:
                abstractC0480i.j0(((Integer) obj).intValue());
                break;
        }
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public C0488q clone() {
        C0488q r5 = r();
        int m5 = this.f6629a.m();
        for (int i5 = 0; i5 < m5; i5++) {
            Map.Entry l5 = this.f6629a.l(i5);
            android.support.v4.media.session.b.a(l5.getKey());
            r5.s(null, l5.getValue());
        }
        for (Map.Entry entry : this.f6629a.o()) {
            android.support.v4.media.session.b.a(entry.getKey());
            r5.s(null, entry.getValue());
        }
        r5.f6631c = this.f6631c;
        return r5;
    }

    Iterator e() {
        return j() ? Collections.emptyIterator() : this.f6631c ? new C0494x(this.f6629a.j().iterator()) : this.f6629a.j().iterator();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0488q) {
            return this.f6629a.equals(((C0488q) obj).f6629a);
        }
        return false;
    }

    public int f() {
        int m5 = this.f6629a.m();
        int i5 = 0;
        for (int i6 = 0; i6 < m5; i6++) {
            i5 += g(this.f6629a.l(i6));
        }
        Iterator it = this.f6629a.o().iterator();
        while (it.hasNext()) {
            i5 += g((Map.Entry) it.next());
        }
        return i5;
    }

    public int h() {
        int m5 = this.f6629a.m();
        int i5 = 0;
        for (int i6 = 0; i6 < m5; i6++) {
            Map.Entry l5 = this.f6629a.l(i6);
            android.support.v4.media.session.b.a(l5.getKey());
            i5 += d(null, l5.getValue());
        }
        for (Map.Entry entry : this.f6629a.o()) {
            android.support.v4.media.session.b.a(entry.getKey());
            i5 += d(null, entry.getValue());
        }
        return i5;
    }

    public int hashCode() {
        return this.f6629a.hashCode();
    }

    boolean j() {
        return this.f6629a.isEmpty();
    }

    public boolean k() {
        int m5 = this.f6629a.m();
        for (int i5 = 0; i5 < m5; i5++) {
            if (!l(this.f6629a.l(i5))) {
                return false;
            }
        }
        Iterator it = this.f6629a.o().iterator();
        while (it.hasNext()) {
            if (!l((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    public Iterator n() {
        return j() ? Collections.emptyIterator() : this.f6631c ? new C0494x(this.f6629a.entrySet().iterator()) : this.f6629a.entrySet().iterator();
    }

    public void o() {
        if (this.f6630b) {
            return;
        }
        int m5 = this.f6629a.m();
        for (int i5 = 0; i5 < m5; i5++) {
            Map.Entry l5 = this.f6629a.l(i5);
            if (l5.getValue() instanceof AbstractC0490t) {
                ((AbstractC0490t) l5.getValue()).z();
            }
        }
        this.f6629a.r();
        this.f6630b = true;
    }

    public void p(C0488q c0488q) {
        int m5 = c0488q.f6629a.m();
        for (int i5 = 0; i5 < m5; i5++) {
            q(c0488q.f6629a.l(i5));
        }
        Iterator it = c0488q.f6629a.o().iterator();
        while (it.hasNext()) {
            q((Map.Entry) it.next());
        }
    }

    public void s(b bVar, Object obj) {
        if (!bVar.isRepeated()) {
            t(bVar, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            int size = arrayList.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj2 = arrayList.get(i5);
                i5++;
                t(bVar, obj2);
            }
            obj = arrayList;
        }
        this.f6629a.t(bVar, obj);
    }

    private C0488q(boolean z5) {
        this(b0.s());
        o();
    }

    private C0488q(b0 b0Var) {
        this.f6629a = b0Var;
        o();
    }
}
