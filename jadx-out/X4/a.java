package X4;

/* loaded from: /home/user/ff_apk/classes.dex */
final class a extends X4.g {

    /* renamed from: a, reason: collision with root package name */
    static final X4.a f5611a = new X4.a();
    private static final long serialVersionUID = 0;

    private a() {
    }

    static X4.g e() {
        return f5611a;
    }

    private java.lang.Object readResolve() {
        return f5611a;
    }

    @Override // X4.g
    public java.lang.Object b() {
        throw new java.lang.IllegalStateException("Optional.get() cannot be called on an absent value");
    }

    @Override // X4.g
    public boolean c() {
        return false;
    }

    public boolean equals(java.lang.Object obj) {
        return obj == this;
    }

    public int hashCode() {
        return 2040732332;
    }

    public java.lang.String toString() {
        return "Optional.absent()";
    }
}
