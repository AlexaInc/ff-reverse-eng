package com.google.crypto.tink.internal;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class l {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.Class f21472a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.Class f21473b;

    class a extends com.google.crypto.tink.internal.l {

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.google.crypto.tink.internal.l.b f21474c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(java.lang.Class cls, java.lang.Class cls2, com.google.crypto.tink.internal.l.b bVar) {
            super(cls, cls2, null);
            this.f21474c = bVar;
        }

        @Override // com.google.crypto.tink.internal.l
        public java.lang.Object a(Z4.g gVar) {
            return this.f21474c.a(gVar);
        }
    }

    public interface b {
        java.lang.Object a(Z4.g gVar);
    }

    /* synthetic */ l(java.lang.Class cls, java.lang.Class cls2, com.google.crypto.tink.internal.l.a aVar) {
        this(cls, cls2);
    }

    public static com.google.crypto.tink.internal.l b(com.google.crypto.tink.internal.l.b bVar, java.lang.Class cls, java.lang.Class cls2) {
        return new com.google.crypto.tink.internal.l.a(cls, cls2, bVar);
    }

    public abstract java.lang.Object a(Z4.g gVar);

    public java.lang.Class c() {
        return this.f21472a;
    }

    public java.lang.Class d() {
        return this.f21473b;
    }

    private l(java.lang.Class cls, java.lang.Class cls2) {
        this.f21472a = cls;
        this.f21473b = cls2;
    }
}
