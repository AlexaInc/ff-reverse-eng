package C;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class f implements H7.a, Iterable {

    /* renamed from: e, reason: collision with root package name */
    public static final a f137e = new a(null);

    /* renamed from: f, reason: collision with root package name */
    private static final f f138f = new f(0, 0, 0, null);

    /* renamed from: a, reason: collision with root package name */
    private final long f139a;

    /* renamed from: b, reason: collision with root package name */
    private final long f140b;

    /* renamed from: c, reason: collision with root package name */
    private final int f141c;

    /* renamed from: d, reason: collision with root package name */
    private final int[] f142d;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final f a() {
            return f.f138f;
        }

        private a() {
        }
    }

    static final class b extends x7.k implements Function2 {

        /* renamed from: b, reason: collision with root package name */
        Object f143b;

        /* renamed from: c, reason: collision with root package name */
        int f144c;

        /* renamed from: d, reason: collision with root package name */
        int f145d;

        /* renamed from: e, reason: collision with root package name */
        int f146e;

        /* renamed from: f, reason: collision with root package name */
        private /* synthetic */ Object f147f;

        b(v7.c cVar) {
            super(2, cVar);
        }

        public final v7.c create(Object obj, v7.c cVar) {
            b bVar = f.this.new b(cVar);
            bVar.f147f = obj;
            return bVar;
        }

        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(M7.h hVar, v7.c cVar) {
            return create(hVar, cVar).invokeSuspend(Unit.a);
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

    private f(long j5, long j6, int i5, int[] iArr) {
        this.f139a = j5;
        this.f140b = j6;
        this.f141c = i5;
        this.f142d = iArr;
    }

    public final boolean g(int i5) {
        int[] iArr;
        int i6 = i5 - this.f141c;
        return (i6 < 0 || i6 >= 64) ? (i6 < 64 || i6 >= 128) ? i6 <= 0 && (iArr = this.f142d) != null && g.a(iArr, i5) >= 0 : ((1 << (i6 - 64)) & this.f139a) != 0 : ((1 << i6) & this.f140b) != 0;
    }

    public final int h(int i5) {
        int[] iArr = this.f142d;
        if (iArr != null) {
            return iArr[0];
        }
        long j5 = this.f140b;
        if (j5 != 0) {
            return this.f141c + Long.numberOfTrailingZeros(j5);
        }
        long j6 = this.f139a;
        return j6 != 0 ? this.f141c + 64 + Long.numberOfTrailingZeros(j6) : i5;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return M7.i.b(new b(null)).iterator();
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

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(" [");
        ArrayList arrayList = new ArrayList(CollectionsKt.v(this, 10));
        Iterator it = iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((Number) it.next()).intValue()));
        }
        sb.append(C.b.d(arrayList, null, null, null, 0, null, null, 63, null));
        sb.append(']');
        return sb.toString();
    }
}
