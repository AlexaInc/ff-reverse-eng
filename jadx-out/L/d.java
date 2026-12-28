package L;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    private final android.graphics.Shader f2024a;

    /* renamed from: b, reason: collision with root package name */
    private final android.content.res.ColorStateList f2025b;

    /* renamed from: c, reason: collision with root package name */
    private int f2026c;

    private d(android.graphics.Shader shader, android.content.res.ColorStateList colorStateList, int i9) {
        this.f2024a = shader;
        this.f2025b = colorStateList;
        this.f2026c = i9;
    }

    private static L.d a(android.content.res.Resources resources, int i9, android.content.res.Resources.Theme theme) {
        int next;
        android.content.res.XmlResourceParser xml = resources.getXml(i9);
        android.util.AttributeSet asAttributeSet = android.util.Xml.asAttributeSet(xml);
        do {
            next = xml.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new org.xmlpull.v1.XmlPullParserException("No start tag found");
        }
        java.lang.String name = xml.getName();
        name.getClass();
        if (name.equals("gradient")) {
            return d(L.f.b(resources, xml, asAttributeSet, theme));
        }
        if (name.equals("selector")) {
            return c(L.c.b(resources, xml, asAttributeSet, theme));
        }
        throw new org.xmlpull.v1.XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
    }

    static L.d b(int i9) {
        return new L.d(null, null, i9);
    }

    static L.d c(android.content.res.ColorStateList colorStateList) {
        return new L.d(null, colorStateList, colorStateList.getDefaultColor());
    }

    static L.d d(android.graphics.Shader shader) {
        return new L.d(shader, null, 0);
    }

    public static L.d g(android.content.res.Resources resources, int i9, android.content.res.Resources.Theme theme) {
        try {
            return a(resources, i9, theme);
        } catch (java.lang.Exception e9) {
            android.util.Log.e("ComplexColorCompat", "Failed to inflate ComplexColor.", e9);
            return null;
        }
    }

    public int e() {
        return this.f2026c;
    }

    public android.graphics.Shader f() {
        return this.f2024a;
    }

    public boolean h() {
        return this.f2024a != null;
    }

    public boolean i() {
        android.content.res.ColorStateList colorStateList;
        return this.f2024a == null && (colorStateList = this.f2025b) != null && colorStateList.isStateful();
    }

    public boolean j(int[] iArr) {
        if (!i()) {
            return false;
        }
        android.content.res.ColorStateList colorStateList = this.f2025b;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        if (colorForState == this.f2026c) {
            return false;
        }
        this.f2026c = colorForState;
        return true;
    }

    public void k(int i9) {
        this.f2026c = i9;
    }

    public boolean l() {
        return h() || this.f2026c != 0;
    }
}
