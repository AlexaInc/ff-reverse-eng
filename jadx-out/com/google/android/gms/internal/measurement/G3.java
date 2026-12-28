package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
final class G3 extends android.database.ContentObserver {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.internal.measurement.I3 f17358a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    G3(com.google.android.gms.internal.measurement.I3 i32, android.os.Handler handler) {
        super(null);
        this.f17358a = i32;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z9) {
        java.util.concurrent.atomic.AtomicBoolean atomicBoolean;
        atomicBoolean = this.f17358a.f17375a;
        atomicBoolean.set(true);
    }
}
