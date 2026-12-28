package com.beetalk.sdk.vk;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.beetalk.sdk.plugin.impl.vk.share.api.VKPhotoAttachments;
import com.beetalk.sdk.vk.VkShareDialogParam;
import com.garena.android.share.model.ShareImageContent;
import com.vk.id.vksdksupport.WithVKIDTokenKt;
import g2.o;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class VkShareDialogParam implements Parcelable {

    /* renamed from: a, reason: collision with root package name */
    private final String f10880a;

    /* renamed from: b, reason: collision with root package name */
    private final String f10881b;

    /* renamed from: c, reason: collision with root package name */
    private final Uri f10882c;

    /* renamed from: d, reason: collision with root package name */
    private final Uri f10883d;

    /* renamed from: e, reason: collision with root package name */
    public static final a f10879e = new a(null);

    @NotNull
    public static final Parcelable.Creator<VkShareDialogParam> CREATOR = new b();

    @Metadata
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final VkShareDialogParam c(e eVar, o oVar, o oVar2) {
            Intrinsics.checkNotNullParameter(eVar, "$item");
            Intrinsics.checkNotNullParameter(oVar2, "it");
            String str = eVar.f10900a;
            Intrinsics.checkNotNullExpressionValue(str, "message");
            return new VkShareDialogParam(str, eVar.f10901b, oVar != null ? (Uri) oVar.r() : null, null);
        }

        public final o b(final e eVar) {
            Intrinsics.checkNotNullParameter(eVar, "item");
            ShareImageContent shareImageContent = eVar.f10902c;
            final o d5 = shareImageContent != null ? H2.b.d(shareImageContent, "vk_share_image") : null;
            return o.f18891j.t(CollectionsKt.o(d5)).v(new g2.f() { // from class: com.beetalk.sdk.vk.j
                @Override // g2.f
                public final Object a(o oVar) {
                    VkShareDialogParam c5;
                    c5 = VkShareDialogParam.a.c(e.this, d5, oVar);
                    return c5;
                }
            });
        }

        private a() {
        }
    }

    @Metadata
    public static final class b implements Parcelable.Creator<VkShareDialogParam> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final VkShareDialogParam createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new VkShareDialogParam(parcel.readString(), parcel.readString(), (Uri) parcel.readParcelable(VkShareDialogParam.class.getClassLoader()), (Uri) parcel.readParcelable(VkShareDialogParam.class.getClassLoader()));
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final VkShareDialogParam[] newArray(int i5) {
            return new VkShareDialogParam[i5];
        }
    }

    public VkShareDialogParam(@NotNull String str, String str2, Uri uri, Uri uri2) {
        Intrinsics.checkNotNullParameter(str, "text");
        this.f10880a = str;
        this.f10881b = str2;
        this.f10882c = uri;
        this.f10883d = uri2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer p(VkShareDialogParam vkShareDialogParam) {
        Intrinsics.checkNotNullParameter(vkShareDialogParam, "this$0");
        Uri uri = vkShareDialogParam.f10882c;
        return (Integer) H6.i.j(WithVKIDTokenKt.withVKIDToken$default(new com.beetalk.sdk.plugin.impl.vk.share.api.b(vkShareDialogParam.f10880a, uri != null ? new VKPhotoAttachments(new Uri[]{uri}) : null, vkShareDialogParam.f10881b, 0, false, false, 56, null), (Function0) null, 1, (Object) null));
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VkShareDialogParam)) {
            return false;
        }
        VkShareDialogParam vkShareDialogParam = (VkShareDialogParam) obj;
        return Intrinsics.a(this.f10880a, vkShareDialogParam.f10880a) && Intrinsics.a(this.f10881b, vkShareDialogParam.f10881b) && Intrinsics.a(this.f10882c, vkShareDialogParam.f10882c) && Intrinsics.a(this.f10883d, vkShareDialogParam.f10883d);
    }

    public int hashCode() {
        int hashCode = this.f10880a.hashCode() * 31;
        String str = this.f10881b;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        Uri uri = this.f10882c;
        int hashCode3 = (hashCode2 + (uri == null ? 0 : uri.hashCode())) * 31;
        Uri uri2 = this.f10883d;
        return hashCode3 + (uri2 != null ? uri2.hashCode() : 0);
    }

    public final Uri l() {
        return this.f10882c;
    }

    public final String m() {
        return this.f10881b;
    }

    public final String n() {
        return this.f10880a;
    }

    public final o o() {
        return o.f18891j.j(new Callable() { // from class: com.beetalk.sdk.vk.i
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Integer p5;
                p5 = VkShareDialogParam.p(VkShareDialogParam.this);
                return p5;
            }
        });
    }

    public String toString() {
        return "VkShareDialogParam(text=" + this.f10880a + ", link=" + this.f10881b + ", imageUri=" + this.f10882c + ", videoUri=" + this.f10883d + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        Intrinsics.checkNotNullParameter(parcel, "out");
        parcel.writeString(this.f10880a);
        parcel.writeString(this.f10881b);
        parcel.writeParcelable(this.f10882c, i5);
        parcel.writeParcelable(this.f10883d, i5);
    }
}
