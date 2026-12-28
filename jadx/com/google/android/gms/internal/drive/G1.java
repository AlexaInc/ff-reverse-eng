package com.google.android.gms.internal.drive;

import java.util.Iterator;
import java.util.Map;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class G1 extends F1 {
    G1(int i5) {
        super(i5, null);
    }

    @Override // com.google.android.gms.internal.drive.F1
    public final void l() {
        if (!c()) {
            if (o() > 0) {
                android.support.v4.media.session.b.a(i(0).getKey());
                throw null;
            }
            Iterator it = p().iterator();
            if (it.hasNext()) {
                android.support.v4.media.session.b.a(((Map.Entry) it.next()).getKey());
                throw null;
            }
        }
        super.l();
    }
}
