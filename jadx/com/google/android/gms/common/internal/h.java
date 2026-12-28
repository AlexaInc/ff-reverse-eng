package com.google.android.gms.common.internal;

import android.content.Intent;
import com.google.android.gms.common.api.internal.LifecycleFragment;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class h extends zag {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ Intent f12906a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ LifecycleFragment f12907b;

    h(Intent intent, LifecycleFragment lifecycleFragment, int i5) {
        this.f12906a = intent;
        this.f12907b = lifecycleFragment;
    }

    @Override // com.google.android.gms.common.internal.zag
    public final void a() {
        Intent intent = this.f12906a;
        if (intent != null) {
            this.f12907b.startActivityForResult(intent, 2);
        }
    }
}
