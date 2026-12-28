package com.google.android.play.core.integrity;

/* renamed from: com.google.android.play.core.integrity.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C1807c implements com.google.android.play.core.integrity.IntegrityManager {

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.play.core.integrity.k f21264a;

    C1807c(com.google.android.play.core.integrity.k kVar) {
        this.f21264a = kVar;
    }

    @Override // com.google.android.play.core.integrity.IntegrityManager
    public final com.google.android.gms.tasks.Task requestIntegrityToken(com.google.android.play.core.integrity.IntegrityTokenRequest integrityTokenRequest) {
        return this.f21264a.b(integrityTokenRequest);
    }
}
