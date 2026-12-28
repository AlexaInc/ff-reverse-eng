package com.vk.id.internal.auth.web;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class VersionRange {
    private final com.vk.id.internal.auth.web.DelimitedVersion lowerBound;
    private final com.vk.id.internal.auth.web.DelimitedVersion upperBound;

    @org.jetbrains.annotations.NotNull
    public static final com.vk.id.internal.auth.web.VersionRange.Companion Companion = new com.vk.id.internal.auth.web.VersionRange.Companion(null);
    public static final int $stable = 8;

    @org.jetbrains.annotations.NotNull
    public static final com.vk.id.internal.auth.web.VersionRange ANY_VERSION = new com.vk.id.internal.auth.web.VersionRange(null, null);

    @kotlin.Metadata
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @org.jetbrains.annotations.NotNull
        public final com.vk.id.internal.auth.web.VersionRange atLeast(com.vk.id.internal.auth.web.DelimitedVersion delimitedVersion) {
            return new com.vk.id.internal.auth.web.VersionRange(delimitedVersion, null);
        }

        private Companion() {
        }
    }

    public VersionRange(com.vk.id.internal.auth.web.DelimitedVersion delimitedVersion, com.vk.id.internal.auth.web.DelimitedVersion delimitedVersion2) {
        this.lowerBound = delimitedVersion;
        this.upperBound = delimitedVersion2;
    }

    public final boolean matches(@org.jetbrains.annotations.NotNull java.lang.String version) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(version, "version");
        return matches(com.vk.id.internal.auth.web.DelimitedVersion.Companion.parse(version));
    }

    @org.jetbrains.annotations.NotNull
    public java.lang.String toString() {
        com.vk.id.internal.auth.web.DelimitedVersion delimitedVersion = this.lowerBound;
        if (delimitedVersion == null) {
            com.vk.id.internal.auth.web.DelimitedVersion delimitedVersion2 = this.upperBound;
            if (delimitedVersion2 == null) {
                return "any version";
            }
            return delimitedVersion2 + " or lower";
        }
        com.vk.id.internal.auth.web.DelimitedVersion delimitedVersion3 = this.upperBound;
        if (delimitedVersion3 == null) {
            return delimitedVersion + " or higher";
        }
        return "between " + delimitedVersion + " and " + delimitedVersion3;
    }

    public final boolean matches(@org.jetbrains.annotations.NotNull com.vk.id.internal.auth.web.DelimitedVersion version) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(version, "version");
        com.vk.id.internal.auth.web.DelimitedVersion delimitedVersion = this.lowerBound;
        if (delimitedVersion != null && delimitedVersion.compareTo(version) > 0) {
            return false;
        }
        com.vk.id.internal.auth.web.DelimitedVersion delimitedVersion2 = this.upperBound;
        return delimitedVersion2 == null || delimitedVersion2.compareTo(version) >= 0;
    }
}
