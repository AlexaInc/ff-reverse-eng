package com.garena.android.vodka.model.unity;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class ReconnectResult extends BaseResult {
    private int maxRetryCount;
    private int retryCount;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ReconnectResult() {
        /*
            r3 = this;
            r0 = 3
            r1 = 0
            r2 = 0
            r3.<init>(r2, r2, r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.garena.android.vodka.model.unity.ReconnectResult.<init>():void");
    }

    public static /* synthetic */ ReconnectResult copy$default(ReconnectResult reconnectResult, int i5, int i6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            i5 = reconnectResult.retryCount;
        }
        if ((i7 & 2) != 0) {
            i6 = reconnectResult.maxRetryCount;
        }
        return reconnectResult.copy(i5, i6);
    }

    public final int component1() {
        return this.retryCount;
    }

    public final int component2() {
        return this.maxRetryCount;
    }

    @NotNull
    public final ReconnectResult copy(int i5, int i6) {
        return new ReconnectResult(i5, i6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReconnectResult)) {
            return false;
        }
        ReconnectResult reconnectResult = (ReconnectResult) obj;
        return this.retryCount == reconnectResult.retryCount && this.maxRetryCount == reconnectResult.maxRetryCount;
    }

    public final int getMaxRetryCount() {
        return this.maxRetryCount;
    }

    public final int getRetryCount() {
        return this.retryCount;
    }

    public int hashCode() {
        return (this.retryCount * 31) + this.maxRetryCount;
    }

    public final void setMaxRetryCount(int i5) {
        this.maxRetryCount = i5;
    }

    public final void setRetryCount(int i5) {
        this.retryCount = i5;
    }

    @NotNull
    public String toString() {
        return "ReconnectResult(retryCount=" + this.retryCount + ", maxRetryCount=" + this.maxRetryCount + ")";
    }

    public /* synthetic */ ReconnectResult(int i5, int i6, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? 0 : i5, (i7 & 2) != 0 ? 0 : i6);
    }

    public ReconnectResult(int i5, int i6) {
        super(0, null, 3, null);
        this.retryCount = i5;
        this.maxRetryCount = i6;
    }
}
