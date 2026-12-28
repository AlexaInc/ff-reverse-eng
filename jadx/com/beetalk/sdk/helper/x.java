package com.beetalk.sdk.helper;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.beetalk.sdk.X;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class x {
    public static final Drawable a(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "<this>");
        N.c a5 = N.d.a(X.M().getResources(), bitmap);
        a5.e(true);
        Intrinsics.checkNotNullExpressionValue(a5, "apply(...)");
        return a5;
    }

    public static final Drawable b(Bitmap bitmap, float f5) {
        Intrinsics.checkNotNullParameter(bitmap, "<this>");
        N.c a5 = N.d.a(X.M().getResources(), bitmap);
        a5.f(f5);
        Intrinsics.checkNotNullExpressionValue(a5, "apply(...)");
        return a5;
    }
}
