package com.google.android.gms.common.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
final class f extends com.google.android.gms.common.internal.zag {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ android.content.Intent f15983a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ android.app.Activity f15984b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ int f15985c;

    f(android.content.Intent intent, android.app.Activity activity, int i9) {
        this.f15983a = intent;
        this.f15984b = activity;
        this.f15985c = i9;
    }

    @Override // com.google.android.gms.common.internal.zag
    public final void a() {
        android.content.Intent intent = this.f15983a;
        if (intent != null) {
            this.f15984b.startActivityForResult(intent, this.f15985c);
        }
    }
}
