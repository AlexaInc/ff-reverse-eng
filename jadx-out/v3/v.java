package v3;

/* loaded from: /home/user/ff_apk/classes.dex */
final class v extends v3.t {
    v(int i9, int i10, android.os.Bundle bundle) {
        super(i9, i10, bundle);
    }

    @Override // v3.t
    final void a(android.os.Bundle bundle) {
        android.os.Bundle bundle2 = bundle.getBundle("data");
        if (bundle2 == null) {
            bundle2 = android.os.Bundle.EMPTY;
        }
        d(bundle2);
    }

    @Override // v3.t
    final boolean b() {
        return false;
    }
}
