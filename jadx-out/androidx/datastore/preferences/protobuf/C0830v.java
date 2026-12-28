package androidx.datastore.preferences.protobuf;

/* renamed from: androidx.datastore.preferences.protobuf.v, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public class C0830v extends java.io.IOException {
    private static final long serialVersionUID = -1616151763072450476L;

    /* renamed from: a, reason: collision with root package name */
    private androidx.datastore.preferences.protobuf.J f9685a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f9686b;

    /* renamed from: androidx.datastore.preferences.protobuf.v$a */
    public static class a extends androidx.datastore.preferences.protobuf.C0830v {
        private static final long serialVersionUID = 3283890091615336259L;

        public a(java.lang.String str) {
            super(str);
        }
    }

    public C0830v(java.lang.String str) {
        super(str);
        this.f9685a = null;
    }

    static androidx.datastore.preferences.protobuf.C0830v b() {
        return new androidx.datastore.preferences.protobuf.C0830v("Protocol message end-group tag did not match expected tag.");
    }

    static androidx.datastore.preferences.protobuf.C0830v c() {
        return new androidx.datastore.preferences.protobuf.C0830v("Protocol message contained an invalid tag (zero).");
    }

    static androidx.datastore.preferences.protobuf.C0830v d() {
        return new androidx.datastore.preferences.protobuf.C0830v("Protocol message had invalid UTF-8.");
    }

    static androidx.datastore.preferences.protobuf.C0830v.a e() {
        return new androidx.datastore.preferences.protobuf.C0830v.a("Protocol message tag had invalid wire type.");
    }

    static androidx.datastore.preferences.protobuf.C0830v f() {
        return new androidx.datastore.preferences.protobuf.C0830v("CodedInputStream encountered a malformed varint.");
    }

    static androidx.datastore.preferences.protobuf.C0830v g() {
        return new androidx.datastore.preferences.protobuf.C0830v("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    static androidx.datastore.preferences.protobuf.C0830v h() {
        return new androidx.datastore.preferences.protobuf.C0830v("Failed to parse the message.");
    }

    static androidx.datastore.preferences.protobuf.C0830v i() {
        return new androidx.datastore.preferences.protobuf.C0830v("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }

    static androidx.datastore.preferences.protobuf.C0830v l() {
        return new androidx.datastore.preferences.protobuf.C0830v("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    static androidx.datastore.preferences.protobuf.C0830v m() {
        return new androidx.datastore.preferences.protobuf.C0830v("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    boolean a() {
        return this.f9686b;
    }

    void j() {
        this.f9686b = true;
    }

    public androidx.datastore.preferences.protobuf.C0830v k(androidx.datastore.preferences.protobuf.J j9) {
        this.f9685a = j9;
        return this;
    }

    public C0830v(java.io.IOException iOException) {
        super(iOException.getMessage(), iOException);
        this.f9685a = null;
    }
}
