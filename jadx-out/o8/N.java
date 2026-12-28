package o8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class N extends kotlin.collections.AbstractC2695d implements java.util.RandomAccess {

    /* renamed from: d, reason: collision with root package name */
    public static final o8.N.a f29898d = new o8.N.a(null);

    /* renamed from: b, reason: collision with root package name */
    private final o8.C3068h[] f29899b;

    /* renamed from: c, reason: collision with root package name */
    private final int[] f29900c;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final void a(long j9, o8.C3065e c3065e, int i9, java.util.List list, int i10, int i11, java.util.List list2) {
            int i12;
            int i13;
            int i14;
            long j10;
            int i15 = i9;
            if (i10 >= i11) {
                throw new java.lang.IllegalArgumentException("Failed requirement.");
            }
            for (int i16 = i10; i16 < i11; i16++) {
                if (((o8.C3068h) list.get(i16)).D() < i15) {
                    throw new java.lang.IllegalArgumentException("Failed requirement.");
                }
            }
            o8.C3068h c3068h = (o8.C3068h) list.get(i10);
            o8.C3068h c3068h2 = (o8.C3068h) list.get(i11 - 1);
            if (i15 == c3068h.D()) {
                int intValue = ((java.lang.Number) list2.get(i10)).intValue();
                int i17 = i10 + 1;
                o8.C3068h c3068h3 = (o8.C3068h) list.get(i17);
                i12 = i17;
                i13 = intValue;
                c3068h = c3068h3;
            } else {
                i12 = i10;
                i13 = -1;
            }
            if (c3068h.e(i15) == c3068h2.e(i15)) {
                int min = java.lang.Math.min(c3068h.D(), c3068h2.D());
                int i18 = 0;
                for (int i19 = i15; i19 < min && c3068h.e(i19) == c3068h2.e(i19); i19++) {
                    i18++;
                }
                long c9 = j9 + c(c3065e) + 2 + i18 + 1;
                c3065e.U(-i18);
                c3065e.U(i13);
                int i20 = i15 + i18;
                while (i15 < i20) {
                    c3065e.U(c3068h.e(i15) & 255);
                    i15++;
                }
                if (i12 + 1 == i11) {
                    if (i20 != ((o8.C3068h) list.get(i12)).D()) {
                        throw new java.lang.IllegalStateException("Check failed.");
                    }
                    c3065e.U(((java.lang.Number) list2.get(i12)).intValue());
                    return;
                } else {
                    o8.C3065e c3065e2 = new o8.C3065e();
                    c3065e.U(((int) (c(c3065e2) + c9)) * (-1));
                    a(c9, c3065e2, i20, list, i12, i11, list2);
                    c3065e.j2(c3065e2);
                    return;
                }
            }
            int i21 = 1;
            for (int i22 = i12 + 1; i22 < i11; i22++) {
                if (((o8.C3068h) list.get(i22 - 1)).e(i15) != ((o8.C3068h) list.get(i22)).e(i15)) {
                    i21++;
                }
            }
            long c10 = j9 + c(c3065e) + 2 + (i21 * 2);
            c3065e.U(i21);
            c3065e.U(i13);
            for (int i23 = i12; i23 < i11; i23++) {
                byte e9 = ((o8.C3068h) list.get(i23)).e(i15);
                if (i23 == i12 || e9 != ((o8.C3068h) list.get(i23 - 1)).e(i15)) {
                    c3065e.U(e9 & 255);
                }
            }
            o8.C3065e c3065e3 = new o8.C3065e();
            while (i12 < i11) {
                byte e10 = ((o8.C3068h) list.get(i12)).e(i15);
                int i24 = i12 + 1;
                int i25 = i24;
                while (true) {
                    if (i25 >= i11) {
                        i14 = i11;
                        break;
                    } else {
                        if (e10 != ((o8.C3068h) list.get(i25)).e(i15)) {
                            i14 = i25;
                            break;
                        }
                        i25++;
                    }
                }
                if (i24 == i14 && i15 + 1 == ((o8.C3068h) list.get(i12)).D()) {
                    c3065e.U(((java.lang.Number) list2.get(i12)).intValue());
                    j10 = c10;
                } else {
                    c3065e.U(((int) (c(c3065e3) + c10)) * (-1));
                    j10 = c10;
                    a(j10, c3065e3, i15 + 1, list, i12, i14, list2);
                }
                c10 = j10;
                i12 = i14;
            }
            c3065e.j2(c3065e3);
        }

        static /* synthetic */ void b(o8.N.a aVar, long j9, o8.C3065e c3065e, int i9, java.util.List list, int i10, int i11, java.util.List list2, int i12, java.lang.Object obj) {
            if ((i12 & 1) != 0) {
                j9 = 0;
            }
            aVar.a(j9, c3065e, (i12 & 4) != 0 ? 0 : i9, list, (i12 & 16) != 0 ? 0 : i10, (i12 & 32) != 0 ? list.size() : i11, list2);
        }

        private final long c(o8.C3065e c3065e) {
            return c3065e.O() / 4;
        }

        /* JADX WARN: Code restructure failed: missing block: B:38:0x00d6, code lost:
        
            continue;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final o8.N d(o8.C3068h... r17) {
            /*
                Method dump skipped, instructions count: 286
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: o8.N.a.d(o8.h[]):o8.N");
        }

        private a() {
        }
    }

    public /* synthetic */ N(o8.C3068h[] c3068hArr, int[] iArr, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(c3068hArr, iArr);
    }

    @Override // kotlin.collections.AbstractC2693b
    public int c() {
        return this.f29899b.length;
    }

    @Override // kotlin.collections.AbstractC2693b, java.util.Collection
    public final /* bridge */ boolean contains(java.lang.Object obj) {
        if (obj instanceof o8.C3068h) {
            return e((o8.C3068h) obj);
        }
        return false;
    }

    public /* bridge */ boolean e(o8.C3068h c3068h) {
        return super.contains(c3068h);
    }

    @Override // kotlin.collections.AbstractC2695d, java.util.List
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public o8.C3068h get(int i9) {
        return this.f29899b[i9];
    }

    public final o8.C3068h[] g() {
        return this.f29899b;
    }

    public final int[] h() {
        return this.f29900c;
    }

    @Override // kotlin.collections.AbstractC2695d, java.util.List
    public final /* bridge */ int indexOf(java.lang.Object obj) {
        if (obj instanceof o8.C3068h) {
            return j((o8.C3068h) obj);
        }
        return -1;
    }

    public /* bridge */ int j(o8.C3068h c3068h) {
        return super.indexOf(c3068h);
    }

    public /* bridge */ int k(o8.C3068h c3068h) {
        return super.lastIndexOf(c3068h);
    }

    @Override // kotlin.collections.AbstractC2695d, java.util.List
    public final /* bridge */ int lastIndexOf(java.lang.Object obj) {
        if (obj instanceof o8.C3068h) {
            return k((o8.C3068h) obj);
        }
        return -1;
    }

    private N(o8.C3068h[] c3068hArr, int[] iArr) {
        this.f29899b = c3068hArr;
        this.f29900c = iArr;
    }
}
