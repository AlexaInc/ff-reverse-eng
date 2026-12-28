package com.google.android.gms.common.server.response;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class FastJsonResponse {

    public interface a {
        java.lang.Object Y(java.lang.Object obj);
    }

    protected static final java.lang.Object p(com.google.android.gms.common.server.response.FastJsonResponse.Field field, java.lang.Object obj) {
        return field.f16086k != null ? field.R2(obj) : obj;
    }

    private static final void q(java.lang.StringBuilder sb, com.google.android.gms.common.server.response.FastJsonResponse.Field field, java.lang.Object obj) {
        int i9 = field.f16077b;
        if (i9 == 11) {
            java.lang.Class cls = field.f16083h;
            z3.AbstractC3519k.l(cls);
            sb.append(((com.google.android.gms.common.server.response.FastJsonResponse) cls.cast(obj)).toString());
        } else {
            if (i9 != 7) {
                sb.append(obj);
                return;
            }
            sb.append("\"");
            sb.append(com.google.android.gms.common.util.m.a((java.lang.String) obj));
            sb.append("\"");
        }
    }

    public abstract java.util.Map i();

    protected java.lang.Object l(com.google.android.gms.common.server.response.FastJsonResponse.Field field) {
        java.lang.String str = field.f16081f;
        if (field.f16083h == null) {
            return m(str);
        }
        z3.AbstractC3519k.r(m(str) == null, "Concrete field shouldn't be value object: %s", field.f16081f);
        try {
            return getClass().getMethod("get" + java.lang.Character.toUpperCase(str.charAt(0)) + str.substring(1), null).invoke(this, null);
        } catch (java.lang.Exception e9) {
            throw new java.lang.RuntimeException(e9);
        }
    }

    protected abstract java.lang.Object m(java.lang.String str);

    protected boolean n(com.google.android.gms.common.server.response.FastJsonResponse.Field field) {
        if (field.f16079d != 11) {
            return o(field.f16081f);
        }
        if (field.f16080e) {
            throw new java.lang.UnsupportedOperationException("Concrete type arrays not supported");
        }
        throw new java.lang.UnsupportedOperationException("Concrete types not supported");
    }

    protected abstract boolean o(java.lang.String str);

    public java.lang.String toString() {
        java.util.Map i9 = i();
        java.lang.StringBuilder sb = new java.lang.StringBuilder(100);
        for (java.lang.String str : i9.keySet()) {
            com.google.android.gms.common.server.response.FastJsonResponse.Field field = (com.google.android.gms.common.server.response.FastJsonResponse.Field) i9.get(str);
            if (n(field)) {
                java.lang.Object p9 = p(field, l(field));
                if (sb.length() == 0) {
                    sb.append("{");
                } else {
                    sb.append(",");
                }
                sb.append("\"");
                sb.append(str);
                sb.append("\":");
                if (p9 != null) {
                    switch (field.f16079d) {
                        case 8:
                            sb.append("\"");
                            sb.append(com.google.android.gms.common.util.c.a((byte[]) p9));
                            sb.append("\"");
                            break;
                        case 9:
                            sb.append("\"");
                            sb.append(com.google.android.gms.common.util.c.b((byte[]) p9));
                            sb.append("\"");
                            break;
                        case 10:
                            com.google.android.gms.common.util.n.a(sb, (java.util.HashMap) p9);
                            break;
                        default:
                            if (field.f16078c) {
                                java.util.ArrayList arrayList = (java.util.ArrayList) p9;
                                sb.append("[");
                                int size = arrayList.size();
                                for (int i10 = 0; i10 < size; i10++) {
                                    if (i10 > 0) {
                                        sb.append(",");
                                    }
                                    java.lang.Object obj = arrayList.get(i10);
                                    if (obj != null) {
                                        q(sb, field, obj);
                                    }
                                }
                                sb.append("]");
                                break;
                            } else {
                                q(sb, field, p9);
                                break;
                            }
                    }
                } else {
                    sb.append("null");
                }
            }
        }
        if (sb.length() > 0) {
            sb.append("}");
        } else {
            sb.append("{}");
        }
        return sb.toString();
    }

    public static class Field<I, O> extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
        public static final com.google.android.gms.common.server.response.a CREATOR = new com.google.android.gms.common.server.response.a();

        /* renamed from: a, reason: collision with root package name */
        private final int f16076a;

        /* renamed from: b, reason: collision with root package name */
        protected final int f16077b;

        /* renamed from: c, reason: collision with root package name */
        protected final boolean f16078c;

        /* renamed from: d, reason: collision with root package name */
        protected final int f16079d;

        /* renamed from: e, reason: collision with root package name */
        protected final boolean f16080e;

        /* renamed from: f, reason: collision with root package name */
        protected final java.lang.String f16081f;

        /* renamed from: g, reason: collision with root package name */
        protected final int f16082g;

        /* renamed from: h, reason: collision with root package name */
        protected final java.lang.Class f16083h;

        /* renamed from: i, reason: collision with root package name */
        protected final java.lang.String f16084i;

        /* renamed from: j, reason: collision with root package name */
        private com.google.android.gms.common.server.response.zan f16085j;

        /* renamed from: k, reason: collision with root package name */
        private final com.google.android.gms.common.server.response.FastJsonResponse.a f16086k;

        Field(int i9, int i10, boolean z9, int i11, boolean z10, java.lang.String str, int i12, java.lang.String str2, com.google.android.gms.common.server.converter.zaa zaaVar) {
            this.f16076a = i9;
            this.f16077b = i10;
            this.f16078c = z9;
            this.f16079d = i11;
            this.f16080e = z10;
            this.f16081f = str;
            this.f16082g = i12;
            if (str2 == null) {
                this.f16083h = null;
                this.f16084i = null;
            } else {
                this.f16083h = com.google.android.gms.common.server.response.SafeParcelResponse.class;
                this.f16084i = str2;
            }
            if (zaaVar == null) {
                this.f16086k = null;
            } else {
                this.f16086k = zaaVar.J2();
            }
        }

        public static com.google.android.gms.common.server.response.FastJsonResponse.Field I2(java.lang.String str, int i9) {
            return new com.google.android.gms.common.server.response.FastJsonResponse.Field(8, false, 8, false, str, i9, null, null);
        }

        public static com.google.android.gms.common.server.response.FastJsonResponse.Field J2(java.lang.String str, int i9, java.lang.Class cls) {
            return new com.google.android.gms.common.server.response.FastJsonResponse.Field(11, false, 11, false, str, i9, cls, null);
        }

        public static com.google.android.gms.common.server.response.FastJsonResponse.Field K2(java.lang.String str, int i9, java.lang.Class cls) {
            return new com.google.android.gms.common.server.response.FastJsonResponse.Field(11, true, 11, true, str, i9, cls, null);
        }

        public static com.google.android.gms.common.server.response.FastJsonResponse.Field L2(java.lang.String str, int i9) {
            return new com.google.android.gms.common.server.response.FastJsonResponse.Field(0, false, 0, false, str, i9, null, null);
        }

        public static com.google.android.gms.common.server.response.FastJsonResponse.Field M2(java.lang.String str, int i9) {
            return new com.google.android.gms.common.server.response.FastJsonResponse.Field(7, false, 7, false, str, i9, null, null);
        }

        public static com.google.android.gms.common.server.response.FastJsonResponse.Field N2(java.lang.String str, int i9) {
            return new com.google.android.gms.common.server.response.FastJsonResponse.Field(7, true, 7, true, str, i9, null, null);
        }

        public int O2() {
            return this.f16082g;
        }

        final com.google.android.gms.common.server.converter.zaa P2() {
            com.google.android.gms.common.server.response.FastJsonResponse.a aVar = this.f16086k;
            if (aVar == null) {
                return null;
            }
            return com.google.android.gms.common.server.converter.zaa.I2(aVar);
        }

        public final java.lang.Object R2(java.lang.Object obj) {
            z3.AbstractC3519k.l(this.f16086k);
            return this.f16086k.Y(obj);
        }

        final java.lang.String S2() {
            java.lang.String str = this.f16084i;
            if (str == null) {
                return null;
            }
            return str;
        }

        public final java.util.Map T2() {
            z3.AbstractC3519k.l(this.f16084i);
            z3.AbstractC3519k.l(this.f16085j);
            return (java.util.Map) z3.AbstractC3519k.l(this.f16085j.J2(this.f16084i));
        }

        public final void U2(com.google.android.gms.common.server.response.zan zanVar) {
            this.f16085j = zanVar;
        }

        public final boolean V2() {
            return this.f16086k != null;
        }

        public final java.lang.String toString() {
            z3.AbstractC3517i.a a9 = z3.AbstractC3517i.c(this).a("versionCode", java.lang.Integer.valueOf(this.f16076a)).a("typeIn", java.lang.Integer.valueOf(this.f16077b)).a("typeInArray", java.lang.Boolean.valueOf(this.f16078c)).a("typeOut", java.lang.Integer.valueOf(this.f16079d)).a("typeOutArray", java.lang.Boolean.valueOf(this.f16080e)).a("outputFieldName", this.f16081f).a("safeParcelFieldId", java.lang.Integer.valueOf(this.f16082g)).a("concreteTypeName", S2());
            java.lang.Class cls = this.f16083h;
            if (cls != null) {
                a9.a("concreteType.class", cls.getCanonicalName());
            }
            com.google.android.gms.common.server.response.FastJsonResponse.a aVar = this.f16086k;
            if (aVar != null) {
                a9.a("converterName", aVar.getClass().getCanonicalName());
            }
            return a9.toString();
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(android.os.Parcel parcel, int i9) {
            int i10 = this.f16076a;
            int a9 = A3.b.a(parcel);
            A3.b.n(parcel, 1, i10);
            A3.b.n(parcel, 2, this.f16077b);
            A3.b.c(parcel, 3, this.f16078c);
            A3.b.n(parcel, 4, this.f16079d);
            A3.b.c(parcel, 5, this.f16080e);
            A3.b.w(parcel, 6, this.f16081f, false);
            A3.b.n(parcel, 7, O2());
            A3.b.w(parcel, 8, S2(), false);
            A3.b.u(parcel, 9, P2(), i9, false);
            A3.b.b(parcel, a9);
        }

        protected Field(int i9, boolean z9, int i10, boolean z10, java.lang.String str, int i11, java.lang.Class cls, com.google.android.gms.common.server.response.FastJsonResponse.a aVar) {
            this.f16076a = 1;
            this.f16077b = i9;
            this.f16078c = z9;
            this.f16079d = i10;
            this.f16080e = z10;
            this.f16081f = str;
            this.f16082g = i11;
            this.f16083h = cls;
            if (cls == null) {
                this.f16084i = null;
            } else {
                this.f16084i = cls.getCanonicalName();
            }
            this.f16086k = aVar;
        }
    }
}
