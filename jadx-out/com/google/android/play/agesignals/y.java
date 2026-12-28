package com.google.android.play.agesignals;

/* loaded from: /home/user/ff_apk/classes.dex */
final class y extends com.google.android.play.agesignals.g {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.Integer f21242a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.Integer f21243b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.Integer f21244c;

    /* renamed from: d, reason: collision with root package name */
    private final java.util.Date f21245d;

    /* renamed from: e, reason: collision with root package name */
    private final java.lang.Integer f21246e;

    /* renamed from: f, reason: collision with root package name */
    private final java.lang.String f21247f;

    /* synthetic */ y(java.lang.Integer num, java.lang.Integer num2, java.lang.Integer num3, java.util.Date date, java.lang.Integer num4, java.lang.String str, com.google.android.play.agesignals.x xVar) {
        this.f21242a = num;
        this.f21243b = num2;
        this.f21244c = num3;
        this.f21245d = date;
        this.f21246e = num4;
        this.f21247f = str;
    }

    @Override // com.google.android.play.agesignals.g
    public final java.lang.Integer a() {
        return this.f21243b;
    }

    @Override // com.google.android.play.agesignals.g
    public final java.lang.Integer b() {
        return this.f21242a;
    }

    @Override // com.google.android.play.agesignals.g
    public final java.lang.Integer c() {
        return this.f21244c;
    }

    @Override // com.google.android.play.agesignals.g
    public final java.lang.String e() {
        return this.f21247f;
    }

    public final boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof com.google.android.play.agesignals.g) {
            com.google.android.play.agesignals.g gVar = (com.google.android.play.agesignals.g) obj;
            java.lang.Integer num = this.f21242a;
            if (num != null ? num.equals(gVar.b()) : gVar.b() == null) {
                java.lang.Integer num2 = this.f21243b;
                if (num2 != null ? num2.equals(gVar.a()) : gVar.a() == null) {
                    java.lang.Integer num3 = this.f21244c;
                    if (num3 != null ? num3.equals(gVar.c()) : gVar.c() == null) {
                        java.util.Date date = this.f21245d;
                        if (date != null ? date.equals(gVar.f()) : gVar.f() == null) {
                            java.lang.Integer num4 = this.f21246e;
                            if (num4 != null ? num4.equals(gVar.g()) : gVar.g() == null) {
                                java.lang.String str = this.f21247f;
                                if (str != null ? str.equals(gVar.e()) : gVar.e() == null) {
                                    return true;
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // com.google.android.play.agesignals.g
    public final java.util.Date f() {
        return this.f21245d;
    }

    @Override // com.google.android.play.agesignals.g
    public final java.lang.Integer g() {
        return this.f21246e;
    }

    public final int hashCode() {
        java.lang.Integer num = this.f21242a;
        int hashCode = num == null ? 0 : num.hashCode();
        java.lang.Integer num2 = this.f21243b;
        int hashCode2 = num2 == null ? 0 : num2.hashCode();
        int i9 = hashCode ^ 1000003;
        java.lang.Integer num3 = this.f21244c;
        int hashCode3 = ((((i9 * 1000003) ^ hashCode2) * 1000003) ^ (num3 == null ? 0 : num3.hashCode())) * 1000003;
        java.util.Date date = this.f21245d;
        int hashCode4 = (hashCode3 ^ (date == null ? 0 : date.hashCode())) * 1000003;
        java.lang.Integer num4 = this.f21246e;
        int hashCode5 = (hashCode4 ^ (num4 == null ? 0 : num4.hashCode())) * 1000003;
        java.lang.String str = this.f21247f;
        return hashCode5 ^ (str != null ? str.hashCode() : 0);
    }

    public final java.lang.String toString() {
        return "AgeSignalsResult{ageRangeSource=" + this.f21242a + ", ageLower=" + this.f21243b + ", ageUpper=" + this.f21244c + ", significantChangeApprovalDate=" + java.lang.String.valueOf(this.f21245d) + ", significantChangeStatus=" + this.f21246e + ", installId=" + this.f21247f + "}";
    }
}
