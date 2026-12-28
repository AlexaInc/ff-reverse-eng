package Y0;

import P0.AbstractC0284e;
import P0.AbstractC0299u;
import P0.C0283d;
import P0.EnumC0280a;
import P0.L;
import com.appff.haptic.base.Utils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import v.InterfaceC2419a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class w {

    /* renamed from: A, reason: collision with root package name */
    public static final InterfaceC2419a f3455A;

    /* renamed from: y, reason: collision with root package name */
    public static final a f3456y = new a(null);

    /* renamed from: z, reason: collision with root package name */
    private static final String f3457z;

    /* renamed from: a, reason: collision with root package name */
    public final String f3458a;

    /* renamed from: b, reason: collision with root package name */
    public L f3459b;

    /* renamed from: c, reason: collision with root package name */
    public String f3460c;

    /* renamed from: d, reason: collision with root package name */
    public String f3461d;

    /* renamed from: e, reason: collision with root package name */
    public androidx.work.b f3462e;

    /* renamed from: f, reason: collision with root package name */
    public androidx.work.b f3463f;

    /* renamed from: g, reason: collision with root package name */
    public long f3464g;

    /* renamed from: h, reason: collision with root package name */
    public long f3465h;

    /* renamed from: i, reason: collision with root package name */
    public long f3466i;

    /* renamed from: j, reason: collision with root package name */
    public C0283d f3467j;

    /* renamed from: k, reason: collision with root package name */
    public int f3468k;

    /* renamed from: l, reason: collision with root package name */
    public EnumC0280a f3469l;

    /* renamed from: m, reason: collision with root package name */
    public long f3470m;

    /* renamed from: n, reason: collision with root package name */
    public long f3471n;

    /* renamed from: o, reason: collision with root package name */
    public long f3472o;

    /* renamed from: p, reason: collision with root package name */
    public long f3473p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f3474q;

    /* renamed from: r, reason: collision with root package name */
    public P0.D f3475r;

    /* renamed from: s, reason: collision with root package name */
    private int f3476s;

    /* renamed from: t, reason: collision with root package name */
    private final int f3477t;

    /* renamed from: u, reason: collision with root package name */
    private long f3478u;

    /* renamed from: v, reason: collision with root package name */
    private int f3479v;

    /* renamed from: w, reason: collision with root package name */
    private final int f3480w;

    /* renamed from: x, reason: collision with root package name */
    private String f3481x;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final long a(boolean z5, int i5, EnumC0280a enumC0280a, long j5, long j6, int i6, boolean z6, long j7, long j8, long j9, long j10) {
            Intrinsics.checkNotNullParameter(enumC0280a, "backoffPolicy");
            if (j10 != Long.MAX_VALUE && z6) {
                return i6 == 0 ? j10 : kotlin.ranges.d.c(j10, 900000 + j6);
            }
            if (z5) {
                return kotlin.ranges.d.e(enumC0280a == EnumC0280a.LINEAR ? j5 * i5 : (long) Math.scalb(j5, i5 - 1), 18000000L) + j6;
            }
            if (z6) {
                long j11 = i6 == 0 ? j6 + j7 : j6 + j9;
                return (j8 == j9 || i6 != 0) ? j11 : j11 + (j9 - j8);
            }
            if (j6 == -1) {
                return Long.MAX_VALUE;
            }
            return j6 + j7;
        }

        private a() {
        }
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public String f3482a;

        /* renamed from: b, reason: collision with root package name */
        public L f3483b;

        public b(String str, L l5) {
            Intrinsics.checkNotNullParameter(str, "id");
            Intrinsics.checkNotNullParameter(l5, "state");
            this.f3482a = str;
            this.f3483b = l5;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.a(this.f3482a, bVar.f3482a) && this.f3483b == bVar.f3483b;
        }

        public int hashCode() {
            return (this.f3482a.hashCode() * 31) + this.f3483b.hashCode();
        }

        public String toString() {
            return "IdAndState(id=" + this.f3482a + ", state=" + this.f3483b + ')';
        }
    }

    static {
        String i5 = AbstractC0299u.i("WorkSpec");
        Intrinsics.checkNotNullExpressionValue(i5, "tagWithPrefix(\"WorkSpec\")");
        f3457z = i5;
        f3455A = new InterfaceC2419a() { // from class: Y0.v
            @Override // v.InterfaceC2419a
            public final Object apply(Object obj) {
                List b5;
                b5 = w.b((List) obj);
                return b5;
            }
        };
    }

    public w(String str, L l5, String str2, String str3, androidx.work.b bVar, androidx.work.b bVar2, long j5, long j6, long j7, C0283d c0283d, int i5, EnumC0280a enumC0280a, long j8, long j9, long j10, long j11, boolean z5, P0.D d5, int i6, int i7, long j12, int i8, int i9, String str4) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(l5, "state");
        Intrinsics.checkNotNullParameter(str2, "workerClassName");
        Intrinsics.checkNotNullParameter(str3, "inputMergerClassName");
        Intrinsics.checkNotNullParameter(bVar, "input");
        Intrinsics.checkNotNullParameter(bVar2, "output");
        Intrinsics.checkNotNullParameter(c0283d, "constraints");
        Intrinsics.checkNotNullParameter(enumC0280a, "backoffPolicy");
        Intrinsics.checkNotNullParameter(d5, "outOfQuotaPolicy");
        this.f3458a = str;
        this.f3459b = l5;
        this.f3460c = str2;
        this.f3461d = str3;
        this.f3462e = bVar;
        this.f3463f = bVar2;
        this.f3464g = j5;
        this.f3465h = j6;
        this.f3466i = j7;
        this.f3467j = c0283d;
        this.f3468k = i5;
        this.f3469l = enumC0280a;
        this.f3470m = j8;
        this.f3471n = j9;
        this.f3472o = j10;
        this.f3473p = j11;
        this.f3474q = z5;
        this.f3475r = d5;
        this.f3476s = i6;
        this.f3477t = i7;
        this.f3478u = j12;
        this.f3479v = i8;
        this.f3480w = i9;
        this.f3481x = str4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List b(List list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt.v(list, 10));
        Iterator it = list.iterator();
        if (!it.hasNext()) {
            return arrayList;
        }
        android.support.v4.media.session.b.a(it.next());
        throw null;
    }

    public static /* synthetic */ w e(w wVar, String str, L l5, String str2, String str3, androidx.work.b bVar, androidx.work.b bVar2, long j5, long j6, long j7, C0283d c0283d, int i5, EnumC0280a enumC0280a, long j8, long j9, long j10, long j11, boolean z5, P0.D d5, int i6, int i7, long j12, int i8, int i9, String str4, int i10, Object obj) {
        String str5;
        int i11;
        EnumC0280a enumC0280a2;
        long j13;
        long j14;
        long j15;
        long j16;
        P0.D d6;
        int i12;
        int i13;
        long j17;
        L l6;
        int i14;
        boolean z6;
        String str6;
        String str7;
        androidx.work.b bVar3;
        androidx.work.b bVar4;
        long j18;
        long j19;
        long j20;
        C0283d c0283d2;
        int i15;
        String str8 = (i10 & 1) != 0 ? wVar.f3458a : str;
        L l7 = (i10 & 2) != 0 ? wVar.f3459b : l5;
        String str9 = (i10 & 4) != 0 ? wVar.f3460c : str2;
        String str10 = (i10 & 8) != 0 ? wVar.f3461d : str3;
        androidx.work.b bVar5 = (i10 & 16) != 0 ? wVar.f3462e : bVar;
        androidx.work.b bVar6 = (i10 & 32) != 0 ? wVar.f3463f : bVar2;
        long j21 = (i10 & 64) != 0 ? wVar.f3464g : j5;
        long j22 = (i10 & 128) != 0 ? wVar.f3465h : j6;
        long j23 = (i10 & 256) != 0 ? wVar.f3466i : j7;
        C0283d c0283d3 = (i10 & 512) != 0 ? wVar.f3467j : c0283d;
        int i16 = (i10 & 1024) != 0 ? wVar.f3468k : i5;
        String str11 = str8;
        EnumC0280a enumC0280a3 = (i10 & 2048) != 0 ? wVar.f3469l : enumC0280a;
        L l8 = l7;
        long j24 = (i10 & Utils.CONTINUOUS_EVENT) != 0 ? wVar.f3470m : j8;
        long j25 = (i10 & 8192) != 0 ? wVar.f3471n : j9;
        long j26 = (i10 & 16384) != 0 ? wVar.f3472o : j10;
        long j27 = (i10 & 32768) != 0 ? wVar.f3473p : j11;
        boolean z7 = (i10 & 65536) != 0 ? wVar.f3474q : z5;
        long j28 = j27;
        P0.D d7 = (i10 & 131072) != 0 ? wVar.f3475r : d5;
        int i17 = (i10 & 262144) != 0 ? wVar.f3476s : i6;
        P0.D d8 = d7;
        int i18 = (i10 & 524288) != 0 ? wVar.f3477t : i7;
        int i19 = i17;
        long j29 = (i10 & 1048576) != 0 ? wVar.f3478u : j12;
        int i20 = (i10 & 2097152) != 0 ? wVar.f3479v : i8;
        int i21 = (i10 & 4194304) != 0 ? wVar.f3480w : i9;
        if ((i10 & 8388608) != 0) {
            i11 = i20;
            str5 = wVar.f3481x;
            j13 = j24;
            j14 = j25;
            j15 = j26;
            j16 = j28;
            d6 = d8;
            i12 = i19;
            i13 = i18;
            j17 = j29;
            l6 = l8;
            i14 = i21;
            z6 = z7;
            str6 = str9;
            str7 = str10;
            bVar3 = bVar5;
            bVar4 = bVar6;
            j18 = j21;
            j19 = j22;
            j20 = j23;
            c0283d2 = c0283d3;
            i15 = i16;
            enumC0280a2 = enumC0280a3;
        } else {
            str5 = str4;
            i11 = i20;
            enumC0280a2 = enumC0280a3;
            j13 = j24;
            j14 = j25;
            j15 = j26;
            j16 = j28;
            d6 = d8;
            i12 = i19;
            i13 = i18;
            j17 = j29;
            l6 = l8;
            i14 = i21;
            z6 = z7;
            str6 = str9;
            str7 = str10;
            bVar3 = bVar5;
            bVar4 = bVar6;
            j18 = j21;
            j19 = j22;
            j20 = j23;
            c0283d2 = c0283d3;
            i15 = i16;
        }
        return wVar.d(str11, l6, str6, str7, bVar3, bVar4, j18, j19, j20, c0283d2, i15, enumC0280a2, j13, j14, j15, j16, z6, d6, i12, i13, j17, i11, i14, str5);
    }

    public final long c() {
        return f3456y.a(m(), this.f3468k, this.f3469l, this.f3470m, this.f3471n, this.f3476s, n(), this.f3464g, this.f3466i, this.f3465h, this.f3478u);
    }

    public final w d(String str, L l5, String str2, String str3, androidx.work.b bVar, androidx.work.b bVar2, long j5, long j6, long j7, C0283d c0283d, int i5, EnumC0280a enumC0280a, long j8, long j9, long j10, long j11, boolean z5, P0.D d5, int i6, int i7, long j12, int i8, int i9, String str4) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(l5, "state");
        Intrinsics.checkNotNullParameter(str2, "workerClassName");
        Intrinsics.checkNotNullParameter(str3, "inputMergerClassName");
        Intrinsics.checkNotNullParameter(bVar, "input");
        Intrinsics.checkNotNullParameter(bVar2, "output");
        Intrinsics.checkNotNullParameter(c0283d, "constraints");
        Intrinsics.checkNotNullParameter(enumC0280a, "backoffPolicy");
        Intrinsics.checkNotNullParameter(d5, "outOfQuotaPolicy");
        return new w(str, l5, str2, str3, bVar, bVar2, j5, j6, j7, c0283d, i5, enumC0280a, j8, j9, j10, j11, z5, d5, i6, i7, j12, i8, i9, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return Intrinsics.a(this.f3458a, wVar.f3458a) && this.f3459b == wVar.f3459b && Intrinsics.a(this.f3460c, wVar.f3460c) && Intrinsics.a(this.f3461d, wVar.f3461d) && Intrinsics.a(this.f3462e, wVar.f3462e) && Intrinsics.a(this.f3463f, wVar.f3463f) && this.f3464g == wVar.f3464g && this.f3465h == wVar.f3465h && this.f3466i == wVar.f3466i && Intrinsics.a(this.f3467j, wVar.f3467j) && this.f3468k == wVar.f3468k && this.f3469l == wVar.f3469l && this.f3470m == wVar.f3470m && this.f3471n == wVar.f3471n && this.f3472o == wVar.f3472o && this.f3473p == wVar.f3473p && this.f3474q == wVar.f3474q && this.f3475r == wVar.f3475r && this.f3476s == wVar.f3476s && this.f3477t == wVar.f3477t && this.f3478u == wVar.f3478u && this.f3479v == wVar.f3479v && this.f3480w == wVar.f3480w && Intrinsics.a(this.f3481x, wVar.f3481x);
    }

    public final int f() {
        return this.f3477t;
    }

    public final long g() {
        return this.f3478u;
    }

    public final int h() {
        return this.f3479v;
    }

    public int hashCode() {
        int hashCode = ((((((((((((((((((((((((((((((((((((((((((((this.f3458a.hashCode() * 31) + this.f3459b.hashCode()) * 31) + this.f3460c.hashCode()) * 31) + this.f3461d.hashCode()) * 31) + this.f3462e.hashCode()) * 31) + this.f3463f.hashCode()) * 31) + u.a(this.f3464g)) * 31) + u.a(this.f3465h)) * 31) + u.a(this.f3466i)) * 31) + this.f3467j.hashCode()) * 31) + this.f3468k) * 31) + this.f3469l.hashCode()) * 31) + u.a(this.f3470m)) * 31) + u.a(this.f3471n)) * 31) + u.a(this.f3472o)) * 31) + u.a(this.f3473p)) * 31) + AbstractC0284e.a(this.f3474q)) * 31) + this.f3475r.hashCode()) * 31) + this.f3476s) * 31) + this.f3477t) * 31) + u.a(this.f3478u)) * 31) + this.f3479v) * 31) + this.f3480w) * 31;
        String str = this.f3481x;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public final int i() {
        return this.f3476s;
    }

    public final int j() {
        return this.f3480w;
    }

    public final String k() {
        return this.f3481x;
    }

    public final boolean l() {
        return !Intrinsics.a(C0283d.f1848k, this.f3467j);
    }

    public final boolean m() {
        return this.f3459b == L.ENQUEUED && this.f3468k > 0;
    }

    public final boolean n() {
        return this.f3465h != 0;
    }

    public final void o(String str) {
        this.f3481x = str;
    }

    public String toString() {
        return "{WorkSpec: " + this.f3458a + '}';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ w(java.lang.String r36, P0.L r37, java.lang.String r38, java.lang.String r39, androidx.work.b r40, androidx.work.b r41, long r42, long r44, long r46, P0.C0283d r48, int r49, P0.EnumC0280a r50, long r51, long r53, long r55, long r57, boolean r59, P0.D r60, int r61, int r62, long r63, int r65, int r66, java.lang.String r67, int r68, kotlin.jvm.internal.DefaultConstructorMarker r69) {
        /*
            Method dump skipped, instructions count: 251
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y0.w.<init>(java.lang.String, P0.L, java.lang.String, java.lang.String, androidx.work.b, androidx.work.b, long, long, long, P0.d, int, P0.a, long, long, long, long, boolean, P0.D, int, int, long, int, int, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public w(String str, String str2) {
        this(str, null, str2, null, null, null, 0L, 0L, 0L, null, 0, null, 0L, 0L, 0L, 0L, false, null, 0, 0, 0L, 0, 0, null, 16777210, null);
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "workerClassName_");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public w(String str, w wVar) {
        this(str, wVar.f3459b, wVar.f3460c, wVar.f3461d, new androidx.work.b(wVar.f3462e), new androidx.work.b(wVar.f3463f), wVar.f3464g, wVar.f3465h, wVar.f3466i, new C0283d(wVar.f3467j), wVar.f3468k, wVar.f3469l, wVar.f3470m, wVar.f3471n, wVar.f3472o, wVar.f3473p, wVar.f3474q, wVar.f3475r, wVar.f3476s, 0, wVar.f3478u, wVar.f3479v, wVar.f3480w, wVar.f3481x, 524288, null);
        Intrinsics.checkNotNullParameter(str, "newId");
        Intrinsics.checkNotNullParameter(wVar, "other");
    }
}
