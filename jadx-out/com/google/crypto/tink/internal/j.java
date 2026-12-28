package com.google.crypto.tink.internal;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class j {

    /* renamed from: a, reason: collision with root package name */
    private final n5.C3016a f21466a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.Class f21467b;

    class a extends com.google.crypto.tink.internal.j {

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.google.crypto.tink.internal.j.b f21468c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(n5.C3016a c3016a, java.lang.Class cls, com.google.crypto.tink.internal.j.b bVar) {
            super(c3016a, cls, null);
            this.f21468c = bVar;
        }
    }

    public interface b {
    }

    /* synthetic */ j(n5.C3016a c3016a, java.lang.Class cls, com.google.crypto.tink.internal.j.a aVar) {
        this(c3016a, cls);
    }

    public static com.google.crypto.tink.internal.j a(com.google.crypto.tink.internal.j.b bVar, n5.C3016a c3016a, java.lang.Class cls) {
        return new com.google.crypto.tink.internal.j.a(c3016a, cls, bVar);
    }

    public final n5.C3016a b() {
        return this.f21466a;
    }

    public final java.lang.Class c() {
        return this.f21467b;
    }

    private j(n5.C3016a c3016a, java.lang.Class cls) {
        this.f21466a = c3016a;
        this.f21467b = cls;
    }
}
