package Z7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class v {

    /* renamed from: k, reason: collision with root package name */
    public static final Z7.v.b f6366k = new Z7.v.b(null);

    /* renamed from: l, reason: collision with root package name */
    private static final char[] f6367l = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f6368a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f6369b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f6370c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.String f6371d;

    /* renamed from: e, reason: collision with root package name */
    private final int f6372e;

    /* renamed from: f, reason: collision with root package name */
    private final java.util.List f6373f;

    /* renamed from: g, reason: collision with root package name */
    private final java.util.List f6374g;

    /* renamed from: h, reason: collision with root package name */
    private final java.lang.String f6375h;

    /* renamed from: i, reason: collision with root package name */
    private final java.lang.String f6376i;

    /* renamed from: j, reason: collision with root package name */
    private final boolean f6377j;

    public static final class a {

        /* renamed from: i, reason: collision with root package name */
        public static final Z7.v.a.C0136a f6378i = new Z7.v.a.C0136a(null);

        /* renamed from: a, reason: collision with root package name */
        private java.lang.String f6379a;

        /* renamed from: d, reason: collision with root package name */
        private java.lang.String f6382d;

        /* renamed from: f, reason: collision with root package name */
        private final java.util.List f6384f;

        /* renamed from: g, reason: collision with root package name */
        private java.util.List f6385g;

        /* renamed from: h, reason: collision with root package name */
        private java.lang.String f6386h;

        /* renamed from: b, reason: collision with root package name */
        private java.lang.String f6380b = "";

        /* renamed from: c, reason: collision with root package name */
        private java.lang.String f6381c = "";

        /* renamed from: e, reason: collision with root package name */
        private int f6383e = -1;

        /* renamed from: Z7.v$a$a, reason: collision with other inner class name */
        public static final class C0136a {
            public /* synthetic */ C0136a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final int e(java.lang.String str, int i9, int i10) {
                int parseInt;
                try {
                    parseInt = java.lang.Integer.parseInt(Z7.v.b.b(Z7.v.f6366k, str, i9, i10, "", false, false, false, false, null, 248, null));
                } catch (java.lang.NumberFormatException unused) {
                }
                if (1 > parseInt || parseInt >= 65536) {
                    return -1;
                }
                return parseInt;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final int f(java.lang.String str, int i9, int i10) {
                while (i9 < i10) {
                    char charAt = str.charAt(i9);
                    if (charAt == '[') {
                        do {
                            i9++;
                            if (i9 < i10) {
                            }
                        } while (str.charAt(i9) != ']');
                    } else if (charAt == ':') {
                        return i9;
                    }
                    i9++;
                }
                return i10;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final int g(java.lang.String str, int i9, int i10) {
                if (i10 - i9 < 2) {
                    return -1;
                }
                char charAt = str.charAt(i9);
                if ((kotlin.jvm.internal.Intrinsics.f(charAt, 97) >= 0 && kotlin.jvm.internal.Intrinsics.f(charAt, 122) <= 0) || (kotlin.jvm.internal.Intrinsics.f(charAt, 65) >= 0 && kotlin.jvm.internal.Intrinsics.f(charAt, 90) <= 0)) {
                    while (true) {
                        i9++;
                        if (i9 >= i10) {
                            break;
                        }
                        char charAt2 = str.charAt(i9);
                        if ('a' > charAt2 || charAt2 >= '{') {
                            if ('A' > charAt2 || charAt2 >= '[') {
                                if ('0' > charAt2 || charAt2 >= ':') {
                                    if (charAt2 != '+' && charAt2 != '-' && charAt2 != '.') {
                                        if (charAt2 == ':') {
                                            return i9;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return -1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final int h(java.lang.String str, int i9, int i10) {
                int i11 = 0;
                while (i9 < i10) {
                    char charAt = str.charAt(i9);
                    if (charAt != '\\' && charAt != '/') {
                        break;
                    }
                    i11++;
                    i9++;
                }
                return i11;
            }

            private C0136a() {
            }
        }

        public a() {
            java.util.ArrayList arrayList = new java.util.ArrayList();
            this.f6384f = arrayList;
            arrayList.add("");
        }

        private final int d() {
            int i9 = this.f6383e;
            if (i9 != -1) {
                return i9;
            }
            Z7.v.b bVar = Z7.v.f6366k;
            java.lang.String str = this.f6379a;
            kotlin.jvm.internal.Intrinsics.c(str);
            return bVar.c(str);
        }

        private final boolean h(java.lang.String str) {
            return kotlin.jvm.internal.Intrinsics.a(str, ".") || kotlin.text.StringsKt.y(str, "%2e", true);
        }

        private final boolean i(java.lang.String str) {
            return kotlin.jvm.internal.Intrinsics.a(str, "..") || kotlin.text.StringsKt.y(str, "%2e.", true) || kotlin.text.StringsKt.y(str, ".%2e", true) || kotlin.text.StringsKt.y(str, "%2e%2e", true);
        }

        private final void l() {
            if (((java.lang.String) this.f6384f.remove(r0.size() - 1)).length() != 0 || this.f6384f.isEmpty()) {
                this.f6384f.add("");
            } else {
                this.f6384f.set(r0.size() - 1, "");
            }
        }

        private final void n(java.lang.String str, int i9, int i10, boolean z9, boolean z10) {
            java.lang.String b9 = Z7.v.b.b(Z7.v.f6366k, str, i9, i10, " \"<>^`{}|/\\?#", z10, false, false, false, null, 240, null);
            if (h(b9)) {
                return;
            }
            if (i(b9)) {
                l();
                return;
            }
            if (((java.lang.CharSequence) this.f6384f.get(r14.size() - 1)).length() == 0) {
                this.f6384f.set(r14.size() - 1, b9);
            } else {
                this.f6384f.add(b9);
            }
            if (z9) {
                this.f6384f.add("");
            }
        }

        private final void q(java.lang.String str, int i9, int i10) {
            if (i9 == i10) {
                return;
            }
            char charAt = str.charAt(i9);
            if (charAt == '/' || charAt == '\\') {
                this.f6384f.clear();
                this.f6384f.add("");
                i9++;
            } else {
                java.util.List list = this.f6384f;
                list.set(list.size() - 1, "");
            }
            int i11 = i9;
            while (i11 < i10) {
                int q9 = a8.d.q(str, "/\\", i11, i10);
                boolean z9 = q9 < i10;
                java.lang.String str2 = str;
                n(str2, i11, q9, z9, true);
                if (z9) {
                    i11 = q9 + 1;
                    str = str2;
                } else {
                    str = str2;
                    i11 = q9;
                }
            }
        }

        public final Z7.v.a a(java.lang.String encodedName, java.lang.String str) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(encodedName, "encodedName");
            if (this.f6385g == null) {
                this.f6385g = new java.util.ArrayList();
            }
            java.util.List list = this.f6385g;
            kotlin.jvm.internal.Intrinsics.c(list);
            Z7.v.b bVar = Z7.v.f6366k;
            list.add(Z7.v.b.b(bVar, encodedName, 0, 0, " \"'<>#&=", true, false, true, false, null, 211, null));
            java.util.List list2 = this.f6385g;
            kotlin.jvm.internal.Intrinsics.c(list2);
            list2.add(str != null ? Z7.v.b.b(bVar, str, 0, 0, " \"'<>#&=", true, false, true, false, null, 211, null) : null);
            return this;
        }

        public final Z7.v.a b(java.lang.String name, java.lang.String str) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
            if (this.f6385g == null) {
                this.f6385g = new java.util.ArrayList();
            }
            java.util.List list = this.f6385g;
            kotlin.jvm.internal.Intrinsics.c(list);
            Z7.v.b bVar = Z7.v.f6366k;
            list.add(Z7.v.b.b(bVar, name, 0, 0, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false, false, true, false, null, 219, null));
            java.util.List list2 = this.f6385g;
            kotlin.jvm.internal.Intrinsics.c(list2);
            list2.add(str != null ? Z7.v.b.b(bVar, str, 0, 0, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false, false, true, false, null, 219, null) : null);
            return this;
        }

        public final Z7.v c() {
            java.util.ArrayList arrayList;
            java.lang.String str = this.f6379a;
            if (str == null) {
                throw new java.lang.IllegalStateException("scheme == null");
            }
            Z7.v.b bVar = Z7.v.f6366k;
            java.lang.String h9 = Z7.v.b.h(bVar, this.f6380b, 0, 0, false, 7, null);
            java.lang.String h10 = Z7.v.b.h(bVar, this.f6381c, 0, 0, false, 7, null);
            java.lang.String str2 = this.f6382d;
            if (str2 == null) {
                throw new java.lang.IllegalStateException("host == null");
            }
            int d9 = d();
            java.util.List list = this.f6384f;
            java.util.ArrayList arrayList2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.v(list, 10));
            java.util.Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(Z7.v.b.h(Z7.v.f6366k, (java.lang.String) it.next(), 0, 0, false, 7, null));
            }
            java.util.List<java.lang.String> list2 = this.f6385g;
            if (list2 != null) {
                java.util.ArrayList arrayList3 = new java.util.ArrayList(kotlin.collections.CollectionsKt.v(list2, 10));
                for (java.lang.String str3 : list2) {
                    arrayList3.add(str3 != null ? Z7.v.b.h(Z7.v.f6366k, str3, 0, 0, true, 3, null) : null);
                }
                arrayList = arrayList3;
            } else {
                arrayList = null;
            }
            java.lang.String str4 = this.f6386h;
            return new Z7.v(str, h9, h10, str2, d9, arrayList2, arrayList, str4 != null ? Z7.v.b.h(Z7.v.f6366k, str4, 0, 0, false, 7, null) : null, toString());
        }

        public final Z7.v.a e(java.lang.String str) {
            Z7.v.b bVar;
            java.lang.String b9;
            this.f6385g = (str == null || (b9 = Z7.v.b.b((bVar = Z7.v.f6366k), str, 0, 0, " \"'<>#", true, false, true, false, null, 211, null)) == null) ? null : bVar.j(b9);
            return this;
        }

        public final java.util.List f() {
            return this.f6384f;
        }

        public final Z7.v.a g(java.lang.String host) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(host, "host");
            java.lang.String e9 = a8.AbstractC0777a.e(Z7.v.b.h(Z7.v.f6366k, host, 0, 0, false, 7, null));
            if (e9 != null) {
                this.f6382d = e9;
                return this;
            }
            throw new java.lang.IllegalArgumentException("unexpected host: " + host);
        }

        public final Z7.v.a j(Z7.v vVar, java.lang.String str) {
            java.lang.String str2;
            int q9;
            int i9;
            int i10;
            int i11;
            int i12;
            char c9;
            int i13;
            java.lang.String input = str;
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(input, "input");
            int A9 = a8.d.A(input, 0, 0, 3, null);
            int C9 = a8.d.C(input, A9, 0, 2, null);
            Z7.v.a.C0136a c0136a = f6378i;
            int g9 = c0136a.g(input, A9, C9);
            char c10 = 65535;
            if (g9 != -1) {
                if (kotlin.text.StringsKt.G(input, "https:", A9, true)) {
                    this.f6379a = "https";
                    A9 += 6;
                } else {
                    if (!kotlin.text.StringsKt.G(input, "http:", A9, true)) {
                        java.lang.StringBuilder sb = new java.lang.StringBuilder();
                        sb.append("Expected URL scheme 'http' or 'https' but was '");
                        java.lang.String substring = input.substring(0, g9);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                        sb.append(substring);
                        sb.append('\'');
                        throw new java.lang.IllegalArgumentException(sb.toString());
                    }
                    this.f6379a = "http";
                    A9 += 5;
                }
            } else {
                if (vVar == null) {
                    if (input.length() > 6) {
                        str2 = kotlin.text.StringsKt.R0(input, 6) + "...";
                    } else {
                        str2 = input;
                    }
                    throw new java.lang.IllegalArgumentException("Expected URL scheme 'http' or 'https' but no scheme was found for " + str2);
                }
                this.f6379a = vVar.w();
            }
            int h9 = c0136a.h(input, A9, C9);
            char c11 = '?';
            char c12 = '#';
            if (h9 >= 2 || vVar == null || !kotlin.jvm.internal.Intrinsics.a(vVar.w(), this.f6379a)) {
                int i14 = A9 + h9;
                boolean z9 = false;
                boolean z10 = false;
                while (true) {
                    q9 = a8.d.q(input, "@/\\?#", i14, C9);
                    char charAt = q9 != C9 ? input.charAt(q9) : (char) 65535;
                    if (charAt == c10 || charAt == c12 || charAt == '/' || charAt == '\\' || charAt == c11) {
                        break;
                    }
                    if (charAt == '@') {
                        if (z9) {
                            i10 = C9;
                            java.lang.StringBuilder sb2 = new java.lang.StringBuilder();
                            sb2.append(this.f6381c);
                            sb2.append("%40");
                            input = str;
                            i11 = q9;
                            sb2.append(Z7.v.b.b(Z7.v.f6366k, input, i14, q9, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null));
                            this.f6381c = sb2.toString();
                        } else {
                            int p9 = a8.d.p(input, ':', i14, q9);
                            Z7.v.b bVar = Z7.v.f6366k;
                            i10 = C9;
                            java.lang.String b9 = Z7.v.b.b(bVar, input, i14, p9, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null);
                            if (z10) {
                                b9 = this.f6380b + "%40" + b9;
                            }
                            this.f6380b = b9;
                            if (p9 != q9) {
                                i12 = q9;
                                this.f6381c = Z7.v.b.b(bVar, str, p9 + 1, i12, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null);
                                z9 = true;
                            } else {
                                i12 = q9;
                            }
                            input = str;
                            i11 = i12;
                            z10 = true;
                        }
                        i14 = i11 + 1;
                        C9 = i10;
                        c11 = '?';
                        c10 = 65535;
                        c12 = '#';
                    }
                }
                i9 = C9;
                Z7.v.a.C0136a c0136a2 = f6378i;
                int f9 = c0136a2.f(input, i14, q9);
                int i15 = f9 + 1;
                if (i15 < q9) {
                    this.f6382d = a8.AbstractC0777a.e(Z7.v.b.h(Z7.v.f6366k, input, i14, f9, false, 4, null));
                    int e9 = c0136a2.e(input, i15, q9);
                    this.f6383e = e9;
                    if (e9 == -1) {
                        java.lang.StringBuilder sb3 = new java.lang.StringBuilder();
                        sb3.append("Invalid URL port: \"");
                        java.lang.String substring2 = input.substring(i15, q9);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(substring2, "this as java.lang.String…ing(startIndex, endIndex)");
                        sb3.append(substring2);
                        sb3.append('\"');
                        throw new java.lang.IllegalArgumentException(sb3.toString().toString());
                    }
                } else {
                    Z7.v.b bVar2 = Z7.v.f6366k;
                    this.f6382d = a8.AbstractC0777a.e(Z7.v.b.h(bVar2, input, i14, f9, false, 4, null));
                    java.lang.String str3 = this.f6379a;
                    kotlin.jvm.internal.Intrinsics.c(str3);
                    this.f6383e = bVar2.c(str3);
                }
                if (this.f6382d == null) {
                    java.lang.StringBuilder sb4 = new java.lang.StringBuilder();
                    sb4.append("Invalid URL host: \"");
                    java.lang.String substring3 = input.substring(i14, f9);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(substring3, "this as java.lang.String…ing(startIndex, endIndex)");
                    sb4.append(substring3);
                    sb4.append('\"');
                    throw new java.lang.IllegalArgumentException(sb4.toString().toString());
                }
                A9 = q9;
            } else {
                this.f6380b = vVar.g();
                this.f6381c = vVar.c();
                this.f6382d = vVar.i();
                this.f6383e = vVar.n();
                this.f6384f.clear();
                this.f6384f.addAll(vVar.e());
                if (A9 == C9 || input.charAt(A9) == '#') {
                    e(vVar.f());
                }
                i9 = C9;
            }
            int i16 = i9;
            int q10 = a8.d.q(input, "?#", A9, i16);
            q(input, A9, q10);
            if (q10 >= i16 || input.charAt(q10) != '?') {
                c9 = '#';
                i13 = q10;
            } else {
                c9 = '#';
                int p10 = a8.d.p(input, '#', q10, i16);
                Z7.v.b bVar3 = Z7.v.f6366k;
                this.f6385g = bVar3.j(Z7.v.b.b(bVar3, input, q10 + 1, p10, " \"'<>#", true, false, true, false, null, 208, null));
                i13 = p10;
            }
            if (i13 < i16 && input.charAt(i13) == c9) {
                this.f6386h = Z7.v.b.b(Z7.v.f6366k, input, i13 + 1, i16, "", true, false, false, true, null, 176, null);
            }
            return this;
        }

        public final Z7.v.a k(java.lang.String password) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(password, "password");
            this.f6381c = Z7.v.b.b(Z7.v.f6366k, password, 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, null, 251, null);
            return this;
        }

        public final Z7.v.a m(int i9) {
            if (1 <= i9 && i9 < 65536) {
                this.f6383e = i9;
                return this;
            }
            throw new java.lang.IllegalArgumentException(("unexpected port: " + i9).toString());
        }

        public final Z7.v.a o(java.lang.String str) {
            Z7.v.b bVar;
            java.lang.String b9;
            this.f6385g = (str == null || (b9 = Z7.v.b.b((bVar = Z7.v.f6366k), str, 0, 0, " \"'<>#", false, false, true, false, null, 219, null)) == null) ? null : bVar.j(b9);
            return this;
        }

        public final Z7.v.a p() {
            java.lang.String str = this.f6382d;
            this.f6382d = str != null ? new kotlin.text.Regex("[\"<>^`{|}]").replace(str, "") : null;
            int size = this.f6384f.size();
            for (int i9 = 0; i9 < size; i9++) {
                java.util.List list = this.f6384f;
                list.set(i9, Z7.v.b.b(Z7.v.f6366k, (java.lang.String) list.get(i9), 0, 0, "[]", true, true, false, false, null, 227, null));
            }
            java.util.List list2 = this.f6385g;
            if (list2 != null) {
                int size2 = list2.size();
                for (int i10 = 0; i10 < size2; i10++) {
                    java.lang.String str2 = (java.lang.String) list2.get(i10);
                    list2.set(i10, str2 != null ? Z7.v.b.b(Z7.v.f6366k, str2, 0, 0, "\\^`{|}", true, true, true, false, null, 195, null) : null);
                }
            }
            java.lang.String str3 = this.f6386h;
            this.f6386h = str3 != null ? Z7.v.b.b(Z7.v.f6366k, str3, 0, 0, " \"#<>\\^`{|}", true, true, false, true, null, 163, null) : null;
            return this;
        }

        public final Z7.v.a r(java.lang.String scheme) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(scheme, "scheme");
            if (kotlin.text.StringsKt.y(scheme, "http", true)) {
                this.f6379a = "http";
                return this;
            }
            if (kotlin.text.StringsKt.y(scheme, "https", true)) {
                this.f6379a = "https";
                return this;
            }
            throw new java.lang.IllegalArgumentException("unexpected scheme: " + scheme);
        }

        public final void s(java.lang.String str) {
            this.f6386h = str;
        }

        public final void t(java.lang.String str) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.f6381c = str;
        }

        /* JADX WARN: Code restructure failed: missing block: B:30:0x0083, code lost:
        
            if (r1 != r4.c(r3)) goto L29;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.String toString() {
            /*
                r6 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = r6.f6379a
                if (r1 == 0) goto L12
                r0.append(r1)
                java.lang.String r1 = "://"
                r0.append(r1)
                goto L17
            L12:
                java.lang.String r1 = "//"
                r0.append(r1)
            L17:
                java.lang.String r1 = r6.f6380b
                int r1 = r1.length()
                r2 = 58
                if (r1 <= 0) goto L22
                goto L2a
            L22:
                java.lang.String r1 = r6.f6381c
                int r1 = r1.length()
                if (r1 <= 0) goto L44
            L2a:
                java.lang.String r1 = r6.f6380b
                r0.append(r1)
                java.lang.String r1 = r6.f6381c
                int r1 = r1.length()
                if (r1 <= 0) goto L3f
                r0.append(r2)
                java.lang.String r1 = r6.f6381c
                r0.append(r1)
            L3f:
                r1 = 64
                r0.append(r1)
            L44:
                java.lang.String r1 = r6.f6382d
                if (r1 == 0) goto L69
                kotlin.jvm.internal.Intrinsics.c(r1)
                r3 = 2
                r4 = 0
                r5 = 0
                boolean r1 = kotlin.text.StringsKt.O(r1, r2, r5, r3, r4)
                if (r1 == 0) goto L64
                r1 = 91
                r0.append(r1)
                java.lang.String r1 = r6.f6382d
                r0.append(r1)
                r1 = 93
                r0.append(r1)
                goto L69
            L64:
                java.lang.String r1 = r6.f6382d
                r0.append(r1)
            L69:
                int r1 = r6.f6383e
                r3 = -1
                if (r1 != r3) goto L72
                java.lang.String r1 = r6.f6379a
                if (r1 == 0) goto L8b
            L72:
                int r1 = r6.d()
                java.lang.String r3 = r6.f6379a
                if (r3 == 0) goto L85
                Z7.v$b r4 = Z7.v.f6366k
                kotlin.jvm.internal.Intrinsics.c(r3)
                int r3 = r4.c(r3)
                if (r1 == r3) goto L8b
            L85:
                r0.append(r2)
                r0.append(r1)
            L8b:
                Z7.v$b r1 = Z7.v.f6366k
                java.util.List r2 = r6.f6384f
                r1.i(r2, r0)
                java.util.List r2 = r6.f6385g
                if (r2 == 0) goto La3
                r2 = 63
                r0.append(r2)
                java.util.List r2 = r6.f6385g
                kotlin.jvm.internal.Intrinsics.c(r2)
                r1.k(r2, r0)
            La3:
                java.lang.String r1 = r6.f6386h
                if (r1 == 0) goto Lb1
                r1 = 35
                r0.append(r1)
                java.lang.String r1 = r6.f6386h
                r0.append(r1)
            Lb1:
                java.lang.String r0 = r0.toString()
                java.lang.String r1 = "StringBuilder().apply(builderAction).toString()"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: Z7.v.a.toString():java.lang.String");
        }

        public final void u(java.lang.String str) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.f6380b = str;
        }

        public final void v(java.lang.String str) {
            this.f6382d = str;
        }

        public final void w(int i9) {
            this.f6383e = i9;
        }

        public final void x(java.lang.String str) {
            this.f6379a = str;
        }

        public final Z7.v.a y(java.lang.String username) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(username, "username");
            this.f6380b = Z7.v.b.b(Z7.v.f6366k, username, 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, null, 251, null);
            return this;
        }
    }

    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ java.lang.String b(Z7.v.b bVar, java.lang.String str, int i9, int i10, java.lang.String str2, boolean z9, boolean z10, boolean z11, boolean z12, java.nio.charset.Charset charset, int i11, java.lang.Object obj) {
            if ((i11 & 1) != 0) {
                i9 = 0;
            }
            if ((i11 & 2) != 0) {
                i10 = str.length();
            }
            if ((i11 & 8) != 0) {
                z9 = false;
            }
            if ((i11 & 16) != 0) {
                z10 = false;
            }
            if ((i11 & 32) != 0) {
                z11 = false;
            }
            if ((i11 & 64) != 0) {
                z12 = false;
            }
            if ((i11 & 128) != 0) {
                charset = null;
            }
            return bVar.a(str, i9, i10, str2, z9, z10, z11, z12, charset);
        }

        private final boolean e(java.lang.String str, int i9, int i10) {
            int i11 = i9 + 2;
            return i11 < i10 && str.charAt(i9) == '%' && a8.d.I(str.charAt(i9 + 1)) != -1 && a8.d.I(str.charAt(i11)) != -1;
        }

        public static /* synthetic */ java.lang.String h(Z7.v.b bVar, java.lang.String str, int i9, int i10, boolean z9, int i11, java.lang.Object obj) {
            if ((i11 & 1) != 0) {
                i9 = 0;
            }
            if ((i11 & 2) != 0) {
                i10 = str.length();
            }
            if ((i11 & 4) != 0) {
                z9 = false;
            }
            return bVar.g(str, i9, i10, z9);
        }

        private final void l(o8.C3065e c3065e, java.lang.String str, int i9, int i10, java.lang.String str2, boolean z9, boolean z10, boolean z11, boolean z12, java.nio.charset.Charset charset) {
            int i11 = i9;
            o8.C3065e c3065e2 = null;
            while (i11 < i10) {
                int codePointAt = str.codePointAt(i11);
                if (!z9 || (codePointAt != 9 && codePointAt != 10 && codePointAt != 12 && codePointAt != 13)) {
                    if (codePointAt == 43 && z11) {
                        c3065e.O0(z9 ? "+" : "%2B");
                    } else {
                        if (codePointAt >= 32 && codePointAt != 127 && (codePointAt < 128 || z12)) {
                            if (!kotlin.text.StringsKt.O(str2, (char) codePointAt, false, 2, null) && (codePointAt != 37 || (z9 && (!z10 || e(str, i11, i10))))) {
                                c3065e.t0(codePointAt);
                                i11 += java.lang.Character.charCount(codePointAt);
                            }
                        }
                        if (c3065e2 == null) {
                            c3065e2 = new o8.C3065e();
                        }
                        if (charset == null || kotlin.jvm.internal.Intrinsics.a(charset, java.nio.charset.StandardCharsets.UTF_8)) {
                            c3065e2.t0(codePointAt);
                        } else {
                            c3065e2.o0(str, i11, java.lang.Character.charCount(codePointAt) + i11, charset);
                        }
                        while (!c3065e2.m0()) {
                            byte readByte = c3065e2.readByte();
                            c3065e.n0(37);
                            c3065e.n0(Z7.v.f6367l[((readByte & 255) >> 4) & 15]);
                            c3065e.n0(Z7.v.f6367l[readByte & 15]);
                        }
                        i11 += java.lang.Character.charCount(codePointAt);
                    }
                }
                i11 += java.lang.Character.charCount(codePointAt);
            }
        }

        private final void m(o8.C3065e c3065e, java.lang.String str, int i9, int i10, boolean z9) {
            int i11;
            while (i9 < i10) {
                int codePointAt = str.codePointAt(i9);
                if (codePointAt != 37 || (i11 = i9 + 2) >= i10) {
                    if (codePointAt == 43 && z9) {
                        c3065e.n0(32);
                        i9++;
                    }
                    c3065e.t0(codePointAt);
                    i9 += java.lang.Character.charCount(codePointAt);
                } else {
                    int I9 = a8.d.I(str.charAt(i9 + 1));
                    int I10 = a8.d.I(str.charAt(i11));
                    if (I9 != -1 && I10 != -1) {
                        c3065e.n0((I9 << 4) + I10);
                        i9 = java.lang.Character.charCount(codePointAt) + i11;
                    }
                    c3065e.t0(codePointAt);
                    i9 += java.lang.Character.charCount(codePointAt);
                }
            }
        }

        public final java.lang.String a(java.lang.String str, int i9, int i10, java.lang.String encodeSet, boolean z9, boolean z10, boolean z11, boolean z12, java.nio.charset.Charset charset) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "<this>");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(encodeSet, "encodeSet");
            int i11 = i9;
            while (i11 < i10) {
                int codePointAt = str.codePointAt(i11);
                if (codePointAt < 32 || codePointAt == 127 || ((codePointAt >= 128 && !z12) || kotlin.text.StringsKt.O(encodeSet, (char) codePointAt, false, 2, null) || ((codePointAt == 37 && (!z9 || (z10 && !e(str, i11, i10)))) || (codePointAt == 43 && z11)))) {
                    o8.C3065e c3065e = new o8.C3065e();
                    c3065e.s0(str, i9, i11);
                    l(c3065e, str, i11, i10, encodeSet, z9, z10, z11, z12, charset);
                    return c3065e.L1();
                }
                i11 += java.lang.Character.charCount(codePointAt);
            }
            java.lang.String substring = str.substring(i9, i10);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String…ing(startIndex, endIndex)");
            return substring;
        }

        public final int c(java.lang.String scheme) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(scheme, "scheme");
            if (kotlin.jvm.internal.Intrinsics.a(scheme, "http")) {
                return 80;
            }
            return kotlin.jvm.internal.Intrinsics.a(scheme, "https") ? 443 : -1;
        }

        public final Z7.v d(java.lang.String str) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "<this>");
            return new Z7.v.a().j(null, str).c();
        }

        public final Z7.v f(java.lang.String str) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "<this>");
            try {
                return d(str);
            } catch (java.lang.IllegalArgumentException unused) {
                return null;
            }
        }

        public final java.lang.String g(java.lang.String str, int i9, int i10, boolean z9) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "<this>");
            for (int i11 = i9; i11 < i10; i11++) {
                char charAt = str.charAt(i11);
                if (charAt == '%' || (charAt == '+' && z9)) {
                    o8.C3065e c3065e = new o8.C3065e();
                    c3065e.s0(str, i9, i11);
                    m(c3065e, str, i11, i10, z9);
                    return c3065e.L1();
                }
            }
            java.lang.String substring = str.substring(i9, i10);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String…ing(startIndex, endIndex)");
            return substring;
        }

        public final void i(java.util.List list, java.lang.StringBuilder out) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "<this>");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(out, "out");
            int size = list.size();
            for (int i9 = 0; i9 < size; i9++) {
                out.append('/');
                out.append((java.lang.String) list.get(i9));
            }
        }

        public final java.util.List j(java.lang.String str) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "<this>");
            java.util.ArrayList arrayList = new java.util.ArrayList();
            int i9 = 0;
            while (i9 <= str.length()) {
                java.lang.String str2 = str;
                int Y8 = kotlin.text.StringsKt.Y(str2, '&', i9, false, 4, null);
                if (Y8 == -1) {
                    Y8 = str2.length();
                }
                int Y9 = kotlin.text.StringsKt.Y(str2, '=', i9, false, 4, null);
                if (Y9 == -1 || Y9 > Y8) {
                    java.lang.String substring = str2.substring(i9, Y8);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                    arrayList.add(substring);
                    arrayList.add(null);
                } else {
                    java.lang.String substring2 = str2.substring(i9, Y9);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(substring2, "this as java.lang.String…ing(startIndex, endIndex)");
                    arrayList.add(substring2);
                    java.lang.String substring3 = str2.substring(Y9 + 1, Y8);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(substring3, "this as java.lang.String…ing(startIndex, endIndex)");
                    arrayList.add(substring3);
                }
                i9 = Y8 + 1;
                str = str2;
            }
            return arrayList;
        }

        public final void k(java.util.List list, java.lang.StringBuilder out) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "<this>");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(out, "out");
            kotlin.ranges.c j9 = kotlin.ranges.d.j(kotlin.ranges.d.k(0, list.size()), 2);
            int b9 = j9.b();
            int c9 = j9.c();
            int d9 = j9.d();
            if ((d9 <= 0 || b9 > c9) && (d9 >= 0 || c9 > b9)) {
                return;
            }
            while (true) {
                java.lang.String str = (java.lang.String) list.get(b9);
                java.lang.String str2 = (java.lang.String) list.get(b9 + 1);
                if (b9 > 0) {
                    out.append('&');
                }
                out.append(str);
                if (str2 != null) {
                    out.append('=');
                    out.append(str2);
                }
                if (b9 == c9) {
                    return;
                } else {
                    b9 += d9;
                }
            }
        }

        private b() {
        }
    }

    public v(java.lang.String scheme, java.lang.String username, java.lang.String password, java.lang.String host, int i9, java.util.List pathSegments, java.util.List list, java.lang.String str, java.lang.String url) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(scheme, "scheme");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(username, "username");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(password, "password");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(host, "host");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(pathSegments, "pathSegments");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(url, "url");
        this.f6368a = scheme;
        this.f6369b = username;
        this.f6370c = password;
        this.f6371d = host;
        this.f6372e = i9;
        this.f6373f = pathSegments;
        this.f6374g = list;
        this.f6375h = str;
        this.f6376i = url;
        this.f6377j = kotlin.jvm.internal.Intrinsics.a(scheme, "https");
    }

    public static final Z7.v h(java.lang.String str) {
        return f6366k.d(str);
    }

    public final java.lang.String b() {
        if (this.f6375h == null) {
            return null;
        }
        java.lang.String substring = this.f6376i.substring(kotlin.text.StringsKt.Y(this.f6376i, '#', 0, false, 6, null) + 1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String).substring(startIndex)");
        return substring;
    }

    public final java.lang.String c() {
        if (this.f6370c.length() == 0) {
            return "";
        }
        java.lang.String substring = this.f6376i.substring(kotlin.text.StringsKt.Y(this.f6376i, ':', this.f6368a.length() + 3, false, 4, null) + 1, kotlin.text.StringsKt.Y(this.f6376i, '@', 0, false, 6, null));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    public final java.lang.String d() {
        int Y8 = kotlin.text.StringsKt.Y(this.f6376i, '/', this.f6368a.length() + 3, false, 4, null);
        java.lang.String str = this.f6376i;
        java.lang.String substring = this.f6376i.substring(Y8, a8.d.q(str, "?#", Y8, str.length()));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    public final java.util.List e() {
        int Y8 = kotlin.text.StringsKt.Y(this.f6376i, '/', this.f6368a.length() + 3, false, 4, null);
        java.lang.String str = this.f6376i;
        int q9 = a8.d.q(str, "?#", Y8, str.length());
        java.util.ArrayList arrayList = new java.util.ArrayList();
        while (Y8 < q9) {
            int i9 = Y8 + 1;
            int p9 = a8.d.p(this.f6376i, '/', i9, q9);
            java.lang.String substring = this.f6376i.substring(i9, p9);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String…ing(startIndex, endIndex)");
            arrayList.add(substring);
            Y8 = p9;
        }
        return arrayList;
    }

    public boolean equals(java.lang.Object obj) {
        return (obj instanceof Z7.v) && kotlin.jvm.internal.Intrinsics.a(((Z7.v) obj).f6376i, this.f6376i);
    }

    public final java.lang.String f() {
        if (this.f6374g == null) {
            return null;
        }
        int Y8 = kotlin.text.StringsKt.Y(this.f6376i, '?', 0, false, 6, null) + 1;
        java.lang.String str = this.f6376i;
        java.lang.String substring = this.f6376i.substring(Y8, a8.d.p(str, '#', Y8, str.length()));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    public final java.lang.String g() {
        if (this.f6369b.length() == 0) {
            return "";
        }
        int length = this.f6368a.length() + 3;
        java.lang.String str = this.f6376i;
        java.lang.String substring = this.f6376i.substring(length, a8.d.q(str, ":@", length, str.length()));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    public int hashCode() {
        return this.f6376i.hashCode();
    }

    public final java.lang.String i() {
        return this.f6371d;
    }

    public final boolean j() {
        return this.f6377j;
    }

    public final Z7.v.a k() {
        Z7.v.a aVar = new Z7.v.a();
        aVar.x(this.f6368a);
        aVar.u(g());
        aVar.t(c());
        aVar.v(this.f6371d);
        aVar.w(this.f6372e != f6366k.c(this.f6368a) ? this.f6372e : -1);
        aVar.f().clear();
        aVar.f().addAll(e());
        aVar.e(f());
        aVar.s(b());
        return aVar;
    }

    public final Z7.v.a l(java.lang.String link) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(link, "link");
        try {
            return new Z7.v.a().j(this, link);
        } catch (java.lang.IllegalArgumentException unused) {
            return null;
        }
    }

    public final java.util.List m() {
        return this.f6373f;
    }

    public final int n() {
        return this.f6372e;
    }

    public final java.lang.String o() {
        if (this.f6374g == null) {
            return null;
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        f6366k.k(this.f6374g, sb);
        return sb.toString();
    }

    public final java.lang.String p(java.lang.String name) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
        java.util.List list = this.f6374g;
        if (list == null) {
            return null;
        }
        kotlin.ranges.c j9 = kotlin.ranges.d.j(kotlin.ranges.d.k(0, list.size()), 2);
        int b9 = j9.b();
        int c9 = j9.c();
        int d9 = j9.d();
        if ((d9 > 0 && b9 <= c9) || (d9 < 0 && c9 <= b9)) {
            while (!kotlin.jvm.internal.Intrinsics.a(name, this.f6374g.get(b9))) {
                if (b9 != c9) {
                    b9 += d9;
                }
            }
            return (java.lang.String) this.f6374g.get(b9 + 1);
        }
        return null;
    }

    public final java.lang.String q(int i9) {
        java.util.List list = this.f6374g;
        if (list == null) {
            throw new java.lang.IndexOutOfBoundsException();
        }
        java.lang.Object obj = list.get(i9 * 2);
        kotlin.jvm.internal.Intrinsics.c(obj);
        return (java.lang.String) obj;
    }

    public final java.util.Set r() {
        if (this.f6374g == null) {
            return kotlin.collections.L.e();
        }
        java.util.LinkedHashSet linkedHashSet = new java.util.LinkedHashSet();
        kotlin.ranges.c j9 = kotlin.ranges.d.j(kotlin.ranges.d.k(0, this.f6374g.size()), 2);
        int b9 = j9.b();
        int c9 = j9.c();
        int d9 = j9.d();
        if ((d9 > 0 && b9 <= c9) || (d9 < 0 && c9 <= b9)) {
            while (true) {
                java.lang.Object obj = this.f6374g.get(b9);
                kotlin.jvm.internal.Intrinsics.c(obj);
                linkedHashSet.add(obj);
                if (b9 == c9) {
                    break;
                }
                b9 += d9;
            }
        }
        java.util.Set unmodifiableSet = j$.util.DesugarCollections.unmodifiableSet(linkedHashSet);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(unmodifiableSet, "unmodifiableSet(result)");
        return unmodifiableSet;
    }

    public final java.lang.String s(int i9) {
        java.util.List list = this.f6374g;
        if (list != null) {
            return (java.lang.String) list.get((i9 * 2) + 1);
        }
        throw new java.lang.IndexOutOfBoundsException();
    }

    public final int t() {
        java.util.List list = this.f6374g;
        if (list != null) {
            return list.size() / 2;
        }
        return 0;
    }

    public java.lang.String toString() {
        return this.f6376i;
    }

    public final java.lang.String u() {
        Z7.v.a l9 = l("/...");
        kotlin.jvm.internal.Intrinsics.c(l9);
        return l9.y("").k("").c().toString();
    }

    public final Z7.v v(java.lang.String link) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(link, "link");
        Z7.v.a l9 = l(link);
        if (l9 != null) {
            return l9.c();
        }
        return null;
    }

    public final java.lang.String w() {
        return this.f6368a;
    }

    public final java.net.URI x() {
        java.lang.String aVar = k().p().toString();
        try {
            return new java.net.URI(aVar);
        } catch (java.net.URISyntaxException e9) {
            try {
                java.net.URI create = java.net.URI.create(new kotlin.text.Regex("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]").replace(aVar, ""));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(create, "{\n      // Unlikely edge…Unexpected!\n      }\n    }");
                return create;
            } catch (java.lang.Exception unused) {
                throw new java.lang.RuntimeException(e9);
            }
        }
    }

    public final java.net.URL y() {
        try {
            return new java.net.URL(this.f6376i);
        } catch (java.net.MalformedURLException e9) {
            throw new java.lang.RuntimeException(e9);
        }
    }
}
