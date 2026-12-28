package com.twitter.sdk.android.core.services;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public interface MediaServiceV2 {
    @N8.o("/2/media/upload/{id}/append")
    @N8.l
    @org.jetbrains.annotations.NotNull
    L8.InterfaceC0500b<kotlin.Unit> appendMedia(@N8.s("id") @org.jetbrains.annotations.NotNull java.lang.String str, @N8.q("media") @org.jetbrains.annotations.NotNull Z7.C c9, @N8.q("segment_index") @org.jetbrains.annotations.NotNull Z7.C c10);

    @N8.f("/2/media/upload")
    @org.jetbrains.annotations.NotNull
    L8.InterfaceC0500b<java.lang.Object> checkMediaStatus(@N8.t("command") @org.jetbrains.annotations.NotNull java.lang.String str, @N8.t("media_id") @org.jetbrains.annotations.NotNull java.lang.String str2);

    @N8.o("/2/media/upload/{id}/finalize")
    @org.jetbrains.annotations.NotNull
    L8.InterfaceC0500b<java.lang.Object> finalizeMedia(@N8.s("id") @org.jetbrains.annotations.NotNull java.lang.String str);

    @N8.o("/2/media/upload/initialize")
    @org.jetbrains.annotations.NotNull
    L8.InterfaceC0500b<java.lang.Object> initMedia(@N8.a @org.jetbrains.annotations.NotNull F6.a aVar);

    @N8.o("/2/tweets")
    @org.jetbrains.annotations.NotNull
    L8.InterfaceC0500b<java.lang.Object> postTweet(@N8.a @org.jetbrains.annotations.NotNull com.twitter.sdk.android.core.models.TweetContent tweetContent);
}
