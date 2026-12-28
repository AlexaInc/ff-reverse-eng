package com.google.android.play.core.integrity;

import android.content.Context;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class z implements C {

    /* renamed from: a, reason: collision with root package name */
    private Context f18216a;

    /* synthetic */ z(y yVar) {
    }

    public final z a(Context context) {
        context.getClass();
        this.f18216a = context;
        return this;
    }

    @Override // com.google.android.play.core.integrity.C
    public final B b() {
        V4.n.a(this.f18216a, Context.class);
        return new B(this.f18216a, null);
    }
}
