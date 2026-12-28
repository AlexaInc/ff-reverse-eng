package com.google.android.gms.drive.query.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class d {
    static L3.a a(com.google.android.gms.drive.metadata.internal.MetadataBundle metadataBundle) {
        java.util.Set J22 = metadataBundle.J2();
        if (J22.size() == 1) {
            return (L3.a) J22.iterator().next();
        }
        throw new java.lang.IllegalArgumentException("bundle should have exactly 1 populated field");
    }
}
