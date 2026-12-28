package com.garena.android.vodka.model.unity;

import com.garena.android.vodka.model.ErrorCode;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class BaseResult {

    @NotNull
    public static final Companion Companion = new Companion(null);
    public static final int ERROR = -1;
    public static final int SUCCESS = 0;

    @NotNull
    private String message;
    private int resultCode;

    @Metadata
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public BaseResult() {
        /*
            r3 = this;
            r0 = 0
            r1 = 3
            r2 = 0
            r3.<init>(r2, r0, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.garena.android.vodka.model.unity.BaseResult.<init>():void");
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    public final int getResultCode() {
        return this.resultCode;
    }

    public final void setErrorCode(@NotNull ErrorCode errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "code");
        this.resultCode = errorCode.getCode();
        String lowerCase = errorCode.name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        this.message = lowerCase;
    }

    public final void setMessage(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.message = str;
    }

    public final void setResultCode(int i5) {
        this.resultCode = i5;
    }

    public BaseResult(int i5, @NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "message");
        this.resultCode = i5;
        this.message = str;
    }

    public /* synthetic */ BaseResult(int i5, String str, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? 0 : i5, (i6 & 2) != 0 ? "" : str);
    }
}
