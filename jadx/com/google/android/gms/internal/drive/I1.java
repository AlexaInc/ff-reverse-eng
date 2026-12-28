package com.google.android.gms.internal.drive;

import java.util.Iterator;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class I1 extends O1 {

    /* renamed from: b, reason: collision with root package name */
    private final /* synthetic */ F1 f13761b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private I1(F1 f12) {
        super(f12, null);
        this.f13761b = f12;
    }

    @Override // com.google.android.gms.internal.drive.O1, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new H1(this.f13761b, null);
    }

    /* synthetic */ I1(F1 f12, G1 g12) {
        this(f12);
    }
}
