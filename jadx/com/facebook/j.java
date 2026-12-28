package com.facebook;

import R1.C;
import android.content.Intent;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import n2.W;
import w0.C2433a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class j {

    /* renamed from: d, reason: collision with root package name */
    public static final a f11176d = new a(null);

    /* renamed from: e, reason: collision with root package name */
    private static volatile j f11177e;

    /* renamed from: a, reason: collision with root package name */
    private final C2433a f11178a;

    /* renamed from: b, reason: collision with root package name */
    private final C f11179b;

    /* renamed from: c, reason: collision with root package name */
    private Profile f11180c;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final synchronized j a() {
            j jVar;
            try {
                if (j.f11177e == null) {
                    C2433a b5 = C2433a.b(e.l());
                    Intrinsics.checkNotNullExpressionValue(b5, "getInstance(...)");
                    j.f11177e = new j(b5, new C());
                }
                jVar = j.f11177e;
                if (jVar == null) {
                    Intrinsics.q("instance");
                    jVar = null;
                }
            } catch (Throwable th) {
                throw th;
            }
            return jVar;
        }

        private a() {
        }
    }

    public j(C2433a c2433a, C c5) {
        Intrinsics.checkNotNullParameter(c2433a, "localBroadcastManager");
        Intrinsics.checkNotNullParameter(c5, "profileCache");
        this.f11178a = c2433a;
        this.f11179b = c5;
    }

    private final void e(Profile profile, Profile profile2) {
        Intent intent = new Intent("com.facebook.sdk.ACTION_CURRENT_PROFILE_CHANGED");
        intent.putExtra("com.facebook.sdk.EXTRA_OLD_PROFILE", profile);
        intent.putExtra("com.facebook.sdk.EXTRA_NEW_PROFILE", profile2);
        this.f11178a.d(intent);
    }

    private final void g(Profile profile, boolean z5) {
        Profile profile2 = this.f11180c;
        this.f11180c = profile;
        if (z5) {
            if (profile != null) {
                this.f11179b.c(profile);
            } else {
                this.f11179b.a();
            }
        }
        if (W.e(profile2, profile)) {
            return;
        }
        e(profile2, profile);
    }

    public final Profile c() {
        return this.f11180c;
    }

    public final boolean d() {
        Profile b5 = this.f11179b.b();
        if (b5 == null) {
            return false;
        }
        g(b5, false);
        return true;
    }

    public final void f(Profile profile) {
        g(profile, true);
    }
}
