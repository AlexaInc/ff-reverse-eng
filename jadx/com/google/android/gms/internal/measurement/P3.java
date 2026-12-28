package com.google.android.gms.internal.measurement;

import android.net.Uri;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class P3 {

    /* renamed from: a, reason: collision with root package name */
    private final y.i f14423a;

    P3(y.i iVar) {
        this.f14423a = iVar;
    }

    public final String a(Uri uri, String str, String str2, String str3) {
        y.i iVar = uri != null ? (y.i) this.f14423a.get(uri.toString()) : null;
        if (iVar == null) {
            return null;
        }
        return (String) iVar.get("".concat(str3));
    }
}
