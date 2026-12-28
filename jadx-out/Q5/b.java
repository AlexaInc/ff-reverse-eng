package Q5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class b {

    /* renamed from: b, reason: collision with root package name */
    private static final Q5.b f3596b = new Q5.b.a().a();

    /* renamed from: a, reason: collision with root package name */
    private final Q5.a f3597a;

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private Q5.a f3598a = null;

        a() {
        }

        public Q5.b a() {
            return new Q5.b(this.f3598a);
        }

        public Q5.b.a b(Q5.a aVar) {
            this.f3598a = aVar;
            return this;
        }
    }

    b(Q5.a aVar) {
        this.f3597a = aVar;
    }

    public static Q5.b.a b() {
        return new Q5.b.a();
    }

    public Q5.a a() {
        return this.f3597a;
    }

    public byte[] c() {
        return com.google.firebase.messaging.O.a(this);
    }
}
