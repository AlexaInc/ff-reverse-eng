package E0;

import C0.k;
import G0.g;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class d {

    /* renamed from: e, reason: collision with root package name */
    public static final b f358e = new b(null);

    /* renamed from: a, reason: collision with root package name */
    public final String f359a;

    /* renamed from: b, reason: collision with root package name */
    public final Map f360b;

    /* renamed from: c, reason: collision with root package name */
    public final Set f361c;

    /* renamed from: d, reason: collision with root package name */
    public final Set f362d;

    public static final class a {

        /* renamed from: h, reason: collision with root package name */
        public static final C0013a f363h = new C0013a(null);

        /* renamed from: a, reason: collision with root package name */
        public final String f364a;

        /* renamed from: b, reason: collision with root package name */
        public final String f365b;

        /* renamed from: c, reason: collision with root package name */
        public final boolean f366c;

        /* renamed from: d, reason: collision with root package name */
        public final int f367d;

        /* renamed from: e, reason: collision with root package name */
        public final String f368e;

        /* renamed from: f, reason: collision with root package name */
        public final int f369f;

        /* renamed from: g, reason: collision with root package name */
        public final int f370g;

        /* renamed from: E0.d$a$a, reason: collision with other inner class name */
        public static final class C0013a {
            public /* synthetic */ C0013a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private final boolean a(String str) {
                if (str.length() == 0) {
                    return false;
                }
                int i5 = 0;
                int i6 = 0;
                int i7 = 0;
                while (i5 < str.length()) {
                    char charAt = str.charAt(i5);
                    int i8 = i7 + 1;
                    if (i7 == 0 && charAt != '(') {
                        return false;
                    }
                    if (charAt == '(') {
                        i6++;
                    } else if (charAt == ')' && i6 - 1 == 0 && i7 != str.length() - 1) {
                        return false;
                    }
                    i5++;
                    i7 = i8;
                }
                return i6 == 0;
            }

            public final boolean b(String str, String str2) {
                Intrinsics.checkNotNullParameter(str, "current");
                if (Intrinsics.a(str, str2)) {
                    return true;
                }
                if (!a(str)) {
                    return false;
                }
                String substring = str.substring(1, str.length() - 1);
                Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                return Intrinsics.a(StringsKt.M0(substring).toString(), str2);
            }

            private C0013a() {
            }
        }

        public a(String str, String str2, boolean z5, int i5, String str3, int i6) {
            Intrinsics.checkNotNullParameter(str, "name");
            Intrinsics.checkNotNullParameter(str2, "type");
            this.f364a = str;
            this.f365b = str2;
            this.f366c = z5;
            this.f367d = i5;
            this.f368e = str3;
            this.f369f = i6;
            this.f370g = a(str2);
        }

        private final int a(String str) {
            if (str == null) {
                return 5;
            }
            Locale locale = Locale.US;
            Intrinsics.checkNotNullExpressionValue(locale, "US");
            String upperCase = str.toUpperCase(locale);
            Intrinsics.checkNotNullExpressionValue(upperCase, "this as java.lang.String).toUpperCase(locale)");
            if (StringsKt.P(upperCase, "INT", false, 2, (Object) null)) {
                return 3;
            }
            if (StringsKt.P(upperCase, "CHAR", false, 2, (Object) null) || StringsKt.P(upperCase, "CLOB", false, 2, (Object) null) || StringsKt.P(upperCase, "TEXT", false, 2, (Object) null)) {
                return 2;
            }
            if (StringsKt.P(upperCase, "BLOB", false, 2, (Object) null)) {
                return 5;
            }
            return (StringsKt.P(upperCase, "REAL", false, 2, (Object) null) || StringsKt.P(upperCase, "FLOA", false, 2, (Object) null) || StringsKt.P(upperCase, "DOUB", false, 2, (Object) null)) ? 4 : 1;
        }

        public boolean equals(Object obj) {
            String str;
            String str2;
            String str3;
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a) || this.f367d != ((a) obj).f367d) {
                return false;
            }
            a aVar = (a) obj;
            if (!Intrinsics.a(this.f364a, aVar.f364a) || this.f366c != aVar.f366c) {
                return false;
            }
            if (this.f369f == 1 && aVar.f369f == 2 && (str3 = this.f368e) != null && !f363h.b(str3, aVar.f368e)) {
                return false;
            }
            if (this.f369f == 2 && aVar.f369f == 1 && (str2 = aVar.f368e) != null && !f363h.b(str2, this.f368e)) {
                return false;
            }
            int i5 = this.f369f;
            return (i5 == 0 || i5 != aVar.f369f || ((str = this.f368e) == null ? aVar.f368e == null : f363h.b(str, aVar.f368e))) && this.f370g == aVar.f370g;
        }

        public int hashCode() {
            return (((((this.f364a.hashCode() * 31) + this.f370g) * 31) + (this.f366c ? 1231 : 1237)) * 31) + this.f367d;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("Column{name='");
            sb.append(this.f364a);
            sb.append("', type='");
            sb.append(this.f365b);
            sb.append("', affinity='");
            sb.append(this.f370g);
            sb.append("', notNull=");
            sb.append(this.f366c);
            sb.append(", primaryKeyPosition=");
            sb.append(this.f367d);
            sb.append(", defaultValue='");
            String str = this.f368e;
            if (str == null) {
                str = "undefined";
            }
            sb.append(str);
            sb.append("'}");
            return sb.toString();
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final d a(g gVar, String str) {
            Intrinsics.checkNotNullParameter(gVar, "database");
            Intrinsics.checkNotNullParameter(str, "tableName");
            return E0.e.f(gVar, str);
        }

        private b() {
        }
    }

    public static final class c {

        /* renamed from: a, reason: collision with root package name */
        public final String f371a;

        /* renamed from: b, reason: collision with root package name */
        public final String f372b;

        /* renamed from: c, reason: collision with root package name */
        public final String f373c;

        /* renamed from: d, reason: collision with root package name */
        public final List f374d;

        /* renamed from: e, reason: collision with root package name */
        public final List f375e;

        public c(String str, String str2, String str3, List list, List list2) {
            Intrinsics.checkNotNullParameter(str, "referenceTable");
            Intrinsics.checkNotNullParameter(str2, "onDelete");
            Intrinsics.checkNotNullParameter(str3, "onUpdate");
            Intrinsics.checkNotNullParameter(list, "columnNames");
            Intrinsics.checkNotNullParameter(list2, "referenceColumnNames");
            this.f371a = str;
            this.f372b = str2;
            this.f373c = str3;
            this.f374d = list;
            this.f375e = list2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (Intrinsics.a(this.f371a, cVar.f371a) && Intrinsics.a(this.f372b, cVar.f372b) && Intrinsics.a(this.f373c, cVar.f373c) && Intrinsics.a(this.f374d, cVar.f374d)) {
                return Intrinsics.a(this.f375e, cVar.f375e);
            }
            return false;
        }

        public int hashCode() {
            return (((((((this.f371a.hashCode() * 31) + this.f372b.hashCode()) * 31) + this.f373c.hashCode()) * 31) + this.f374d.hashCode()) * 31) + this.f375e.hashCode();
        }

        public String toString() {
            return "ForeignKey{referenceTable='" + this.f371a + "', onDelete='" + this.f372b + " +', onUpdate='" + this.f373c + "', columnNames=" + this.f374d + ", referenceColumnNames=" + this.f375e + '}';
        }
    }

    /* renamed from: E0.d$d, reason: collision with other inner class name */
    public static final class C0014d implements Comparable {

        /* renamed from: a, reason: collision with root package name */
        private final int f376a;

        /* renamed from: b, reason: collision with root package name */
        private final int f377b;

        /* renamed from: c, reason: collision with root package name */
        private final String f378c;

        /* renamed from: d, reason: collision with root package name */
        private final String f379d;

        public C0014d(int i5, int i6, String str, String str2) {
            Intrinsics.checkNotNullParameter(str, "from");
            Intrinsics.checkNotNullParameter(str2, "to");
            this.f376a = i5;
            this.f377b = i6;
            this.f378c = str;
            this.f379d = str2;
        }

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(C0014d c0014d) {
            Intrinsics.checkNotNullParameter(c0014d, "other");
            int i5 = this.f376a - c0014d.f376a;
            return i5 == 0 ? this.f377b - c0014d.f377b : i5;
        }

        public final String b() {
            return this.f378c;
        }

        public final int c() {
            return this.f376a;
        }

        public final String d() {
            return this.f379d;
        }
    }

    public static final class e {

        /* renamed from: e, reason: collision with root package name */
        public static final a f380e = new a(null);

        /* renamed from: a, reason: collision with root package name */
        public final String f381a;

        /* renamed from: b, reason: collision with root package name */
        public final boolean f382b;

        /* renamed from: c, reason: collision with root package name */
        public final List f383c;

        /* renamed from: d, reason: collision with root package name */
        public List f384d;

        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private a() {
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object, java.util.Collection, java.util.List] */
        /* JADX WARN: Type inference failed for: r5v1, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r5v2, types: [java.util.ArrayList] */
        public e(String str, boolean z5, List list, List list2) {
            Intrinsics.checkNotNullParameter(str, "name");
            Intrinsics.checkNotNullParameter(list, "columns");
            Intrinsics.checkNotNullParameter((Object) list2, "orders");
            this.f381a = str;
            this.f382b = z5;
            this.f383c = list;
            this.f384d = list2;
            if (list2.isEmpty()) {
                int size = list.size();
                list2 = new ArrayList(size);
                for (int i5 = 0; i5 < size; i5++) {
                    list2.add(k.ASC.name());
                }
            }
            this.f384d = list2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            if (this.f382b == eVar.f382b && Intrinsics.a(this.f383c, eVar.f383c) && Intrinsics.a(this.f384d, eVar.f384d)) {
                return StringsKt.J(this.f381a, "index_", false, 2, (Object) null) ? StringsKt.J(eVar.f381a, "index_", false, 2, (Object) null) : Intrinsics.a(this.f381a, eVar.f381a);
            }
            return false;
        }

        public int hashCode() {
            return ((((((StringsKt.J(this.f381a, "index_", false, 2, (Object) null) ? -1184239155 : this.f381a.hashCode()) * 31) + (this.f382b ? 1 : 0)) * 31) + this.f383c.hashCode()) * 31) + this.f384d.hashCode();
        }

        public String toString() {
            return "Index{name='" + this.f381a + "', unique=" + this.f382b + ", columns=" + this.f383c + ", orders=" + this.f384d + "'}";
        }
    }

    public d(String str, Map map, Set set, Set set2) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(map, "columns");
        Intrinsics.checkNotNullParameter(set, "foreignKeys");
        this.f359a = str;
        this.f360b = map;
        this.f361c = set;
        this.f362d = set2;
    }

    public static final d a(g gVar, String str) {
        return f358e.a(gVar, str);
    }

    public boolean equals(Object obj) {
        Set set;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (!Intrinsics.a(this.f359a, dVar.f359a) || !Intrinsics.a(this.f360b, dVar.f360b) || !Intrinsics.a(this.f361c, dVar.f361c)) {
            return false;
        }
        Set set2 = this.f362d;
        if (set2 == null || (set = dVar.f362d) == null) {
            return true;
        }
        return Intrinsics.a(set2, set);
    }

    public int hashCode() {
        return (((this.f359a.hashCode() * 31) + this.f360b.hashCode()) * 31) + this.f361c.hashCode();
    }

    public String toString() {
        return "TableInfo{name='" + this.f359a + "', columns=" + this.f360b + ", foreignKeys=" + this.f361c + ", indices=" + this.f362d + '}';
    }
}
