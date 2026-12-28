package com.garena.pay.android.data;

import com.android.billingclient.api.Purchase;
import com.beetalk.sdk.networking.model.CommitResp;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class ConsumeResult {

    @NotNull
    public static final Companion Companion = new Companion(null);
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
    public final CommitResp commitResp;

    @NotNull
    public final Purchase purchase;
    public final int skippedReason;

    @Metadata
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ConsumeResult a(Purchase purchase, int i5) {
            Intrinsics.checkNotNullParameter(purchase, "purchase");
            return new ConsumeResult(purchase, null, i5);
        }

        private Companion() {
        }
    }

    @Target({ElementType.FIELD, ElementType.PARAMETER})
    @Metadata
    @Retention(RetentionPolicy.SOURCE)
    public @interface SkippedReason {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ConsumeResult(@NotNull Purchase purchase, CommitResp commitResp) {
        this(purchase, commitResp, 0, 4, null);
        Intrinsics.checkNotNullParameter(purchase, "purchase");
    }

    public static final ConsumeResult a(Purchase purchase, int i5) {
        return Companion.a(purchase, i5);
    }

    public ConsumeResult(@NotNull Purchase purchase, CommitResp commitResp, int i5) {
        Intrinsics.checkNotNullParameter(purchase, "purchase");
        this.purchase = purchase;
        this.commitResp = commitResp;
        this.skippedReason = i5;
    }

    public /* synthetic */ ConsumeResult(Purchase purchase, CommitResp commitResp, int i5, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(purchase, commitResp, (i6 & 4) != 0 ? -1 : i5);
    }
}
