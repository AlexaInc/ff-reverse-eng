package s8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class j extends s8.e {
    j() {
    }

    abstract boolean c(s8.j jVar);

    abstract void d(s8.h hVar);

    abstract int e();

    @Override // s8.e
    public final boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof s8.b) && c(((s8.b) obj).b());
    }

    @Override // s8.e
    public abstract int hashCode();

    @Override // s8.e, s8.b
    public s8.j b() {
        return this;
    }

    s8.j f() {
        return this;
    }
}
