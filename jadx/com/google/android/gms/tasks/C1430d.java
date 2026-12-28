package com.google.android.gms.tasks;

import v4.InterfaceC2429c;

/* renamed from: com.google.android.gms.tasks.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1430d implements OnSuccessListener {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ InterfaceC2429c f16804a;

    C1430d(h hVar, InterfaceC2429c interfaceC2429c) {
        this.f16804a = interfaceC2429c;
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        this.f16804a.onCanceled();
    }
}
