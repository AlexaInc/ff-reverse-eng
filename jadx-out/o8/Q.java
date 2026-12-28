package o8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class Q implements java.lang.Comparable {

    /* renamed from: b, reason: collision with root package name */
    public static final o8.Q.a f29903b = new o8.Q.a(null);

    /* renamed from: c, reason: collision with root package name */
    public static final java.lang.String f29904c;

    /* renamed from: a, reason: collision with root package name */
    private final o8.C3068h f29905a;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ o8.Q d(o8.Q.a aVar, java.io.File file, boolean z9, int i9, java.lang.Object obj) {
            if ((i9 & 1) != 0) {
                z9 = false;
            }
            return aVar.a(file, z9);
        }

        public static /* synthetic */ o8.Q e(o8.Q.a aVar, java.lang.String str, boolean z9, int i9, java.lang.Object obj) {
            if ((i9 & 1) != 0) {
                z9 = false;
            }
            return aVar.b(str, z9);
        }

        public static /* synthetic */ o8.Q f(o8.Q.a aVar, java.nio.file.Path path, boolean z9, int i9, java.lang.Object obj) {
            if ((i9 & 1) != 0) {
                z9 = false;
            }
            return aVar.c(path, z9);
        }

        public final o8.Q a(java.io.File file, boolean z9) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(file, "<this>");
            java.lang.String file2 = file.toString();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(file2, "toString(...)");
            return b(file2, z9);
        }

        public final o8.Q b(java.lang.String str, boolean z9) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "<this>");
            return p8.d.k(str, z9);
        }

        public final o8.Q c(java.nio.file.Path path, boolean z9) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(path, "<this>");
            return b(path.toString(), z9);
        }

        private a() {
        }
    }

    static {
        java.lang.String separator = java.io.File.separator;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(separator, "separator");
        f29904c = separator;
    }

    public Q(o8.C3068h bytes) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bytes, "bytes");
        this.f29905a = bytes;
    }

    public static /* synthetic */ o8.Q q(o8.Q q9, o8.Q q10, boolean z9, int i9, java.lang.Object obj) {
        if ((i9 & 2) != 0) {
            z9 = false;
        }
        return q9.m(q10, z9);
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(o8.Q other) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(other, "other");
        return b().compareTo(other.b());
    }

    public final o8.C3068h b() {
        return this.f29905a;
    }

    public final o8.Q c() {
        int o9;
        o9 = p8.d.o(this);
        if (o9 == -1) {
            return null;
        }
        return new o8.Q(b().F(0, o9));
    }

    public final java.util.List d() {
        int o9;
        java.util.ArrayList arrayList = new java.util.ArrayList();
        o9 = p8.d.o(this);
        if (o9 == -1) {
            o9 = 0;
        } else if (o9 < b().D() && b().e(o9) == 92) {
            o9++;
        }
        int D9 = b().D();
        int i9 = o9;
        while (o9 < D9) {
            if (b().e(o9) == 47 || b().e(o9) == 92) {
                arrayList.add(b().F(i9, o9));
                i9 = o9 + 1;
            }
            o9++;
        }
        if (i9 < b().D()) {
            arrayList.add(b().F(i9, b().D()));
        }
        return arrayList;
    }

    public final boolean e() {
        int o9;
        o9 = p8.d.o(this);
        return o9 != -1;
    }

    public boolean equals(java.lang.Object obj) {
        return (obj instanceof o8.Q) && kotlin.jvm.internal.Intrinsics.a(((o8.Q) obj).b(), b());
    }

    public final java.lang.String f() {
        return g().I();
    }

    public final o8.C3068h g() {
        int l9;
        l9 = p8.d.l(this);
        return l9 != -1 ? o8.C3068h.G(b(), l9 + 1, 0, 2, null) : (t() == null || b().D() != 2) ? b() : o8.C3068h.f29969e;
    }

    public final o8.Q h() {
        return f29903b.b(toString(), true);
    }

    public int hashCode() {
        return b().hashCode();
    }

    public final o8.Q j() {
        o8.C3068h c3068h;
        o8.C3068h c3068h2;
        o8.C3068h c3068h3;
        boolean n9;
        int l9;
        o8.C3068h c3068h4;
        o8.C3068h c3068h5;
        o8.C3068h b9 = b();
        c3068h = p8.d.f30181d;
        if (!kotlin.jvm.internal.Intrinsics.a(b9, c3068h)) {
            o8.C3068h b10 = b();
            c3068h2 = p8.d.f30178a;
            if (!kotlin.jvm.internal.Intrinsics.a(b10, c3068h2)) {
                o8.C3068h b11 = b();
                c3068h3 = p8.d.f30179b;
                if (!kotlin.jvm.internal.Intrinsics.a(b11, c3068h3)) {
                    n9 = p8.d.n(this);
                    if (!n9) {
                        l9 = p8.d.l(this);
                        if (l9 == 2 && t() != null) {
                            if (b().D() == 3) {
                                return null;
                            }
                            return new o8.Q(o8.C3068h.G(b(), 0, 3, 1, null));
                        }
                        if (l9 == 1) {
                            o8.C3068h b12 = b();
                            c3068h5 = p8.d.f30179b;
                            if (b12.E(c3068h5)) {
                                return null;
                            }
                        }
                        if (l9 == -1 && t() != null) {
                            if (b().D() == 2) {
                                return null;
                            }
                            return new o8.Q(o8.C3068h.G(b(), 0, 2, 1, null));
                        }
                        if (l9 != -1) {
                            return l9 == 0 ? new o8.Q(o8.C3068h.G(b(), 0, 1, 1, null)) : new o8.Q(o8.C3068h.G(b(), 0, l9, 1, null));
                        }
                        c3068h4 = p8.d.f30181d;
                        return new o8.Q(c3068h4);
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x007b, code lost:
    
        r9 = p8.d.m(r8);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final o8.Q k(o8.Q r9) {
        /*
            r8 = this;
            java.lang.String r0 = "other"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            o8.Q r0 = r8.c()
            o8.Q r1 = r9.c()
            boolean r0 = kotlin.jvm.internal.Intrinsics.a(r0, r1)
            java.lang.String r1 = " and "
            if (r0 == 0) goto Ld6
            java.util.List r0 = r8.d()
            java.util.List r2 = r9.d()
            int r3 = r0.size()
            int r4 = r2.size()
            int r3 = java.lang.Math.min(r3, r4)
            r4 = 0
            r5 = 0
        L2b:
            if (r5 >= r3) goto L3e
            java.lang.Object r6 = r0.get(r5)
            java.lang.Object r7 = r2.get(r5)
            boolean r6 = kotlin.jvm.internal.Intrinsics.a(r6, r7)
            if (r6 == 0) goto L3e
            int r5 = r5 + 1
            goto L2b
        L3e:
            if (r5 != r3) goto L5d
            o8.h r3 = r8.b()
            int r3 = r3.D()
            o8.h r6 = r9.b()
            int r6 = r6.D()
            if (r3 != r6) goto L5d
            o8.Q$a r9 = o8.Q.f29903b
            java.lang.String r0 = "."
            r1 = 0
            r2 = 1
            o8.Q r9 = o8.Q.a.e(r9, r0, r4, r2, r1)
            return r9
        L5d:
            int r3 = r2.size()
            java.util.List r3 = r2.subList(r5, r3)
            o8.h r6 = p8.d.c()
            int r3 = r3.indexOf(r6)
            r6 = -1
            if (r3 != r6) goto Lb5
            o8.e r1 = new o8.e
            r1.<init>()
            o8.h r9 = p8.d.f(r9)
            if (r9 != 0) goto L87
            o8.h r9 = p8.d.f(r8)
            if (r9 != 0) goto L87
            java.lang.String r9 = o8.Q.f29904c
            o8.h r9 = p8.d.i(r9)
        L87:
            int r2 = r2.size()
            r3 = r5
        L8c:
            if (r3 >= r2) goto L9b
            o8.h r6 = p8.d.c()
            r1.u1(r6)
            r1.u1(r9)
            int r3 = r3 + 1
            goto L8c
        L9b:
            int r2 = r0.size()
        L9f:
            if (r5 >= r2) goto Lb0
            java.lang.Object r3 = r0.get(r5)
            o8.h r3 = (o8.C3068h) r3
            r1.u1(r3)
            r1.u1(r9)
            int r5 = r5 + 1
            goto L9f
        Lb0:
            o8.Q r9 = p8.d.q(r1, r4)
            return r9
        Lb5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = "Impossible relative path to resolve: "
            r0.append(r2)
            r0.append(r8)
            r0.append(r1)
            r0.append(r9)
            java.lang.String r9 = r0.toString()
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r9 = r9.toString()
            r0.<init>(r9)
            throw r0
        Ld6:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = "Paths of different roots cannot be relative to each other: "
            r0.append(r2)
            r0.append(r8)
            r0.append(r1)
            r0.append(r9)
            java.lang.String r9 = r0.toString()
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r9 = r9.toString()
            r0.<init>(r9)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: o8.Q.k(o8.Q):o8.Q");
    }

    public final o8.Q l(java.lang.String child) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(child, "child");
        return p8.d.j(this, p8.d.q(new o8.C3065e().O0(child), false), false);
    }

    public final o8.Q m(o8.Q child, boolean z9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(child, "child");
        return p8.d.j(this, child, z9);
    }

    public final java.io.File r() {
        return new java.io.File(toString());
    }

    public final java.nio.file.Path s() {
        java.nio.file.Path path;
        path = java.nio.file.Paths.get(toString(), new java.lang.String[0]);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(path, "get(...)");
        return path;
    }

    public final java.lang.Character t() {
        o8.C3068h c3068h;
        o8.C3068h b9 = b();
        c3068h = p8.d.f30178a;
        if (o8.C3068h.q(b9, c3068h, 0, 2, null) != -1 || b().D() < 2 || b().e(1) != 58) {
            return null;
        }
        char e9 = (char) b().e(0);
        if (('a' > e9 || e9 >= '{') && ('A' > e9 || e9 >= '[')) {
            return null;
        }
        return java.lang.Character.valueOf(e9);
    }

    public java.lang.String toString() {
        return b().I();
    }
}
