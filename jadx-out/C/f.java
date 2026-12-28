package C;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class f implements H7.a, java.lang.Iterable {

    /* renamed from: e, reason: collision with root package name */
    public static final C.f.a f212e = new C.f.a(null);

    /* renamed from: f, reason: collision with root package name */
    private static final C.f f213f = new C.f(0, 0, 0, null);

    /* renamed from: a, reason: collision with root package name */
    private final long f214a;

    /* renamed from: b, reason: collision with root package name */
    private final long f215b;

    /* renamed from: c, reason: collision with root package name */
    private final int f216c;

    /* renamed from: d, reason: collision with root package name */
    private final int[] f217d;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final C.f a() {
            return C.f.f213f;
        }

        private a() {
        }
    }

    static final class b extends x7.k implements kotlin.jvm.functions.Function2 {

        /* renamed from: b, reason: collision with root package name */
        java.lang.Object f218b;

        /* renamed from: c, reason: collision with root package name */
        int f219c;

        /* renamed from: d, reason: collision with root package name */
        int f220d;

        /* renamed from: e, reason: collision with root package name */
        int f221e;

        /* renamed from: f, reason: collision with root package name */
        private /* synthetic */ java.lang.Object f222f;

        b(v7.InterfaceC3351c interfaceC3351c) {
            super(2, interfaceC3351c);
        }

        @Override // x7.AbstractC3459a
        public final v7.InterfaceC3351c create(java.lang.Object obj, v7.InterfaceC3351c interfaceC3351c) {
            C.f.b bVar = C.f.this.new b(interfaceC3351c);
            bVar.f222f = obj;
            return bVar;
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final java.lang.Object invoke(M7.h hVar, v7.InterfaceC3351c interfaceC3351c) {
            return ((C.f.b) create(hVar, interfaceC3351c)).invokeSuspend(kotlin.Unit.f27331a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:27:0x00b4, code lost:
        
            if (r13.b(r4, r19) == r1) goto L40;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x0079, code lost:
        
            if (r15.b(r4, r19) == r1) goto L40;
         */
        /* JADX WARN: Removed duplicated region for block: B:10:0x00c7  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x0090  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x00b9  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x00c4  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x0063  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x007f  */
        /* JADX WARN: Removed duplicated region for block: B:40:0x008c  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x00d2 -> B:8:0x00f2). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x00f0 -> B:7:0x00f1). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x009b -> B:22:0x00b7). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00b4 -> B:22:0x00b7). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x0079 -> B:33:0x007d). Please report as a decompilation issue!!! */
        @Override // x7.AbstractC3459a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r20) {
            /*
                Method dump skipped, instructions count: 247
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: C.f.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    private f(long j9, long j10, int i9, int[] iArr) {
        this.f214a = j9;
        this.f215b = j10;
        this.f216c = i9;
        this.f217d = iArr;
    }

    public final boolean g(int i9) {
        int[] iArr;
        int i10 = i9 - this.f216c;
        return (i10 < 0 || i10 >= 64) ? (i10 < 64 || i10 >= 128) ? i10 <= 0 && (iArr = this.f217d) != null && C.g.a(iArr, i9) >= 0 : ((1 << (i10 - 64)) & this.f214a) != 0 : ((1 << i10) & this.f215b) != 0;
    }

    public final int h(int i9) {
        int[] iArr = this.f217d;
        if (iArr != null) {
            return iArr[0];
        }
        long j9 = this.f215b;
        if (j9 != 0) {
            return this.f216c + java.lang.Long.numberOfTrailingZeros(j9);
        }
        long j10 = this.f214a;
        return j10 != 0 ? this.f216c + 64 + java.lang.Long.numberOfTrailingZeros(j10) : i9;
    }

    @Override // java.lang.Iterable
    public java.util.Iterator iterator() {
        return M7.i.b(new C.f.b(null)).iterator();
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final C.f j(int r22) {
        /*
            Method dump skipped, instructions count: 270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: C.f.j(int):C.f");
    }

    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append(super.toString());
        sb.append(" [");
        java.util.ArrayList arrayList = new java.util.ArrayList(kotlin.collections.CollectionsKt.v(this, 10));
        java.util.Iterator it = iterator();
        while (it.hasNext()) {
            arrayList.add(java.lang.String.valueOf(((java.lang.Number) it.next()).intValue()));
        }
        sb.append(C.b.d(arrayList, null, null, null, 0, null, null, 63, null));
        sb.append(']');
        return sb.toString();
    }
}
