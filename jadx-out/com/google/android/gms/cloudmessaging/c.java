package com.google.android.gms.cloudmessaging;

/* loaded from: /home/user/ff_apk/classes.dex */
final class c extends e4.f {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.cloudmessaging.a f15713b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    c(com.google.android.gms.cloudmessaging.a aVar, android.os.Looper looper) {
        super(looper);
        this.f15713b = aVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(android.os.Message message) {
        com.google.android.gms.cloudmessaging.a.g(this.f15713b, message);
    }
}
