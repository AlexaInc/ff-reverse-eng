package com.facebook.share.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.share.model.CameraEffectArguments;
import com.facebook.share.model.CameraEffectTextures;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class ShareCameraEffectContent extends ShareContent<ShareCameraEffectContent, Object> {

    /* renamed from: g, reason: collision with root package name */
    private String f11486g;

    /* renamed from: h, reason: collision with root package name */
    private CameraEffectArguments f11487h;

    /* renamed from: i, reason: collision with root package name */
    private CameraEffectTextures f11488i;

    /* renamed from: j, reason: collision with root package name */
    public static final b f11485j = new b(null);

    @NotNull
    public static final Parcelable.Creator<ShareCameraEffectContent> CREATOR = new a();

    public static final class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ShareCameraEffectContent createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ShareCameraEffectContent(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ShareCameraEffectContent[] newArray(int i5) {
            return new ShareCameraEffectContent[i5];
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareCameraEffectContent(Parcel parcel) {
        super(parcel);
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.f11486g = parcel.readString();
        this.f11487h = new CameraEffectArguments.a().c(parcel).a();
        this.f11488i = new CameraEffectTextures.a().c(parcel).a();
    }

    public final CameraEffectArguments r() {
        return this.f11487h;
    }

    public final String v() {
        return this.f11486g;
    }

    public final CameraEffectTextures w() {
        return this.f11488i;
    }

    @Override // com.facebook.share.model.ShareContent, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        Intrinsics.checkNotNullParameter(parcel, "out");
        super.writeToParcel(parcel, i5);
        parcel.writeString(this.f11486g);
        parcel.writeParcelable(this.f11487h, 0);
        parcel.writeParcelable(this.f11488i, 0);
    }
}
