package com.google.android.play.agesignals;

import java.util.Date;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class y extends g {

    /* renamed from: a, reason: collision with root package name */
    private final Integer f18159a;

    /* renamed from: b, reason: collision with root package name */
    private final Integer f18160b;

    /* renamed from: c, reason: collision with root package name */
    private final Integer f18161c;

    /* renamed from: d, reason: collision with root package name */
    private final Date f18162d;

    /* renamed from: e, reason: collision with root package name */
    private final Integer f18163e;

    /* renamed from: f, reason: collision with root package name */
    private final String f18164f;

    /* synthetic */ y(Integer num, Integer num2, Integer num3, Date date, Integer num4, String str, x xVar) {
        this.f18159a = num;
        this.f18160b = num2;
        this.f18161c = num3;
        this.f18162d = date;
        this.f18163e = num4;
        this.f18164f = str;
    }

    @Override // com.google.android.play.agesignals.g
    public final Integer a() {
        return this.f18160b;
    }

    @Override // com.google.android.play.agesignals.g
    public final Integer b() {
        return this.f18159a;
    }

    @Override // com.google.android.play.agesignals.g
    public final Integer c() {
        return this.f18161c;
    }

    @Override // com.google.android.play.agesignals.g
    public final String e() {
        return this.f18164f;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof g) {
            g gVar = (g) obj;
            Integer num = this.f18159a;
            if (num != null ? num.equals(gVar.b()) : gVar.b() == null) {
                Integer num2 = this.f18160b;
                if (num2 != null ? num2.equals(gVar.a()) : gVar.a() == null) {
                    Integer num3 = this.f18161c;
                    if (num3 != null ? num3.equals(gVar.c()) : gVar.c() == null) {
                        Date date = this.f18162d;
                        if (date != null ? date.equals(gVar.f()) : gVar.f() == null) {
                            Integer num4 = this.f18163e;
                            if (num4 != null ? num4.equals(gVar.g()) : gVar.g() == null) {
                                String str = this.f18164f;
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
    public final Date f() {
        return this.f18162d;
    }

    @Override // com.google.android.play.agesignals.g
    public final Integer g() {
        return this.f18163e;
    }

    public final int hashCode() {
        Integer num = this.f18159a;
        int hashCode = num == null ? 0 : num.hashCode();
        Integer num2 = this.f18160b;
        int hashCode2 = num2 == null ? 0 : num2.hashCode();
        int i5 = hashCode ^ 1000003;
        Integer num3 = this.f18161c;
        int hashCode3 = ((((i5 * 1000003) ^ hashCode2) * 1000003) ^ (num3 == null ? 0 : num3.hashCode())) * 1000003;
        Date date = this.f18162d;
        int hashCode4 = (hashCode3 ^ (date == null ? 0 : date.hashCode())) * 1000003;
        Integer num4 = this.f18163e;
        int hashCode5 = (hashCode4 ^ (num4 == null ? 0 : num4.hashCode())) * 1000003;
        String str = this.f18164f;
        return hashCode5 ^ (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "AgeSignalsResult{ageRangeSource=" + this.f18159a + ", ageLower=" + this.f18160b + ", ageUpper=" + this.f18161c + ", significantChangeApprovalDate=" + String.valueOf(this.f18162d) + ", significantChangeStatus=" + this.f18163e + ", installId=" + this.f18164f + "}";
    }
}
