package o6;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class m {

    /* renamed from: b, reason: collision with root package name */
    private static final java.util.Map f29837b = new java.util.HashMap();

    /* renamed from: c, reason: collision with root package name */
    public static final o6.m f29838c = new o6.m("profile");

    /* renamed from: d, reason: collision with root package name */
    public static final o6.m f29839d = new o6.m("friends");

    /* renamed from: e, reason: collision with root package name */
    public static final o6.m f29840e = new o6.m("groups");

    /* renamed from: f, reason: collision with root package name */
    public static final o6.m f29841f = new o6.m("message.write");

    /* renamed from: g, reason: collision with root package name */
    public static final o6.m f29842g = new o6.m("openid");

    /* renamed from: h, reason: collision with root package name */
    public static final o6.m f29843h = new o6.m("email");

    /* renamed from: i, reason: collision with root package name */
    public static final o6.m f29844i = new o6.m("phone");

    /* renamed from: j, reason: collision with root package name */
    public static final o6.m f29845j = new o6.m("gender");

    /* renamed from: k, reason: collision with root package name */
    public static final o6.m f29846k = new o6.m("birthdate");

    /* renamed from: l, reason: collision with root package name */
    public static final o6.m f29847l = new o6.m("address");

    /* renamed from: m, reason: collision with root package name */
    public static final o6.m f29848m = new o6.m("real_name");

    /* renamed from: n, reason: collision with root package name */
    public static final o6.m f29849n = new o6.m("onetime.share");

    /* renamed from: o, reason: collision with root package name */
    public static final o6.m f29850o = new o6.m("openchat.term.agreement.status");

    /* renamed from: p, reason: collision with root package name */
    public static final o6.m f29851p = new o6.m("openchat.create.join");

    /* renamed from: q, reason: collision with root package name */
    public static final o6.m f29852q = new o6.m("openchat.info");

    /* renamed from: r, reason: collision with root package name */
    public static final o6.m f29853r = new o6.m("openchatplug.managament");

    /* renamed from: s, reason: collision with root package name */
    public static final o6.m f29854s = new o6.m("openchatplug.info");

    /* renamed from: t, reason: collision with root package name */
    public static final o6.m f29855t = new o6.m("openchatplug.profile");

    /* renamed from: u, reason: collision with root package name */
    public static final o6.m f29856u = new o6.m("openchatplug.send.message");

    /* renamed from: v, reason: collision with root package name */
    public static final o6.m f29857v = new o6.m("openchatplug.receive.message.and.event");

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f29858a;

    public m(java.lang.String str) {
        this.f29858a = str;
        f29837b.put(str, this);
    }

    public static java.util.List a(java.util.List list) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((o6.m) it.next()).f29858a);
        }
        return arrayList;
    }

    public static java.util.List b(java.util.List list) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.Iterator it = list.iterator();
        while (it.hasNext()) {
            java.lang.String str = (java.lang.String) it.next();
            o6.m c9 = c(str);
            if (c9 != null) {
                arrayList.add(c9);
            } else {
                arrayList.add(new o6.m(str));
            }
        }
        return arrayList;
    }

    public static o6.m c(java.lang.String str) {
        return (o6.m) f29837b.get(str);
    }

    public static java.lang.String d(java.util.List list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        return android.text.TextUtils.join(" ", a(list));
    }

    public static java.util.List e(java.lang.String str) {
        return android.text.TextUtils.isEmpty(str) ? java.util.Collections.EMPTY_LIST : b(java.util.Arrays.asList(str.split(" ")));
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f29858a.equals(((o6.m) obj).f29858a);
    }

    public int hashCode() {
        return this.f29858a.hashCode();
    }

    public java.lang.String toString() {
        return "Scope{code='" + this.f29858a + "'}";
    }
}
