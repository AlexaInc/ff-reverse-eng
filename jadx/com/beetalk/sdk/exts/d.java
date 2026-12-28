package com.beetalk.sdk.exts;

import android.os.Looper;
import com.beetalk.sdk.X;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class d {
    public static final void b(final X.e eVar, final Function0 function0) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        Intrinsics.checkNotNullParameter(function0, "action");
        if (Intrinsics.a(Thread.currentThread(), Looper.getMainLooper().getThread())) {
            eVar.onPluginResult(function0.invoke());
        } else {
            g2.o.f18894m.execute(new Runnable() { // from class: com.beetalk.sdk.exts.c
                @Override // java.lang.Runnable
                public final void run() {
                    d.c(X.e.this, function0);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(X.e eVar, Function0 function0) {
        Intrinsics.checkNotNullParameter(eVar, "$this_onUiThread");
        Intrinsics.checkNotNullParameter(function0, "$action");
        eVar.onPluginResult(function0.invoke());
    }
}
