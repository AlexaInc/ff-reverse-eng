package com.beetalk.sdk.helper;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    private final java.util.LinkedHashSet f13409a = new java.util.LinkedHashSet();

    public final void a() {
        java.util.List m02 = kotlin.collections.CollectionsKt.m0(this.f13409a);
        this.f13409a.clear();
        java.util.Iterator it = m02.iterator();
        while (it.hasNext()) {
            ((com.beetalk.sdk.helper.y) it.next()).a();
        }
    }

    public final void b(com.beetalk.sdk.helper.y callback) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(callback, "callback");
        this.f13409a.add(callback);
    }
}
