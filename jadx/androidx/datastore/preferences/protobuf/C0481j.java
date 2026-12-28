package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.C;
import androidx.datastore.preferences.protobuf.k0;
import androidx.datastore.preferences.protobuf.l0;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: androidx.datastore.preferences.protobuf.j, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C0481j implements l0 {

    /* renamed from: a, reason: collision with root package name */
    private final AbstractC0480i f6578a;

    /* renamed from: androidx.datastore.preferences.protobuf.j$a */
    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f6579a;

        static {
            int[] iArr = new int[k0.b.values().length];
            f6579a = iArr;
            try {
                iArr[k0.b.f6597j.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6579a[k0.b.f6596i.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6579a[k0.b.f6594g.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6579a[k0.b.f6586X.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f6579a[k0.b.f6589Z.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f6579a[k0.b.f6602x.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f6579a[k0.b.f6595h.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f6579a[k0.b.f6592e.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f6579a[k0.b.f6588Y.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f6579a[k0.b.f6585W0.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f6579a[k0.b.f6593f.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f6579a[k0.b.f6598k.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    private C0481j(AbstractC0480i abstractC0480i) {
        AbstractC0480i abstractC0480i2 = (AbstractC0480i) AbstractC0491u.b(abstractC0480i, "output");
        this.f6578a = abstractC0480i2;
        abstractC0480i2.f6547a = this;
    }

    public static C0481j g(AbstractC0480i abstractC0480i) {
        C0481j c0481j = abstractC0480i.f6547a;
        return c0481j != null ? c0481j : new C0481j(abstractC0480i);
    }

    private void h(int i5, List list, boolean z5) {
        int i6 = 0;
        if (!z5) {
            while (i6 < list.size()) {
                this.f6578a.a0(i5, ((Boolean) list.get(i6)).booleanValue());
                i6++;
            }
            return;
        }
        this.f6578a.M0(i5, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            i7 += AbstractC0480i.d(((Boolean) list.get(i8)).booleanValue());
        }
        this.f6578a.O0(i7);
        while (i6 < list.size()) {
            this.f6578a.b0(((Boolean) list.get(i6)).booleanValue());
            i6++;
        }
    }

    private void i(int i5, boolean z5, Object obj, C.a aVar) {
        this.f6578a.M0(i5, 2);
        this.f6578a.O0(C.b(aVar, Boolean.valueOf(z5), obj));
        C.e(this.f6578a, aVar, Boolean.valueOf(z5), obj);
    }

    private void j(int i5, C.a aVar, Map map) {
        int size = map.size();
        int[] iArr = new int[size];
        Iterator it = map.keySet().iterator();
        int i6 = 0;
        while (it.hasNext()) {
            iArr[i6] = ((Integer) it.next()).intValue();
            i6++;
        }
        Arrays.sort(iArr);
        for (int i7 = 0; i7 < size; i7++) {
            int i8 = iArr[i7];
            Object obj = map.get(Integer.valueOf(i8));
            this.f6578a.M0(i5, 2);
            this.f6578a.O0(C.b(aVar, Integer.valueOf(i8), obj));
            C.e(this.f6578a, aVar, Integer.valueOf(i8), obj);
        }
    }

    private void k(int i5, C.a aVar, Map map) {
        int size = map.size();
        long[] jArr = new long[size];
        Iterator it = map.keySet().iterator();
        int i6 = 0;
        while (it.hasNext()) {
            jArr[i6] = ((Long) it.next()).longValue();
            i6++;
        }
        Arrays.sort(jArr);
        for (int i7 = 0; i7 < size; i7++) {
            long j5 = jArr[i7];
            Object obj = map.get(Long.valueOf(j5));
            this.f6578a.M0(i5, 2);
            this.f6578a.O0(C.b(aVar, Long.valueOf(j5), obj));
            C.e(this.f6578a, aVar, Long.valueOf(j5), obj);
        }
    }

    private void l(int i5, C.a aVar, Map map) {
        switch (a.f6579a[aVar.f6423a.ordinal()]) {
            case 1:
                Object obj = map.get(Boolean.FALSE);
                if (obj != null) {
                    i(i5, false, obj, aVar);
                }
                Object obj2 = map.get(Boolean.TRUE);
                if (obj2 != null) {
                    i(i5, true, obj2, aVar);
                    return;
                }
                return;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                j(i5, aVar, map);
                return;
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                k(i5, aVar, map);
                return;
            case 12:
                m(i5, aVar, map);
                return;
            default:
                throw new IllegalArgumentException("does not support key type: " + aVar.f6423a);
        }
    }

    private void m(int i5, C.a aVar, Map map) {
        int size = map.size();
        String[] strArr = new String[size];
        Iterator it = map.keySet().iterator();
        int i6 = 0;
        while (it.hasNext()) {
            strArr[i6] = (String) it.next();
            i6++;
        }
        Arrays.sort(strArr);
        for (int i7 = 0; i7 < size; i7++) {
            String str = strArr[i7];
            Object obj = map.get(str);
            this.f6578a.M0(i5, 2);
            this.f6578a.O0(C.b(aVar, str, obj));
            C.e(this.f6578a, aVar, str, obj);
        }
    }

    private void n(int i5, List list, boolean z5) {
        int i6 = 0;
        if (!z5) {
            while (i6 < list.size()) {
                this.f6578a.g0(i5, ((Double) list.get(i6)).doubleValue());
                i6++;
            }
            return;
        }
        this.f6578a.M0(i5, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            i7 += AbstractC0480i.i(((Double) list.get(i8)).doubleValue());
        }
        this.f6578a.O0(i7);
        while (i6 < list.size()) {
            this.f6578a.h0(((Double) list.get(i6)).doubleValue());
            i6++;
        }
    }

    private void o(int i5, List list, boolean z5) {
        int i6 = 0;
        if (!z5) {
            while (i6 < list.size()) {
                this.f6578a.i0(i5, ((Integer) list.get(i6)).intValue());
                i6++;
            }
            return;
        }
        this.f6578a.M0(i5, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            i7 += AbstractC0480i.k(((Integer) list.get(i8)).intValue());
        }
        this.f6578a.O0(i7);
        while (i6 < list.size()) {
            this.f6578a.j0(((Integer) list.get(i6)).intValue());
            i6++;
        }
    }

    private void p(int i5, List list, boolean z5) {
        int i6 = 0;
        if (!z5) {
            while (i6 < list.size()) {
                this.f6578a.k0(i5, ((Integer) list.get(i6)).intValue());
                i6++;
            }
            return;
        }
        this.f6578a.M0(i5, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            i7 += AbstractC0480i.m(((Integer) list.get(i8)).intValue());
        }
        this.f6578a.O0(i7);
        while (i6 < list.size()) {
            this.f6578a.l0(((Integer) list.get(i6)).intValue());
            i6++;
        }
    }

    private void q(int i5, List list, boolean z5) {
        int i6 = 0;
        if (!z5) {
            while (i6 < list.size()) {
                this.f6578a.m0(i5, ((Long) list.get(i6)).longValue());
                i6++;
            }
            return;
        }
        this.f6578a.M0(i5, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            i7 += AbstractC0480i.o(((Long) list.get(i8)).longValue());
        }
        this.f6578a.O0(i7);
        while (i6 < list.size()) {
            this.f6578a.n0(((Long) list.get(i6)).longValue());
            i6++;
        }
    }

    private void r(int i5, List list, boolean z5) {
        int i6 = 0;
        if (!z5) {
            while (i6 < list.size()) {
                this.f6578a.o0(i5, ((Float) list.get(i6)).floatValue());
                i6++;
            }
            return;
        }
        this.f6578a.M0(i5, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            i7 += AbstractC0480i.q(((Float) list.get(i8)).floatValue());
        }
        this.f6578a.O0(i7);
        while (i6 < list.size()) {
            this.f6578a.p0(((Float) list.get(i6)).floatValue());
            i6++;
        }
    }

    private void s(int i5, List list, boolean z5) {
        int i6 = 0;
        if (!z5) {
            while (i6 < list.size()) {
                this.f6578a.u0(i5, ((Integer) list.get(i6)).intValue());
                i6++;
            }
            return;
        }
        this.f6578a.M0(i5, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            i7 += AbstractC0480i.v(((Integer) list.get(i8)).intValue());
        }
        this.f6578a.O0(i7);
        while (i6 < list.size()) {
            this.f6578a.v0(((Integer) list.get(i6)).intValue());
            i6++;
        }
    }

    private void t(int i5, List list, boolean z5) {
        int i6 = 0;
        if (!z5) {
            while (i6 < list.size()) {
                this.f6578a.w0(i5, ((Long) list.get(i6)).longValue());
                i6++;
            }
            return;
        }
        this.f6578a.M0(i5, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            i7 += AbstractC0480i.x(((Long) list.get(i8)).longValue());
        }
        this.f6578a.O0(i7);
        while (i6 < list.size()) {
            this.f6578a.x0(((Long) list.get(i6)).longValue());
            i6++;
        }
    }

    private void u(int i5, List list, boolean z5) {
        int i6 = 0;
        if (!z5) {
            while (i6 < list.size()) {
                this.f6578a.C0(i5, ((Integer) list.get(i6)).intValue());
                i6++;
            }
            return;
        }
        this.f6578a.M0(i5, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            i7 += AbstractC0480i.F(((Integer) list.get(i8)).intValue());
        }
        this.f6578a.O0(i7);
        while (i6 < list.size()) {
            this.f6578a.D0(((Integer) list.get(i6)).intValue());
            i6++;
        }
    }

    private void v(int i5, List list, boolean z5) {
        int i6 = 0;
        if (!z5) {
            while (i6 < list.size()) {
                this.f6578a.E0(i5, ((Long) list.get(i6)).longValue());
                i6++;
            }
            return;
        }
        this.f6578a.M0(i5, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            i7 += AbstractC0480i.H(((Long) list.get(i8)).longValue());
        }
        this.f6578a.O0(i7);
        while (i6 < list.size()) {
            this.f6578a.F0(((Long) list.get(i6)).longValue());
            i6++;
        }
    }

    private void x(int i5, List list, boolean z5) {
        int i6 = 0;
        if (!z5) {
            while (i6 < list.size()) {
                this.f6578a.I0(i5, ((Long) list.get(i6)).longValue());
                i6++;
            }
            return;
        }
        this.f6578a.M0(i5, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            i7 += AbstractC0480i.L(((Long) list.get(i8)).longValue());
        }
        this.f6578a.O0(i7);
        while (i6 < list.size()) {
            this.f6578a.J0(((Long) list.get(i6)).longValue());
            i6++;
        }
    }

    private void z(int i5, List list, boolean z5) {
        int i6 = 0;
        if (!z5) {
            while (i6 < list.size()) {
                this.f6578a.P0(i5, ((Long) list.get(i6)).longValue());
                i6++;
            }
            return;
        }
        this.f6578a.M0(i5, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            i7 += AbstractC0480i.S(((Long) list.get(i8)).longValue());
        }
        this.f6578a.O0(i7);
        while (i6 < list.size()) {
            this.f6578a.Q0(((Long) list.get(i6)).longValue());
            i6++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void a(int i5, List list, Y y5) {
        for (int i6 = 0; i6 < list.size(); i6++) {
            d(i5, list.get(i6), y5);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void b(int i5, List list, Y y5) {
        for (int i6 = 0; i6 < list.size(); i6++) {
            f(i5, list.get(i6), y5);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void c(int i5, AbstractC0477f abstractC0477f) {
        this.f6578a.e0(i5, abstractC0477f);
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void d(int i5, Object obj, Y y5) {
        this.f6578a.y0(i5, (J) obj, y5);
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void e(int i5, C.a aVar, Map map) {
        if (this.f6578a.X()) {
            l(i5, aVar, map);
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            this.f6578a.M0(i5, 2);
            this.f6578a.O0(C.b(aVar, entry.getKey(), entry.getValue()));
            C.e(this.f6578a, aVar, entry.getKey(), entry.getValue());
        }
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void f(int i5, Object obj, Y y5) {
        this.f6578a.r0(i5, (J) obj, y5);
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public l0.a fieldOrder() {
        return l0.a.ASCENDING;
    }

    public void w(int i5, List list, boolean z5) {
        int i6 = 0;
        if (!z5) {
            while (i6 < list.size()) {
                this.f6578a.G0(i5, ((Integer) list.get(i6)).intValue());
                i6++;
            }
            return;
        }
        this.f6578a.M0(i5, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            i7 += AbstractC0480i.J(((Integer) list.get(i8)).intValue());
        }
        this.f6578a.O0(i7);
        while (i6 < list.size()) {
            this.f6578a.H0(((Integer) list.get(i6)).intValue());
            i6++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void writeBool(int i5, boolean z5) {
        this.f6578a.a0(i5, z5);
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void writeBoolList(int i5, List list, boolean z5) {
        h(i5, list, z5);
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void writeBytesList(int i5, List list) {
        for (int i6 = 0; i6 < list.size(); i6++) {
            this.f6578a.e0(i5, (AbstractC0477f) list.get(i6));
        }
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void writeDouble(int i5, double d5) {
        this.f6578a.g0(i5, d5);
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void writeDoubleList(int i5, List list, boolean z5) {
        n(i5, list, z5);
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void writeEndGroup(int i5) {
        this.f6578a.M0(i5, 4);
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void writeEnum(int i5, int i6) {
        this.f6578a.i0(i5, i6);
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void writeEnumList(int i5, List list, boolean z5) {
        o(i5, list, z5);
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void writeFixed32(int i5, int i6) {
        this.f6578a.k0(i5, i6);
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void writeFixed32List(int i5, List list, boolean z5) {
        p(i5, list, z5);
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void writeFixed64(int i5, long j5) {
        this.f6578a.m0(i5, j5);
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void writeFixed64List(int i5, List list, boolean z5) {
        q(i5, list, z5);
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void writeFloat(int i5, float f5) {
        this.f6578a.o0(i5, f5);
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void writeFloatList(int i5, List list, boolean z5) {
        r(i5, list, z5);
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void writeInt32(int i5, int i6) {
        this.f6578a.u0(i5, i6);
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void writeInt32List(int i5, List list, boolean z5) {
        s(i5, list, z5);
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void writeInt64(int i5, long j5) {
        this.f6578a.w0(i5, j5);
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void writeInt64List(int i5, List list, boolean z5) {
        t(i5, list, z5);
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public final void writeMessageSetItem(int i5, Object obj) {
        if (obj instanceof AbstractC0477f) {
            this.f6578a.B0(i5, (AbstractC0477f) obj);
        } else {
            this.f6578a.A0(i5, (J) obj);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void writeSFixed32(int i5, int i6) {
        this.f6578a.C0(i5, i6);
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void writeSFixed32List(int i5, List list, boolean z5) {
        u(i5, list, z5);
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void writeSFixed64(int i5, long j5) {
        this.f6578a.E0(i5, j5);
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void writeSFixed64List(int i5, List list, boolean z5) {
        v(i5, list, z5);
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void writeSInt32(int i5, int i6) {
        this.f6578a.G0(i5, i6);
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void writeSInt32List(int i5, List list, boolean z5) {
        w(i5, list, z5);
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void writeSInt64(int i5, long j5) {
        this.f6578a.I0(i5, j5);
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void writeSInt64List(int i5, List list, boolean z5) {
        x(i5, list, z5);
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void writeStartGroup(int i5) {
        this.f6578a.M0(i5, 3);
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void writeString(int i5, String str) {
        this.f6578a.K0(i5, str);
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void writeStringList(int i5, List list) {
        for (int i6 = 0; i6 < list.size(); i6++) {
            this.f6578a.K0(i5, (String) list.get(i6));
        }
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void writeUInt32(int i5, int i6) {
        this.f6578a.N0(i5, i6);
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void writeUInt32List(int i5, List list, boolean z5) {
        y(i5, list, z5);
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void writeUInt64(int i5, long j5) {
        this.f6578a.P0(i5, j5);
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void writeUInt64List(int i5, List list, boolean z5) {
        z(i5, list, z5);
    }

    public void y(int i5, List list, boolean z5) {
        int i6 = 0;
        if (!z5) {
            while (i6 < list.size()) {
                this.f6578a.N0(i5, ((Integer) list.get(i6)).intValue());
                i6++;
            }
            return;
        }
        this.f6578a.M0(i5, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            i7 += AbstractC0480i.Q(((Integer) list.get(i8)).intValue());
        }
        this.f6578a.O0(i7);
        while (i6 < list.size()) {
            this.f6578a.O0(((Integer) list.get(i6)).intValue());
            i6++;
        }
    }
}
