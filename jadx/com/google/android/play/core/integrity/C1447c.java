package com.google.android.play.core.integrity;

import com.google.android.gms.tasks.Task;

/* renamed from: com.google.android.play.core.integrity.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1447c implements IntegrityManager {

    /* renamed from: a, reason: collision with root package name */
    private final k f18181a;

    C1447c(k kVar) {
        this.f18181a = kVar;
    }

    @Override // com.google.android.play.core.integrity.IntegrityManager
    public final Task requestIntegrityToken(IntegrityTokenRequest integrityTokenRequest) {
        return this.f18181a.b(integrityTokenRequest);
    }
}
