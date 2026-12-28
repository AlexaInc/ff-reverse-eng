package com.google.android.gms.cloudmessaging;

import android.os.Looper;
import android.os.Message;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class c extends e4.f {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ a f12630b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    c(a aVar, Looper looper) {
        super(looper);
        this.f12630b = aVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        a.g(this.f12630b, message);
    }
}
