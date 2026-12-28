package kotlin.reflect;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class KTypeProjection {

    /* renamed from: b, reason: collision with root package name */
    @org.jetbrains.annotations.NotNull
    public static final kotlin.reflect.KTypeProjection.a f27388b = new kotlin.reflect.KTypeProjection.a(null);

    /* renamed from: c, reason: collision with root package name */
    public static final kotlin.reflect.KTypeProjection f27389c = new kotlin.reflect.KTypeProjection(null, null);

    /* renamed from: a, reason: collision with root package name */
    private final L7.k f27390a;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f27391a;

        static {
            int[] iArr = new int[L7.k.values().length];
            try {
                iArr[L7.k.f2111a.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[L7.k.f2112b.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr[L7.k.f2113c.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            f27391a = iArr;
        }
    }

    public KTypeProjection(L7.k kVar, L7.j jVar) {
        java.lang.String str;
        this.f27390a = kVar;
        if (kVar == null) {
            return;
        }
        if (kVar == null) {
            str = "Star projection must have no type specified.";
        } else {
            str = "The projection variance " + kVar + " requires type to be specified.";
        }
        throw new java.lang.IllegalArgumentException(str.toString());
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof kotlin.reflect.KTypeProjection) && this.f27390a == ((kotlin.reflect.KTypeProjection) obj).f27390a && kotlin.jvm.internal.Intrinsics.a(null, null);
    }

    public int hashCode() {
        L7.k kVar = this.f27390a;
        return (kVar == null ? 0 : kVar.hashCode()) * 31;
    }

    public java.lang.String toString() {
        L7.k kVar = this.f27390a;
        int i9 = kVar == null ? -1 : kotlin.reflect.KTypeProjection.b.f27391a[kVar.ordinal()];
        if (i9 == -1) {
            return "*";
        }
        if (i9 == 1) {
            return "null";
        }
        if (i9 == 2) {
            return "in " + ((java.lang.Object) null);
        }
        if (i9 != 3) {
            throw new s7.C3241n();
        }
        return "out " + ((java.lang.Object) null);
    }
}
