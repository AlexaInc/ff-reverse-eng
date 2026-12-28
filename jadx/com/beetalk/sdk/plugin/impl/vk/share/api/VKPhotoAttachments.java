package com.beetalk.sdk.plugin.impl.vk.share.api;

import H6.o;
import H6.p;
import H6.q;
import H6.v;
import H6.x;
import K6.h;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class VKPhotoAttachments extends VKMediaAttachments {

    @NotNull
    public static final Parcelable.Creator<VKPhotoAttachments> CREATOR = new a();

    /* renamed from: b, reason: collision with root package name */
    private final Uri[] f10585b;

    @Metadata
    public static final class a implements Parcelable.Creator<VKPhotoAttachments> {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final VKPhotoAttachments createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int readInt = parcel.readInt();
            Uri[] uriArr = new Uri[readInt];
            for (int i5 = 0; i5 != readInt; i5++) {
                uriArr[i5] = parcel.readParcelable(VKPhotoAttachments.class.getClassLoader());
            }
            return new VKPhotoAttachments(uriArr);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final VKPhotoAttachments[] newArray(int i5) {
            return new VKPhotoAttachments[i5];
        }
    }

    @Metadata
    private static final class b implements o {
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public e a(JSONObject jSONObject) {
            Intrinsics.checkNotNullParameter(jSONObject, "responseJson");
            try {
                String optString = jSONObject.optString("root_response");
                Intrinsics.c(optString);
                if (optString.length() > 0) {
                    jSONObject = new JSONObject(optString);
                }
                int i5 = jSONObject.getInt("server");
                String string = jSONObject.getString("photo");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String string2 = jSONObject.getString("hash");
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                return new e(i5, string, string2);
            } catch (JSONException e5) {
                throw new h(e5);
            }
        }
    }

    @Metadata
    private static final class c implements o {
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public f a(JSONObject jSONObject) {
            Intrinsics.checkNotNullParameter(jSONObject, "responseJson");
            try {
                JSONObject jSONObject2 = jSONObject.getJSONArray("response").getJSONObject(0);
                return new f(jSONObject2.getInt("id"), jSONObject2.getInt("owner_id"));
            } catch (JSONException e5) {
                throw new h(e5);
            }
        }
    }

    @Metadata
    private static final class d implements o {
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public g a(JSONObject jSONObject) {
            Intrinsics.checkNotNullParameter(jSONObject, "responseJson");
            try {
                String string = jSONObject.getJSONObject("response").getString("upload_url");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return new g(string);
            } catch (JSONException e5) {
                throw new h(e5);
            }
        }
    }

    @Metadata
    private static final class e {

        /* renamed from: a, reason: collision with root package name */
        private final int f10586a;

        /* renamed from: b, reason: collision with root package name */
        private final String f10587b;

        /* renamed from: c, reason: collision with root package name */
        private final String f10588c;

        public e(int i5, @NotNull String str, @NotNull String str2) {
            Intrinsics.checkNotNullParameter(str, "photo");
            Intrinsics.checkNotNullParameter(str2, "hash");
            this.f10586a = i5;
            this.f10587b = str;
            this.f10588c = str2;
        }

        public final String a() {
            return this.f10588c;
        }

        public final String b() {
            return this.f10587b;
        }

        public final int c() {
            return this.f10586a;
        }
    }

    @Metadata
    private static final class f {

        /* renamed from: a, reason: collision with root package name */
        private final int f10589a;

        /* renamed from: b, reason: collision with root package name */
        private final int f10590b;

        /* renamed from: c, reason: collision with root package name */
        private final String f10591c;

        public f(int i5, int i6) {
            this.f10589a = i5;
            this.f10590b = i6;
            this.f10591c = "photo" + i6 + "_" + i5;
        }

        public final String a() {
            return this.f10591c;
        }
    }

    @Metadata
    private static final class g {

        /* renamed from: a, reason: collision with root package name */
        private final String f10592a;

        public g(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "uploadUrl");
            this.f10592a = str;
        }

        public final String a() {
            return this.f10592a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VKPhotoAttachments(@NotNull Uri[] uriArr) {
        super(null);
        Intrinsics.checkNotNullParameter(uriArr, "images");
        this.f10585b = uriArr;
    }

    private final g l(p pVar) {
        return (g) pVar.f(new x.a().v("photos.getWallUploadServer").z(pVar.h().u()).e(), new d());
    }

    private final String m(Uri uri, g gVar, p pVar) {
        e eVar = (e) pVar.e(new v.a().k(gVar.a()).a("photo", uri, "image.jpg").j(TimeUnit.MINUTES.toMillis(5L)).i(3).b(), (q) null, new b());
        return ((f) pVar.f(new x.a().v("photos.saveWallPhoto").b("server", Integer.valueOf(eVar.c())).c("photo", eVar.b()).c("hash", eVar.a()).z(pVar.h().u()).e(), new c())).a();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.beetalk.sdk.plugin.impl.vk.share.api.VKMediaAttachments
    public List i(p pVar) {
        Intrinsics.checkNotNullParameter(pVar, "manager");
        g l5 = l(pVar);
        Uri[] uriArr = this.f10585b;
        ArrayList arrayList = new ArrayList(uriArr.length);
        for (Uri uri : uriArr) {
            arrayList.add(m(uri, l5, pVar));
        }
        return arrayList;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        Intrinsics.checkNotNullParameter(parcel, "out");
        Uri[] uriArr = this.f10585b;
        int length = uriArr.length;
        parcel.writeInt(length);
        for (int i6 = 0; i6 != length; i6++) {
            parcel.writeParcelable(uriArr[i6], i5);
        }
    }
}
