package com.google.android.gms.tasks;

/* renamed from: com.google.android.gms.tasks.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C1790d implements com.google.android.gms.tasks.OnSuccessListener {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ v4.InterfaceC3341c f19887a;

    C1790d(com.google.android.gms.tasks.h hVar, v4.InterfaceC3341c interfaceC3341c) {
        this.f19887a = interfaceC3341c;
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final /* bridge */ /* synthetic */ void onSuccess(java.lang.Object obj) {
        this.f19887a.onCanceled();
    }
}
