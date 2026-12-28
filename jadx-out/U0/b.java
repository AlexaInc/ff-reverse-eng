package U0;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class b {

    public static final class a extends U0.b {

        /* renamed from: a, reason: collision with root package name */
        public static final U0.b.a f4708a = new U0.b.a();

        private a() {
            super(null);
        }
    }

    /* renamed from: U0.b$b, reason: collision with other inner class name */
    public static final class C0098b extends U0.b {

        /* renamed from: a, reason: collision with root package name */
        private final int f4709a;

        public C0098b(int i9) {
            super(null);
            this.f4709a = i9;
        }

        public final int a() {
            return this.f4709a;
        }

        public boolean equals(java.lang.Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof U0.b.C0098b) && this.f4709a == ((U0.b.C0098b) obj).f4709a;
        }

        public int hashCode() {
            return this.f4709a;
        }

        public java.lang.String toString() {
            return "ConstraintsNotMet(reason=" + this.f4709a + ')';
        }
    }

    public /* synthetic */ b(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private b() {
    }
}
