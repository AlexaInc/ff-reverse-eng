package com.google.android.gms.common.internal;

import android.app.Activity;
import android.content.Intent;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class f extends zag {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ Intent f12900a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ Activity f12901b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ int f12902c;

    f(Intent intent, Activity activity, int i5) {
        this.f12900a = intent;
        this.f12901b = activity;
        this.f12902c = i5;
    }

    @Override // com.google.android.gms.common.internal.zag
    public final void a() {
        Intent intent = this.f12900a;
        if (intent != null) {
            this.f12901b.startActivityForResult(intent, this.f12902c);
        }
    }
}
