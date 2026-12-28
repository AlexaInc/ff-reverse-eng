package G0;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class a implements j {

    /* renamed from: c, reason: collision with root package name */
    public static final C0018a f745c = new C0018a(null);

    /* renamed from: a, reason: collision with root package name */
    private final String f746a;

    /* renamed from: b, reason: collision with root package name */
    private final Object[] f747b;

    /* renamed from: G0.a$a, reason: collision with other inner class name */
    public static final class C0018a {
        public /* synthetic */ C0018a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final void a(i iVar, int i5, Object obj) {
            if (obj == null) {
                iVar.y1(i5);
                return;
            }
            if (obj instanceof byte[]) {
                iVar.K0(i5, (byte[]) obj);
                return;
            }
            if (obj instanceof Float) {
                iVar.g0(i5, ((Number) obj).floatValue());
                return;
            }
            if (obj instanceof Double) {
                iVar.g0(i5, ((Number) obj).doubleValue());
                return;
            }
            if (obj instanceof Long) {
                iVar.D0(i5, ((Number) obj).longValue());
                return;
            }
            if (obj instanceof Integer) {
                iVar.D0(i5, ((Number) obj).intValue());
                return;
            }
            if (obj instanceof Short) {
                iVar.D0(i5, ((Number) obj).shortValue());
                return;
            }
            if (obj instanceof Byte) {
                iVar.D0(i5, ((Number) obj).byteValue());
                return;
            }
            if (obj instanceof String) {
                iVar.K(i5, (String) obj);
                return;
            }
            if (obj instanceof Boolean) {
                iVar.D0(i5, ((Boolean) obj).booleanValue() ? 1L : 0L);
                return;
            }
            throw new IllegalArgumentException("Cannot bind " + obj + " at index " + i5 + " Supported types: Null, ByteArray, Float, Double, Long, Int, Short, Byte, String");
        }

        public final void b(i iVar, Object[] objArr) {
            Intrinsics.checkNotNullParameter(iVar, "statement");
            if (objArr == null) {
                return;
            }
            int length = objArr.length;
            int i5 = 0;
            while (i5 < length) {
                Object obj = objArr[i5];
                i5++;
                a(iVar, i5, obj);
            }
        }

        private C0018a() {
        }
    }

    public a(String str, Object[] objArr) {
        Intrinsics.checkNotNullParameter(str, "query");
        this.f746a = str;
        this.f747b = objArr;
    }

    @Override // G0.j
    public String a() {
        return this.f746a;
    }

    @Override // G0.j
    public void b(i iVar) {
        Intrinsics.checkNotNullParameter(iVar, "statement");
        f745c.b(iVar, this.f747b);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(String str) {
        this(str, null);
        Intrinsics.checkNotNullParameter(str, "query");
    }
}
