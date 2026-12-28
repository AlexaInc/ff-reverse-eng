package com.beetalk.sdk.exts;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class e {
    public static final android.content.SharedPreferences a(android.content.Context context, java.lang.String name) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
        return com.beetalk.sdk.cache.c.f13239g.a(context, name);
    }

    public static final void b(android.content.Context context, android.content.BroadcastReceiver receiver, android.content.IntentFilter filter, boolean z9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(receiver, "receiver");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(filter, "filter");
        if (android.os.Build.VERSION.SDK_INT >= 33) {
            context.registerReceiver(receiver, filter, z9 ? 2 : 4);
        } else {
            context.registerReceiver(receiver, filter);
        }
    }

    public static final boolean c(android.content.Context context, android.content.Intent intent) {
        java.lang.Object b9;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(intent, "intent");
        if (!(context instanceof android.app.Activity)) {
            intent.addFlags(268435456);
        }
        try {
            s7.C3243p.a aVar = s7.C3243p.f30730b;
            context.startActivity(intent);
            b9 = s7.C3243p.b(kotlin.Unit.f27331a);
        } catch (java.lang.Throwable th) {
            s7.C3243p.a aVar2 = s7.C3243p.f30730b;
            b9 = s7.C3243p.b(s7.AbstractC3244q.a(th));
        }
        return s7.C3243p.g(b9);
    }
}
