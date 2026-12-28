package com.facebook.share.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.share.model.ShareContent;
import com.facebook.share.model.SharePhoto;
import com.facebook.share.model.ShareVideo;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class ShareVideoContent extends ShareContent<ShareVideoContent, a> implements ShareModel {

    /* renamed from: g, reason: collision with root package name */
    private final String f11552g;

    /* renamed from: h, reason: collision with root package name */
    private final String f11553h;

    /* renamed from: i, reason: collision with root package name */
    private final SharePhoto f11554i;

    /* renamed from: j, reason: collision with root package name */
    private final ShareVideo f11555j;

    /* renamed from: k, reason: collision with root package name */
    public static final c f11551k = new c(null);

    @NotNull
    public static final Parcelable.Creator<ShareVideoContent> CREATOR = new b();

    public static final class a extends ShareContent.a {

        /* renamed from: g, reason: collision with root package name */
        private String f11556g;

        /* renamed from: h, reason: collision with root package name */
        private String f11557h;

        /* renamed from: i, reason: collision with root package name */
        private SharePhoto f11558i;

        /* renamed from: j, reason: collision with root package name */
        private ShareVideo f11559j;

        public ShareVideoContent n() {
            return new ShareVideoContent(this, null);
        }

        public final String o() {
            return this.f11556g;
        }

        public final String p() {
            return this.f11557h;
        }

        public final SharePhoto q() {
            return this.f11558i;
        }

        public final ShareVideo r() {
            return this.f11559j;
        }

        public final a s(ShareVideo shareVideo) {
            if (shareVideo == null) {
                return this;
            }
            this.f11559j = new ShareVideo.a().f(shareVideo).d();
            return this;
        }
    }

    public static final class b implements Parcelable.Creator {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ShareVideoContent createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ShareVideoContent(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ShareVideoContent[] newArray(int i5) {
            return new ShareVideoContent[i5];
        }
    }

    public static final class c {
        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private c() {
        }
    }

    public /* synthetic */ ShareVideoContent(a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar);
    }

    @Override // com.facebook.share.model.ShareContent, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final String r() {
        return this.f11552g;
    }

    public final String v() {
        return this.f11553h;
    }

    public final SharePhoto w() {
        return this.f11554i;
    }

    @Override // com.facebook.share.model.ShareContent, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        Intrinsics.checkNotNullParameter(parcel, "out");
        super.writeToParcel(parcel, i5);
        parcel.writeString(this.f11552g);
        parcel.writeString(this.f11553h);
        parcel.writeParcelable(this.f11554i, 0);
        parcel.writeParcelable(this.f11555j, 0);
    }

    public final ShareVideo y() {
        return this.f11555j;
    }

    private ShareVideoContent(a aVar) {
        super(aVar);
        this.f11552g = aVar.o();
        this.f11553h = aVar.p();
        this.f11554i = aVar.q();
        this.f11555j = aVar.r();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareVideoContent(Parcel parcel) {
        super(parcel);
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.f11552g = parcel.readString();
        this.f11553h = parcel.readString();
        SharePhoto.a j5 = new SharePhoto.a().j(parcel);
        this.f11554i = (j5.g() == null && j5.e() == null) ? null : j5.d();
        this.f11555j = new ShareVideo.a().g(parcel).d();
    }
}
