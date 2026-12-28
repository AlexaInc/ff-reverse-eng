package com.google.android.play.core.integrity;

import com.google.android.gms.tasks.Task;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public interface IntegrityManager {
    Task<IntegrityTokenResponse> requestIntegrityToken(IntegrityTokenRequest integrityTokenRequest);
}
