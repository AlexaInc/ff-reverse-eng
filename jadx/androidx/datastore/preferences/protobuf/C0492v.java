package androidx.datastore.preferences.protobuf;

import java.io.IOException;

/* renamed from: androidx.datastore.preferences.protobuf.v, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class C0492v extends IOException {
    private static final long serialVersionUID = -1616151763072450476L;

    /* renamed from: a, reason: collision with root package name */
    private J f6719a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f6720b;

    /* renamed from: androidx.datastore.preferences.protobuf.v$a */
    public static class a extends C0492v {
        private static final long serialVersionUID = 3283890091615336259L;

        public a(String str) {
            super(str);
        }
    }

    public C0492v(String str) {
        super(str);
        this.f6719a = null;
    }

    static C0492v b() {
        return new C0492v("Protocol message end-group tag did not match expected tag.");
    }

    static C0492v c() {
        return new C0492v("Protocol message contained an invalid tag (zero).");
    }

    static C0492v d() {
        return new C0492v("Protocol message had invalid UTF-8.");
    }

    static a e() {
        return new a("Protocol message tag had invalid wire type.");
    }

    static C0492v f() {
        return new C0492v("CodedInputStream encountered a malformed varint.");
    }

    static C0492v g() {
        return new C0492v("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    static C0492v h() {
        return new C0492v("Failed to parse the message.");
    }

    static C0492v i() {
        return new C0492v("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }

    static C0492v l() {
        return new C0492v("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    static C0492v m() {
        return new C0492v("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    boolean a() {
        return this.f6720b;
    }

    void j() {
        this.f6720b = true;
    }

    public C0492v k(J j5) {
        this.f6719a = j5;
        return this;
    }

    public C0492v(IOException iOException) {
        super(iOException.getMessage(), iOException);
        this.f6719a = null;
    }
}
