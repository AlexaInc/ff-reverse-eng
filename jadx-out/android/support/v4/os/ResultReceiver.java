package android.support.v4.os;

@android.annotation.SuppressLint({"BanParcelableUsage"})
/* loaded from: /home/user/ff_apk/classes.dex */
public class ResultReceiver implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<android.support.v4.os.ResultReceiver> CREATOR = new android.support.v4.os.ResultReceiver.a();

    /* renamed from: a, reason: collision with root package name */
    final boolean f6982a = false;

    /* renamed from: b, reason: collision with root package name */
    final android.os.Handler f6983b = null;

    /* renamed from: c, reason: collision with root package name */
    android.support.v4.os.a f6984c;

    class a implements android.os.Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public android.support.v4.os.ResultReceiver createFromParcel(android.os.Parcel parcel) {
            return new android.support.v4.os.ResultReceiver(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public android.support.v4.os.ResultReceiver[] newArray(int i9) {
            return new android.support.v4.os.ResultReceiver[i9];
        }
    }

    class b extends android.support.v4.os.a.AbstractBinderC0141a {
        b() {
        }

        @Override // android.support.v4.os.a
        public void J1(int i9, android.os.Bundle bundle) {
            android.support.v4.os.ResultReceiver resultReceiver = android.support.v4.os.ResultReceiver.this;
            android.os.Handler handler = resultReceiver.f6983b;
            if (handler != null) {
                handler.post(resultReceiver.new c(i9, bundle));
            } else {
                resultReceiver.i(i9, bundle);
            }
        }
    }

    class c implements java.lang.Runnable {

        /* renamed from: a, reason: collision with root package name */
        final int f6986a;

        /* renamed from: b, reason: collision with root package name */
        final android.os.Bundle f6987b;

        c(int i9, android.os.Bundle bundle) {
            this.f6986a = i9;
            this.f6987b = bundle;
        }

        @Override // java.lang.Runnable
        public void run() {
            android.support.v4.os.ResultReceiver.this.i(this.f6986a, this.f6987b);
        }
    }

    ResultReceiver(android.os.Parcel parcel) {
        this.f6984c = android.support.v4.os.a.AbstractBinderC0141a.f(parcel.readStrongBinder());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    protected void i(int i9, android.os.Bundle bundle) {
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        synchronized (this) {
            try {
                if (this.f6984c == null) {
                    this.f6984c = new android.support.v4.os.ResultReceiver.b();
                }
                parcel.writeStrongBinder(this.f6984c.asBinder());
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }
}
