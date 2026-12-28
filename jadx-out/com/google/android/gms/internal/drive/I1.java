package com.google.android.gms.internal.drive;

/* loaded from: /home/user/ff_apk/classes.dex */
final class I1 extends com.google.android.gms.internal.drive.O1 {

    /* renamed from: b, reason: collision with root package name */
    private final /* synthetic */ com.google.android.gms.internal.drive.F1 f16844b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private I1(com.google.android.gms.internal.drive.F1 f12) {
        super(f12, null);
        this.f16844b = f12;
    }

    @Override // com.google.android.gms.internal.drive.O1, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final java.util.Iterator iterator() {
        return new com.google.android.gms.internal.drive.H1(this.f16844b, null);
    }

    /* synthetic */ I1(com.google.android.gms.internal.drive.F1 f12, com.google.android.gms.internal.drive.G1 g12) {
        this(f12);
    }
}
