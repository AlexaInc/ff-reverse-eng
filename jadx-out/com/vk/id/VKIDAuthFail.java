package com.vk.id;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class VKIDAuthFail {

    @org.jetbrains.annotations.NotNull
    private final java.lang.String description;

    @kotlin.Metadata
    public static final class Canceled extends com.vk.id.VKIDAuthFail {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Canceled(@org.jetbrains.annotations.NotNull java.lang.String description) {
            super(description, null);
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(description, "description");
        }

        public boolean equals(java.lang.Object obj) {
            return (obj instanceof com.vk.id.VKIDAuthFail.Canceled) && kotlin.jvm.internal.Intrinsics.a(getDescription(), ((com.vk.id.VKIDAuthFail.Canceled) obj).getDescription());
        }

        public int hashCode() {
            return getDescription().hashCode();
        }
    }

    @kotlin.Metadata
    public static final class FailedApiCall extends com.vk.id.VKIDAuthFail {

        @org.jetbrains.annotations.NotNull
        private final java.lang.Throwable throwable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FailedApiCall(@org.jetbrains.annotations.NotNull java.lang.String description, @org.jetbrains.annotations.NotNull java.lang.Throwable throwable) {
            super(description, null);
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(description, "description");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(throwable, "throwable");
            this.throwable = throwable;
        }

        public boolean equals(java.lang.Object obj) {
            if (!(obj instanceof com.vk.id.VKIDAuthFail.FailedApiCall)) {
                return false;
            }
            com.vk.id.VKIDAuthFail.FailedApiCall failedApiCall = (com.vk.id.VKIDAuthFail.FailedApiCall) obj;
            return kotlin.jvm.internal.Intrinsics.a(getDescription(), failedApiCall.getDescription()) && kotlin.jvm.internal.Intrinsics.a(this.throwable, failedApiCall.throwable);
        }

        public int hashCode() {
            return (getDescription().hashCode() * 31) + this.throwable.hashCode();
        }
    }

    @kotlin.Metadata
    public static final class FailedOAuth extends com.vk.id.VKIDAuthFail {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FailedOAuth(@org.jetbrains.annotations.NotNull java.lang.String description) {
            super(description, null);
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(description, "description");
        }
    }

    @kotlin.Metadata
    public static final class FailedOAuthState extends com.vk.id.VKIDAuthFail {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FailedOAuthState(@org.jetbrains.annotations.NotNull java.lang.String description) {
            super(description, null);
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(description, "description");
        }

        public boolean equals(java.lang.Object obj) {
            return (obj instanceof com.vk.id.VKIDAuthFail.FailedOAuthState) && kotlin.jvm.internal.Intrinsics.a(getDescription(), ((com.vk.id.VKIDAuthFail.FailedOAuthState) obj).getDescription());
        }

        public int hashCode() {
            return getDescription().hashCode();
        }
    }

    @kotlin.Metadata
    public static final class FailedRedirectActivity extends com.vk.id.VKIDAuthFail {
        private final java.lang.Throwable throwable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FailedRedirectActivity(@org.jetbrains.annotations.NotNull java.lang.String description, java.lang.Throwable th) {
            super(description, null);
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(description, "description");
            this.throwable = th;
        }

        public boolean equals(java.lang.Object obj) {
            if (!(obj instanceof com.vk.id.VKIDAuthFail.FailedRedirectActivity)) {
                return false;
            }
            com.vk.id.VKIDAuthFail.FailedRedirectActivity failedRedirectActivity = (com.vk.id.VKIDAuthFail.FailedRedirectActivity) obj;
            return kotlin.jvm.internal.Intrinsics.a(getDescription(), failedRedirectActivity.getDescription()) && kotlin.jvm.internal.Intrinsics.a(this.throwable, failedRedirectActivity.throwable);
        }

        public int hashCode() {
            int hashCode = getDescription().hashCode() * 31;
            java.lang.Throwable th = this.throwable;
            return hashCode + (th != null ? th.hashCode() : 0);
        }
    }

    @kotlin.Metadata
    public static final class NoBrowserAvailable extends com.vk.id.VKIDAuthFail {
        private final java.lang.Throwable throwable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NoBrowserAvailable(@org.jetbrains.annotations.NotNull java.lang.String description, java.lang.Throwable th) {
            super(description, null);
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(description, "description");
            this.throwable = th;
        }

        public boolean equals(java.lang.Object obj) {
            if (!(obj instanceof com.vk.id.VKIDAuthFail.NoBrowserAvailable)) {
                return false;
            }
            com.vk.id.VKIDAuthFail.NoBrowserAvailable noBrowserAvailable = (com.vk.id.VKIDAuthFail.NoBrowserAvailable) obj;
            return kotlin.jvm.internal.Intrinsics.a(getDescription(), noBrowserAvailable.getDescription()) && kotlin.jvm.internal.Intrinsics.a(this.throwable, noBrowserAvailable.throwable);
        }

        public int hashCode() {
            int hashCode = getDescription().hashCode() * 31;
            java.lang.Throwable th = this.throwable;
            return hashCode + (th != null ? th.hashCode() : 0);
        }
    }

    public /* synthetic */ VKIDAuthFail(java.lang.String str, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getDescription() {
        return this.description;
    }

    private VKIDAuthFail(java.lang.String str) {
        this.description = str;
    }
}
