package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
final class N3 extends android.database.ContentObserver {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.internal.measurement.O3 f17483a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    N3(com.google.android.gms.internal.measurement.O3 o32, android.os.Handler handler) {
        super(null);
        this.f17483a = o32;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z9) {
        this.f17483a.f();
    }
}
