package G0;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class a implements G0.j {

    /* renamed from: c, reason: collision with root package name */
    public static final G0.a.C0024a f1077c = new G0.a.C0024a(null);

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f1078a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.Object[] f1079b;

    /* renamed from: G0.a$a, reason: collision with other inner class name */
    public static final class C0024a {
        public /* synthetic */ C0024a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final void a(G0.i iVar, int i9, java.lang.Object obj) {
            if (obj == null) {
                iVar.y1(i9);
                return;
            }
            if (obj instanceof byte[]) {
                iVar.K0(i9, (byte[]) obj);
                return;
            }
            if (obj instanceof java.lang.Float) {
                iVar.g0(i9, ((java.lang.Number) obj).floatValue());
                return;
            }
            if (obj instanceof java.lang.Double) {
                iVar.g0(i9, ((java.lang.Number) obj).doubleValue());
                return;
            }
            if (obj instanceof java.lang.Long) {
                iVar.D0(i9, ((java.lang.Number) obj).longValue());
                return;
            }
            if (obj instanceof java.lang.Integer) {
                iVar.D0(i9, ((java.lang.Number) obj).intValue());
                return;
            }
            if (obj instanceof java.lang.Short) {
                iVar.D0(i9, ((java.lang.Number) obj).shortValue());
                return;
            }
            if (obj instanceof java.lang.Byte) {
                iVar.D0(i9, ((java.lang.Number) obj).byteValue());
                return;
            }
            if (obj instanceof java.lang.String) {
                iVar.K(i9, (java.lang.String) obj);
                return;
            }
            if (obj instanceof java.lang.Boolean) {
                iVar.D0(i9, ((java.lang.Boolean) obj).booleanValue() ? 1L : 0L);
                return;
            }
            throw new java.lang.IllegalArgumentException("Cannot bind " + obj + " at index " + i9 + " Supported types: Null, ByteArray, Float, Double, Long, Int, Short, Byte, String");
        }

        public final void b(G0.i statement, java.lang.Object[] objArr) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(statement, "statement");
            if (objArr == null) {
                return;
            }
            int length = objArr.length;
            int i9 = 0;
            while (i9 < length) {
                java.lang.Object obj = objArr[i9];
                i9++;
                a(statement, i9, obj);
            }
        }

        private C0024a() {
        }
    }

    public a(java.lang.String query, java.lang.Object[] objArr) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(query, "query");
        this.f1078a = query;
        this.f1079b = objArr;
    }

    @Override // G0.j
    public java.lang.String a() {
        return this.f1078a;
    }

    @Override // G0.j
    public void b(G0.i statement) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(statement, "statement");
        f1077c.b(statement, this.f1079b);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(java.lang.String query) {
        this(query, null);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(query, "query");
    }
}
