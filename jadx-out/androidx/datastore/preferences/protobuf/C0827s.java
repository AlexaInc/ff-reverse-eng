package androidx.datastore.preferences.protobuf;

/* renamed from: androidx.datastore.preferences.protobuf.s, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
class C0827s implements androidx.datastore.preferences.protobuf.I {

    /* renamed from: a, reason: collision with root package name */
    private static final androidx.datastore.preferences.protobuf.C0827s f9667a = new androidx.datastore.preferences.protobuf.C0827s();

    private C0827s() {
    }

    public static androidx.datastore.preferences.protobuf.C0827s a() {
        return f9667a;
    }

    @Override // androidx.datastore.preferences.protobuf.I
    public boolean isSupported(java.lang.Class cls) {
        return androidx.datastore.preferences.protobuf.AbstractC0828t.class.isAssignableFrom(cls);
    }

    @Override // androidx.datastore.preferences.protobuf.I
    public androidx.datastore.preferences.protobuf.H messageInfoFor(java.lang.Class cls) {
        if (!androidx.datastore.preferences.protobuf.AbstractC0828t.class.isAssignableFrom(cls)) {
            throw new java.lang.IllegalArgumentException("Unsupported message type: " + cls.getName());
        }
        try {
            return (androidx.datastore.preferences.protobuf.H) androidx.datastore.preferences.protobuf.AbstractC0828t.q(cls.asSubclass(androidx.datastore.preferences.protobuf.AbstractC0828t.class)).f();
        } catch (java.lang.Exception e9) {
            throw new java.lang.RuntimeException("Unable to get message info for " + cls.getName(), e9);
        }
    }
}
