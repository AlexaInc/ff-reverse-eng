package C7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class e implements kotlin.sequences.Sequence {

    /* renamed from: a, reason: collision with root package name */
    private final java.io.File f454a;

    /* renamed from: b, reason: collision with root package name */
    private final kotlin.io.FileWalkDirection f455b;

    /* renamed from: c, reason: collision with root package name */
    private final kotlin.jvm.functions.Function1 f456c;

    /* renamed from: d, reason: collision with root package name */
    private final kotlin.jvm.functions.Function1 f457d;

    /* renamed from: e, reason: collision with root package name */
    private final kotlin.jvm.functions.Function2 f458e;

    /* renamed from: f, reason: collision with root package name */
    private final int f459f;

    private static abstract class a extends C7.e.c {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(java.io.File rootDir) {
            super(rootDir);
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(rootDir, "rootDir");
        }
    }

    private final class b extends kotlin.collections.AbstractC2694c {

        /* renamed from: c, reason: collision with root package name */
        private final java.util.ArrayDeque f460c;

        private final class a extends C7.e.a {

            /* renamed from: b, reason: collision with root package name */
            private boolean f462b;

            /* renamed from: c, reason: collision with root package name */
            private java.io.File[] f463c;

            /* renamed from: d, reason: collision with root package name */
            private int f464d;

            /* renamed from: e, reason: collision with root package name */
            private boolean f465e;

            /* renamed from: f, reason: collision with root package name */
            final /* synthetic */ C7.e.b f466f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C7.e.b bVar, java.io.File rootDir) {
                super(rootDir);
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(rootDir, "rootDir");
                this.f466f = bVar;
            }

            @Override // C7.e.c
            public java.io.File b() {
                if (!this.f465e && this.f463c == null) {
                    kotlin.jvm.functions.Function1 function1 = C7.e.this.f456c;
                    if (function1 != null && !((java.lang.Boolean) function1.invoke(a())).booleanValue()) {
                        return null;
                    }
                    java.io.File[] listFiles = a().listFiles();
                    this.f463c = listFiles;
                    if (listFiles == null) {
                        kotlin.jvm.functions.Function2 function2 = C7.e.this.f458e;
                        if (function2 != null) {
                            function2.invoke(a(), new C7.a(a(), null, "Cannot list files in a directory", 2, null));
                        }
                        this.f465e = true;
                    }
                }
                java.io.File[] fileArr = this.f463c;
                if (fileArr != null) {
                    int i9 = this.f464d;
                    kotlin.jvm.internal.Intrinsics.c(fileArr);
                    if (i9 < fileArr.length) {
                        java.io.File[] fileArr2 = this.f463c;
                        kotlin.jvm.internal.Intrinsics.c(fileArr2);
                        int i10 = this.f464d;
                        this.f464d = i10 + 1;
                        return fileArr2[i10];
                    }
                }
                if (!this.f462b) {
                    this.f462b = true;
                    return a();
                }
                kotlin.jvm.functions.Function1 function12 = C7.e.this.f457d;
                if (function12 != null) {
                    function12.invoke(a());
                }
                return null;
            }
        }

        /* renamed from: C7.e$b$b, reason: collision with other inner class name */
        private final class C0016b extends C7.e.c {

            /* renamed from: b, reason: collision with root package name */
            private boolean f467b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ C7.e.b f468c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0016b(C7.e.b bVar, java.io.File rootFile) {
                super(rootFile);
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(rootFile, "rootFile");
                this.f468c = bVar;
            }

            @Override // C7.e.c
            public java.io.File b() {
                if (this.f467b) {
                    return null;
                }
                this.f467b = true;
                return a();
            }
        }

        private final class c extends C7.e.a {

            /* renamed from: b, reason: collision with root package name */
            private boolean f469b;

            /* renamed from: c, reason: collision with root package name */
            private java.io.File[] f470c;

            /* renamed from: d, reason: collision with root package name */
            private int f471d;

            /* renamed from: e, reason: collision with root package name */
            final /* synthetic */ C7.e.b f472e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(C7.e.b bVar, java.io.File rootDir) {
                super(rootDir);
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(rootDir, "rootDir");
                this.f472e = bVar;
            }

            /* JADX WARN: Code restructure failed: missing block: B:29:0x007e, code lost:
            
                if (r0.length == 0) goto L31;
             */
            @Override // C7.e.c
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public java.io.File b() {
                /*
                    r9 = this;
                    boolean r0 = r9.f469b
                    r1 = 0
                    if (r0 != 0) goto L28
                    C7.e$b r0 = r9.f472e
                    C7.e r0 = C7.e.this
                    kotlin.jvm.functions.Function1 r0 = C7.e.d(r0)
                    if (r0 == 0) goto L20
                    java.io.File r2 = r9.a()
                    java.lang.Object r0 = r0.invoke(r2)
                    java.lang.Boolean r0 = (java.lang.Boolean) r0
                    boolean r0 = r0.booleanValue()
                    if (r0 != 0) goto L20
                    return r1
                L20:
                    r0 = 1
                    r9.f469b = r0
                    java.io.File r0 = r9.a()
                    return r0
                L28:
                    java.io.File[] r0 = r9.f470c
                    if (r0 == 0) goto L47
                    int r2 = r9.f471d
                    kotlin.jvm.internal.Intrinsics.c(r0)
                    int r0 = r0.length
                    if (r2 >= r0) goto L35
                    goto L47
                L35:
                    C7.e$b r0 = r9.f472e
                    C7.e r0 = C7.e.this
                    kotlin.jvm.functions.Function1 r0 = C7.e.f(r0)
                    if (r0 == 0) goto L46
                    java.io.File r2 = r9.a()
                    r0.invoke(r2)
                L46:
                    return r1
                L47:
                    java.io.File[] r0 = r9.f470c
                    if (r0 != 0) goto L92
                    java.io.File r0 = r9.a()
                    java.io.File[] r0 = r0.listFiles()
                    r9.f470c = r0
                    if (r0 != 0) goto L76
                    C7.e$b r0 = r9.f472e
                    C7.e r0 = C7.e.this
                    kotlin.jvm.functions.Function2 r0 = C7.e.e(r0)
                    if (r0 == 0) goto L76
                    java.io.File r2 = r9.a()
                    C7.a r3 = new C7.a
                    java.io.File r4 = r9.a()
                    r7 = 2
                    r8 = 0
                    r5 = 0
                    java.lang.String r6 = "Cannot list files in a directory"
                    r3.<init>(r4, r5, r6, r7, r8)
                    r0.invoke(r2, r3)
                L76:
                    java.io.File[] r0 = r9.f470c
                    if (r0 == 0) goto L80
                    kotlin.jvm.internal.Intrinsics.c(r0)
                    int r0 = r0.length
                    if (r0 != 0) goto L92
                L80:
                    C7.e$b r0 = r9.f472e
                    C7.e r0 = C7.e.this
                    kotlin.jvm.functions.Function1 r0 = C7.e.f(r0)
                    if (r0 == 0) goto L91
                    java.io.File r2 = r9.a()
                    r0.invoke(r2)
                L91:
                    return r1
                L92:
                    java.io.File[] r0 = r9.f470c
                    kotlin.jvm.internal.Intrinsics.c(r0)
                    int r1 = r9.f471d
                    int r2 = r1 + 1
                    r9.f471d = r2
                    r0 = r0[r1]
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: C7.e.b.c.b():java.io.File");
            }
        }

        public /* synthetic */ class d {

            /* renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f473a;

            static {
                int[] iArr = new int[kotlin.io.FileWalkDirection.values().length];
                try {
                    iArr[kotlin.io.FileWalkDirection.f27368a.ordinal()] = 1;
                } catch (java.lang.NoSuchFieldError unused) {
                }
                try {
                    iArr[kotlin.io.FileWalkDirection.f27369b.ordinal()] = 2;
                } catch (java.lang.NoSuchFieldError unused2) {
                }
                f473a = iArr;
            }
        }

        public b() {
            java.util.ArrayDeque arrayDeque = new java.util.ArrayDeque();
            this.f460c = arrayDeque;
            if (C7.e.this.f454a.isDirectory()) {
                arrayDeque.push(e(C7.e.this.f454a));
            } else if (C7.e.this.f454a.isFile()) {
                arrayDeque.push(new C7.e.b.C0016b(this, C7.e.this.f454a));
            } else {
                b();
            }
        }

        private final C7.e.a e(java.io.File file) {
            int i9 = C7.e.b.d.f473a[C7.e.this.f455b.ordinal()];
            if (i9 == 1) {
                return new C7.e.b.c(this, file);
            }
            if (i9 == 2) {
                return new C7.e.b.a(this, file);
            }
            throw new s7.C3241n();
        }

        private final java.io.File f() {
            java.io.File b9;
            while (true) {
                C7.e.c cVar = (C7.e.c) this.f460c.peek();
                if (cVar == null) {
                    return null;
                }
                b9 = cVar.b();
                if (b9 == null) {
                    this.f460c.pop();
                } else {
                    if (kotlin.jvm.internal.Intrinsics.a(b9, cVar.a()) || !b9.isDirectory() || this.f460c.size() >= C7.e.this.f459f) {
                        break;
                    }
                    this.f460c.push(e(b9));
                }
            }
            return b9;
        }

        @Override // kotlin.collections.AbstractC2694c
        protected void a() {
            java.io.File f9 = f();
            if (f9 != null) {
                c(f9);
            } else {
                b();
            }
        }
    }

    private static abstract class c {

        /* renamed from: a, reason: collision with root package name */
        private final java.io.File f474a;

        public c(java.io.File root) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(root, "root");
            this.f474a = root;
        }

        public final java.io.File a() {
            return this.f474a;
        }

        public abstract java.io.File b();
    }

    private e(java.io.File file, kotlin.io.FileWalkDirection fileWalkDirection, kotlin.jvm.functions.Function1 function1, kotlin.jvm.functions.Function1 function12, kotlin.jvm.functions.Function2 function2, int i9) {
        this.f454a = file;
        this.f455b = fileWalkDirection;
        this.f456c = function1;
        this.f457d = function12;
        this.f458e = function2;
        this.f459f = i9;
    }

    @Override // kotlin.sequences.Sequence
    public java.util.Iterator iterator() {
        return new C7.e.b();
    }

    /* synthetic */ e(java.io.File file, kotlin.io.FileWalkDirection fileWalkDirection, kotlin.jvm.functions.Function1 function1, kotlin.jvm.functions.Function1 function12, kotlin.jvm.functions.Function2 function2, int i9, int i10, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(file, (i10 & 2) != 0 ? kotlin.io.FileWalkDirection.f27368a : fileWalkDirection, function1, function12, function2, (i10 & 32) != 0 ? com.google.protobuf.Reader.READ_DONE : i9);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public e(java.io.File start, kotlin.io.FileWalkDirection direction) {
        this(start, direction, null, null, null, 0, 32, null);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(start, "start");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(direction, "direction");
    }
}
