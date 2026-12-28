package V;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public final Object f2903a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f2904b;

    public c(Object obj, Object obj2) {
        this.f2903a = obj;
        this.f2904b = obj2;
    }

    public static c a(Object obj, Object obj2) {
        return new c(obj, obj2);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return b.a(cVar.f2903a, this.f2903a) && b.a(cVar.f2904b, this.f2904b);
    }

    public int hashCode() {
        Object obj = this.f2903a;
        int hashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.f2904b;
        return hashCode ^ (obj2 != null ? obj2.hashCode() : 0);
    }

    public String toString() {
        return "Pair{" + this.f2903a + " " + this.f2904b + "}";
    }
}
