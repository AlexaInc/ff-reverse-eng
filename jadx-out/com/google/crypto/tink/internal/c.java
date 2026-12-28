package com.google.crypto.tink.internal;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.Class f21445a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.Class f21446b;

    class a extends com.google.crypto.tink.internal.c {

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.google.crypto.tink.internal.c.b f21447c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(java.lang.Class cls, java.lang.Class cls2, com.google.crypto.tink.internal.c.b bVar) {
            super(cls, cls2, null);
            this.f21447c = bVar;
        }
    }

    public interface b {
    }

    /* synthetic */ c(java.lang.Class cls, java.lang.Class cls2, com.google.crypto.tink.internal.c.a aVar) {
        this(cls, cls2);
    }

    public static com.google.crypto.tink.internal.c a(com.google.crypto.tink.internal.c.b bVar, java.lang.Class cls, java.lang.Class cls2) {
        return new com.google.crypto.tink.internal.c.a(cls, cls2, bVar);
    }

    public java.lang.Class b() {
        return this.f21445a;
    }

    public java.lang.Class c() {
        return this.f21446b;
    }

    private c(java.lang.Class cls, java.lang.Class cls2) {
        this.f21445a = cls;
        this.f21446b = cls2;
    }
}
