package K6;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class g extends K6.f {

    /* renamed from: l, reason: collision with root package name */
    public static final K6.g.a f1984l = new K6.g.a(null);
    public static final long serialVersionUID = 7524047853274172872L;

    /* renamed from: b, reason: collision with root package name */
    private final int f1985b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f1986c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f1987d;

    /* renamed from: e, reason: collision with root package name */
    private final java.lang.String f1988e;

    /* renamed from: f, reason: collision with root package name */
    private final android.os.Bundle f1989f;

    /* renamed from: g, reason: collision with root package name */
    private final java.util.List f1990g;

    /* renamed from: h, reason: collision with root package name */
    private final java.lang.String f1991h;

    /* renamed from: i, reason: collision with root package name */
    private final java.util.Map f1992i;

    /* renamed from: j, reason: collision with root package name */
    private final int f1993j;

    /* renamed from: k, reason: collision with root package name */
    private final K6.a f1994k;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x00a7, code lost:
        
            if (r1 == null) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x00ab, code lost:
        
            r7 = r1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x00b9, code lost:
        
            if (r1 == null) goto L28;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final K6.g a(org.json.JSONObject r17, java.lang.String r18, android.os.Bundle r19) {
            /*
                Method dump skipped, instructions count: 261
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: K6.g.a.a(org.json.JSONObject, java.lang.String, android.os.Bundle):K6.g");
        }

        private a() {
        }
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public /* synthetic */ g(int r14, java.lang.String r15, boolean r16, java.lang.String r17, android.os.Bundle r18, java.util.List r19, java.lang.String r20, java.util.Map r21, int r22, K6.a r23, int r24, kotlin.jvm.internal.DefaultConstructorMarker r25) {
        /*
            r13 = this;
            r0 = r24
            r1 = r0 & 16
            if (r1 == 0) goto La
            android.os.Bundle r1 = android.os.Bundle.EMPTY
            r7 = r1
            goto Lc
        La:
            r7 = r18
        Lc:
            r1 = r0 & 32
            r2 = 0
            if (r1 == 0) goto L13
            r8 = r2
            goto L15
        L13:
            r8 = r19
        L15:
            r1 = r0 & 64
            if (r1 == 0) goto L1b
            r9 = r2
            goto L1d
        L1b:
            r9 = r20
        L1d:
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L23
            r10 = r2
            goto L25
        L23:
            r10 = r21
        L25:
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L2c
            r1 = -1
            r11 = -1
            goto L2e
        L2c:
            r11 = r22
        L2e:
            r0 = r0 & 512(0x200, float:7.17E-43)
            if (r0 == 0) goto L3b
            r12 = r2
            r3 = r14
            r4 = r15
            r5 = r16
            r6 = r17
            r2 = r13
            goto L44
        L3b:
            r12 = r23
            r2 = r13
            r3 = r14
            r4 = r15
            r5 = r16
            r6 = r17
        L44:
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: K6.g.<init>(int, java.lang.String, boolean, java.lang.String, android.os.Bundle, java.util.List, java.lang.String, java.util.Map, int, K6.a, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    public final java.lang.String a() {
        android.os.Bundle bundle = this.f1989f;
        if (bundle != null) {
            return bundle.getString("access_token", null);
        }
        return null;
    }

    public final java.lang.Integer b() {
        android.os.Bundle bundle = this.f1989f;
        if (bundle == null || !bundle.containsKey("captcha_attempt")) {
            return null;
        }
        return java.lang.Integer.valueOf(this.f1989f.getInt("captcha_attempt", -1));
    }

    public final int c() {
        android.os.Bundle bundle = this.f1989f;
        if (bundle != null) {
            return bundle.getInt("captcha_height", -1);
        }
        return -1;
    }

    public final java.lang.String d() {
        android.os.Bundle bundle = this.f1989f;
        java.lang.String string = bundle != null ? bundle.getString("captcha_img", "") : null;
        return string == null ? "" : string;
    }

    public final boolean e() {
        android.os.Bundle bundle = this.f1989f;
        if (bundle == null || !bundle.containsKey("is_refresh_enabled")) {
            return false;
        }
        return this.f1989f.getBoolean("is_refresh_enabled", false);
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof K6.g)) {
            return false;
        }
        K6.g gVar = (K6.g) obj;
        if (this.f1985b != gVar.f1985b) {
            return false;
        }
        android.os.Bundle bundle = this.f1989f;
        android.os.Bundle bundle2 = gVar.f1989f;
        return bundle == null ? bundle2 == null : kotlin.jvm.internal.Intrinsics.a(bundle, bundle2);
    }

    public final double f() {
        android.os.Bundle bundle = this.f1989f;
        if (bundle != null) {
            return bundle.getDouble("captcha_ratio", -1.0d);
        }
        return -1.0d;
    }

    public final java.lang.String g() {
        android.os.Bundle bundle = this.f1989f;
        java.lang.String string = bundle != null ? bundle.getString("captcha_sid", "") : null;
        return string == null ? "" : string;
    }

    public final java.lang.Double h() {
        android.os.Bundle bundle = this.f1989f;
        if (bundle == null || !bundle.containsKey("captcha_ts")) {
            return null;
        }
        return java.lang.Double.valueOf(this.f1989f.getDouble("captcha_ts", -1.0d));
    }

    public int hashCode() {
        int i9 = this.f1985b * 31;
        android.os.Bundle bundle = this.f1989f;
        return i9 + (bundle != null ? bundle.hashCode() : 0);
    }

    public final int i() {
        android.os.Bundle bundle = this.f1989f;
        if (bundle != null) {
            return bundle.getInt("captcha_width", -1);
        }
        return -1;
    }

    public final int j() {
        return this.f1985b;
    }

    public final java.lang.String k() {
        android.os.Bundle bundle = this.f1989f;
        java.lang.String string = bundle != null ? bundle.getString("confirmation_text", "") : null;
        return string == null ? "" : string;
    }

    public final java.lang.String l() {
        android.os.Bundle bundle = this.f1989f;
        java.lang.String string = bundle != null ? bundle.getString("validation_url", "") : null;
        return string == null ? "" : string;
    }

    public final boolean m() {
        return this.f1985b == 14;
    }

    public final boolean n() {
        int i9 = this.f1985b;
        return i9 == 1 || i9 == 10 || i9 == 13;
    }

    public final boolean o() {
        int i9 = this.f1985b;
        return i9 == 4 || i9 == 5 || i9 == 3610;
    }

    public final boolean p() {
        return this.f1985b == 29;
    }

    public final boolean q() {
        return this.f1985b == 43;
    }

    public final boolean r() {
        return this.f1985b == 6;
    }

    public final boolean s() {
        return this.f1985b == 24;
    }

    public final boolean t() {
        return this.f1985b == 17;
    }

    @Override // java.lang.Throwable
    public java.lang.String toString() {
        android.os.Bundle bundle;
        android.os.Bundle bundle2 = this.f1989f;
        if (bundle2 == null || !bundle2.containsKey("access_token")) {
            bundle = this.f1989f;
        } else {
            bundle = new android.os.Bundle(this.f1989f);
            bundle.putString("access_token", "hidden");
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("VKApiExecutionException{code=");
        sb.append(this.f1985b);
        sb.append(", extra=");
        sb.append(bundle);
        sb.append(", method=");
        sb.append(this.f1986c);
        sb.append(", executeErrors=");
        java.util.List list = this.f1990g;
        sb.append(list != null ? kotlin.collections.CollectionsKt.V(list, null, "[", "]", 0, null, null, 57, null) : null);
        sb.append(", super=");
        sb.append(super.toString());
        sb.append('}');
        return sb.toString();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(int i9, java.lang.String apiMethod, boolean z9, java.lang.String detailMessage, android.os.Bundle bundle, java.util.List list, java.lang.String str, java.util.Map map, int i10, K6.a aVar) {
        super(detailMessage);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(apiMethod, "apiMethod");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(detailMessage, "detailMessage");
        this.f1985b = i9;
        this.f1986c = apiMethod;
        this.f1987d = z9;
        this.f1988e = detailMessage;
        this.f1989f = bundle;
        this.f1990g = list;
        this.f1991h = str;
        this.f1992i = map;
        this.f1993j = i10;
        this.f1994k = aVar;
    }
}
