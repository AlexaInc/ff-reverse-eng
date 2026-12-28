package com.facebook.share.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class GameRequestContent implements ShareModel {

    /* renamed from: a, reason: collision with root package name */
    private final String f11456a;

    /* renamed from: b, reason: collision with root package name */
    private final String f11457b;

    /* renamed from: c, reason: collision with root package name */
    private final List f11458c;

    /* renamed from: d, reason: collision with root package name */
    private final String f11459d;

    /* renamed from: e, reason: collision with root package name */
    private final String f11460e;

    /* renamed from: f, reason: collision with root package name */
    private final a f11461f;

    /* renamed from: g, reason: collision with root package name */
    private final String f11462g;

    /* renamed from: h, reason: collision with root package name */
    private final e f11463h;

    /* renamed from: i, reason: collision with root package name */
    private final List f11464i;

    /* renamed from: j, reason: collision with root package name */
    public static final d f11455j = new d(null);

    @NotNull
    public static final Parcelable.Creator<GameRequestContent> CREATOR = new c();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public static final a f11465a = new a("SEND", 0);

        /* renamed from: b, reason: collision with root package name */
        public static final a f11466b = new a("ASKFOR", 1);

        /* renamed from: c, reason: collision with root package name */
        public static final a f11467c = new a("TURN", 2);

        /* renamed from: d, reason: collision with root package name */
        public static final a f11468d = new a("INVITE", 3);

        /* renamed from: e, reason: collision with root package name */
        private static final /* synthetic */ a[] f11469e;

        /* renamed from: f, reason: collision with root package name */
        private static final /* synthetic */ y7.a f11470f;

        static {
            a[] a5 = a();
            f11469e = a5;
            f11470f = y7.b.a(a5);
        }

        private a(String str, int i5) {
        }

        private static final /* synthetic */ a[] a() {
            return new a[]{f11465a, f11466b, f11467c, f11468d};
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) f11469e.clone();
        }
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private String f11471a;

        /* renamed from: b, reason: collision with root package name */
        private String f11472b;

        /* renamed from: c, reason: collision with root package name */
        private List f11473c;

        /* renamed from: d, reason: collision with root package name */
        private String f11474d;

        /* renamed from: e, reason: collision with root package name */
        private String f11475e;

        /* renamed from: f, reason: collision with root package name */
        private a f11476f;

        /* renamed from: g, reason: collision with root package name */
        private String f11477g;

        /* renamed from: h, reason: collision with root package name */
        private e f11478h;

        /* renamed from: i, reason: collision with root package name */
        private List f11479i;

        public GameRequestContent a() {
            return new GameRequestContent(this, null);
        }

        public final a b() {
            return this.f11476f;
        }

        public final String c() {
            return this.f11472b;
        }

        public final String d() {
            return this.f11474d;
        }

        public final e e() {
            return this.f11478h;
        }

        public final String f() {
            return this.f11471a;
        }

        public final String g() {
            return this.f11477g;
        }

        public final List h() {
            return this.f11473c;
        }

        public final List i() {
            return this.f11479i;
        }

        public final String j() {
            return this.f11475e;
        }

        public final b k(String str) {
            this.f11474d = str;
            return this;
        }

        public final b l(String str) {
            this.f11471a = str;
            return this;
        }

        public final b m(List list) {
            this.f11473c = list;
            return this;
        }

        public final b n(String str) {
            this.f11475e = str;
            return this;
        }
    }

    public static final class c implements Parcelable.Creator {
        c() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public GameRequestContent createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new GameRequestContent(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public GameRequestContent[] newArray(int i5) {
            return new GameRequestContent[i5];
        }
    }

    public static final class d {
        public /* synthetic */ d(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private d() {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class e {

        /* renamed from: a, reason: collision with root package name */
        public static final e f11480a = new e("APP_USERS", 0);

        /* renamed from: b, reason: collision with root package name */
        public static final e f11481b = new e("APP_NON_USERS", 1);

        /* renamed from: c, reason: collision with root package name */
        public static final e f11482c = new e("EVERYBODY", 2);

        /* renamed from: d, reason: collision with root package name */
        private static final /* synthetic */ e[] f11483d;

        /* renamed from: e, reason: collision with root package name */
        private static final /* synthetic */ y7.a f11484e;

        static {
            e[] a5 = a();
            f11483d = a5;
            f11484e = y7.b.a(a5);
        }

        private e(String str, int i5) {
        }

        private static final /* synthetic */ e[] a() {
            return new e[]{f11480a, f11481b, f11482c};
        }

        public static e valueOf(String str) {
            return (e) Enum.valueOf(e.class, str);
        }

        public static e[] values() {
            return (e[]) f11483d.clone();
        }
    }

    public /* synthetic */ GameRequestContent(b bVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final String getTitle() {
        return this.f11459d;
    }

    public final a i() {
        return this.f11461f;
    }

    public final String l() {
        return this.f11457b;
    }

    public final String m() {
        return this.f11460e;
    }

    public final e n() {
        return this.f11463h;
    }

    public final String o() {
        return this.f11456a;
    }

    public final String p() {
        return this.f11462g;
    }

    public final List q() {
        return this.f11458c;
    }

    public final List r() {
        return this.f11464i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        Intrinsics.checkNotNullParameter(parcel, "out");
        parcel.writeString(this.f11456a);
        parcel.writeString(this.f11457b);
        parcel.writeStringList(this.f11458c);
        parcel.writeString(this.f11459d);
        parcel.writeString(this.f11460e);
        parcel.writeSerializable(this.f11461f);
        parcel.writeString(this.f11462g);
        parcel.writeSerializable(this.f11463h);
        parcel.writeStringList(this.f11464i);
    }

    private GameRequestContent(b bVar) {
        this.f11456a = bVar.f();
        this.f11457b = bVar.c();
        this.f11458c = bVar.h();
        this.f11459d = bVar.j();
        this.f11460e = bVar.d();
        this.f11461f = bVar.b();
        this.f11462g = bVar.g();
        this.f11463h = bVar.e();
        this.f11464i = bVar.i();
    }

    public GameRequestContent(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.f11456a = parcel.readString();
        this.f11457b = parcel.readString();
        this.f11458c = parcel.createStringArrayList();
        this.f11459d = parcel.readString();
        this.f11460e = parcel.readString();
        this.f11461f = (a) parcel.readSerializable();
        this.f11462g = parcel.readString();
        this.f11463h = (e) parcel.readSerializable();
        this.f11464i = parcel.createStringArrayList();
    }
}
