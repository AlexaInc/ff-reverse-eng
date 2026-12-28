package G0;

import android.database.Cursor;
import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static final e f751a = new e();

    private e() {
    }

    public static final void a(Cursor cursor, Bundle bundle) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        Intrinsics.checkNotNullParameter(bundle, "extras");
        cursor.setExtras(bundle);
    }
}
