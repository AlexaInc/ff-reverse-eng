package com.google.android.gms.common.internal;

import android.content.Intent;
import androidx.fragment.app.Fragment;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class g extends zag {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ Intent f12903a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ Fragment f12904b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ int f12905c;

    g(Intent intent, Fragment fragment, int i5) {
        this.f12903a = intent;
        this.f12904b = fragment;
        this.f12905c = i5;
    }

    @Override // com.google.android.gms.common.internal.zag
    public final void a() {
        Intent intent = this.f12903a;
        if (intent != null) {
            this.f12904b.startActivityForResult(intent, this.f12905c);
        }
    }
}
