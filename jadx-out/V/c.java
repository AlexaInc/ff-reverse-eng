package V;

/* loaded from: /home/user/ff_apk/classes.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public final java.lang.Object f4984a;

    /* renamed from: b, reason: collision with root package name */
    public final java.lang.Object f4985b;

    public c(java.lang.Object obj, java.lang.Object obj2) {
        this.f4984a = obj;
        this.f4985b = obj2;
    }

    public static V.c a(java.lang.Object obj, java.lang.Object obj2) {
        return new V.c(obj, obj2);
    }

    public boolean equals(java.lang.Object obj) {
        if (!(obj instanceof V.c)) {
            return false;
        }
        V.c cVar = (V.c) obj;
        return V.b.a(cVar.f4984a, this.f4984a) && V.b.a(cVar.f4985b, this.f4985b);
    }

    public int hashCode() {
        java.lang.Object obj = this.f4984a;
        int hashCode = obj == null ? 0 : obj.hashCode();
        java.lang.Object obj2 = this.f4985b;
        return hashCode ^ (obj2 != null ? obj2.hashCode() : 0);
    }

    public java.lang.String toString() {
        return "Pair{" + this.f4984a + " " + this.f4985b + "}";
    }
}
