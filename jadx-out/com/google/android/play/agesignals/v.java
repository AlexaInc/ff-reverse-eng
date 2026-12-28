package com.google.android.play.agesignals;

/* loaded from: /home/user/ff_apk/classes.dex */
final class v extends com.google.android.play.agesignals.b {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.Integer f21235a;

    /* synthetic */ v(java.lang.Integer num, com.google.android.play.agesignals.u uVar) {
        this.f21235a = num;
    }

    @Override // com.google.android.play.agesignals.b
    public final java.lang.Integer a() {
        return this.f21235a;
    }

    public final boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof com.google.android.play.agesignals.b)) {
            return false;
        }
        com.google.android.play.agesignals.b bVar = (com.google.android.play.agesignals.b) obj;
        java.lang.Integer num = this.f21235a;
        return num == null ? bVar.a() == null : num.equals(bVar.a());
    }

    public final int hashCode() {
        java.lang.Integer num = this.f21235a;
        return (num == null ? 0 : num.hashCode()) ^ 1000003;
    }

    public final java.lang.String toString() {
        return "AgeSignalsAccessResult{ageSignalsStatus=" + this.f21235a + "}";
    }
}
