package Z2;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    private final String f3673a;

    private c(String str) {
        if (str == null) {
            throw new NullPointerException("name is null");
        }
        this.f3673a = str;
    }

    public static c b(String str) {
        return new c(str);
    }

    public String a() {
        return this.f3673a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c) {
            return this.f3673a.equals(((c) obj).f3673a);
        }
        return false;
    }

    public int hashCode() {
        return this.f3673a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "Encoding{name=\"" + this.f3673a + "\"}";
    }
}
