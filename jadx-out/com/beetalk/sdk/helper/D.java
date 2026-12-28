package com.beetalk.sdk.helper;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class D {

    /* renamed from: a, reason: collision with root package name */
    public static final com.beetalk.sdk.helper.D.a f13348a = new com.beetalk.sdk.helper.D.a(null);

    @kotlin.Metadata
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final boolean b(android.content.Context context, java.lang.String str) {
            return android.os.Build.VERSION.SDK_INT < 23 || androidx.core.content.b.a(context, str) == 0;
        }

        public final boolean a(android.content.Context context) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
            if (android.os.Build.VERSION.SDK_INT < 29) {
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
