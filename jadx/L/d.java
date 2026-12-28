package L;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    private final Shader f1199a;

    /* renamed from: b, reason: collision with root package name */
    private final ColorStateList f1200b;

    /* renamed from: c, reason: collision with root package name */
    private int f1201c;

    private d(Shader shader, ColorStateList colorStateList, int i5) {
        this.f1199a = shader;
        this.f1200b = colorStateList;
        this.f1201c = i5;
    }

    private static d a(Resources resources, int i5, Resources.Theme theme) {
        int next;
        XmlResourceParser xml = resources.getXml(i5);
        AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
        do {
            next = xml.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        String name = xml.getName();
        name.getClass();
        if (name.equals("gradient")) {
            return d(f.b(resources, xml, asAttributeSet, theme));
        }
        if (name.equals("selector")) {
            return c(c.b(resources, xml, asAttributeSet, theme));
        }
        throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
    }

    static d b(int i5) {
        return new d(null, null, i5);
    }

    static d c(ColorStateList colorStateList) {
        return new d(null, colorStateList, colorStateList.getDefaultColor());
    }

    static d d(Shader shader) {
        return new d(shader, null, 0);
    }

    public static d g(Resources resources, int i5, Resources.Theme theme) {
        try {
            return a(resources, i5, theme);
        } catch (Exception e5) {
            Log.e("ComplexColorCompat", "Failed to inflate ComplexColor.", e5);
            return null;
        }
    }

    public int e() {
        return this.f1201c;
    }

    public Shader f() {
        return this.f1199a;
    }

    public boolean h() {
        return this.f1199a != null;
    }

    public boolean i() {
        ColorStateList colorStateList;
        return this.f1199a == null && (colorStateList = this.f1200b) != null && colorStateList.isStateful();
    }

    public boolean j(int[] iArr) {
        if (!i()) {
            return false;
        }
        ColorStateList colorStateList = this.f1200b;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        if (colorForState == this.f1201c) {
            return false;
        }
        this.f1201c = colorForState;
        return true;
    }

    public void k(int i5) {
        this.f1201c = i5;
    }

    public boolean l() {
        return h() || this.f1201c != 0;
    }
}
