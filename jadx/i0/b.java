package i0;

import android.content.Context;
import e0.AbstractC1461a;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class b {
    public static final File a(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(str, "name");
        return AbstractC1461a.a(context, str + ".preferences_pb");
    }
}
