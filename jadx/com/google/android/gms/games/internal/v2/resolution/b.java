package com.google.android.gms.games.internal.v2.resolution;

import android.content.Intent;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private final boolean f13617a;

    /* renamed from: b, reason: collision with root package name */
    private final Intent f13618b;

    private b(boolean z5, Intent intent) {
        this.f13617a = z5;
        this.f13618b = intent;
    }

    public static b b(Intent intent) {
        return new b(false, intent);
    }

    public static b c(Intent intent) {
        return new b(true, intent);
    }

    public final Intent a() {
        return this.f13618b;
    }

    public final boolean d() {
        return this.f13617a;
    }
}
