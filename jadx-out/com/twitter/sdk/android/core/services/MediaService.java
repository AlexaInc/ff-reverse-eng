package com.twitter.sdk.android.core.services;

/* loaded from: /home/user/ff_apk/classes3.dex */
public interface MediaService {
    @N8.o("https://upload.twitter.com/1.1/media/upload.json")
    @N8.l
    L8.InterfaceC0500b<java.lang.Void> append(@N8.q("command") Z7.C c9, @N8.q("media_id") Z7.C c10, @N8.q("media") Z7.C c11, @N8.q("media_data") Z7.C c12, @N8.q("segment_index") Z7.C c13);

    @N8.f("https://upload.twitter.com/1.1/media/upload.json")
    L8.InterfaceC0500b<com.twitter.sdk.android.core.models.Media> checkStatus(@N8.t("command") java.lang.String str, @N8.t("media_id") long j9);

    @N8.o("https://upload.twitter.com/1.1/media/upload.json")
    @N8.e
    L8.InterfaceC0500b<com.twitter.sdk.android.core.models.Media> finalize(@N8.c("command") java.lang.String str, @N8.c("media_id") long j9);

    @N8.o("https://upload.twitter.com/1.1/media/upload.json")
    @N8.e
    L8.InterfaceC0500b<com.twitter.sdk.android.core.models.Media> init(@N8.c("command") java.lang.String str, @N8.c("media_type") java.lang.String str2, @N8.c("total_bytes") long j9, @N8.c("media_category") java.lang.String str3, @N8.c("additional_owners") Z7.C c9);

    @N8.o("https://upload.twitter.com/1.1/media/upload.json")
    @N8.l
    L8.InterfaceC0500b<com.twitter.sdk.android.core.models.Media> upload(@N8.q("media") Z7.C c9, @N8.q("media_data") Z7.C c10, @N8.q("additional_owners") Z7.C c11);
}
