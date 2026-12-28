package i1;

import android.app.Activity;
import android.content.Intent;
import androidx.activity.result.ActivityResult;
import com.beetalk.sdk.exts.e;
import i.InterfaceC1588a;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class b {

    /* renamed from: b, reason: collision with root package name */
    public static final a f19282b = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final Activity f19283a;

    @Metadata
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a(Activity activity, Intent intent, InterfaceC1588a interfaceC1588a) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(intent, "intent");
            Intrinsics.checkNotNullParameter(interfaceC1588a, "callback");
            c.f19284c.e(activity, intent, interfaceC1588a);
            return e.c(activity, intent);
        }

        private a() {
        }
    }

    public b(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f19283a = activity;
    }

    public final void a(ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(activityResult, "result");
        c.f19284c.f(this.f19283a, activityResult);
        this.f19283a.finish();
    }
}
