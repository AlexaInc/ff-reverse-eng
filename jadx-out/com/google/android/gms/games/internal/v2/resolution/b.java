package com.google.android.gms.games.internal.v2.resolution;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private final boolean f16700a;

    /* renamed from: b, reason: collision with root package name */
    private final android.content.Intent f16701b;

    private b(boolean z9, android.content.Intent intent) {
        this.f16700a = z9;
        this.f16701b = intent;
    }

    public static com.google.android.gms.games.internal.v2.resolution.b b(android.content.Intent intent) {
        return new com.google.android.gms.games.internal.v2.resolution.b(false, intent);
    }

    public static com.google.android.gms.games.internal.v2.resolution.b c(android.content.Intent intent) {
        return new com.google.android.gms.games.internal.v2.resolution.b(true, intent);
    }

    public final android.content.Intent a() {
        return this.f16701b;
    }

    public final boolean d() {
        return this.f16700a;
    }
}
