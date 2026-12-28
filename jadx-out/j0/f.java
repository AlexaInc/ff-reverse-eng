package j0;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class f {

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final java.lang.String f25908a;

        public a(java.lang.String name) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
            this.f25908a = name;
        }

        public final java.lang.String a() {
            return this.f25908a;
        }

        public boolean equals(java.lang.Object obj) {
            if (obj instanceof j0.f.a) {
                return kotlin.jvm.internal.Intrinsics.a(this.f25908a, ((j0.f.a) obj).f25908a);
            }
            return false;
        }

        public int hashCode() {
            return this.f25908a.hashCode();
        }

        public java.lang.String toString() {
            return this.f25908a;
        }
    }

    public static final class b {
    }

    public abstract java.util.Map a();

    public abstract java.lang.Object b(j0.f.a aVar);

    public final j0.C2295c c() {
        return new j0.C2295c(kotlin.collections.F.v(a()), false);
    }

    public final j0.f d() {
        return new j0.C2295c(kotlin.collections.F.v(a()), true);
    }
}
