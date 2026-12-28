package com.google.crypto.tink.internal;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class k {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.Class f21469a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.Class f21470b;

    class a extends com.google.crypto.tink.internal.k {

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.google.crypto.tink.internal.k.b f21471c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(java.lang.Class cls, java.lang.Class cls2, com.google.crypto.tink.internal.k.b bVar) {
            super(cls, cls2, null);
            this.f21471c = bVar;
        }
    }

    public interface b {
    }

    /* synthetic */ k(java.lang.Class cls, java.lang.Class cls2, com.google.crypto.tink.internal.k.a aVar) {
        this(cls, cls2);
    }

    public static com.google.crypto.tink.internal.k a(com.google.crypto.tink.internal.k.b bVar, java.lang.Class cls, java.lang.Class cls2) {
        return new com.google.crypto.tink.internal.k.a(cls, cls2, bVar);
    }

    public java.lang.Class b() {
        return this.f21469a;
    }

    public java.lang.Class c() {
        return this.f21470b;
    }

    private k(java.lang.Class cls, java.lang.Class cls2) {
        this.f21469a = cls;
        this.f21470b = cls2;
    }
}
