package q5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.Class f30283a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.Class f30284b;

    private @interface a {
    }

    public t(java.lang.Class cls, java.lang.Class cls2) {
        this.f30283a = cls;
        this.f30284b = cls2;
    }

    public static q5.t a(java.lang.Class cls, java.lang.Class cls2) {
        return new q5.t(cls, cls2);
    }

    public static q5.t b(java.lang.Class cls) {
        return new q5.t(q5.t.a.class, cls);
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || q5.t.class != obj.getClass()) {
            return false;
        }
        q5.t tVar = (q5.t) obj;
        if (this.f30284b.equals(tVar.f30284b)) {
            return this.f30283a.equals(tVar.f30283a);
        }
        return false;
    }

    public int hashCode() {
        return (this.f30284b.hashCode() * 31) + this.f30283a.hashCode();
    }

    public java.lang.String toString() {
        if (this.f30283a == q5.t.a.class) {
            return this.f30284b.getName();
        }
        return "@" + this.f30283a.getName() + " " + this.f30284b.getName();
    }
}
