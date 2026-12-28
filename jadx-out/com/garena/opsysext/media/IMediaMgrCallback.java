package com.garena.opsysext.media;

/* loaded from: /home/user/ff_apk/classes.dex */
public interface IMediaMgrCallback extends com.garena.opsysext.IOpSysExtCallback {
    void onDeleteImagesFromAlbumResult(long j9, java.lang.String str, boolean[] zArr);

    void onIsImageInAlbumResult(long j9, java.lang.String str, boolean z9, java.lang.String str2);

    void onLoadImageFromAlbumResult(long j9, java.lang.String str, java.lang.String str2, java.lang.String str3);

    void onLoadImageFromAlbumResult(long j9, java.lang.String str, byte[] bArr, java.lang.String str2);

    void onQueryImagesInAlbumResult(long j9, java.lang.String str, int i9, java.lang.String[] strArr, long[] jArr, long[] jArr2, long[] jArr3, java.lang.String[] strArr2, java.lang.String[] strArr3);

    void onSaveImageToAlbumResult(long j9, java.lang.String str, java.lang.String str2);
}
