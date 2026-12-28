package com.facebook.share.model;

import android.net.Uri;
import android.os.Parcel;
import com.facebook.share.model.ShareContent;
import com.facebook.share.model.ShareContent.a;
import com.facebook.share.model.ShareHashtag;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class ShareContent<M extends ShareContent<M, B>, B extends a> implements ShareModel {

    /* renamed from: a, reason: collision with root package name */
    private final Uri f11489a;

    /* renamed from: b, reason: collision with root package name */
    private final List f11490b;

    /* renamed from: c, reason: collision with root package name */
    private final String f11491c;

    /* renamed from: d, reason: collision with root package name */
    private final String f11492d;

    /* renamed from: e, reason: collision with root package name */
    private final String f11493e;

    /* renamed from: f, reason: collision with root package name */
    private final ShareHashtag f11494f;

    public static abstract class a {

        /* renamed from: a, reason: collision with root package name */
        private Uri f11495a;

        /* renamed from: b, reason: collision with root package name */
        private List f11496b;

        /* renamed from: c, reason: collision with root package name */
        private String f11497c;

        /* renamed from: d, reason: collision with root package name */
        private String f11498d;

        /* renamed from: e, reason: collision with root package name */
        private String f11499e;

        /* renamed from: f, reason: collision with root package name */
        private ShareHashtag f11500f;

        public final Uri a() {
            return this.f11495a;
        }

        public final ShareHashtag b() {
            return this.f11500f;
        }

        public final String c() {
            return this.f11498d;
        }

        public final List d() {
            return this.f11496b;
        }

        public final String e() {
            return this.f11497c;
        }

        public final String f() {
            return this.f11499e;
        }

        public a g(ShareContent shareContent) {
            if (shareContent != null) {
                return h(shareContent.i()).j(shareContent.m()).k(shareContent.n()).i(shareContent.l()).l(shareContent.o()).m(shareContent.p());
            }
            Intrinsics.d(this, "null cannot be cast to non-null type B of com.facebook.share.model.ShareContent.Builder");
            return this;
        }

        public final a h(Uri uri) {
            this.f11495a = uri;
            Intrinsics.d(this, "null cannot be cast to non-null type B of com.facebook.share.model.ShareContent.Builder");
            return this;
        }

        public final a i(String str) {
            this.f11498d = str;
            Intrinsics.d(this, "null cannot be cast to non-null type B of com.facebook.share.model.ShareContent.Builder");
            return this;
        }

        public final a j(List list) {
            this.f11496b = list == null ? null : DesugarCollections.unmodifiableList(list);
            Intrinsics.d(this, "null cannot be cast to non-null type B of com.facebook.share.model.ShareContent.Builder");
            return this;
        }

        public final a k(String str) {
            this.f11497c = str;
            Intrinsics.d(this, "null cannot be cast to non-null type B of com.facebook.share.model.ShareContent.Builder");
            return this;
        }

        public final a l(String str) {
            this.f11499e = str;
            Intrinsics.d(this, "null cannot be cast to non-null type B of com.facebook.share.model.ShareContent.Builder");
            return this;
        }

        public final a m(ShareHashtag shareHashtag) {
            this.f11500f = shareHashtag;
            Intrinsics.d(this, "null cannot be cast to non-null type B of com.facebook.share.model.ShareContent.Builder");
            return this;
        }
    }

    protected ShareContent(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "builder");
        this.f11489a = aVar.a();
        this.f11490b = aVar.d();
        this.f11491c = aVar.e();
        this.f11492d = aVar.c();
        this.f11493e = aVar.f();
        this.f11494f = aVar.b();
    }

    private final List q(Parcel parcel) {
        ArrayList arrayList = new ArrayList();
        parcel.readStringList(arrayList);
        if (arrayList.isEmpty()) {
            return null;
        }
        return DesugarCollections.unmodifiableList(arrayList);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final Uri i() {
        return this.f11489a;
    }

    public final String l() {
        return this.f11492d;
    }

    public final List m() {
        return this.f11490b;
    }

    public final String n() {
        return this.f11491c;
    }

    public final String o() {
        return this.f11493e;
    }

    public final ShareHashtag p() {
        return this.f11494f;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        Intrinsics.checkNotNullParameter(parcel, "out");
        parcel.writeParcelable(this.f11489a, 0);
        parcel.writeStringList(this.f11490b);
        parcel.writeString(this.f11491c);
        parcel.writeString(this.f11492d);
        parcel.writeString(this.f11493e);
        parcel.writeParcelable(this.f11494f, 0);
    }

    protected ShareContent(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.f11489a = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
        this.f11490b = q(parcel);
        this.f11491c = parcel.readString();
        this.f11492d = parcel.readString();
        this.f11493e = parcel.readString();
        this.f11494f = new ShareHashtag.a().d(parcel).a();
    }
}
