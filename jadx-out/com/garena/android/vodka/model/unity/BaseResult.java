package com.garena.android.vodka.model.unity;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public class BaseResult {

    @org.jetbrains.annotations.NotNull
    public static final com.garena.android.vodka.model.unity.BaseResult.Companion Companion = new com.garena.android.vodka.model.unity.BaseResult.Companion(null);
    public static final int ERROR = -1;
    public static final int SUCCESS = 0;

    @org.jetbrains.annotations.NotNull
    private java.lang.String message;
    private int resultCode;

    @kotlin.Metadata
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BaseResult() {
        this(0, null, 3, 0 == true ? 1 : 0);
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getMessage() {
        return this.message;
    }

    public final int getResultCode() {
        return this.resultCode;
    }

    public final void setErrorCode(@org.jetbrains.annotations.NotNull com.garena.android.vodka.model.ErrorCode code) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(code, "code");
        this.resultCode = code.getCode();
        java.lang.String lowerCase = code.name().toLowerCase(java.util.Locale.ROOT);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        this.message = lowerCase;
    }

    public final void setMessage(@org.jetbrains.annotations.NotNull java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.message = str;
    }

    public final void setResultCode(int i9) {
        this.resultCode = i9;
    }

    public BaseResult(int i9, @org.jetbrains.annotations.NotNull java.lang.String message) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(message, "message");
        this.resultCode = i9;
        this.message = message;
    }

    public /* synthetic */ BaseResult(int i9, java.lang.String str, int i10, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 0 : i9, (i10 & 2) != 0 ? "" : str);
    }
}
