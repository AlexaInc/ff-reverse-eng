package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* renamed from: androidx.lifecycle.n, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0518n {

    /* renamed from: a, reason: collision with root package name */
    public static final C0518n f7348a = new C0518n();

    /* renamed from: b, reason: collision with root package name */
    private static final AtomicBoolean f7349b = new AtomicBoolean(false);

    /* renamed from: androidx.lifecycle.n$a */
    public static final class a extends AbstractC0511g {
        @Override // androidx.lifecycle.AbstractC0511g, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(@NotNull Activity activity, Bundle bundle) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            G.f7268b.c(activity);
        }
    }

    private C0518n() {
    }

    public static final void a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (f7349b.getAndSet(true)) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        Intrinsics.d(applicationContext, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext).registerActivityLifecycleCallbacks(new a());
    }
}
