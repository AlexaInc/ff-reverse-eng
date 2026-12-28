package androidx.activity.result;

@kotlin.Metadata
@android.annotation.SuppressLint({"BanParcelableUsage"})
/* loaded from: /home/user/ff_apk/classes.dex */
public final class IntentSenderRequest implements android.os.Parcelable {

    /* renamed from: a, reason: collision with root package name */
    private final android.content.IntentSender f6995a;

    /* renamed from: b, reason: collision with root package name */
    private final android.content.Intent f6996b;

    /* renamed from: c, reason: collision with root package name */
    private final int f6997c;

    /* renamed from: d, reason: collision with root package name */
    private final int f6998d;

    /* renamed from: e, reason: collision with root package name */
    public static final androidx.activity.result.IntentSenderRequest.c f6994e = new androidx.activity.result.IntentSenderRequest.c(null);

    @org.jetbrains.annotations.NotNull
    public static final android.os.Parcelable.Creator<androidx.activity.result.IntentSenderRequest> CREATOR = new androidx.activity.result.IntentSenderRequest.b();

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final android.content.IntentSender f6999a;

        /* renamed from: b, reason: collision with root package name */
        private android.content.Intent f7000b;

        /* renamed from: c, reason: collision with root package name */
        private int f7001c;

        /* renamed from: d, reason: collision with root package name */
        private int f7002d;

        public a(android.content.IntentSender intentSender) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(intentSender, "intentSender");
            this.f6999a = intentSender;
        }

        public final androidx.activity.result.IntentSenderRequest a() {
            return new androidx.activity.result.IntentSenderRequest(this.f6999a, this.f7000b, this.f7001c, this.f7002d);
        }

        public final androidx.activity.result.IntentSenderRequest.a b(android.content.Intent intent) {
            this.f7000b = intent;
            return this;
        }

        public final androidx.activity.result.IntentSenderRequest.a c(int i9, int i10) {
            this.f7002d = i9;
            this.f7001c = i10;
            return this;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public a(android.app.PendingIntent r2) {
            /*
                r1 = this;
                java.lang.String r0 = "pendingIntent"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
                android.content.IntentSender r2 = r2.getIntentSender()
                java.lang.String r0 = "pendingIntent.intentSender"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
                r1.<init>(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.activity.result.IntentSenderRequest.a.<init>(android.app.PendingIntent):void");
        }
    }

    public static final class b implements android.os.Parcelable.Creator {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public androidx.activity.result.IntentSenderRequest createFromParcel(android.os.Parcel inParcel) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(inParcel, "inParcel");
            return new androidx.activity.result.IntentSenderRequest(inParcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public androidx.activity.result.IntentSenderRequest[] newArray(int i9) {
            return new androidx.activity.result.IntentSenderRequest[i9];
        }
    }

    public static final class c {
        public /* synthetic */ c(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private c() {
        }
    }

    public IntentSenderRequest(android.content.IntentSender intentSender, android.content.Intent intent, int i9, int i10) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(intentSender, "intentSender");
        this.f6995a = intentSender;
        this.f6996b = intent;
        this.f6997c = i9;
        this.f6998d = i10;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final android.content.Intent i() {
        return this.f6996b;
    }

    public final int l() {
        return this.f6997c;
    }

    public final int m() {
        return this.f6998d;
    }

    public final android.content.IntentSender n() {
        return this.f6995a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel dest, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.f6995a, i9);
        dest.writeParcelable(this.f6996b, i9);
        dest.writeInt(this.f6997c);
        dest.writeInt(this.f6998d);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public IntentSenderRequest(android.os.Parcel r4) {
        /*
            r3 = this;
            java.lang.String r0 = "parcel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.Class<android.content.IntentSender> r0 = android.content.IntentSender.class
            java.lang.ClassLoader r0 = r0.getClassLoader()
            android.os.Parcelable r0 = r4.readParcelable(r0)
            kotlin.jvm.internal.Intrinsics.c(r0)
            android.content.IntentSender r0 = (android.content.IntentSender) r0
            java.lang.Class<android.content.Intent> r1 = android.content.Intent.class
            java.lang.ClassLoader r1 = r1.getClassLoader()
            android.os.Parcelable r1 = r4.readParcelable(r1)
            android.content.Intent r1 = (android.content.Intent) r1
            int r2 = r4.readInt()
            int r4 = r4.readInt()
            r3.<init>(r0, r1, r2, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.activity.result.IntentSenderRequest.<init>(android.os.Parcel):void");
    }
}
