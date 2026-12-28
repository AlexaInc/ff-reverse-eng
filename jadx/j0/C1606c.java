package j0;

import G7.n;
import j0.f;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.F;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: j0.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1606c extends f {

    /* renamed from: a, reason: collision with root package name */
    private final Map f19380a;

    /* renamed from: b, reason: collision with root package name */
    private final C1605b f19381b;

    /* renamed from: j0.c$a */
    static final class a extends n implements Function1 {

        /* renamed from: b, reason: collision with root package name */
        public static final a f19382b = new a();

        a() {
            super(1);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(Map.Entry entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            Object value = entry.getValue();
            return "  " + ((f.a) entry.getKey()).a() + " = " + (value instanceof byte[] ? kotlin.collections.j.K((byte[]) value, ", ", "[", "]", 0, (CharSequence) null, (Function1) null, 56, (Object) null) : String.valueOf(entry.getValue()));
        }
    }

    public /* synthetic */ C1606c(Map map, boolean z5, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? new LinkedHashMap() : map, (i5 & 2) != 0 ? true : z5);
    }

    @Override // j0.f
    public Map a() {
        Pair pair;
        Set<Map.Entry> entrySet = this.f19380a.entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap(kotlin.ranges.d.b(F.e(CollectionsKt.v(entrySet, 10)), 16));
        for (Map.Entry entry : entrySet) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                Object key = entry.getKey();
                byte[] bArr = (byte[]) value;
                byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
                Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(this, size)");
                pair = new Pair(key, copyOf);
            } else {
                pair = new Pair(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(pair.c(), pair.d());
        }
        return AbstractC1604a.b(linkedHashMap);
    }

    @Override // j0.f
    public Object b(f.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "key");
        Object obj = this.f19380a.get(aVar);
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
        Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(this, size)");
        return copyOf;
    }

    public final void e() {
        if (this.f19381b.a()) {
            throw new IllegalStateException("Do mutate preferences once returned to DataStore.");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0066 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[LOOP:0: B:15:0x002e->B:30:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean equals(java.lang.Object r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof j0.C1606c
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            j0.c r6 = (j0.C1606c) r6
            java.util.Map r0 = r6.f19380a
            java.util.Map r2 = r5.f19380a
            r3 = 1
            if (r0 != r2) goto L10
            return r3
        L10:
            int r0 = r0.size()
            java.util.Map r2 = r5.f19380a
            int r2 = r2.size()
            if (r0 == r2) goto L1d
            return r1
        L1d:
            java.util.Map r6 = r6.f19380a
            boolean r0 = r6.isEmpty()
            if (r0 == 0) goto L26
            return r3
        L26:
            java.util.Set r6 = r6.entrySet()
            java.util.Iterator r6 = r6.iterator()
        L2e:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L67
            java.lang.Object r0 = r6.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.util.Map r2 = r5.f19380a
            java.lang.Object r4 = r0.getKey()
            java.lang.Object r2 = r2.get(r4)
            if (r2 == 0) goto L63
            java.lang.Object r0 = r0.getValue()
            boolean r4 = r0 instanceof byte[]
            if (r4 == 0) goto L5e
            boolean r4 = r2 instanceof byte[]
            if (r4 == 0) goto L63
            byte[] r0 = (byte[]) r0
            byte[] r2 = (byte[]) r2
            boolean r0 = java.util.Arrays.equals(r0, r2)
            if (r0 == 0) goto L63
            r0 = 1
            goto L64
        L5e:
            boolean r0 = kotlin.jvm.internal.Intrinsics.a(r0, r2)
            goto L64
        L63:
            r0 = 0
        L64:
            if (r0 != 0) goto L2e
            return r1
        L67:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: j0.C1606c.equals(java.lang.Object):boolean");
    }

    public final void f() {
        this.f19381b.b(true);
    }

    public final void g(f.b... bVarArr) {
        Intrinsics.checkNotNullParameter(bVarArr, "pairs");
        e();
        if (bVarArr.length <= 0) {
            return;
        }
        f.b bVar = bVarArr[0];
        throw null;
    }

    public final Object h(f.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "key");
        e();
        return this.f19380a.remove(aVar);
    }

    public int hashCode() {
        Iterator it = this.f19380a.entrySet().iterator();
        int i5 = 0;
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            i5 += value instanceof byte[] ? Arrays.hashCode((byte[]) value) : value.hashCode();
        }
        return i5;
    }

    public final void i(f.a aVar, Object obj) {
        Intrinsics.checkNotNullParameter(aVar, "key");
        j(aVar, obj);
    }

    public final void j(f.a aVar, Object obj) {
        Intrinsics.checkNotNullParameter(aVar, "key");
        e();
        if (obj == null) {
            h(aVar);
            return;
        }
        if (obj instanceof Set) {
            this.f19380a.put(aVar, AbstractC1604a.a((Set) obj));
            return;
        }
        if (!(obj instanceof byte[])) {
            this.f19380a.put(aVar, obj);
            return;
        }
        Map map = this.f19380a;
        byte[] bArr = (byte[]) obj;
        byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
        Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(this, size)");
        map.put(aVar, copyOf);
    }

    public String toString() {
        return CollectionsKt.V(this.f19380a.entrySet(), ",\n", "{\n", "\n}", 0, (CharSequence) null, a.f19382b, 24, (Object) null);
    }

    public C1606c(Map map, boolean z5) {
        Intrinsics.checkNotNullParameter(map, "preferencesMap");
        this.f19380a = map;
        this.f19381b = new C1605b(z5);
    }
}
