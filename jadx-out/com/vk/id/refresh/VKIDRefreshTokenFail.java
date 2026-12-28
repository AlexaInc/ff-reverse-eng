package com.vk.id.refresh;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class VKIDRefreshTokenFail {

    @org.jetbrains.annotations.NotNull
    private final java.lang.String description;

    @kotlin.Metadata
    public static final class FailedApiCall extends com.vk.id.refresh.VKIDRefreshTokenFail {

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
            if (!(obj instanceof com.vk.id.refresh.VKIDRefreshTokenFail.FailedApiCall)) {
                return false;
            }
            com.vk.id.refresh.VKIDRefreshTokenFail.FailedApiCall failedApiCall = (com.vk.id.refresh.VKIDRefreshTokenFail.FailedApiCall) obj;
            return kotlin.jvm.internal.Intrinsics.a(getDescription(), failedApiCall.getDescription()) && kotlin.jvm.internal.Intrinsics.a(this.throwable, failedApiCall.throwable);
        }

        public int hashCode() {
            return (getDescription().hashCode() * 31) + this.throwable.hashCode();
        }

        @org.jetbrains.annotations.NotNull
        public java.lang.String toString() {
            return "FailedApiCall(description=" + getDescription() + ",throwable=" + this.throwable + ")";
        }
    }

    @kotlin.Metadata
    public static final class FailedOAuthState extends com.vk.id.refresh.VKIDRefreshTokenFail {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FailedOAuthState(@org.jetbrains.annotations.NotNull java.lang.String description) {
            super(description, null);
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(description, "description");
        }

        public boolean equals(java.lang.Object obj) {
            return (obj instanceof com.vk.id.refresh.VKIDRefreshTokenFail.FailedOAuthState) && kotlin.jvm.internal.Intrinsics.a(getDescription(), ((com.vk.id.refresh.VKIDRefreshTokenFail.FailedOAuthState) obj).getDescription());
        }

        public int hashCode() {
            return getDescription().hashCode();
        }
    }

    @kotlin.Metadata
    public static final class NotAuthenticated extends com.vk.id.refresh.VKIDRefreshTokenFail {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NotAuthenticated(@org.jetbrains.annotations.NotNull java.lang.String description) {
            super(description, null);
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(description, "description");
        }

        public boolean equals(java.lang.Object obj) {
            return (obj instanceof com.vk.id.refresh.VKIDRefreshTokenFail.NotAuthenticated) && kotlin.jvm.internal.Intrinsics.a(getDescription(), ((com.vk.id.refresh.VKIDRefreshTokenFail.NotAuthenticated) obj).getDescription());
        }

        public int hashCode() {
            return getDescription().hashCode();
        }
    }

    public /* synthetic */ VKIDRefreshTokenFail(java.lang.String str, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getDescription() {
        return this.description;
    }

    private VKIDRefreshTokenFail(java.lang.String str) {
        this.description = str;
    }
}
