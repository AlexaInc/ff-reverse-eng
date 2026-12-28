package androidx.datastore.preferences.protobuf;

/* renamed from: androidx.datastore.preferences.protobuf.s, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class C0489s implements I {

    /* renamed from: a, reason: collision with root package name */
    private static final C0489s f6701a = new C0489s();

    private C0489s() {
    }

    public static C0489s a() {
        return f6701a;
    }

    @Override // androidx.datastore.preferences.protobuf.I
    public boolean isSupported(Class cls) {
        return AbstractC0490t.class.isAssignableFrom(cls);
    }

    @Override // androidx.datastore.preferences.protobuf.I
    public H messageInfoFor(Class cls) {
        if (!AbstractC0490t.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: " + cls.getName());
        }
        try {
            return (H) AbstractC0490t.q(cls.asSubclass(AbstractC0490t.class)).f();
        } catch (Exception e5) {
            throw new RuntimeException("Unable to get message info for " + cls.getName(), e5);
        }
    }
}
