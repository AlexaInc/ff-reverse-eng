package U0;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class b {

    public static final class a extends b {

        /* renamed from: a, reason: collision with root package name */
        public static final a f2647a = new a();

        private a() {
            super(null);
        }
    }

    /* renamed from: U0.b$b, reason: collision with other inner class name */
    public static final class C0053b extends b {

        /* renamed from: a, reason: collision with root package name */
        private final int f2648a;

        public C0053b(int i5) {
            super(null);
            this.f2648a = i5;
        }

        public final int a() {
            return this.f2648a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C0053b) && this.f2648a == ((C0053b) obj).f2648a;
        }

        public int hashCode() {
            return this.f2648a;
        }

        public String toString() {
            return "ConstraintsNotMet(reason=" + this.f2648a + ')';
        }
    }

    public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private b() {
    }
}
