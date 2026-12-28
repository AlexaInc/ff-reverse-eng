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
public final class VKVideoAttachments extends VKMediaAttachments {

    @NotNull
    public static final Parcelable.Creator<VKVideoAttachments> CREATOR = new a();

    /* renamed from: b, reason: collision with root package name */
    private final Uri[] f10593b;

    @Metadata
    public static final class a implements Parcelable.Creator<VKVideoAttachments> {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final VKVideoAttachments createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int readInt = parcel.readInt();
            Uri[] uriArr = new Uri[readInt];
            for (int i5 = 0; i5 != readInt; i5++) {
                uriArr[i5] = parcel.readParcelable(VKVideoAttachments.class.getClassLoader());
            }
            return new VKVideoAttachments(uriArr);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final VKVideoAttachments[] newArray(int i5) {
            return new VKVideoAttachments[i5];
        }
    }

    @Metadata
    private static final class b implements o {
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public e a(JSONObject jSONObject) {
            Intrinsics.checkNotNullParameter(jSONObject, "responseJson");
            try {
                return new e(jSONObject.getLong("video_id"), jSONObject.getLong("owner_id"));
            } catch (JSONException e5) {
                throw new h(e5);
            }
        }
    }

    @Metadata
    private static final class c implements o {
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public d a(JSONObject jSONObject) {
            Intrinsics.checkNotNullParameter(jSONObject, "responseJson");
            try {
                String string = jSONObject.getJSONObject("response").getString("upload_url");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return new d(string);
            } catch (JSONException e5) {
                throw new h(e5);
            }
        }
    }

    @Metadata
    private static final class d {

        /* renamed from: a, reason: collision with root package name */
        private final String f10594a;

        public d(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "uploadUrl");
            this.f10594a = str;
        }

        public final String a() {
            return this.f10594a;
        }
    }

    @Metadata
    private static final class e {

        /* renamed from: a, reason: collision with root package name */
        private final long f10595a;

        /* renamed from: b, reason: collision with root package name */
        private final long f10596b;

        /* renamed from: c, reason: collision with root package name */
        private final String f10597c;

        public e(long j5, long j6) {
            this.f10595a = j5;
            this.f10596b = j6;
            this.f10597c = "video" + j6 + "_" + j5;
        }

        public final String a() {
            return this.f10597c;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VKVideoAttachments(@NotNull Uri... uriArr) {
        super(null);
        Intrinsics.checkNotNullParameter(uriArr, "videoUris");
        this.f10593b = uriArr;
    }

    private final d l(p pVar) {
        return (d) pVar.f(new x.a().v("video.save").z(pVar.h().u()).e(), new c());
    }

    private final String m(Uri uri, d dVar, p pVar) {
        return ((e) pVar.e(new v.a().k(dVar.a()).a("video_file", uri, "video.mp4").j(TimeUnit.MINUTES.toMillis(5L)).i(3).b(), (q) null, new b())).a();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.beetalk.sdk.plugin.impl.vk.share.api.VKMediaAttachments
    public List i(p pVar) {
        Intrinsics.checkNotNullParameter(pVar, "manager");
        Uri[] uriArr = this.f10593b;
        ArrayList arrayList = new ArrayList(uriArr.length);
        for (Uri uri : uriArr) {
            arrayList.add(m(uri, l(pVar), pVar));
        }
        return arrayList;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        Intrinsics.checkNotNullParameter(parcel, "out");
        Uri[] uriArr = this.f10593b;
        int length = uriArr.length;
        parcel.writeInt(length);
        for (int i6 = 0; i6 != length; i6++) {
            parcel.writeParcelable(uriArr[i6], i5);
        }
    }
}
