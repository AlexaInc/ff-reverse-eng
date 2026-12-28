package com.google.android.gms.common.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
final class h extends com.google.android.gms.common.internal.zag {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ android.content.Intent f15989a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.common.api.internal.LifecycleFragment f15990b;

    h(android.content.Intent intent, com.google.android.gms.common.api.internal.LifecycleFragment lifecycleFragment, int i9) {
        this.f15989a = intent;
        this.f15990b = lifecycleFragment;
    }

    @Override // com.google.android.gms.common.internal.zag
    public final void a() {
        android.content.Intent intent = this.f15989a;
        if (intent != null) {
            this.f15990b.startActivityForResult(intent, 2);
        }
    }
}
