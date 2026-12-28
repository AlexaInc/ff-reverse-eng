package com.facebook.share.model;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.share.model.ShareMedia;
import com.facebook.share.model.ShareMedia.a;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class ShareMedia<M extends ShareMedia<M, B>, B extends a> implements ShareModel {

    /* renamed from: a, reason: collision with root package name */
    private final Bundle f11507a;

    public static abstract class a {

        /* renamed from: b, reason: collision with root package name */
        public static final C0174a f11508b = new C0174a(null);

        /* renamed from: a, reason: collision with root package name */
        private Bundle f11509a = new Bundle();

        /* renamed from: com.facebook.share.model.ShareMedia$a$a, reason: collision with other inner class name */
        public static final class C0174a {
            public /* synthetic */ C0174a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final List a(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                Parcelable[] readParcelableArray = parcel.readParcelableArray(ShareMedia.class.getClassLoader());
                if (readParcelableArray == null) {
                    return CollectionsKt.k();
                }
                ArrayList arrayList = new ArrayList();
                for (Parcelable parcelable : readParcelableArray) {
                    if (parcelable instanceof ShareMedia) {
                        arrayList.add(parcelable);
                    }
                }
                return arrayList;
            }

            private C0174a() {
            }
        }

        public final Bundle a() {
            return this.f11509a;
        }

        public a b(ShareMedia shareMedia) {
            if (shareMedia != null) {
                return c(shareMedia.f11507a);
            }
            Intrinsics.d(this, "null cannot be cast to non-null type B of com.facebook.share.model.ShareMedia.Builder");
            return this;
        }

        public final a c(Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "parameters");
            this.f11509a.putAll(bundle);
            Intrinsics.d(this, "null cannot be cast to non-null type B of com.facebook.share.model.ShareMedia.Builder");
            return this;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public static final b f11510a = new b("PHOTO", 0);

        /* renamed from: b, reason: collision with root package name */
        public static final b f11511b = new b("VIDEO", 1);

        /* renamed from: c, reason: collision with root package name */
        private static final /* synthetic */ b[] f11512c;

        /* renamed from: d, reason: collision with root package name */
        private static final /* synthetic */ y7.a f11513d;

        static {
            b[] a5 = a();
            f11512c = a5;
            f11513d = y7.b.a(a5);
        }

        private b(String str, int i5) {
        }

        private static final /* synthetic */ b[] a() {
            return new b[]{f11510a, f11511b};
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) f11512c.clone();
        }
    }

    protected ShareMedia(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "builder");
        this.f11507a = new Bundle(aVar.a());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public abstract b l();

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        Intrinsics.checkNotNullParameter(parcel, "dest");
        parcel.writeBundle(this.f11507a);
    }

    public ShareMedia(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        Bundle readBundle = parcel.readBundle(getClass().getClassLoader());
        this.f11507a = readBundle == null ? new Bundle() : readBundle;
    }
}
