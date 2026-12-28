package i1;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.activity.result.ActivityResult;
import i.InterfaceC1588a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class c extends C1592a<InterfaceC1588a> {

    /* renamed from: c, reason: collision with root package name */
    public static final c f19284c = new c();

    private c() {
    }

    public final void e(Activity activity, Intent intent, InterfaceC1588a interfaceC1588a) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(interfaceC1588a, "callback");
        Bundle bundle = new Bundle();
        intent.putExtra("EXTRA_BUNDLE_KEY", bundle);
        c(activity, bundle, interfaceC1588a);
    }

    public final void f(Activity activity, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(activityResult, "result");
        Bundle bundleExtra = activity.getIntent().getBundleExtra("EXTRA_BUNDLE_KEY");
        if (bundleExtra == null) {
            return;
        }
        InterfaceC1588a interfaceC1588a = (InterfaceC1588a) a(bundleExtra);
        d(bundleExtra);
        if (interfaceC1588a != null) {
            interfaceC1588a.a(activityResult);
        }
    }
}
