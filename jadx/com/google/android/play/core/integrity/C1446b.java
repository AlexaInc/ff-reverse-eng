package com.google.android.play.core.integrity;

/* renamed from: com.google.android.play.core.integrity.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1446b extends q {

    /* renamed from: a, reason: collision with root package name */
    private String f18179a;

    /* renamed from: b, reason: collision with root package name */
    private D f18180b;

    C1446b() {
    }

    @Override // com.google.android.play.core.integrity.q
    final q a(D d5) {
        this.f18180b = d5;
        return this;
    }

    @Override // com.google.android.play.core.integrity.q
    final q b(String str) {
        this.f18179a = str;
        return this;
    }

    @Override // com.google.android.play.core.integrity.q
    final r c() {
        D d5;
        String str = this.f18179a;
        if (str != null && (d5 = this.f18180b) != null) {
            return new r(str, d5);
        }
        StringBuilder sb = new StringBuilder();
        if (this.f18179a == null) {
            sb.append(" token");
        }
        if (this.f18180b == null) {
            sb.append(" integrityDialogWrapper");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }
}
