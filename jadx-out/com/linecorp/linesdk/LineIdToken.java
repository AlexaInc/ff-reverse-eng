package com.linecorp.linesdk;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class LineIdToken implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<com.linecorp.linesdk.LineIdToken> CREATOR = new com.linecorp.linesdk.LineIdToken.a();

    /* renamed from: W0, reason: collision with root package name */
    private final java.lang.String f22556W0;

    /* renamed from: X, reason: collision with root package name */
    private final java.lang.String f22557X;

    /* renamed from: X0, reason: collision with root package name */
    private final java.lang.String f22558X0;

    /* renamed from: Y, reason: collision with root package name */
    private final java.lang.String f22559Y;

    /* renamed from: Z, reason: collision with root package name */
    private final java.lang.String f22560Z;

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f22561a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f22562b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f22563c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.String f22564d;

    /* renamed from: e, reason: collision with root package name */
    private final java.util.Date f22565e;

    /* renamed from: f, reason: collision with root package name */
    private final java.util.Date f22566f;

    /* renamed from: g, reason: collision with root package name */
    private final java.util.Date f22567g;

    /* renamed from: h, reason: collision with root package name */
    private final java.lang.String f22568h;

    /* renamed from: i, reason: collision with root package name */
    private final java.util.List f22569i;

    /* renamed from: j, reason: collision with root package name */
    private final java.lang.String f22570j;

    /* renamed from: k, reason: collision with root package name */
    private final java.lang.String f22571k;

    /* renamed from: l, reason: collision with root package name */
    private final java.lang.String f22572l;

    /* renamed from: v, reason: collision with root package name */
    private final java.lang.String f22573v;

    /* renamed from: w, reason: collision with root package name */
    private final java.lang.String f22574w;

    /* renamed from: x, reason: collision with root package name */
    private final java.lang.String f22575x;

    /* renamed from: y, reason: collision with root package name */
    private final com.linecorp.linesdk.LineIdToken.Address f22576y;

    public static class Address implements android.os.Parcelable {
        public static final android.os.Parcelable.Creator<com.linecorp.linesdk.LineIdToken.Address> CREATOR = new com.linecorp.linesdk.LineIdToken.Address.a();

        /* renamed from: a, reason: collision with root package name */
        private final java.lang.String f22577a;

        /* renamed from: b, reason: collision with root package name */
        private final java.lang.String f22578b;

        /* renamed from: c, reason: collision with root package name */
        private final java.lang.String f22579c;

        /* renamed from: d, reason: collision with root package name */
        private final java.lang.String f22580d;

        /* renamed from: e, reason: collision with root package name */
        private final java.lang.String f22581e;

        class a implements android.os.Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public com.linecorp.linesdk.LineIdToken.Address createFromParcel(android.os.Parcel parcel) {
                return new com.linecorp.linesdk.LineIdToken.Address(parcel, (com.linecorp.linesdk.LineIdToken.a) null);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public com.linecorp.linesdk.LineIdToken.Address[] newArray(int i9) {
                return new com.linecorp.linesdk.LineIdToken.Address[i9];
            }
        }

        public static final class b {

            /* renamed from: a, reason: collision with root package name */
            private java.lang.String f22582a;

            /* renamed from: b, reason: collision with root package name */
            private java.lang.String f22583b;

            /* renamed from: c, reason: collision with root package name */
            private java.lang.String f22584c;

            /* renamed from: d, reason: collision with root package name */
            private java.lang.String f22585d;

            /* renamed from: e, reason: collision with root package name */
            private java.lang.String f22586e;

            public com.linecorp.linesdk.LineIdToken.Address f() {
                return new com.linecorp.linesdk.LineIdToken.Address(this, (com.linecorp.linesdk.LineIdToken.a) null);
            }

            public com.linecorp.linesdk.LineIdToken.Address.b g(java.lang.String str) {
                this.f22586e = str;
                return this;
            }

            public com.linecorp.linesdk.LineIdToken.Address.b h(java.lang.String str) {
                this.f22583b = str;
                return this;
            }

            public com.linecorp.linesdk.LineIdToken.Address.b i(java.lang.String str) {
                this.f22585d = str;
                return this;
            }

            public com.linecorp.linesdk.LineIdToken.Address.b j(java.lang.String str) {
                this.f22584c = str;
                return this;
            }

            public com.linecorp.linesdk.LineIdToken.Address.b k(java.lang.String str) {
                this.f22582a = str;
                return this;
            }
        }

        /* synthetic */ Address(android.os.Parcel parcel, com.linecorp.linesdk.LineIdToken.a aVar) {
            this(parcel);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(java.lang.Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && getClass() == obj.getClass()) {
                com.linecorp.linesdk.LineIdToken.Address address = (com.linecorp.linesdk.LineIdToken.Address) obj;
                java.lang.String str = this.f22577a;
                if (str == null ? address.f22577a != null : !str.equals(address.f22577a)) {
                    return false;
                }
                java.lang.String str2 = this.f22578b;
                if (str2 == null ? address.f22578b != null : !str2.equals(address.f22578b)) {
                    return false;
                }
                java.lang.String str3 = this.f22579c;
                if (str3 == null ? address.f22579c != null : !str3.equals(address.f22579c)) {
                    return false;
                }
                java.lang.String str4 = this.f22580d;
                if (str4 == null ? address.f22580d != null : !str4.equals(address.f22580d)) {
                    return false;
                }
                java.lang.String str5 = this.f22581e;
                java.lang.String str6 = address.f22581e;
                if (str5 != null) {
                    return str5.equals(str6);
                }
                if (str6 == null) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            java.lang.String str = this.f22577a;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            java.lang.String str2 = this.f22578b;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            java.lang.String str3 = this.f22579c;
            int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            java.lang.String str4 = this.f22580d;
            int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
            java.lang.String str5 = this.f22581e;
            return hashCode4 + (str5 != null ? str5.hashCode() : 0);
        }

        public java.lang.String toString() {
            return "Address{streetAddress='" + this.f22577a + "', locality='" + this.f22578b + "', region='" + this.f22579c + "', postalCode='" + this.f22580d + "', country='" + this.f22581e + "'}";
        }

        @Override // android.os.Parcelable
        public void writeToParcel(android.os.Parcel parcel, int i9) {
            parcel.writeString(this.f22577a);
            parcel.writeString(this.f22578b);
            parcel.writeString(this.f22579c);
            parcel.writeString(this.f22580d);
            parcel.writeString(this.f22581e);
        }

        /* synthetic */ Address(com.linecorp.linesdk.LineIdToken.Address.b bVar, com.linecorp.linesdk.LineIdToken.a aVar) {
            this(bVar);
        }

        private Address(com.linecorp.linesdk.LineIdToken.Address.b bVar) {
            this.f22577a = bVar.f22582a;
            this.f22578b = bVar.f22583b;
            this.f22579c = bVar.f22584c;
            this.f22580d = bVar.f22585d;
            this.f22581e = bVar.f22586e;
        }

        private Address(android.os.Parcel parcel) {
            this.f22577a = parcel.readString();
            this.f22578b = parcel.readString();
            this.f22579c = parcel.readString();
            this.f22580d = parcel.readString();
            this.f22581e = parcel.readString();
        }
    }

    class a implements android.os.Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.linecorp.linesdk.LineIdToken createFromParcel(android.os.Parcel parcel) {
            return new com.linecorp.linesdk.LineIdToken(parcel, (com.linecorp.linesdk.LineIdToken.a) null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.linecorp.linesdk.LineIdToken[] newArray(int i9) {
            return new com.linecorp.linesdk.LineIdToken[i9];
        }
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private java.lang.String f22587a;

        /* renamed from: b, reason: collision with root package name */
        private java.lang.String f22588b;

        /* renamed from: c, reason: collision with root package name */
        private java.lang.String f22589c;

        /* renamed from: d, reason: collision with root package name */
        private java.lang.String f22590d;

        /* renamed from: e, reason: collision with root package name */
        private java.util.Date f22591e;

        /* renamed from: f, reason: collision with root package name */
        private java.util.Date f22592f;

        /* renamed from: g, reason: collision with root package name */
        private java.util.Date f22593g;

        /* renamed from: h, reason: collision with root package name */
        private java.lang.String f22594h;

        /* renamed from: i, reason: collision with root package name */
        private java.util.List f22595i;

        /* renamed from: j, reason: collision with root package name */
        private java.lang.String f22596j;

        /* renamed from: k, reason: collision with root package name */
        private java.lang.String f22597k;

        /* renamed from: l, reason: collision with root package name */
        private java.lang.String f22598l;

        /* renamed from: m, reason: collision with root package name */
        private java.lang.String f22599m;

        /* renamed from: n, reason: collision with root package name */
        private java.lang.String f22600n;

        /* renamed from: o, reason: collision with root package name */
        private java.lang.String f22601o;

        /* renamed from: p, reason: collision with root package name */
        private com.linecorp.linesdk.LineIdToken.Address f22602p;

        /* renamed from: q, reason: collision with root package name */
        private java.lang.String f22603q;

        /* renamed from: r, reason: collision with root package name */
        private java.lang.String f22604r;

        /* renamed from: s, reason: collision with root package name */
        private java.lang.String f22605s;

        /* renamed from: t, reason: collision with root package name */
        private java.lang.String f22606t;

        /* renamed from: u, reason: collision with root package name */
        private java.lang.String f22607u;

        public com.linecorp.linesdk.LineIdToken A() {
            return new com.linecorp.linesdk.LineIdToken(this, (com.linecorp.linesdk.LineIdToken.a) null);
        }

        public com.linecorp.linesdk.LineIdToken.b B(java.lang.String str) {
            this.f22599m = str;
            return this;
        }

        public com.linecorp.linesdk.LineIdToken.b C(java.util.Date date) {
            this.f22591e = date;
            return this;
        }

        public com.linecorp.linesdk.LineIdToken.b D(java.lang.String str) {
            this.f22606t = str;
            return this;
        }

        public com.linecorp.linesdk.LineIdToken.b E(java.lang.String str) {
            this.f22607u = str;
            return this;
        }

        public com.linecorp.linesdk.LineIdToken.b F(java.lang.String str) {
            this.f22600n = str;
            return this;
        }

        public com.linecorp.linesdk.LineIdToken.b G(java.lang.String str) {
            this.f22603q = str;
            return this;
        }

        public com.linecorp.linesdk.LineIdToken.b H(java.lang.String str) {
            this.f22604r = str;
            return this;
        }

        public com.linecorp.linesdk.LineIdToken.b I(java.util.Date date) {
            this.f22592f = date;
            return this;
        }

        public com.linecorp.linesdk.LineIdToken.b J(java.lang.String str) {
            this.f22588b = str;
            return this;
        }

        public com.linecorp.linesdk.LineIdToken.b K(java.lang.String str) {
            this.f22605s = str;
            return this;
        }

        public com.linecorp.linesdk.LineIdToken.b L(java.lang.String str) {
            this.f22596j = str;
            return this;
        }

        public com.linecorp.linesdk.LineIdToken.b M(java.lang.String str) {
            this.f22594h = str;
            return this;
        }

        public com.linecorp.linesdk.LineIdToken.b N(java.lang.String str) {
            this.f22598l = str;
            return this;
        }

        public com.linecorp.linesdk.LineIdToken.b O(java.lang.String str) {
            this.f22597k = str;
            return this;
        }

        public com.linecorp.linesdk.LineIdToken.b P(java.lang.String str) {
            this.f22587a = str;
            return this;
        }

        public com.linecorp.linesdk.LineIdToken.b Q(java.lang.String str) {
            this.f22589c = str;
            return this;
        }

        public com.linecorp.linesdk.LineIdToken.b v(com.linecorp.linesdk.LineIdToken.Address address) {
            this.f22602p = address;
            return this;
        }

        public com.linecorp.linesdk.LineIdToken.b w(java.util.List list) {
            this.f22595i = list;
            return this;
        }

        public com.linecorp.linesdk.LineIdToken.b x(java.lang.String str) {
            this.f22590d = str;
            return this;
        }

        public com.linecorp.linesdk.LineIdToken.b y(java.util.Date date) {
            this.f22593g = date;
            return this;
        }

        public com.linecorp.linesdk.LineIdToken.b z(java.lang.String str) {
            this.f22601o = str;
            return this;
        }
    }

    /* synthetic */ LineIdToken(android.os.Parcel parcel, com.linecorp.linesdk.LineIdToken.a aVar) {
        this(parcel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            com.linecorp.linesdk.LineIdToken lineIdToken = (com.linecorp.linesdk.LineIdToken) obj;
            if (!this.f22561a.equals(lineIdToken.f22561a) || !this.f22562b.equals(lineIdToken.f22562b) || !this.f22563c.equals(lineIdToken.f22563c) || !this.f22564d.equals(lineIdToken.f22564d) || !this.f22565e.equals(lineIdToken.f22565e) || !this.f22566f.equals(lineIdToken.f22566f)) {
                return false;
            }
            java.util.Date date = this.f22567g;
            if (date == null ? lineIdToken.f22567g != null : !date.equals(lineIdToken.f22567g)) {
                return false;
            }
            java.lang.String str = this.f22568h;
            if (str == null ? lineIdToken.f22568h != null : !str.equals(lineIdToken.f22568h)) {
                return false;
            }
            java.util.List list = this.f22569i;
            if (list == null ? lineIdToken.f22569i != null : !list.equals(lineIdToken.f22569i)) {
                return false;
            }
            java.lang.String str2 = this.f22570j;
            if (str2 == null ? lineIdToken.f22570j != null : !str2.equals(lineIdToken.f22570j)) {
                return false;
            }
            java.lang.String str3 = this.f22571k;
            if (str3 == null ? lineIdToken.f22571k != null : !str3.equals(lineIdToken.f22571k)) {
                return false;
            }
            java.lang.String str4 = this.f22572l;
            if (str4 == null ? lineIdToken.f22572l != null : !str4.equals(lineIdToken.f22572l)) {
                return false;
            }
            java.lang.String str5 = this.f22573v;
            if (str5 == null ? lineIdToken.f22573v != null : !str5.equals(lineIdToken.f22573v)) {
                return false;
            }
            java.lang.String str6 = this.f22574w;
            if (str6 == null ? lineIdToken.f22574w != null : !str6.equals(lineIdToken.f22574w)) {
                return false;
            }
            java.lang.String str7 = this.f22575x;
            if (str7 == null ? lineIdToken.f22575x != null : !str7.equals(lineIdToken.f22575x)) {
                return false;
            }
            com.linecorp.linesdk.LineIdToken.Address address = this.f22576y;
            if (address == null ? lineIdToken.f22576y != null : !address.equals(lineIdToken.f22576y)) {
                return false;
            }
            java.lang.String str8 = this.f22557X;
            if (str8 == null ? lineIdToken.f22557X != null : !str8.equals(lineIdToken.f22557X)) {
                return false;
            }
            java.lang.String str9 = this.f22559Y;
            if (str9 == null ? lineIdToken.f22559Y != null : !str9.equals(lineIdToken.f22559Y)) {
                return false;
            }
            java.lang.String str10 = this.f22560Z;
            if (str10 == null ? lineIdToken.f22560Z != null : !str10.equals(lineIdToken.f22560Z)) {
                return false;
            }
            java.lang.String str11 = this.f22556W0;
            if (str11 == null ? lineIdToken.f22556W0 != null : !str11.equals(lineIdToken.f22556W0)) {
                return false;
            }
            java.lang.String str12 = this.f22558X0;
            if (str12 != null) {
                return str12.equals(lineIdToken.f22558X0);
            }
            if (lineIdToken.f22558X0 == null) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((((((((((this.f22561a.hashCode() * 31) + this.f22562b.hashCode()) * 31) + this.f22563c.hashCode()) * 31) + this.f22564d.hashCode()) * 31) + this.f22565e.hashCode()) * 31) + this.f22566f.hashCode()) * 31;
        java.util.Date date = this.f22567g;
        int hashCode2 = (hashCode + (date != null ? date.hashCode() : 0)) * 31;
        java.lang.String str = this.f22568h;
        int hashCode3 = (hashCode2 + (str != null ? str.hashCode() : 0)) * 31;
        java.util.List list = this.f22569i;
        int hashCode4 = (hashCode3 + (list != null ? list.hashCode() : 0)) * 31;
        java.lang.String str2 = this.f22570j;
        int hashCode5 = (hashCode4 + (str2 != null ? str2.hashCode() : 0)) * 31;
        java.lang.String str3 = this.f22571k;
        int hashCode6 = (hashCode5 + (str3 != null ? str3.hashCode() : 0)) * 31;
        java.lang.String str4 = this.f22572l;
        int hashCode7 = (hashCode6 + (str4 != null ? str4.hashCode() : 0)) * 31;
        java.lang.String str5 = this.f22573v;
        int hashCode8 = (hashCode7 + (str5 != null ? str5.hashCode() : 0)) * 31;
        java.lang.String str6 = this.f22574w;
        int hashCode9 = (hashCode8 + (str6 != null ? str6.hashCode() : 0)) * 31;
        java.lang.String str7 = this.f22575x;
        int hashCode10 = (hashCode9 + (str7 != null ? str7.hashCode() : 0)) * 31;
        com.linecorp.linesdk.LineIdToken.Address address = this.f22576y;
        int hashCode11 = (hashCode10 + (address != null ? address.hashCode() : 0)) * 31;
        java.lang.String str8 = this.f22557X;
        int hashCode12 = (hashCode11 + (str8 != null ? str8.hashCode() : 0)) * 31;
        java.lang.String str9 = this.f22559Y;
        int hashCode13 = (hashCode12 + (str9 != null ? str9.hashCode() : 0)) * 31;
        java.lang.String str10 = this.f22560Z;
        int hashCode14 = (hashCode13 + (str10 != null ? str10.hashCode() : 0)) * 31;
        java.lang.String str11 = this.f22556W0;
        int hashCode15 = (hashCode14 + (str11 != null ? str11.hashCode() : 0)) * 31;
        java.lang.String str12 = this.f22558X0;
        return hashCode15 + (str12 != null ? str12.hashCode() : 0);
    }

    public java.lang.String i() {
        return this.f22564d;
    }

    public java.util.Date l() {
        return this.f22565e;
    }

    public java.util.Date m() {
        return this.f22566f;
    }

    public java.lang.String n() {
        return this.f22562b;
    }

    public java.lang.String o() {
        return this.f22568h;
    }

    public java.lang.String p() {
        return this.f22563c;
    }

    public java.lang.String toString() {
        return "LineIdToken{rawString='" + this.f22561a + "', issuer='" + this.f22562b + "', subject='" + this.f22563c + "', audience='" + this.f22564d + "', expiresAt=" + this.f22565e + ", issuedAt=" + this.f22566f + ", authTime=" + this.f22567g + ", nonce='" + this.f22568h + "', amr=" + this.f22569i + ", name='" + this.f22570j + "', picture='" + this.f22571k + "', phoneNumber='" + this.f22572l + "', email='" + this.f22573v + "', gender='" + this.f22574w + "', birthdate='" + this.f22575x + "', address=" + this.f22576y + ", givenName='" + this.f22557X + "', givenNamePronunciation='" + this.f22559Y + "', middleName='" + this.f22560Z + "', familyName='" + this.f22556W0 + "', familyNamePronunciation='" + this.f22558X0 + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        parcel.writeString(this.f22561a);
        parcel.writeString(this.f22562b);
        parcel.writeString(this.f22563c);
        parcel.writeString(this.f22564d);
        y6.AbstractC3485d.c(parcel, this.f22565e);
        y6.AbstractC3485d.c(parcel, this.f22566f);
        y6.AbstractC3485d.c(parcel, this.f22567g);
        parcel.writeString(this.f22568h);
        parcel.writeStringList(this.f22569i);
        parcel.writeString(this.f22570j);
        parcel.writeString(this.f22571k);
        parcel.writeString(this.f22572l);
        parcel.writeString(this.f22573v);
        parcel.writeString(this.f22574w);
        parcel.writeString(this.f22575x);
        parcel.writeParcelable(this.f22576y, i9);
        parcel.writeString(this.f22557X);
        parcel.writeString(this.f22559Y);
        parcel.writeString(this.f22560Z);
        parcel.writeString(this.f22556W0);
        parcel.writeString(this.f22558X0);
    }

    /* synthetic */ LineIdToken(com.linecorp.linesdk.LineIdToken.b bVar, com.linecorp.linesdk.LineIdToken.a aVar) {
        this(bVar);
    }

    private LineIdToken(com.linecorp.linesdk.LineIdToken.b bVar) {
        this.f22561a = bVar.f22587a;
        this.f22562b = bVar.f22588b;
        this.f22563c = bVar.f22589c;
        this.f22564d = bVar.f22590d;
        this.f22565e = bVar.f22591e;
        this.f22566f = bVar.f22592f;
        this.f22567g = bVar.f22593g;
        this.f22568h = bVar.f22594h;
        this.f22569i = bVar.f22595i;
        this.f22570j = bVar.f22596j;
        this.f22571k = bVar.f22597k;
        this.f22572l = bVar.f22598l;
        this.f22573v = bVar.f22599m;
        this.f22574w = bVar.f22600n;
        this.f22575x = bVar.f22601o;
        this.f22576y = bVar.f22602p;
        this.f22557X = bVar.f22603q;
        this.f22559Y = bVar.f22604r;
        this.f22560Z = bVar.f22605s;
        this.f22556W0 = bVar.f22606t;
        this.f22558X0 = bVar.f22607u;
    }

    private LineIdToken(android.os.Parcel parcel) {
        this.f22561a = parcel.readString();
        this.f22562b = parcel.readString();
        this.f22563c = parcel.readString();
        this.f22564d = parcel.readString();
        this.f22565e = y6.AbstractC3485d.a(parcel);
        this.f22566f = y6.AbstractC3485d.a(parcel);
        this.f22567g = y6.AbstractC3485d.a(parcel);
        this.f22568h = parcel.readString();
        this.f22569i = parcel.createStringArrayList();
        this.f22570j = parcel.readString();
        this.f22571k = parcel.readString();
        this.f22572l = parcel.readString();
        this.f22573v = parcel.readString();
        this.f22574w = parcel.readString();
        this.f22575x = parcel.readString();
        this.f22576y = (com.linecorp.linesdk.LineIdToken.Address) parcel.readParcelable(com.linecorp.linesdk.LineIdToken.Address.class.getClassLoader());
        this.f22557X = parcel.readString();
        this.f22559Y = parcel.readString();
        this.f22560Z = parcel.readString();
        this.f22556W0 = parcel.readString();
        this.f22558X0 = parcel.readString();
    }
}
