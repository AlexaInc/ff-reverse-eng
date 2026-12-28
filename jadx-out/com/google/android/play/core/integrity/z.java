package com.google.android.play.core.integrity;

/* loaded from: /home/user/ff_apk/classes.dex */
final class z implements com.google.android.play.core.integrity.C {

    /* renamed from: a, reason: collision with root package name */
    private android.content.Context f21299a;

    /* synthetic */ z(com.google.android.play.core.integrity.y yVar) {
    }

    public final com.google.android.play.core.integrity.z a(android.content.Context context) {
        context.getClass();
        this.f21299a = context;
        return this;
    }

    @Override // com.google.android.play.core.integrity.C
    public final com.google.android.play.core.integrity.B b() {
        V4.n.a(this.f21299a, android.content.Context.class);
        return new com.google.android.play.core.integrity.B(this.f21299a, null);
    }
}
