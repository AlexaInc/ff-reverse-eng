package com.appsflyer;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class AppsFlyerConsent {

    @org.jetbrains.annotations.NotNull
    public static final com.appsflyer.AppsFlyerConsent.Companion Companion = new com.appsflyer.AppsFlyerConsent.Companion(null);
    private final java.lang.Boolean hasConsentForAdStorage;
    private final java.lang.Boolean hasConsentForAdsPersonalization;
    private final java.lang.Boolean hasConsentForDataUsage;
    private final java.lang.Boolean isUserSubjectToGDPR;

    @kotlin.Metadata
    public static final class Companion {
        private Companion() {
        }

        @org.jetbrains.annotations.NotNull
        public final com.appsflyer.AppsFlyerConsent forGDPRUser(boolean z9, boolean z10) {
            return new com.appsflyer.AppsFlyerConsent(java.lang.Boolean.TRUE, java.lang.Boolean.valueOf(z9), java.lang.Boolean.valueOf(z10), null, 8, null);
        }

        @org.jetbrains.annotations.NotNull
        public final com.appsflyer.AppsFlyerConsent forNonGDPRUser() {
            return new com.appsflyer.AppsFlyerConsent(java.lang.Boolean.FALSE, null, null, null, 8, null);
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public AppsFlyerConsent(java.lang.Boolean bool, java.lang.Boolean bool2, java.lang.Boolean bool3, java.lang.Boolean bool4) {
        this.isUserSubjectToGDPR = bool;
        this.hasConsentForDataUsage = bool2;
        this.hasConsentForAdsPersonalization = bool3;
        this.hasConsentForAdStorage = bool4;
    }

    public static /* synthetic */ com.appsflyer.AppsFlyerConsent copy$default(com.appsflyer.AppsFlyerConsent appsFlyerConsent, java.lang.Boolean bool, java.lang.Boolean bool2, java.lang.Boolean bool3, java.lang.Boolean bool4, int i9, java.lang.Object obj) {
        if ((i9 & 1) != 0) {
            bool = appsFlyerConsent.isUserSubjectToGDPR;
        }
        if ((i9 & 2) != 0) {
            bool2 = appsFlyerConsent.hasConsentForDataUsage;
        }
        if ((i9 & 4) != 0) {
            bool3 = appsFlyerConsent.hasConsentForAdsPersonalization;
        }
        if ((i9 & 8) != 0) {
            bool4 = appsFlyerConsent.hasConsentForAdStorage;
        }
        return appsFlyerConsent.copy(bool, bool2, bool3, bool4);
    }

    @org.jetbrains.annotations.NotNull
    public static final com.appsflyer.AppsFlyerConsent forGDPRUser(boolean z9, boolean z10) {
        return Companion.forGDPRUser(z9, z10);
    }

    @org.jetbrains.annotations.NotNull
    public static final com.appsflyer.AppsFlyerConsent forNonGDPRUser() {
        return Companion.forNonGDPRUser();
    }

    public final java.lang.Boolean component1() {
        return this.isUserSubjectToGDPR;
    }

    public final java.lang.Boolean component2() {
        return this.hasConsentForDataUsage;
    }

    public final java.lang.Boolean component3() {
        return this.hasConsentForAdsPersonalization;
    }

    public final java.lang.Boolean component4() {
        return this.hasConsentForAdStorage;
    }

    @org.jetbrains.annotations.NotNull
    public final com.appsflyer.AppsFlyerConsent copy(java.lang.Boolean bool, java.lang.Boolean bool2, java.lang.Boolean bool3, java.lang.Boolean bool4) {
        return new com.appsflyer.AppsFlyerConsent(bool, bool2, bool3, bool4);
    }

    public final boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.appsflyer.AppsFlyerConsent)) {
            return false;
        }
        com.appsflyer.AppsFlyerConsent appsFlyerConsent = (com.appsflyer.AppsFlyerConsent) obj;
        return kotlin.jvm.internal.Intrinsics.a(this.isUserSubjectToGDPR, appsFlyerConsent.isUserSubjectToGDPR) && kotlin.jvm.internal.Intrinsics.a(this.hasConsentForDataUsage, appsFlyerConsent.hasConsentForDataUsage) && kotlin.jvm.internal.Intrinsics.a(this.hasConsentForAdsPersonalization, appsFlyerConsent.hasConsentForAdsPersonalization) && kotlin.jvm.internal.Intrinsics.a(this.hasConsentForAdStorage, appsFlyerConsent.hasConsentForAdStorage);
    }

    public final java.lang.Boolean getHasConsentForAdStorage() {
        return this.hasConsentForAdStorage;
    }

    public final java.lang.Boolean getHasConsentForAdsPersonalization() {
        return this.hasConsentForAdsPersonalization;
    }

    public final java.lang.Boolean getHasConsentForDataUsage() {
        return this.hasConsentForDataUsage;
    }

    public final int hashCode() {
        java.lang.Boolean bool = this.isUserSubjectToGDPR;
        int hashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        java.lang.Boolean bool2 = this.hasConsentForDataUsage;
        int hashCode2 = (hashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        java.lang.Boolean bool3 = this.hasConsentForAdsPersonalization;
        int hashCode3 = (hashCode2 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        java.lang.Boolean bool4 = this.hasConsentForAdStorage;
        return hashCode3 + (bool4 != null ? bool4.hashCode() : 0);
    }

    public final java.lang.Boolean isUserSubjectToGDPR() {
        return this.isUserSubjectToGDPR;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String toString() {
        return "AppsFlyerConsent(isUserSubjectToGDPR=" + this.isUserSubjectToGDPR + ", hasConsentForDataUsage=" + this.hasConsentForDataUsage + ", hasConsentForAdsPersonalization=" + this.hasConsentForAdsPersonalization + ", hasConsentForAdStorage=" + this.hasConsentForAdStorage + ")";
    }

    public /* synthetic */ AppsFlyerConsent(java.lang.Boolean bool, java.lang.Boolean bool2, java.lang.Boolean bool3, java.lang.Boolean bool4, int i9, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? null : bool, (i9 & 2) != 0 ? null : bool2, (i9 & 4) != 0 ? null : bool3, (i9 & 8) != 0 ? null : bool4);
    }

    public AppsFlyerConsent() {
        this(null, null, null, null, 15, null);
    }

    public AppsFlyerConsent(java.lang.Boolean bool) {
        this(bool, null, null, null, 14, null);
    }

    public AppsFlyerConsent(java.lang.Boolean bool, java.lang.Boolean bool2) {
        this(bool, bool2, null, null, 12, null);
    }

    public AppsFlyerConsent(java.lang.Boolean bool, java.lang.Boolean bool2, java.lang.Boolean bool3) {
        this(bool, bool2, bool3, null, 8, null);
    }
}
