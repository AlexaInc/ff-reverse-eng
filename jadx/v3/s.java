package v3;

import android.os.Bundle;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class s extends t {
    s(int i5, int i6, Bundle bundle) {
        super(i5, i6, bundle);
    }

    @Override // v3.t
    final void a(Bundle bundle) {
        if (bundle.getBoolean("ack", false)) {
            d(null);
        } else {
            c(new u(4, "Invalid response to one way request", null));
        }
    }

    @Override // v3.t
    final boolean b() {
        return true;
    }
}
