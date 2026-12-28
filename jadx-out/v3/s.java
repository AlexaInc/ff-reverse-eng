package v3;

/* loaded from: /home/user/ff_apk/classes.dex */
final class s extends v3.t {
    s(int i9, int i10, android.os.Bundle bundle) {
        super(i9, i10, bundle);
    }

    @Override // v3.t
    final void a(android.os.Bundle bundle) {
        if (bundle.getBoolean("ack", false)) {
            d(null);
        } else {
            c(new v3.u(4, "Invalid response to one way request", null));
        }
    }

    @Override // v3.t
    final boolean b() {
        return true;
    }
}
