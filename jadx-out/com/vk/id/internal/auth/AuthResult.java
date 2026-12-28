package com.vk.id.internal.auth;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class AuthResult {

    @kotlin.Metadata
    public static final class AuthActiviyResultFailed extends com.vk.id.internal.auth.AuthResult {
        private final java.lang.Throwable error;

        @org.jetbrains.annotations.NotNull
        private final java.lang.String message;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AuthActiviyResultFailed(@org.jetbrains.annotations.NotNull java.lang.String message, java.lang.Throwable th) {
            super(null);
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(message, "message");
            this.message = message;
            this.error = th;
        }

        public boolean equals(java.lang.Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof com.vk.id.internal.auth.AuthResult.AuthActiviyResultFailed)) {
                return false;
            }
            com.vk.id.internal.auth.AuthResult.AuthActiviyResultFailed authActiviyResultFailed = (com.vk.id.internal.auth.AuthResult.AuthActiviyResultFailed) obj;
            return kotlin.jvm.internal.Intrinsics.a(this.message, authActiviyResultFailed.message) && kotlin.jvm.internal.Intrinsics.a(this.error, authActiviyResultFailed.error);
        }

        public final java.lang.Throwable getError() {
            return this.error;
        }

        @org.jetbrains.annotations.NotNull
        public final java.lang.String getMessage() {
            return this.message;
        }

        public int hashCode() {
            int hashCode = this.message.hashCode() * 31;
            java.lang.Throwable th = this.error;
            return hashCode + (th == null ? 0 : th.hashCode());
        }

        @org.jetbrains.annotations.NotNull
        public java.lang.String toString() {
            return "AuthActiviyResultFailed(message=" + this.message + ", error=" + this.error + ")";
        }
    }

    @kotlin.Metadata
    public static final class Canceled extends com.vk.id.internal.auth.AuthResult {

        @org.jetbrains.annotations.NotNull
        private final java.lang.String message;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Canceled(@org.jetbrains.annotations.NotNull java.lang.String message) {
            super(null);
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(message, "message");
            this.message = message;
        }

        public boolean equals(java.lang.Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof com.vk.id.internal.auth.AuthResult.Canceled) && kotlin.jvm.internal.Intrinsics.a(this.message, ((com.vk.id.internal.auth.AuthResult.Canceled) obj).message);
        }

        @org.jetbrains.annotations.NotNull
        public final java.lang.String getMessage() {
            return this.message;
        }

        public int hashCode() {
            return this.message.hashCode();
        }

        @org.jetbrains.annotations.NotNull
        public java.lang.String toString() {
            return "Canceled(message=" + this.message + ")";
        }
    }

    @kotlin.Metadata
    public static final class NoBrowserAvailable extends com.vk.id.internal.auth.AuthResult {
        private final java.lang.Throwable error;

        @org.jetbrains.annotations.NotNull
        private final java.lang.String message;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NoBrowserAvailable(@org.jetbrains.annotations.NotNull java.lang.String message, java.lang.Throwable th) {
            super(null);
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(message, "message");
            this.message = message;
            this.error = th;
        }

        public boolean equals(java.lang.Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof com.vk.id.internal.auth.AuthResult.NoBrowserAvailable)) {
                return false;
            }
            com.vk.id.internal.auth.AuthResult.NoBrowserAvailable noBrowserAvailable = (com.vk.id.internal.auth.AuthResult.NoBrowserAvailable) obj;
            return kotlin.jvm.internal.Intrinsics.a(this.message, noBrowserAvailable.message) && kotlin.jvm.internal.Intrinsics.a(this.error, noBrowserAvailable.error);
        }

        public final java.lang.Throwable getError() {
            return this.error;
        }

        @org.jetbrains.annotations.NotNull
        public final java.lang.String getMessage() {
            return this.message;
        }

        public int hashCode() {
            int hashCode = this.message.hashCode() * 31;
            java.lang.Throwable th = this.error;
            return hashCode + (th == null ? 0 : th.hashCode());
        }

        @org.jetbrains.annotations.NotNull
        public java.lang.String toString() {
            return "NoBrowserAvailable(message=" + this.message + ", error=" + this.error + ")";
        }
    }

    @kotlin.Metadata
    public static final class OAuth {

        @org.jetbrains.annotations.NotNull
        private final java.lang.String code;

        @org.jetbrains.annotations.NotNull
        private final java.lang.String state;

        public OAuth(@org.jetbrains.annotations.NotNull java.lang.String code, @org.jetbrains.annotations.NotNull java.lang.String state) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(code, "code");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(state, "state");
            this.code = code;
            this.state = state;
        }

        public boolean equals(java.lang.Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof com.vk.id.internal.auth.AuthResult.OAuth)) {
                return false;
            }
            com.vk.id.internal.auth.AuthResult.OAuth oAuth = (com.vk.id.internal.auth.AuthResult.OAuth) obj;
            return kotlin.jvm.internal.Intrinsics.a(this.code, oAuth.code) && kotlin.jvm.internal.Intrinsics.a(this.state, oAuth.state);
        }

        @org.jetbrains.annotations.NotNull
        public final java.lang.String getCode() {
            return this.code;
        }

        @org.jetbrains.annotations.NotNull
        public final java.lang.String getState() {
            return this.state;
        }

        public int hashCode() {
            return (this.code.hashCode() * 31) + this.state.hashCode();
        }

        @org.jetbrains.annotations.NotNull
        public java.lang.String toString() {
            return "OAuth(code=" + this.code + ", state=" + this.state + ")";
        }
    }

    @kotlin.Metadata
    public static final class Success extends com.vk.id.internal.auth.AuthResult {

        @org.jetbrains.annotations.NotNull
        private final java.lang.String deviceId;
        private final com.vk.id.internal.auth.AuthResult.OAuth oauth;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(com.vk.id.internal.auth.AuthResult.OAuth oAuth, @org.jetbrains.annotations.NotNull java.lang.String deviceId) {
            super(null);
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(deviceId, "deviceId");
            this.oauth = oAuth;
            this.deviceId = deviceId;
        }

        public boolean equals(java.lang.Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof com.vk.id.internal.auth.AuthResult.Success)) {
                return false;
            }
            com.vk.id.internal.auth.AuthResult.Success success = (com.vk.id.internal.auth.AuthResult.Success) obj;
            return kotlin.jvm.internal.Intrinsics.a(this.oauth, success.oauth) && kotlin.jvm.internal.Intrinsics.a(this.deviceId, success.deviceId);
        }

        @org.jetbrains.annotations.NotNull
        public final java.lang.String getDeviceId() {
            return this.deviceId;
        }

        public final com.vk.id.internal.auth.AuthResult.OAuth getOauth() {
            return this.oauth;
        }

        public int hashCode() {
            com.vk.id.internal.auth.AuthResult.OAuth oAuth = this.oauth;
            return ((oAuth == null ? 0 : oAuth.hashCode()) * 31) + this.deviceId.hashCode();
        }

        @org.jetbrains.annotations.NotNull
        public java.lang.String toString() {
            return "Success(oauth=" + this.oauth + ", deviceId=" + this.deviceId + ")";
        }
    }

    public /* synthetic */ AuthResult(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private AuthResult() {
    }
}
