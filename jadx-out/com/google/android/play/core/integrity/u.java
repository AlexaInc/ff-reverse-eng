package com.google.android.play.core.integrity;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class u implements com.google.android.play.core.integrity.v {
    u() {
    }

    @Override // com.google.android.play.core.integrity.v
    public final w3.C3360a a(android.os.Bundle bundle) {
        int i9 = bundle.getInt("error");
        if (i9 == 0) {
            return null;
        }
        return new com.google.android.play.core.integrity.C1805a(i9, null);
    }
}
