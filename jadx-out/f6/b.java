package f6;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private final int f23903a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f23904b;

    /* renamed from: c, reason: collision with root package name */
    private final java.util.concurrent.Executor f23905c;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private int f23906a = 0;

        /* renamed from: b, reason: collision with root package name */
        private boolean f23907b;

        /* renamed from: c, reason: collision with root package name */
        private java.util.concurrent.Executor f23908c;

        public f6.b a() {
            return new f6.b(this.f23906a, this.f23907b, this.f23908c, null, null);
        }

        public f6.b.a b(int i9, int... iArr) {
            this.f23906a = i9;
            if (iArr != null) {
                for (int i10 : iArr) {
                    this.f23906a = i10 | this.f23906a;
                }
            }
            return this;
        }
    }

    /* synthetic */ b(int i9, boolean z9, java.util.concurrent.Executor executor, f6.d dVar, f6.e eVar) {
        this.f23903a = i9;
        this.f23904b = z9;
        this.f23905c = executor;
    }

    public final int a() {
        return this.f23903a;
    }

    public final f6.d b() {
        return null;
    }

    public final java.util.concurrent.Executor c() {
        return this.f23905c;
    }

    public final boolean d() {
        return this.f23904b;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f6.b)) {
            return false;
        }
        f6.b bVar = (f6.b) obj;
        return this.f23903a == bVar.f23903a && this.f23904b == bVar.f23904b && z3.AbstractC3517i.a(this.f23905c, bVar.f23905c) && z3.AbstractC3517i.a(null, null);
    }

    public int hashCode() {
        return z3.AbstractC3517i.b(java.lang.Integer.valueOf(this.f23903a), java.lang.Boolean.valueOf(this.f23904b), this.f23905c, null);
    }
}
