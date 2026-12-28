package com.beetalk.sdk.helper;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class J<T> implements I7.a {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.Object f13353a;

    /* renamed from: b, reason: collision with root package name */
    private java.lang.Object f13354b;

    public J(@org.jetbrains.annotations.NotNull java.lang.Object lock, T t9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(lock, "lock");
        this.f13353a = lock;
        this.f13354b = t9;
    }

    @Override // I7.a
    public java.lang.Object a(java.lang.Object obj, L7.i property) {
        java.lang.Object obj2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(property, "property");
        synchronized (this.f13353a) {
            obj2 = this.f13354b;
        }
        return obj2;
    }

    public void b(java.lang.Object obj, L7.i property, java.lang.Object obj2) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(property, "property");
        synchronized (this.f13353a) {
            this.f13354b = obj2;
            kotlin.Unit unit = kotlin.Unit.f27331a;
        }
    }

    public /* synthetic */ J(java.lang.Object obj, java.lang.Object obj2, int i9, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? new java.lang.Object() : obj, obj2);
    }
}
