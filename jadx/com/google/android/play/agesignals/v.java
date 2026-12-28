package com.google.android.play.agesignals;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class v extends b {

    /* renamed from: a, reason: collision with root package name */
    private final Integer f18152a;

    /* synthetic */ v(Integer num, u uVar) {
        this.f18152a = num;
    }

    @Override // com.google.android.play.agesignals.b
    public final Integer a() {
        return this.f18152a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        Integer num = this.f18152a;
        return num == null ? bVar.a() == null : num.equals(bVar.a());
    }

    public final int hashCode() {
        Integer num = this.f18152a;
        return (num == null ? 0 : num.hashCode()) ^ 1000003;
    }

    public final String toString() {
        return "AgeSignalsAccessResult{ageSignalsStatus=" + this.f18152a + "}";
    }
}
