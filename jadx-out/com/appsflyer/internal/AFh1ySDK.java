package com.appsflyer.internal;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AFh1ySDK {
    private final boolean shouldExtendMsg;

    @org.jetbrains.annotations.NotNull
    public static final com.appsflyer.internal.AFh1ySDK.Companion Companion = new com.appsflyer.internal.AFh1ySDK.Companion(null);
    public static long AFAdRevenueData = java.lang.System.currentTimeMillis();

    @kotlin.Metadata
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static /* synthetic */ void d$default(com.appsflyer.internal.AFh1ySDK aFh1ySDK, com.appsflyer.internal.AFg1cSDK aFg1cSDK, java.lang.String str, boolean z9, int i9, java.lang.Object obj) {
        if (obj != null) {
            throw new java.lang.UnsupportedOperationException();
        }
        if ((i9 & 4) != 0) {
            z9 = true;
        }
        aFh1ySDK.d(aFg1cSDK, str, z9);
    }

    public static /* synthetic */ void e$default(com.appsflyer.internal.AFh1ySDK aFh1ySDK, com.appsflyer.internal.AFg1cSDK aFg1cSDK, java.lang.String str, java.lang.Throwable th, boolean z9, boolean z10, boolean z11, boolean z12, int i9, java.lang.Object obj) {
        if (obj != null) {
            throw new java.lang.UnsupportedOperationException();
        }
        if ((i9 & 8) != 0) {
            z9 = true;
        }
        if ((i9 & 16) != 0) {
            z10 = true;
        }
        if ((i9 & 32) != 0) {
            z11 = true;
        }
        if ((i9 & 64) != 0) {
            z12 = true;
        }
        aFh1ySDK.e(aFg1cSDK, str, th, z9, z10, z11, z12);
    }

    public static /* synthetic */ void i$default(com.appsflyer.internal.AFh1ySDK aFh1ySDK, com.appsflyer.internal.AFg1cSDK aFg1cSDK, java.lang.String str, boolean z9, int i9, java.lang.Object obj) {
        if (obj != null) {
            throw new java.lang.UnsupportedOperationException();
        }
        if ((i9 & 4) != 0) {
            z9 = true;
        }
        aFh1ySDK.i(aFg1cSDK, str, z9);
    }

    public static /* synthetic */ void v$default(com.appsflyer.internal.AFh1ySDK aFh1ySDK, com.appsflyer.internal.AFg1cSDK aFg1cSDK, java.lang.String str, boolean z9, int i9, java.lang.Object obj) {
        if (obj != null) {
            throw new java.lang.UnsupportedOperationException();
        }
        if ((i9 & 4) != 0) {
            z9 = true;
        }
        aFh1ySDK.v(aFg1cSDK, str, z9);
    }

    public static /* synthetic */ void w$default(com.appsflyer.internal.AFh1ySDK aFh1ySDK, com.appsflyer.internal.AFg1cSDK aFg1cSDK, java.lang.String str, boolean z9, int i9, java.lang.Object obj) {
        if (obj != null) {
            throw new java.lang.UnsupportedOperationException();
        }
        if ((i9 & 4) != 0) {
            z9 = true;
        }
        aFh1ySDK.w(aFg1cSDK, str, z9);
    }

    public void d(@org.jetbrains.annotations.NotNull com.appsflyer.internal.AFg1cSDK aFg1cSDK, @org.jetbrains.annotations.NotNull java.lang.String str, boolean z9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(aFg1cSDK, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
    }

    public void e(@org.jetbrains.annotations.NotNull com.appsflyer.internal.AFg1cSDK aFg1cSDK, @org.jetbrains.annotations.NotNull java.lang.String str, @org.jetbrains.annotations.NotNull java.lang.Throwable th, boolean z9, boolean z10, boolean z11, boolean z12) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(aFg1cSDK, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(th, "");
    }

    public void force(@org.jetbrains.annotations.NotNull com.appsflyer.internal.AFg1cSDK aFg1cSDK, @org.jetbrains.annotations.NotNull java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(aFg1cSDK, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
    }

    @org.jetbrains.annotations.NotNull
    protected final java.lang.String getRevenue(java.lang.String str, @org.jetbrains.annotations.NotNull com.appsflyer.internal.AFg1cSDK aFg1cSDK) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(aFg1cSDK, "");
        if (str == null || kotlin.text.StringsKt.b0(str)) {
            str = "null";
        }
        java.lang.String withTag$SDK_prodRelease = withTag$SDK_prodRelease(str, aFg1cSDK);
        if (!getShouldExtendMsg()) {
            return withTag$SDK_prodRelease;
        }
        return "(" + (java.lang.System.currentTimeMillis() - AFAdRevenueData) + ") [" + java.lang.Thread.currentThread().getName() + "] " + withTag$SDK_prodRelease;
    }

    public boolean getShouldExtendMsg() {
        return this.shouldExtendMsg;
    }

    public void i(@org.jetbrains.annotations.NotNull com.appsflyer.internal.AFg1cSDK aFg1cSDK, @org.jetbrains.annotations.NotNull java.lang.String str, boolean z9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(aFg1cSDK, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
    }

    public void v(@org.jetbrains.annotations.NotNull com.appsflyer.internal.AFg1cSDK aFg1cSDK, @org.jetbrains.annotations.NotNull java.lang.String str, boolean z9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(aFg1cSDK, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
    }

    public void w(@org.jetbrains.annotations.NotNull com.appsflyer.internal.AFg1cSDK aFg1cSDK, @org.jetbrains.annotations.NotNull java.lang.String str, boolean z9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(aFg1cSDK, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String withTag$SDK_prodRelease(@org.jetbrains.annotations.NotNull java.lang.String str, @org.jetbrains.annotations.NotNull com.appsflyer.internal.AFg1cSDK aFg1cSDK) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(aFg1cSDK, "");
        return "[" + aFg1cSDK.getMonetizationNetwork + "] " + str;
    }

    public final void d(@org.jetbrains.annotations.NotNull com.appsflyer.internal.AFg1cSDK aFg1cSDK, @org.jetbrains.annotations.NotNull java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(aFg1cSDK, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        d$default(this, aFg1cSDK, str, false, 4, null);
    }

    public final void e(@org.jetbrains.annotations.NotNull com.appsflyer.internal.AFg1cSDK aFg1cSDK, @org.jetbrains.annotations.NotNull java.lang.String str, @org.jetbrains.annotations.NotNull java.lang.Throwable th) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(aFg1cSDK, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(th, "");
        e$default(this, aFg1cSDK, str, th, false, false, false, false, 120, null);
    }

    public final void i(@org.jetbrains.annotations.NotNull com.appsflyer.internal.AFg1cSDK aFg1cSDK, @org.jetbrains.annotations.NotNull java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(aFg1cSDK, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        i$default(this, aFg1cSDK, str, false, 4, null);
    }

    public final void v(@org.jetbrains.annotations.NotNull com.appsflyer.internal.AFg1cSDK aFg1cSDK, @org.jetbrains.annotations.NotNull java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(aFg1cSDK, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        v$default(this, aFg1cSDK, str, false, 4, null);
    }

    public final void w(@org.jetbrains.annotations.NotNull com.appsflyer.internal.AFg1cSDK aFg1cSDK, @org.jetbrains.annotations.NotNull java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(aFg1cSDK, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        w$default(this, aFg1cSDK, str, false, 4, null);
    }

    public final void e(@org.jetbrains.annotations.NotNull com.appsflyer.internal.AFg1cSDK aFg1cSDK, @org.jetbrains.annotations.NotNull java.lang.String str, @org.jetbrains.annotations.NotNull java.lang.Throwable th, boolean z9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(aFg1cSDK, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(th, "");
        e$default(this, aFg1cSDK, str, th, z9, false, false, false, 112, null);
    }

    public final void e(@org.jetbrains.annotations.NotNull com.appsflyer.internal.AFg1cSDK aFg1cSDK, @org.jetbrains.annotations.NotNull java.lang.String str, @org.jetbrains.annotations.NotNull java.lang.Throwable th, boolean z9, boolean z10) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(aFg1cSDK, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(th, "");
        e$default(this, aFg1cSDK, str, th, z9, z10, false, false, 96, null);
    }

    public final void e(@org.jetbrains.annotations.NotNull com.appsflyer.internal.AFg1cSDK aFg1cSDK, @org.jetbrains.annotations.NotNull java.lang.String str, @org.jetbrains.annotations.NotNull java.lang.Throwable th, boolean z9, boolean z10, boolean z11) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(aFg1cSDK, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(th, "");
        e$default(this, aFg1cSDK, str, th, z9, z10, z11, false, 64, null);
    }
}
