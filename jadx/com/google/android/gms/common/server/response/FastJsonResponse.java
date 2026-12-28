package com.google.android.gms.common.server.response;

import android.os.Parcel;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.server.converter.zaa;
import com.google.android.gms.common.util.m;
import com.google.android.gms.common.util.n;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import z3.AbstractC2544i;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class FastJsonResponse {

    public interface a {
        Object Y(Object obj);
    }

    protected static final Object p(Field field, Object obj) {
        return field.f13003k != null ? field.R2(obj) : obj;
    }

    private static final void q(StringBuilder sb, Field field, Object obj) {
        int i5 = field.f12994b;
        if (i5 == 11) {
            Class cls = field.f13000h;
            AbstractC2546k.l(cls);
            sb.append(((FastJsonResponse) cls.cast(obj)).toString());
        } else {
            if (i5 != 7) {
                sb.append(obj);
                return;
            }
            sb.append("\"");
            sb.append(m.a((String) obj));
            sb.append("\"");
        }
    }

    public abstract Map i();

    protected Object l(Field field) {
        String str = field.f12998f;
        if (field.f13000h == null) {
            return m(str);
        }
        AbstractC2546k.r(m(str) == null, "Concrete field shouldn't be value object: %s", field.f12998f);
        try {
            return getClass().getMethod("get" + Character.toUpperCase(str.charAt(0)) + str.substring(1), null).invoke(this, null);
        } catch (Exception e5) {
            throw new RuntimeException(e5);
        }
    }

    protected abstract Object m(String str);

    protected boolean n(Field field) {
        if (field.f12996d != 11) {
            return o(field.f12998f);
        }
        if (field.f12997e) {
            throw new UnsupportedOperationException("Concrete type arrays not supported");
        }
        throw new UnsupportedOperationException("Concrete types not supported");
    }

    protected abstract boolean o(String str);

    public String toString() {
        Map i5 = i();
        StringBuilder sb = new StringBuilder(100);
        for (String str : i5.keySet()) {
            Field field = (Field) i5.get(str);
            if (n(field)) {
                Object p5 = p(field, l(field));
                if (sb.length() == 0) {
                    sb.append("{");
                } else {
                    sb.append(",");
                }
                sb.append("\"");
                sb.append(str);
                sb.append("\":");
                if (p5 != null) {
                    switch (field.f12996d) {
                        case 8:
                            sb.append("\"");
                            sb.append(com.google.android.gms.common.util.c.a((byte[]) p5));
                            sb.append("\"");
                            break;
                        case 9:
                            sb.append("\"");
                            sb.append(com.google.android.gms.common.util.c.b((byte[]) p5));
                            sb.append("\"");
                            break;
                        case 10:
                            n.a(sb, (HashMap) p5);
                            break;
                        default:
                            if (field.f12995c) {
                                ArrayList arrayList = (ArrayList) p5;
                                sb.append("[");
                                int size = arrayList.size();
                                for (int i6 = 0; i6 < size; i6++) {
                                    if (i6 > 0) {
                                        sb.append(",");
                                    }
                                    Object obj = arrayList.get(i6);
                                    if (obj != null) {
                                        q(sb, field, obj);
                                    }
                                }
                                sb.append("]");
                                break;
                            } else {
                                q(sb, field, p5);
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

    public static class Field<I, O> extends AbstractSafeParcelable {
        public static final com.google.android.gms.common.server.response.a CREATOR = new com.google.android.gms.common.server.response.a();

        /* renamed from: a, reason: collision with root package name */
        private final int f12993a;

        /* renamed from: b, reason: collision with root package name */
        protected final int f12994b;

        /* renamed from: c, reason: collision with root package name */
        protected final boolean f12995c;

        /* renamed from: d, reason: collision with root package name */
        protected final int f12996d;

        /* renamed from: e, reason: collision with root package name */
        protected final boolean f12997e;

        /* renamed from: f, reason: collision with root package name */
        protected final String f12998f;

        /* renamed from: g, reason: collision with root package name */
        protected final int f12999g;

        /* renamed from: h, reason: collision with root package name */
        protected final Class f13000h;

        /* renamed from: i, reason: collision with root package name */
        protected final String f13001i;

        /* renamed from: j, reason: collision with root package name */
        private zan f13002j;

        /* renamed from: k, reason: collision with root package name */
        private final a f13003k;

        Field(int i5, int i6, boolean z5, int i7, boolean z6, String str, int i8, String str2, zaa zaaVar) {
            this.f12993a = i5;
            this.f12994b = i6;
            this.f12995c = z5;
            this.f12996d = i7;
            this.f12997e = z6;
            this.f12998f = str;
            this.f12999g = i8;
            if (str2 == null) {
                this.f13000h = null;
                this.f13001i = null;
            } else {
                this.f13000h = SafeParcelResponse.class;
                this.f13001i = str2;
            }
            if (zaaVar == null) {
                this.f13003k = null;
            } else {
                this.f13003k = zaaVar.J2();
            }
        }

        public static Field I2(String str, int i5) {
            return new Field(8, false, 8, false, str, i5, null, null);
        }

        public static Field J2(String str, int i5, Class cls) {
            return new Field(11, false, 11, false, str, i5, cls, null);
        }

        public static Field K2(String str, int i5, Class cls) {
            return new Field(11, true, 11, true, str, i5, cls, null);
        }

        public static Field L2(String str, int i5) {
            return new Field(0, false, 0, false, str, i5, null, null);
        }

        public static Field M2(String str, int i5) {
            return new Field(7, false, 7, false, str, i5, null, null);
        }

        public static Field N2(String str, int i5) {
            return new Field(7, true, 7, true, str, i5, null, null);
        }

        public int O2() {
            return this.f12999g;
        }

        final zaa P2() {
            a aVar = this.f13003k;
            if (aVar == null) {
                return null;
            }
            return zaa.I2(aVar);
        }

        public final Object R2(Object obj) {
            AbstractC2546k.l(this.f13003k);
            return this.f13003k.Y(obj);
        }

        final String S2() {
            String str = this.f13001i;
            if (str == null) {
                return null;
            }
            return str;
        }

        public final Map T2() {
            AbstractC2546k.l(this.f13001i);
            AbstractC2546k.l(this.f13002j);
            return (Map) AbstractC2546k.l(this.f13002j.J2(this.f13001i));
        }

        public final void U2(zan zanVar) {
            this.f13002j = zanVar;
        }

        public final boolean V2() {
            return this.f13003k != null;
        }

        public final String toString() {
            AbstractC2544i.a a5 = AbstractC2544i.c(this).a("versionCode", Integer.valueOf(this.f12993a)).a("typeIn", Integer.valueOf(this.f12994b)).a("typeInArray", Boolean.valueOf(this.f12995c)).a("typeOut", Integer.valueOf(this.f12996d)).a("typeOutArray", Boolean.valueOf(this.f12997e)).a("outputFieldName", this.f12998f).a("safeParcelFieldId", Integer.valueOf(this.f12999g)).a("concreteTypeName", S2());
            Class cls = this.f13000h;
            if (cls != null) {
                a5.a("concreteType.class", cls.getCanonicalName());
            }
            a aVar = this.f13003k;
            if (aVar != null) {
                a5.a("converterName", aVar.getClass().getCanonicalName());
            }
            return a5.toString();
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i5) {
            int i6 = this.f12993a;
            int a5 = A3.b.a(parcel);
            A3.b.n(parcel, 1, i6);
            A3.b.n(parcel, 2, this.f12994b);
            A3.b.c(parcel, 3, this.f12995c);
            A3.b.n(parcel, 4, this.f12996d);
            A3.b.c(parcel, 5, this.f12997e);
            A3.b.w(parcel, 6, this.f12998f, false);
            A3.b.n(parcel, 7, O2());
            A3.b.w(parcel, 8, S2(), false);
            A3.b.u(parcel, 9, P2(), i5, false);
            A3.b.b(parcel, a5);
        }

        protected Field(int i5, boolean z5, int i6, boolean z6, String str, int i7, Class cls, a aVar) {
            this.f12993a = 1;
            this.f12994b = i5;
            this.f12995c = z5;
            this.f12996d = i6;
            this.f12997e = z6;
            this.f12998f = str;
            this.f12999g = i7;
            this.f13000h = cls;
            if (cls == null) {
                this.f13001i = null;
            } else {
                this.f13001i = cls.getCanonicalName();
            }
            this.f13003k = aVar;
        }
    }
}
