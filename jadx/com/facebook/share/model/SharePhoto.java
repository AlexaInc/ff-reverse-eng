package com.facebook.share.model;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.share.model.ShareMedia;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class SharePhoto extends ShareMedia<SharePhoto, a> {

    /* renamed from: b, reason: collision with root package name */
    private final Bitmap f11529b;

    /* renamed from: c, reason: collision with root package name */
    private final Uri f11530c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f11531d;

    /* renamed from: e, reason: collision with root package name */
    private final String f11532e;

    /* renamed from: f, reason: collision with root package name */
    private final ShareMedia.b f11533f;

    /* renamed from: g, reason: collision with root package name */
    public static final c f11528g = new c(null);

    @NotNull
    public static final Parcelable.Creator<SharePhoto> CREATOR = new b();

    public static final class a extends ShareMedia.a {

        /* renamed from: g, reason: collision with root package name */
        public static final C0175a f11534g = new C0175a(null);

        /* renamed from: c, reason: collision with root package name */
        private Bitmap f11535c;

        /* renamed from: d, reason: collision with root package name */
        private Uri f11536d;

        /* renamed from: e, reason: collision with root package name */
        private boolean f11537e;

        /* renamed from: f, reason: collision with root package name */
        private String f11538f;

        /* renamed from: com.facebook.share.model.SharePhoto$a$a, reason: collision with other inner class name */
        public static final class C0175a {
            public /* synthetic */ C0175a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final List a(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                List a5 = ShareMedia.a.f11508b.a(parcel);
                ArrayList arrayList = new ArrayList();
                for (Object obj : a5) {
                    if (obj instanceof SharePhoto) {
                        arrayList.add(obj);
                    }
                }
                return arrayList;
            }

            public final void b(Parcel parcel, int i5, List list) {
                Intrinsics.checkNotNullParameter(parcel, "out");
                Intrinsics.checkNotNullParameter(list, "photos");
                parcel.writeParcelableArray((SharePhoto[]) list.toArray(new SharePhoto[0]), i5);
            }

            private C0175a() {
            }
        }

        public SharePhoto d() {
            return new SharePhoto(this, null);
        }

        public final Bitmap e() {
            return this.f11535c;
        }

        public final String f() {
            return this.f11538f;
        }

        public final Uri g() {
            return this.f11536d;
        }

        public final boolean h() {
            return this.f11537e;
        }

        public a i(SharePhoto sharePhoto) {
            return sharePhoto == null ? this : ((a) super.b(sharePhoto)).k(sharePhoto.m()).m(sharePhoto.o()).n(sharePhoto.p()).l(sharePhoto.n());
        }

        public final a j(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return i((SharePhoto) parcel.readParcelable(SharePhoto.class.getClassLoader()));
        }

        public final a k(Bitmap bitmap) {
            this.f11535c = bitmap;
            return this;
        }

        public final a l(String str) {
            this.f11538f = str;
            return this;
        }

        public final a m(Uri uri) {
            this.f11536d = uri;
            return this;
        }

        public final a n(boolean z5) {
            this.f11537e = z5;
            return this;
        }
    }

    public static final class b implements Parcelable.Creator {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SharePhoto createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "source");
            return new SharePhoto(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SharePhoto[] newArray(int i5) {
            return new SharePhoto[i5];
        }
    }

    public static final class c {
        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private c() {
        }
    }

    public /* synthetic */ SharePhoto(a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar);
    }

    @Override // com.facebook.share.model.ShareMedia, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.facebook.share.model.ShareMedia
    public ShareMedia.b l() {
        return this.f11533f;
    }

    public final Bitmap m() {
        return this.f11529b;
    }

    public final String n() {
        return this.f11532e;
    }

    public final Uri o() {
        return this.f11530c;
    }

    public final boolean p() {
        return this.f11531d;
    }

    @Override // com.facebook.share.model.ShareMedia, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        Intrinsics.checkNotNullParameter(parcel, "out");
        super.writeToParcel(parcel, i5);
        parcel.writeParcelable(this.f11529b, 0);
        parcel.writeParcelable(this.f11530c, 0);
        parcel.writeByte(this.f11531d ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f11532e);
    }

    private SharePhoto(a aVar) {
        super(aVar);
        this.f11533f = ShareMedia.b.f11510a;
        this.f11529b = aVar.e();
        this.f11530c = aVar.g();
        this.f11531d = aVar.h();
        this.f11532e = aVar.f();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharePhoto(Parcel parcel) {
        super(parcel);
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.f11533f = ShareMedia.b.f11510a;
        this.f11529b = (Bitmap) parcel.readParcelable(Bitmap.class.getClassLoader());
        this.f11530c = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
        this.f11531d = parcel.readByte() != 0;
        this.f11532e = parcel.readString();
    }
}
