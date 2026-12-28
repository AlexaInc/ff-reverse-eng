package com.beetalk.sdk.helper;

import android.content.Context;
import android.os.Build;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class D {

    /* renamed from: a, reason: collision with root package name */
    public static final a f10265a = new a(null);

    @Metadata
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final boolean b(Context context, String str) {
            return Build.VERSION.SDK_INT < 23 || androidx.core.content.b.a(context, str) == 0;
        }

        public final boolean a(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (Build.VERSION.SDK_INT < 29) {
                return b(context, "android.permission.READ_PHONE_STATE");
            }
            return false;
        }

        private a() {
        }
    }

    private D() {
    }
}
