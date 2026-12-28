package j$.util;

/* loaded from: /home/user/ff_apk/classes2.dex */
public final class Optional<T> {

    /* renamed from: b, reason: collision with root package name */
    public static final j$.util.Optional f25309b = new j$.util.Optional();

    /* renamed from: a, reason: collision with root package name */
    public final java.lang.Object f25310a;

    public Optional() {
        this.f25310a = null;
    }

    public Optional(java.lang.Object obj) {
        this.f25310a = j$.util.Objects.requireNonNull(obj);
    }

    public static <T> j$.util.Optional<T> ofNullable(T t9) {
        if (t9 != null) {
            return new j$.util.Optional<>(t9);
        }
        return f25309b;
    }

    public final boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof j$.util.Optional) {
            return j$.util.Objects.equals(this.f25310a, ((j$.util.Optional) obj).f25310a);
        }
        return false;
    }

    public final int hashCode() {
        return j$.util.Objects.hashCode(this.f25310a);
    }

    public final java.lang.String toString() {
        java.lang.Object obj = this.f25310a;
        if (obj != null) {
            return java.lang.String.format("Optional[%s]", obj);
        }
        return "Optional.empty";
    }
}
