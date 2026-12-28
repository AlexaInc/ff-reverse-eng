package com.google.android.gms.internal.measurement;

import android.database.ContentObserver;
import android.os.Handler;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class G3 extends ContentObserver {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ I3 f14275a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    G3(I3 i32, Handler handler) {
        super(null);
        this.f14275a = i32;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z5) {
        AtomicBoolean atomicBoolean;
        atomicBoolean = this.f14275a.f14292a;
        atomicBoolean.set(true);
    }
}
