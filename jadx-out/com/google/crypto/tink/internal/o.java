package com.google.crypto.tink.internal;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class o implements com.google.crypto.tink.internal.q {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f21482a;

    /* renamed from: b, reason: collision with root package name */
    private final n5.C3016a f21483b;

    /* renamed from: c, reason: collision with root package name */
    private final com.google.crypto.tink.shaded.protobuf.AbstractC1818h f21484c;

    /* renamed from: d, reason: collision with root package name */
    private final l5.y.c f21485d;

    /* renamed from: e, reason: collision with root package name */
    private final l5.EnumC2905I f21486e;

    /* renamed from: f, reason: collision with root package name */
    private final java.lang.Integer f21487f;

    private o(java.lang.String str, com.google.crypto.tink.shaded.protobuf.AbstractC1818h abstractC1818h, l5.y.c cVar, l5.EnumC2905I enumC2905I, java.lang.Integer num) {
        this.f21482a = str;
        this.f21483b = com.google.crypto.tink.internal.t.e(str);
        this.f21484c = abstractC1818h;
        this.f21485d = cVar;
        this.f21486e = enumC2905I;
        this.f21487f = num;
    }

    public static com.google.crypto.tink.internal.o b(java.lang.String str, com.google.crypto.tink.shaded.protobuf.AbstractC1818h abstractC1818h, l5.y.c cVar, l5.EnumC2905I enumC2905I, java.lang.Integer num) {
        if (enumC2905I == l5.EnumC2905I.RAW) {
            if (num != null) {
                throw new java.security.GeneralSecurityException("Keys with output prefix type raw should not have an id requirement.");
            }
        } else if (num == null) {
            throw new java.security.GeneralSecurityException("Keys with output prefix type different from raw should have an id requirement.");
        }
        return new com.google.crypto.tink.internal.o(str, abstractC1818h, cVar, enumC2905I, num);
    }

    @Override // com.google.crypto.tink.internal.q
    public n5.C3016a a() {
        return this.f21483b;
    }

    public java.lang.Integer c() {
        return this.f21487f;
    }

    public l5.y.c d() {
        return this.f21485d;
    }

    public l5.EnumC2905I e() {
        return this.f21486e;
    }

    public java.lang.String f() {
        return this.f21482a;
    }

    public com.google.crypto.tink.shaded.protobuf.AbstractC1818h g() {
        return this.f21484c;
    }
}
