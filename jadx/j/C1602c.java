package j;

import android.content.Context;
import android.content.Intent;
import androidx.activity.result.ActivityResult;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: j.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1602c extends AbstractC1600a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f19377a = new a(null);

    /* renamed from: j.c$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    @Override // j.AbstractC1600a
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public Intent a(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "input");
        return intent;
    }

    @Override // j.AbstractC1600a
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public ActivityResult c(int i5, Intent intent) {
        return new ActivityResult(i5, intent);
    }
}
