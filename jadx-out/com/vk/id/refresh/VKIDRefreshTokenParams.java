package com.vk.id.refresh;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class VKIDRefreshTokenParams {
    private final boolean refreshAccessToken;
    private final java.lang.String state;

    @kotlin.Metadata
    public static final class Builder {
        private boolean refreshAccessToken = true;
        private java.lang.String state;

        @org.jetbrains.annotations.NotNull
        public final com.vk.id.refresh.VKIDRefreshTokenParams build() {
            return new com.vk.id.refresh.VKIDRefreshTokenParams(this.state, this.refreshAccessToken, null);
        }
    }

    public /* synthetic */ VKIDRefreshTokenParams(java.lang.String str, boolean z9, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(str, z9);
    }

    public final boolean getRefreshAccessToken$vkid_release() {
        return this.refreshAccessToken;
    }

    public final java.lang.String getState$vkid_release() {
        return this.state;
    }

    private VKIDRefreshTokenParams(java.lang.String str, boolean z9) {
        this.state = str;
        this.refreshAccessToken = z9;
    }
}
