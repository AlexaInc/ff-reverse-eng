package com.google.android.gms.common;

import com.google.android.gms.common.annotation.KeepName;

@KeepName
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class GooglePlayServicesManifestException extends IllegalStateException {

    /* renamed from: a, reason: collision with root package name */
    private final int f12655a;

    public GooglePlayServicesManifestException(int i5, String str) {
        super(str);
        this.f12655a = i5;
    }
}
