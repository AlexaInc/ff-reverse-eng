package com.garena.opsysext.media;

import com.garena.opsysext.IOpSysExtCallback;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public interface IMediaMgrCallback extends IOpSysExtCallback {
    void onDeleteImagesFromAlbumResult(long j5, String str, boolean[] zArr);

    void onIsImageInAlbumResult(long j5, String str, boolean z5, String str2);

    void onLoadImageFromAlbumResult(long j5, String str, String str2, String str3);

    void onLoadImageFromAlbumResult(long j5, String str, byte[] bArr, String str2);

    void onQueryImagesInAlbumResult(long j5, String str, int i5, String[] strArr, long[] jArr, long[] jArr2, long[] jArr3, String[] strArr2, String[] strArr3);

    void onSaveImageToAlbumResult(long j5, String str, String str2);
}
