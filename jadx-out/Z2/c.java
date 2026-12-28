package Z2;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f5957a;

    private c(java.lang.String str) {
        if (str == null) {
            throw new java.lang.NullPointerException("name is null");
        }
        this.f5957a = str;
    }

    public static Z2.c b(java.lang.String str) {
        return new Z2.c(str);
    }

    public java.lang.String a() {
        return this.f5957a;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Z2.c) {
            return this.f5957a.equals(((Z2.c) obj).f5957a);
        }
        return false;
    }

    public int hashCode() {
        return this.f5957a.hashCode() ^ 1000003;
    }

    public java.lang.String toString() {
        return "Encoding{name=\"" + this.f5957a + "\"}";
    }
}
