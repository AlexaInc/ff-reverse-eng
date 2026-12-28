package v3;

import android.os.Bundle;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class v extends t {
    v(int i5, int i6, Bundle bundle) {
        super(i5, i6, bundle);
    }

    @Override // v3.t
    final void a(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("data");
        if (bundle2 == null) {
            bundle2 = Bundle.EMPTY;
        }
        d(bundle2);
    }

    @Override // v3.t
    final boolean b() {
        return false;
    }
}
