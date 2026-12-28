package androidx.core.app;

import android.content.res.Configuration;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    private final boolean f6245a;

    /* renamed from: b, reason: collision with root package name */
    private Configuration f6246b;

    public y(boolean z5) {
        this.f6245a = z5;
    }

    public final boolean a() {
        return this.f6245a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public y(boolean z5, Configuration configuration) {
        this(z5);
        Intrinsics.checkNotNullParameter(configuration, "newConfig");
        this.f6246b = configuration;
    }
}
