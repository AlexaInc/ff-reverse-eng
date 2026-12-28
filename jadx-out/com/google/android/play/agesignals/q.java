package com.google.android.play.agesignals;

/* loaded from: /home/user/ff_apk/classes.dex */
final class q extends com.google.android.play.agesignals.a.AbstractC0260a {

    /* renamed from: a, reason: collision with root package name */
    private android.app.Activity f21232a;

    q() {
    }

    @Override // com.google.android.play.agesignals.a.AbstractC0260a
    public final com.google.android.play.agesignals.a a() {
        android.app.Activity activity = this.f21232a;
        if (activity != null) {
            return new com.google.android.play.agesignals.s(activity, null);
        }
        throw new java.lang.IllegalStateException("Missing required properties: activity");
    }

    @Override // com.google.android.play.agesignals.a.AbstractC0260a
    public final com.google.android.play.agesignals.a.AbstractC0260a b(android.app.Activity activity) {
        if (activity == null) {
            throw new java.lang.NullPointerException("Null activity");
        }
        this.f21232a = activity;
        return this;
    }
}
