package com.google.android.gms.drive.query.internal;

import com.google.android.gms.drive.metadata.internal.MetadataBundle;
import java.util.Set;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class d {
    static L3.a a(MetadataBundle metadataBundle) {
        Set J22 = metadataBundle.J2();
        if (J22.size() == 1) {
            return (L3.a) J22.iterator().next();
        }
        throw new IllegalArgumentException("bundle should have exactly 1 populated field");
    }
}
