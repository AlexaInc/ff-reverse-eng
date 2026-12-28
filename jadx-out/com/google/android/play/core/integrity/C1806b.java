package com.google.android.play.core.integrity;

/* renamed from: com.google.android.play.core.integrity.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C1806b extends com.google.android.play.core.integrity.q {

    /* renamed from: a, reason: collision with root package name */
    private java.lang.String f21262a;

    /* renamed from: b, reason: collision with root package name */
    private com.google.android.play.core.integrity.D f21263b;

    C1806b() {
    }

    @Override // com.google.android.play.core.integrity.q
    final com.google.android.play.core.integrity.q a(com.google.android.play.core.integrity.D d9) {
        this.f21263b = d9;
        return this;
    }

    @Override // com.google.android.play.core.integrity.q
    final com.google.android.play.core.integrity.q b(java.lang.String str) {
        this.f21262a = str;
        return this;
    }

    @Override // com.google.android.play.core.integrity.q
    final com.google.android.play.core.integrity.r c() {
        com.google.android.play.core.integrity.D d9;
        java.lang.String str = this.f21262a;
        if (str != null && (d9 = this.f21263b) != null) {
            return new com.google.android.play.core.integrity.r(str, d9);
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        if (this.f21262a == null) {
            sb.append(" token");
        }
        if (this.f21263b == null) {
            sb.append(" integrityDialogWrapper");
        }
        throw new java.lang.IllegalStateException("Missing required properties:".concat(sb.toString()));
    }
}
