package com.garena.android.vodka.model.unity;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class ReconnectResult extends com.garena.android.vodka.model.unity.BaseResult {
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

    public static /* synthetic */ com.garena.android.vodka.model.unity.ReconnectResult copy$default(com.garena.android.vodka.model.unity.ReconnectResult reconnectResult, int i9, int i10, int i11, java.lang.Object obj) {
        if ((i11 & 1) != 0) {
            i9 = reconnectResult.retryCount;
        }
        if ((i11 & 2) != 0) {
            i10 = reconnectResult.maxRetryCount;
        }
        return reconnectResult.copy(i9, i10);
    }

    public final int component1() {
        return this.retryCount;
    }

    public final int component2() {
        return this.maxRetryCount;
    }

    @org.jetbrains.annotations.NotNull
    public final com.garena.android.vodka.model.unity.ReconnectResult copy(int i9, int i10) {
        return new com.garena.android.vodka.model.unity.ReconnectResult(i9, i10);
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.garena.android.vodka.model.unity.ReconnectResult)) {
            return false;
        }
        com.garena.android.vodka.model.unity.ReconnectResult reconnectResult = (com.garena.android.vodka.model.unity.ReconnectResult) obj;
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

    public final void setMaxRetryCount(int i9) {
        this.maxRetryCount = i9;
    }

    public final void setRetryCount(int i9) {
        this.retryCount = i9;
    }

    @org.jetbrains.annotations.NotNull
    public java.lang.String toString() {
        return "ReconnectResult(retryCount=" + this.retryCount + ", maxRetryCount=" + this.maxRetryCount + ")";
    }

    public /* synthetic */ ReconnectResult(int i9, int i10, int i11, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 0 : i9, (i11 & 2) != 0 ? 0 : i10);
    }

    public ReconnectResult(int i9, int i10) {
        super(0, null, 3, null);
        this.retryCount = i9;
        this.maxRetryCount = i10;
    }
}
