package C1;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class a {

    @com.google.gson.annotations.SerializedName("available_platforms")
    @org.jetbrains.annotations.NotNull
    private java.util.List<java.lang.Integer> platforms = kotlin.collections.CollectionsKt.k();

    @com.google.gson.annotations.SerializedName("profiles")
    @org.jetbrains.annotations.NotNull
    private java.util.List<com.beetalk.sdk.sns.networking.model.SocialMediaProfileResponse> profiles = kotlin.collections.CollectionsKt.k();

    public final java.util.List a() {
        return this.platforms;
    }

    public final java.util.List b() {
        return this.profiles;
    }
}
