package com.google.android.play.agesignals;

/* loaded from: /home/user/ff_apk/classes.dex */
final class s extends com.google.android.play.agesignals.a {

    /* renamed from: a, reason: collision with root package name */
    private final android.app.Activity f21233a;

    /* synthetic */ s(android.app.Activity activity, com.google.android.play.agesignals.r rVar) {
        this.f21233a = activity;
    }

    @Override // com.google.android.play.agesignals.a
    public final android.app.Activity a() {
        return this.f21233a;
    }

    public final boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof com.google.android.play.agesignals.a) {
            return this.f21233a.equals(((com.google.android.play.agesignals.a) obj).a());
        }
        return false;
    }

    public final int hashCode() {
        return this.f21233a.hashCode() ^ 1000003;
    }

    public final java.lang.String toString() {
        return "AgeSignalsAccessRequest{activity=" + this.f21233a.toString() + "}";
    }
}
