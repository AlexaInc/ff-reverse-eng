package y1;

@kotlin.Metadata
/* renamed from: y1.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C3471c {

    @com.google.gson.annotations.SerializedName("has_bound_guardian")
    private boolean hasBoundGuardian;

    @com.google.gson.annotations.SerializedName("has_user_identified")
    private boolean hasIdentified;

    @com.google.gson.annotations.SerializedName("has_user_skipped")
    private boolean hasSkipped;

    @com.google.gson.annotations.SerializedName("is_guardian")
    private boolean isGuardian;

    @com.google.gson.annotations.SerializedName("verify_source")
    private int verifySource;

    @com.google.gson.annotations.SerializedName("name")
    @org.jetbrains.annotations.NotNull
    private java.lang.String name = "";

    @com.google.gson.annotations.SerializedName("mobile")
    @org.jetbrains.annotations.NotNull
    private java.lang.String mobile = "";

    @com.google.gson.annotations.SerializedName("dob")
    @org.jetbrains.annotations.NotNull
    private java.lang.String dateOfBirth = "";

    @com.google.gson.annotations.SerializedName("prefill_mobile")
    @org.jetbrains.annotations.NotNull
    private java.lang.String prefillMobile = "";

    @com.google.gson.annotations.SerializedName("platform")
    private int platform = -1;

    @com.google.gson.annotations.SerializedName("verification_status")
    @org.jetbrains.annotations.NotNull
    private java.lang.String verificationStatus = "";

    @com.google.gson.annotations.SerializedName("age_group")
    @org.jetbrains.annotations.NotNull
    private java.lang.String ageGroup = "";

    public final java.lang.String a() {
        return this.ageGroup;
    }

    public final boolean b() {
        return this.hasBoundGuardian;
    }

    public final boolean c() {
        return this.hasIdentified;
    }

    public final boolean d() {
        return this.hasSkipped;
    }

    public final java.lang.String e() {
        return this.verificationStatus;
    }

    public final int f() {
        return this.verifySource;
    }

    public final void g(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.ageGroup = str;
    }

    public final void h(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.verificationStatus = str;
    }
}
