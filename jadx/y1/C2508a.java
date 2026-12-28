package y1;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata
/* renamed from: y1.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class C2508a {

    @SerializedName("game_min_age")
    private int gameMinAge;

    @SerializedName("gov_min_age")
    private int governmentMinAge;

    @SerializedName("guardian_bind_enabled")
    private boolean guardianBindEnable;

    @SerializedName("is_form_required")
    private boolean isRequired;

    @SerializedName("is_skippable")
    private boolean isSkippable;

    @SerializedName("verify_order")
    @NotNull
    private List<String> verifyOrder = CollectionsKt.k();

    @SerializedName("policy_region")
    @NotNull
    private String policyRegion = "";

    public final int a() {
        return this.gameMinAge;
    }

    public final int b() {
        return this.governmentMinAge;
    }

    public final boolean c() {
        return this.guardianBindEnable;
    }

    public final String d() {
        return this.policyRegion;
    }

    public final List e() {
        return this.verifyOrder;
    }

    public final boolean f() {
        return this.isRequired;
    }

    public final boolean g() {
        return this.isSkippable;
    }

    public final void h(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.policyRegion = str;
    }
}
