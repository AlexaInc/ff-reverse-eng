package C1;

import com.beetalk.sdk.sns.networking.model.SocialMediaProfileResponse;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class a {

    @SerializedName("available_platforms")
    @NotNull
    private List<Integer> platforms = CollectionsKt.k();

    @SerializedName("profiles")
    @NotNull
    private List<SocialMediaProfileResponse> profiles = CollectionsKt.k();

    public final List a() {
        return this.platforms;
    }

    public final List b() {
        return this.profiles;
    }
}
