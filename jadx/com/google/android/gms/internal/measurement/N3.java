package com.google.android.gms.internal.measurement;

import android.database.ContentObserver;
import android.os.Handler;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class N3 extends ContentObserver {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ O3 f14400a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    N3(O3 o32, Handler handler) {
        super(null);
        this.f14400a = o32;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z5) {
        this.f14400a.f();
    }
}
