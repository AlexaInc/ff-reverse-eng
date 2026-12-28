package com.google.android.play.agesignals;

import android.app.Activity;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class s extends a {

    /* renamed from: a, reason: collision with root package name */
    private final Activity f18150a;

    /* synthetic */ s(Activity activity, r rVar) {
        this.f18150a = activity;
    }

    @Override // com.google.android.play.agesignals.a
    public final Activity a() {
        return this.f18150a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            return this.f18150a.equals(((a) obj).a());
        }
        return false;
    }

    public final int hashCode() {
        return this.f18150a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "AgeSignalsAccessRequest{activity=" + this.f18150a.toString() + "}";
    }
}
