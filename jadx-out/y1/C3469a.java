package y1;

@kotlin.Metadata
/* renamed from: y1.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public class C3469a {

    @com.google.gson.annotations.SerializedName("game_min_age")
    private int gameMinAge;

    @com.google.gson.annotations.SerializedName("gov_min_age")
    private int governmentMinAge;

    @com.google.gson.annotations.SerializedName("guardian_bind_enabled")
    private boolean guardianBindEnable;

    @com.google.gson.annotations.SerializedName("is_form_required")
    private boolean isRequired;

    @com.google.gson.annotations.SerializedName("is_skippable")
    private boolean isSkippable;

    @com.google.gson.annotations.SerializedName("verify_order")
    @org.jetbrains.annotations.NotNull
    private java.util.List<java.lang.String> verifyOrder = kotlin.collections.CollectionsKt.k();

    @com.google.gson.annotations.SerializedName("policy_region")
    @org.jetbrains.annotations.NotNull
    private java.lang.String policyRegion = "";

    public final int a() {
        return this.gameMinAge;
    }

    public final int b() {
        return this.governmentMinAge;
    }

    public final boolean c() {
        return this.guardianBindEnable;
    }

    public final java.lang.String d() {
        return this.policyRegion;
    }

    public final java.util.List e() {
        return this.verifyOrder;
    }

    public final boolean f() {
        return this.isRequired;
    }

    public final boolean g() {
        return this.isSkippable;
    }

    public final void h(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.policyRegion = str;
    }
}
