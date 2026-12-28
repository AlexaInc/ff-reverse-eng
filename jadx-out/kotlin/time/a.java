package kotlin.time;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class a implements java.lang.Comparable {

    /* renamed from: b, reason: collision with root package name */
    @org.jetbrains.annotations.NotNull
    public static final kotlin.time.a.C0346a f27453b = new kotlin.time.a.C0346a(null);

    /* renamed from: c, reason: collision with root package name */
    private static final long f27454c = f(0);

    /* renamed from: d, reason: collision with root package name */
    private static final long f27455d;

    /* renamed from: e, reason: collision with root package name */
    private static final long f27456e;

    /* renamed from: a, reason: collision with root package name */
    private final long f27457a;

    /* renamed from: kotlin.time.a$a, reason: collision with other inner class name */
    public static final class C0346a {
        public /* synthetic */ C0346a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0346a() {
        }
    }

    static {
        long i9;
        long i10;
        i9 = kotlin.time.b.i(4611686018427387903L);
        f27455d = i9;
        i10 = kotlin.time.b.i(-4611686018427387903L);
        f27456e = i10;
    }

    private /* synthetic */ a(long j9) {
        this.f27457a = j9;
    }

    private static final boolean A(long j9) {
        return (((int) j9) & 1) == 0;
    }

    public static final boolean B(long j9) {
        return j9 == f27455d || j9 == f27456e;
    }

    public static final boolean C(long j9) {
        return j9 < 0;
    }

    public static final boolean D(long j9) {
        return j9 > 0;
    }

    public static final long E(long j9, long j10) {
        long j11;
        long l9;
        if (B(j9)) {
            if (y(j10) || (j10 ^ j9) >= 0) {
                return j9;
            }
            throw new java.lang.IllegalArgumentException("Summing infinite durations of different signs yields an undefined result.");
        }
        if (B(j10)) {
            return j10;
        }
        if ((((int) j9) & 1) != (((int) j10) & 1)) {
            return z(j9) ? a(j9, w(j9), w(j10)) : a(j9, w(j10), w(j9));
        }
        long w9 = w(j9) + w(j10);
        if (A(j9)) {
            l9 = kotlin.time.b.l(w9);
            return l9;
        }
        j11 = kotlin.time.b.j(w9);
        return j11;
    }

    public static final long F(long j9, N7.b unit) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(unit, "unit");
        if (j9 == f27455d) {
            return Long.MAX_VALUE;
        }
        if (j9 == f27456e) {
            return Long.MIN_VALUE;
        }
        return kotlin.time.c.a(w(j9), v(j9), unit);
    }

    public static java.lang.String G(long j9) {
        if (j9 == 0) {
            return "0s";
        }
        if (j9 == f27455d) {
            return "Infinity";
        }
        if (j9 == f27456e) {
            return "-Infinity";
        }
        boolean C9 = C(j9);
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        if (C9) {
            sb.append('-');
        }
        long h9 = h(j9);
        long k9 = k(h9);
        int j10 = j(h9);
        int s9 = s(h9);
        int u9 = u(h9);
        int t9 = t(h9);
        int i9 = 0;
        boolean z9 = k9 != 0;
        boolean z10 = j10 != 0;
        boolean z11 = s9 != 0;
        boolean z12 = (u9 == 0 && t9 == 0) ? false : true;
        if (z9) {
            sb.append(k9);
            sb.append('d');
            i9 = 1;
        }
        if (z10 || (z9 && (z11 || z12))) {
            int i10 = i9 + 1;
            if (i9 > 0) {
                sb.append(' ');
            }
            sb.append(j10);
            sb.append('h');
            i9 = i10;
        }
        if (z11 || (z12 && (z10 || z9))) {
            int i11 = i9 + 1;
            if (i9 > 0) {
                sb.append(' ');
            }
            sb.append(s9);
            sb.append('m');
            i9 = i11;
        }
        if (z12) {
            int i12 = i9 + 1;
            if (i9 > 0) {
                sb.append(' ');
            }
            if (u9 != 0 || z9 || z10 || z11) {
                b(j9, sb, u9, t9, 9, "s", false);
            } else if (t9 >= 1000000) {
                b(j9, sb, t9 / 1000000, t9 % 1000000, 6, "ms", false);
            } else if (t9 >= 1000) {
                b(j9, sb, t9 / com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF, t9 % com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF, 3, com.beetalk.sdk.networking.model.LocaleRegion.US, false);
            } else {
                sb.append(t9);
                sb.append("ns");
            }
            i9 = i12;
        }
        if (C9 && i9 > 1) {
            sb.insert(1, '(').append(')');
        }
        return sb.toString();
    }

    public static final long H(long j9) {
        long h9;
        h9 = kotlin.time.b.h(-w(j9), ((int) j9) & 1);
        return h9;
    }

    private static final long a(long j9, long j10, long j11) {
        long n9;
        long i9;
        long m9;
        long m10;
        long k9;
        n9 = kotlin.time.b.n(j11);
        long j12 = j10 + n9;
        if (-4611686018426L > j12 || j12 >= 4611686018427L) {
            i9 = kotlin.time.b.i(kotlin.ranges.d.g(j12, -4611686018427387903L, 4611686018427387903L));
            return i9;
        }
        m9 = kotlin.time.b.m(n9);
        long j13 = j11 - m9;
        m10 = kotlin.time.b.m(j12);
        k9 = kotlin.time.b.k(m10 + j13);
        return k9;
    }

    private static final void b(long j9, java.lang.StringBuilder sb, int i9, int i10, int i11, java.lang.String str, boolean z9) {
        sb.append(i9);
        if (i10 != 0) {
            sb.append(io.jsonwebtoken.JwtParser.SEPARATOR_CHAR);
            java.lang.String k02 = kotlin.text.StringsKt.k0(java.lang.String.valueOf(i10), i11, '0');
            int i12 = -1;
            int length = k02.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i13 = length - 1;
                    if (k02.charAt(length) != '0') {
                        i12 = length;
                        break;
                    } else if (i13 < 0) {
                        break;
                    } else {
                        length = i13;
                    }
                }
            }
            int i14 = i12 + 1;
            if (z9 || i14 >= 3) {
                sb.append((java.lang.CharSequence) k02, 0, ((i12 + 3) / 3) * 3);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
            } else {
                sb.append((java.lang.CharSequence) k02, 0, i14);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
            }
        }
        sb.append(str);
    }

    public static final /* synthetic */ kotlin.time.a c(long j9) {
        return new kotlin.time.a(j9);
    }

    public static int e(long j9, long j10) {
        long j11 = j9 ^ j10;
        if (j11 < 0 || (((int) j11) & 1) == 0) {
            return kotlin.jvm.internal.Intrinsics.g(j9, j10);
        }
        int i9 = (((int) j9) & 1) - (((int) j10) & 1);
        return C(j9) ? -i9 : i9;
    }

    public static long f(long j9) {
        if (!N7.a.a()) {
            return j9;
        }
        if (A(j9)) {
            long w9 = w(j9);
            if (-4611686018426999999L <= w9 && w9 < 4611686018427000000L) {
                return j9;
            }
            throw new java.lang.AssertionError(w(j9) + " ns is out of nanoseconds range");
        }
        long w10 = w(j9);
        if (-4611686018427387903L > w10 || w10 >= 4611686018427387904L) {
            throw new java.lang.AssertionError(w(j9) + " ms is out of milliseconds range");
        }
        long w11 = w(j9);
        if (-4611686018426L > w11) {
            return j9;
        }
        if (w11 >= 4611686018427L) {
            return j9;
        }
        throw new java.lang.AssertionError(w(j9) + " ms is denormalized");
    }

    public static boolean g(long j9, java.lang.Object obj) {
        return (obj instanceof kotlin.time.a) && j9 == ((kotlin.time.a) obj).I();
    }

    public static final long h(long j9) {
        return C(j9) ? H(j9) : j9;
    }

    public static final int j(long j9) {
        if (B(j9)) {
            return 0;
        }
        return (int) (l(j9) % 24);
    }

    public static final long k(long j9) {
        return F(j9, N7.b.f2913h);
    }

    public static final long l(long j9) {
        return F(j9, N7.b.f2912g);
    }

    public static final long m(long j9) {
        return (z(j9) && y(j9)) ? w(j9) : F(j9, N7.b.f2909d);
    }

    public static final long q(long j9) {
        return F(j9, N7.b.f2911f);
    }

    public static final long r(long j9) {
        return F(j9, N7.b.f2910e);
    }

    public static final int s(long j9) {
        if (B(j9)) {
            return 0;
        }
        return (int) (q(j9) % 60);
    }

    public static final int t(long j9) {
        if (B(j9)) {
            return 0;
        }
        return (int) (z(j9) ? kotlin.time.b.m(w(j9) % com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF) : w(j9) % 1000000000);
    }

    public static final int u(long j9) {
        if (B(j9)) {
            return 0;
        }
        return (int) (r(j9) % 60);
    }

    private static final N7.b v(long j9) {
        return A(j9) ? N7.b.f2907b : N7.b.f2909d;
    }

    private static final long w(long j9) {
        return j9 >> 1;
    }

    public static int x(long j9) {
        return Y0.u.a(j9);
    }

    public static final boolean y(long j9) {
        return !B(j9);
    }

    private static final boolean z(long j9) {
        return (((int) j9) & 1) == 1;
    }

    public final /* synthetic */ long I() {
        return this.f27457a;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(java.lang.Object obj) {
        return d(((kotlin.time.a) obj).I());
    }

    public int d(long j9) {
        return e(this.f27457a, j9);
    }

    public boolean equals(java.lang.Object obj) {
        return g(this.f27457a, obj);
    }

    public int hashCode() {
        return x(this.f27457a);
    }

    public java.lang.String toString() {
        return G(this.f27457a);
    }
}
