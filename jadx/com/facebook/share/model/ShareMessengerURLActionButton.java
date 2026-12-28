package com.facebook.share.model;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class ShareMessengerURLActionButton extends ShareMessengerActionButton {

    /* renamed from: b, reason: collision with root package name */
    private final Uri f11518b;

    /* renamed from: c, reason: collision with root package name */
    private final Uri f11519c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f11520d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f11521e;

    /* renamed from: f, reason: collision with root package name */
    private final c f11522f;

    /* renamed from: g, reason: collision with root package name */
    public static final b f11517g = new b(null);

    @NotNull
    public static final Parcelable.Creator<ShareMessengerURLActionButton> CREATOR = new a();

    public static final class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ShareMessengerURLActionButton createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ShareMessengerURLActionButton(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ShareMessengerURLActionButton[] newArray(int i5) {
            return new ShareMessengerURLActionButton[i5];
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class c {

        /* renamed from: a, reason: collision with root package name */
        public static final c f11523a = new c("WebviewHeightRatioFull", 0);

        /* renamed from: b, reason: collision with root package name */
        public static final c f11524b = new c("WebviewHeightRatioTall", 1);

        /* renamed from: c, reason: collision with root package name */
        public static final c f11525c = new c("WebviewHeightRatioCompact", 2);

        /* renamed from: d, reason: collision with root package name */
        private static final /* synthetic */ c[] f11526d;

        /* renamed from: e, reason: collision with root package name */
        private static final /* synthetic */ y7.a f11527e;

        static {
            c[] a5 = a();
            f11526d = a5;
            f11527e = y7.b.a(a5);
        }

        private c(String str, int i5) {
        }

        private static final /* synthetic */ c[] a() {
            return new c[]{f11523a, f11524b, f11525c};
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) f11526d.clone();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareMessengerURLActionButton(Parcel parcel) {
        super(parcel);
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.f11518b = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
        this.f11520d = parcel.readByte() != 0;
        this.f11519c = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
        this.f11522f = (c) parcel.readSerializable();
        this.f11521e = parcel.readByte() != 0;
    }

    @Override // com.facebook.share.model.ShareMessengerActionButton, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        Intrinsics.checkNotNullParameter(parcel, "dest");
        super.writeToParcel(parcel, i5);
        parcel.writeParcelable(this.f11518b, 0);
        parcel.writeByte(this.f11520d ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.f11519c, 0);
        parcel.writeSerializable(this.f11522f);
        parcel.writeByte(this.f11520d ? (byte) 1 : (byte) 0);
    }
}
