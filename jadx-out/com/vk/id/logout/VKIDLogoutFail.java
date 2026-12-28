package com.vk.id.logout;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class VKIDLogoutFail {

    @org.jetbrains.annotations.NotNull
    private final java.lang.String description;

    @kotlin.Metadata
    public static final class FailedApiCall extends com.vk.id.logout.VKIDLogoutFail {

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
            if (!(obj instanceof com.vk.id.logout.VKIDLogoutFail.FailedApiCall)) {
                return false;
            }
            com.vk.id.logout.VKIDLogoutFail.FailedApiCall failedApiCall = (com.vk.id.logout.VKIDLogoutFail.FailedApiCall) obj;
            return kotlin.jvm.internal.Intrinsics.a(getDescription(), failedApiCall.getDescription()) && kotlin.jvm.internal.Intrinsics.a(this.throwable, failedApiCall.throwable);
        }

        public int hashCode() {
            return (getDescription().hashCode() * 31) + this.throwable.hashCode();
        }
    }

    @kotlin.Metadata
    public static final class NotAuthenticated extends com.vk.id.logout.VKIDLogoutFail {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NotAuthenticated(@org.jetbrains.annotations.NotNull java.lang.String description) {
            super(description, null);
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(description, "description");
        }

        public boolean equals(java.lang.Object obj) {
            return (obj instanceof com.vk.id.logout.VKIDLogoutFail) && kotlin.jvm.internal.Intrinsics.a(getDescription(), ((com.vk.id.logout.VKIDLogoutFail) obj).getDescription());
        }

        public int hashCode() {
            return getDescription().hashCode();
        }
    }

    public /* synthetic */ VKIDLogoutFail(java.lang.String str, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getDescription() {
        return this.description;
    }

    private VKIDLogoutFail(java.lang.String str) {
        this.description = str;
    }
}
