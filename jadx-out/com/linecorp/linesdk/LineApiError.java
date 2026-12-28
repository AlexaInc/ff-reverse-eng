package com.linecorp.linesdk;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class LineApiError implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<com.linecorp.linesdk.LineApiError> CREATOR = new com.linecorp.linesdk.LineApiError.a();

    /* renamed from: d, reason: collision with root package name */
    public static final com.linecorp.linesdk.LineApiError f22542d = new com.linecorp.linesdk.LineApiError(-1, "", com.linecorp.linesdk.LineApiError.b.NOT_DEFINED);

    /* renamed from: a, reason: collision with root package name */
    private final int f22543a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f22544b;

    /* renamed from: c, reason: collision with root package name */
    private final com.linecorp.linesdk.LineApiError.b f22545c;

    class a implements android.os.Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.linecorp.linesdk.LineApiError createFromParcel(android.os.Parcel parcel) {
            return new com.linecorp.linesdk.LineApiError(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.linecorp.linesdk.LineApiError[] newArray(int i9) {
            return new com.linecorp.linesdk.LineApiError[i9];
        }
    }

    public enum b {
        LOGIN_ACTIVITY_NOT_FOUND,
        HTTP_RESPONSE_PARSE_ERROR,
        NOT_DEFINED
    }

    public LineApiError(java.lang.Exception exc) {
        this(-1, n(exc), com.linecorp.linesdk.LineApiError.b.NOT_DEFINED);
    }

    public static com.linecorp.linesdk.LineApiError i(int i9, java.lang.String str) {
        return new com.linecorp.linesdk.LineApiError(i9, str, com.linecorp.linesdk.LineApiError.b.NOT_DEFINED);
    }

    private static java.lang.String n(java.lang.Exception exc) {
        if (exc == null) {
            return null;
        }
        java.io.StringWriter stringWriter = new java.io.StringWriter();
        exc.printStackTrace(new java.io.PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.linecorp.linesdk.LineApiError)) {
            return false;
        }
        com.linecorp.linesdk.LineApiError lineApiError = (com.linecorp.linesdk.LineApiError) obj;
        return l() == lineApiError.l() && j$.util.Objects.equals(m(), lineApiError.m()) && this.f22545c == lineApiError.f22545c;
    }

    public int hashCode() {
        return j$.util.Objects.hash(java.lang.Integer.valueOf(l()), m(), this.f22545c);
    }

    public int l() {
        return this.f22543a;
    }

    public java.lang.String m() {
        return this.f22544b;
    }

    public java.lang.String toString() {
        return "LineApiError{httpResponseCode=" + this.f22543a + ", message='" + this.f22544b + "', errorCode='" + this.f22545c + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        parcel.writeInt(this.f22543a);
        parcel.writeString(this.f22544b);
        com.linecorp.linesdk.LineApiError.b bVar = this.f22545c;
        parcel.writeInt(bVar == null ? -1 : bVar.ordinal());
    }

    public LineApiError(java.lang.String str) {
        this(-1, str, com.linecorp.linesdk.LineApiError.b.NOT_DEFINED);
    }

    public LineApiError(java.lang.Exception exc, com.linecorp.linesdk.LineApiError.b bVar) {
        this(-1, n(exc), bVar);
    }

    public LineApiError(int i9, java.lang.String str, com.linecorp.linesdk.LineApiError.b bVar) {
        this.f22543a = i9;
        this.f22544b = str;
        this.f22545c = bVar;
    }

    protected LineApiError(android.os.Parcel parcel) {
        this.f22543a = parcel.readInt();
        this.f22544b = parcel.readString();
        int readInt = parcel.readInt();
        this.f22545c = readInt == -1 ? null : com.linecorp.linesdk.LineApiError.b.values()[readInt];
    }
}
