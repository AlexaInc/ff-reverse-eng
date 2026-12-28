package X4;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class a extends g {

    /* renamed from: a, reason: collision with root package name */
    static final a f3392a = new a();
    private static final long serialVersionUID = 0;

    private a() {
    }

    static g e() {
        return f3392a;
    }

    private Object readResolve() {
        return f3392a;
    }

    @Override // X4.g
    public Object b() {
        throw new IllegalStateException("Optional.get() cannot be called on an absent value");
    }

    @Override // X4.g
    public boolean c() {
        return false;
    }

    public boolean equals(Object obj) {
        return obj == this;
    }

    public int hashCode() {
        return 2040732332;
    }

    public String toString() {
        return "Optional.absent()";
    }
}
