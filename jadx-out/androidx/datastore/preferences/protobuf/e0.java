package androidx.datastore.preferences.protobuf;

/* loaded from: /home/user/ff_apk/classes.dex */
public class e0 extends java.lang.RuntimeException {
    private static final long serialVersionUID = -7466929953374883507L;

    /* renamed from: a, reason: collision with root package name */
    private final java.util.List f9465a;

    public e0(androidx.datastore.preferences.protobuf.J j9) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        this.f9465a = null;
    }

    public androidx.datastore.preferences.protobuf.C0830v a() {
        return new androidx.datastore.preferences.protobuf.C0830v(getMessage());
    }
}
