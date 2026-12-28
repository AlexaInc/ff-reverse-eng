package com.garena.pay.android.data;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class ConsumeResult {

    @org.jetbrains.annotations.NotNull
    public static final com.garena.pay.android.data.ConsumeResult.Companion Companion = new com.garena.pay.android.data.ConsumeResult.Companion(null);
    public static final int DEFAULT = -1;
    public static final int DUPLICATE = 1;
    public static final int GENERATE_ACCOUNT_ID_FAILED = 4;
    public static final int LATEST_USER_INFO_NOT_MATCH = 9;
    public static final int NOT_LOGIN = 3;
    public static final int NO_LATEST_USER_INFO_FOUND = 8;
    public static final int OBFUSCATED_ACCOUNT_ID_NOT_FOUND = 6;
    public static final int OBFUSCATED_ACCOUNT_ID_NOT_MATCH = 10;
    public static final int OBFUSCATED_PROFILE_ID_NOT_FOUND = 7;
    public static final int PENDING_INTERVAL = 2;
    public static final int PURCHASE_ACCOUNT_ID_NOT_FOUND = 5;
    public final com.beetalk.sdk.networking.model.CommitResp commitResp;

    @org.jetbrains.annotations.NotNull
    public final com.android.billingclient.api.Purchase purchase;
    public final int skippedReason;

    @kotlin.Metadata
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final com.garena.pay.android.data.ConsumeResult a(com.android.billingclient.api.Purchase purchase, int i9) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(purchase, "purchase");
            return new com.garena.pay.android.data.ConsumeResult(purchase, null, i9);
        }

        private Companion() {
        }
    }

    @java.lang.annotation.Target({java.lang.annotation.ElementType.FIELD, java.lang.annotation.ElementType.PARAMETER})
    @kotlin.Metadata
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface SkippedReason {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ConsumeResult(@org.jetbrains.annotations.NotNull com.android.billingclient.api.Purchase purchase, com.beetalk.sdk.networking.model.CommitResp commitResp) {
        this(purchase, commitResp, 0, 4, null);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(purchase, "purchase");
    }

    public static final com.garena.pay.android.data.ConsumeResult a(com.android.billingclient.api.Purchase purchase, int i9) {
        return Companion.a(purchase, i9);
    }

    public ConsumeResult(@org.jetbrains.annotations.NotNull com.android.billingclient.api.Purchase purchase, com.beetalk.sdk.networking.model.CommitResp commitResp, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(purchase, "purchase");
        this.purchase = purchase;
        this.commitResp = commitResp;
        this.skippedReason = i9;
    }

    public /* synthetic */ ConsumeResult(com.android.billingclient.api.Purchase purchase, com.beetalk.sdk.networking.model.CommitResp commitResp, int i9, int i10, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(purchase, commitResp, (i10 & 4) != 0 ? -1 : i9);
    }
}
