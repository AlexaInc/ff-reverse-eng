package y1;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata
/* renamed from: y1.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C2510c {

    @SerializedName("has_bound_guardian")
    private boolean hasBoundGuardian;

    @SerializedName("has_user_identified")
    private boolean hasIdentified;

    @SerializedName("has_user_skipped")
    private boolean hasSkipped;

    @SerializedName("is_guardian")
    private boolean isGuardian;

    @SerializedName("verify_source")
    private int verifySource;

    @SerializedName("name")
    @NotNull
    private String name = "";

    @SerializedName("mobile")
    @NotNull
    private String mobile = "";

    @SerializedName("dob")
    @NotNull
    private String dateOfBirth = "";

    @SerializedName("prefill_mobile")
    @NotNull
    private String prefillMobile = "";

    @SerializedName("platform")
    private int platform = -1;

    @SerializedName("verification_status")
    @NotNull
    private String verificationStatus = "";

    @SerializedName("age_group")
    @NotNull
    private String ageGroup = "";

    public final String a() {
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

    public final String e() {
        return this.verificationStatus;
    }

    public final int f() {
        return this.verifySource;
    }

    public final void g(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.ageGroup = str;
    }

    public final void h(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.verificationStatus = str;
    }
}
