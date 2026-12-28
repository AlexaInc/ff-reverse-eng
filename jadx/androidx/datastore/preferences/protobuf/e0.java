package androidx.datastore.preferences.protobuf;

import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class e0 extends RuntimeException {
    private static final long serialVersionUID = -7466929953374883507L;

    /* renamed from: a, reason: collision with root package name */
    private final List f6499a;

    public e0(J j5) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        this.f6499a = null;
    }

    public C0492v a() {
        return new C0492v(getMessage());
    }
}
