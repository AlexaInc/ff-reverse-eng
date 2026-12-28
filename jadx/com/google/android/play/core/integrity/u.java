package com.google.android.play.core.integrity;

import android.os.Bundle;
import w3.C2438a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class u implements v {
    u() {
    }

    @Override // com.google.android.play.core.integrity.v
    public final C2438a a(Bundle bundle) {
        int i5 = bundle.getInt("error");
        if (i5 == 0) {
            return null;
        }
        return new C1445a(i5, null);
    }
}
