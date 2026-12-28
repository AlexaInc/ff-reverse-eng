package androidx.appcompat.view;

import W.AbstractC0354b;
import W.AbstractC0399y;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.appcompat.widget.E;
import androidx.appcompat.widget.W;
import com.appff.haptic.base.Utils;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import n.j;
import org.xmlpull.v1.XmlPullParserException;
import s.MenuItemC2353c;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class g extends MenuInflater {

    /* renamed from: e, reason: collision with root package name */
    static final Class[] f4395e;

    /* renamed from: f, reason: collision with root package name */
    static final Class[] f4396f;

    /* renamed from: a, reason: collision with root package name */
    final Object[] f4397a;

    /* renamed from: b, reason: collision with root package name */
    final Object[] f4398b;

    /* renamed from: c, reason: collision with root package name */
    Context f4399c;

    /* renamed from: d, reason: collision with root package name */
    private Object f4400d;

    private static class a implements MenuItem.OnMenuItemClickListener {

        /* renamed from: c, reason: collision with root package name */
        private static final Class[] f4401c = {MenuItem.class};

        /* renamed from: a, reason: collision with root package name */
        private Object f4402a;

        /* renamed from: b, reason: collision with root package name */
        private Method f4403b;

        public a(Object obj, String str) {
            this.f4402a = obj;
            Class<?> cls = obj.getClass();
            try {
                this.f4403b = cls.getMethod(str, f4401c);
            } catch (Exception e5) {
                InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str + " in class " + cls.getName());
                inflateException.initCause(e5);
                throw inflateException;
            }
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            try {
                if (this.f4403b.getReturnType() == Boolean.TYPE) {
                    return ((Boolean) this.f4403b.invoke(this.f4402a, menuItem)).booleanValue();
                }
                this.f4403b.invoke(this.f4402a, menuItem);
                return true;
            } catch (Exception e5) {
                throw new RuntimeException(e5);
            }
        }
    }

    private class b {

        /* renamed from: A, reason: collision with root package name */
        AbstractC0354b f4404A;

        /* renamed from: B, reason: collision with root package name */
        private CharSequence f4405B;

        /* renamed from: C, reason: collision with root package name */
        private CharSequence f4406C;

        /* renamed from: D, reason: collision with root package name */
        private ColorStateList f4407D = null;

        /* renamed from: E, reason: collision with root package name */
        private PorterDuff.Mode f4408E = null;

        /* renamed from: a, reason: collision with root package name */
        private Menu f4410a;

        /* renamed from: b, reason: collision with root package name */
        private int f4411b;

        /* renamed from: c, reason: collision with root package name */
        private int f4412c;

        /* renamed from: d, reason: collision with root package name */
        private int f4413d;

        /* renamed from: e, reason: collision with root package name */
        private int f4414e;

        /* renamed from: f, reason: collision with root package name */
        private boolean f4415f;

        /* renamed from: g, reason: collision with root package name */
        private boolean f4416g;

        /* renamed from: h, reason: collision with root package name */
        private boolean f4417h;

        /* renamed from: i, reason: collision with root package name */
        private int f4418i;

        /* renamed from: j, reason: collision with root package name */
        private int f4419j;

        /* renamed from: k, reason: collision with root package name */
        private CharSequence f4420k;

        /* renamed from: l, reason: collision with root package name */
        private CharSequence f4421l;

        /* renamed from: m, reason: collision with root package name */
        private int f4422m;

        /* renamed from: n, reason: collision with root package name */
        private char f4423n;

        /* renamed from: o, reason: collision with root package name */
        private int f4424o;

        /* renamed from: p, reason: collision with root package name */
        private char f4425p;

        /* renamed from: q, reason: collision with root package name */
        private int f4426q;

        /* renamed from: r, reason: collision with root package name */
        private int f4427r;

        /* renamed from: s, reason: collision with root package name */
        private boolean f4428s;

        /* renamed from: t, reason: collision with root package name */
        private boolean f4429t;

        /* renamed from: u, reason: collision with root package name */
        private boolean f4430u;

        /* renamed from: v, reason: collision with root package name */
        private int f4431v;

        /* renamed from: w, reason: collision with root package name */
        private int f4432w;

        /* renamed from: x, reason: collision with root package name */
        private String f4433x;

        /* renamed from: y, reason: collision with root package name */
        private String f4434y;

        /* renamed from: z, reason: collision with root package name */
        private String f4435z;

        public b(Menu menu) {
            this.f4410a = menu;
            h();
        }

        private char c(String str) {
            if (str == null) {
                return (char) 0;
            }
            return str.charAt(0);
        }

        private Object e(String str, Class[] clsArr, Object[] objArr) {
            try {
                Constructor<?> constructor = Class.forName(str, false, g.this.f4399c.getClassLoader()).getConstructor(clsArr);
                constructor.setAccessible(true);
                return constructor.newInstance(objArr);
            } catch (Exception e5) {
                Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e5);
                return null;
            }
        }

        private void i(MenuItem menuItem) {
            boolean z5 = false;
            menuItem.setChecked(this.f4428s).setVisible(this.f4429t).setEnabled(this.f4430u).setCheckable(this.f4427r >= 1).setTitleCondensed(this.f4421l).setIcon(this.f4422m);
            int i5 = this.f4431v;
            if (i5 >= 0) {
                menuItem.setShowAsAction(i5);
            }
            if (this.f4435z != null) {
                if (g.this.f4399c.isRestricted()) {
                    throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
                }
                menuItem.setOnMenuItemClickListener(new a(g.this.b(), this.f4435z));
            }
            if (this.f4427r >= 2) {
                if (menuItem instanceof androidx.appcompat.view.menu.g) {
                    ((androidx.appcompat.view.menu.g) menuItem).t(true);
                } else if (menuItem instanceof MenuItemC2353c) {
                    ((MenuItemC2353c) menuItem).h(true);
                }
            }
            String str = this.f4433x;
            if (str != null) {
                menuItem.setActionView((View) e(str, g.f4395e, g.this.f4397a));
                z5 = true;
            }
            int i6 = this.f4432w;
            if (i6 > 0) {
                if (z5) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
                } else {
                    menuItem.setActionView(i6);
                }
            }
            AbstractC0354b abstractC0354b = this.f4404A;
            if (abstractC0354b != null) {
                AbstractC0399y.a(menuItem, abstractC0354b);
            }
            AbstractC0399y.c(menuItem, this.f4405B);
            AbstractC0399y.g(menuItem, this.f4406C);
            AbstractC0399y.b(menuItem, this.f4423n, this.f4424o);
            AbstractC0399y.f(menuItem, this.f4425p, this.f4426q);
            PorterDuff.Mode mode = this.f4408E;
            if (mode != null) {
                AbstractC0399y.e(menuItem, mode);
            }
            ColorStateList colorStateList = this.f4407D;
            if (colorStateList != null) {
                AbstractC0399y.d(menuItem, colorStateList);
            }
        }

        public void a() {
            this.f4417h = true;
            i(this.f4410a.add(this.f4411b, this.f4418i, this.f4419j, this.f4420k));
        }

        public SubMenu b() {
            this.f4417h = true;
            SubMenu addSubMenu = this.f4410a.addSubMenu(this.f4411b, this.f4418i, this.f4419j, this.f4420k);
            i(addSubMenu.getItem());
            return addSubMenu;
        }

        public boolean d() {
            return this.f4417h;
        }

        public void f(AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = g.this.f4399c.obtainStyledAttributes(attributeSet, j.f22287o1);
            this.f4411b = obtainStyledAttributes.getResourceId(j.f22297q1, 0);
            this.f4412c = obtainStyledAttributes.getInt(j.f22307s1, 0);
            this.f4413d = obtainStyledAttributes.getInt(j.f22312t1, 0);
            this.f4414e = obtainStyledAttributes.getInt(j.f22317u1, 0);
            this.f4415f = obtainStyledAttributes.getBoolean(j.f22302r1, true);
            this.f4416g = obtainStyledAttributes.getBoolean(j.f22292p1, true);
            obtainStyledAttributes.recycle();
        }

        public void g(AttributeSet attributeSet) {
            W u5 = W.u(g.this.f4399c, attributeSet, j.f22322v1);
            this.f4418i = u5.n(j.f22337y1, 0);
            this.f4419j = (u5.k(j.f22098B1, this.f4412c) & (-65536)) | (u5.k(j.f22103C1, this.f4413d) & 65535);
            this.f4420k = u5.p(j.f22108D1);
            this.f4421l = u5.p(j.f22113E1);
            this.f4422m = u5.n(j.f22327w1, 0);
            this.f4423n = c(u5.o(j.f22118F1));
            this.f4424o = u5.k(j.f22153M1, Utils.CONTINUOUS_EVENT);
            this.f4425p = c(u5.o(j.f22123G1));
            this.f4426q = u5.k(j.f22173Q1, Utils.CONTINUOUS_EVENT);
            if (u5.s(j.f22128H1)) {
                this.f4427r = u5.a(j.f22128H1, false) ? 1 : 0;
            } else {
                this.f4427r = this.f4414e;
            }
            this.f4428s = u5.a(j.f22342z1, false);
            this.f4429t = u5.a(j.f22093A1, this.f4415f);
            this.f4430u = u5.a(j.f22332x1, this.f4416g);
            this.f4431v = u5.k(j.f22178R1, -1);
            this.f4435z = u5.o(j.f22133I1);
            this.f4432w = u5.n(j.f22138J1, 0);
            this.f4433x = u5.o(j.f22148L1);
            String o5 = u5.o(j.f22143K1);
            this.f4434y = o5;
            boolean z5 = o5 != null;
            if (z5 && this.f4432w == 0 && this.f4433x == null) {
                this.f4404A = (AbstractC0354b) e(o5, g.f4396f, g.this.f4398b);
            } else {
                if (z5) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                }
                this.f4404A = null;
            }
            this.f4405B = u5.p(j.f22158N1);
            this.f4406C = u5.p(j.f22183S1);
            if (u5.s(j.f22168P1)) {
                this.f4408E = E.e(u5.k(j.f22168P1, -1), this.f4408E);
            } else {
                this.f4408E = null;
            }
            if (u5.s(j.f22163O1)) {
                this.f4407D = u5.c(j.f22163O1);
            } else {
                this.f4407D = null;
            }
            u5.x();
            this.f4417h = false;
        }

        public void h() {
            this.f4411b = 0;
            this.f4412c = 0;
            this.f4413d = 0;
            this.f4414e = 0;
            this.f4415f = true;
            this.f4416g = true;
        }
    }

    static {
        Class[] clsArr = {Context.class};
        f4395e = clsArr;
        f4396f = clsArr;
    }

    public g(Context context) {
        super(context);
        this.f4399c = context;
        Object[] objArr = {context};
        this.f4397a = objArr;
        this.f4398b = objArr;
    }

    private Object a(Object obj) {
        return obj instanceof Activity ? obj : obj instanceof ContextWrapper ? a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0048, code lost:
    
        if (r15 == 2) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x004b, code lost:
    
        if (r15 == 3) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x004f, code lost:
    
        r15 = r13.getName();
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0053, code lost:
    
        if (r7 == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0059, code lost:
    
        if (r15.equals(r8) == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x005b, code lost:
    
        r8 = null;
        r7 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00b9, code lost:
    
        r15 = r13.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0062, code lost:
    
        if (r15.equals("group") == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0064, code lost:
    
        r0.h();
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006c, code lost:
    
        if (r15.equals("item") == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0072, code lost:
    
        if (r0.d() != false) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0074, code lost:
    
        r15 = r0.f4404A;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0076, code lost:
    
        if (r15 == null) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x007c, code lost:
    
        if (r15.a() == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x007e, code lost:
    
        r0.b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0082, code lost:
    
        r0.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x008a, code lost:
    
        if (r15.equals("menu") == false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x008c, code lost:
    
        r6 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x008e, code lost:
    
        if (r7 == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0091, code lost:
    
        r15 = r13.getName();
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0099, code lost:
    
        if (r15.equals("group") == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x009b, code lost:
    
        r0.f(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00a3, code lost:
    
        if (r15.equals("item") == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00a5, code lost:
    
        r0.g(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00ad, code lost:
    
        if (r15.equals("menu") == false) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00af, code lost:
    
        c(r13, r14, r0.b());
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00b7, code lost:
    
        r8 = r15;
        r7 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00c5, code lost:
    
        throw new java.lang.RuntimeException("Unexpected end of document");
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00c6, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x003b, code lost:
    
        r8 = null;
        r6 = false;
        r7 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0040, code lost:
    
        if (r6 != false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0042, code lost:
    
        if (r15 == 1) goto L61;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void c(org.xmlpull.v1.XmlPullParser r13, android.util.AttributeSet r14, android.view.Menu r15) {
        /*
            r12 = this;
            androidx.appcompat.view.g$b r0 = new androidx.appcompat.view.g$b
            r0.<init>(r15)
            int r15 = r13.getEventType()
        L9:
            r1 = 2
            java.lang.String r2 = "menu"
            r3 = 1
            if (r15 != r1) goto L35
            java.lang.String r15 = r13.getName()
            boolean r4 = r15.equals(r2)
            if (r4 == 0) goto L1e
            int r15 = r13.next()
            goto L3b
        L1e:
            java.lang.RuntimeException r13 = new java.lang.RuntimeException
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            java.lang.String r0 = "Expecting menu, got "
            r14.append(r0)
            r14.append(r15)
            java.lang.String r14 = r14.toString()
            r13.<init>(r14)
            throw r13
        L35:
            int r15 = r13.next()
            if (r15 != r3) goto L9
        L3b:
            r4 = 0
            r5 = 0
            r8 = r5
            r6 = 0
            r7 = 0
        L40:
            if (r6 != 0) goto Lc6
            if (r15 == r3) goto Lbe
            java.lang.String r9 = "item"
            java.lang.String r10 = "group"
            if (r15 == r1) goto L8e
            r11 = 3
            if (r15 == r11) goto L4f
            goto Lb9
        L4f:
            java.lang.String r15 = r13.getName()
            if (r7 == 0) goto L5e
            boolean r11 = r15.equals(r8)
            if (r11 == 0) goto L5e
            r8 = r5
            r7 = 0
            goto Lb9
        L5e:
            boolean r10 = r15.equals(r10)
            if (r10 == 0) goto L68
            r0.h()
            goto Lb9
        L68:
            boolean r9 = r15.equals(r9)
            if (r9 == 0) goto L86
            boolean r15 = r0.d()
            if (r15 != 0) goto Lb9
            W.b r15 = r0.f4404A
            if (r15 == 0) goto L82
            boolean r15 = r15.a()
            if (r15 == 0) goto L82
            r0.b()
            goto Lb9
        L82:
            r0.a()
            goto Lb9
        L86:
            boolean r15 = r15.equals(r2)
            if (r15 == 0) goto Lb9
            r6 = 1
            goto Lb9
        L8e:
            if (r7 == 0) goto L91
            goto Lb9
        L91:
            java.lang.String r15 = r13.getName()
            boolean r10 = r15.equals(r10)
            if (r10 == 0) goto L9f
            r0.f(r14)
            goto Lb9
        L9f:
            boolean r9 = r15.equals(r9)
            if (r9 == 0) goto La9
            r0.g(r14)
            goto Lb9
        La9:
            boolean r9 = r15.equals(r2)
            if (r9 == 0) goto Lb7
            android.view.SubMenu r15 = r0.b()
            r12.c(r13, r14, r15)
            goto Lb9
        Lb7:
            r8 = r15
            r7 = 1
        Lb9:
            int r15 = r13.next()
            goto L40
        Lbe:
            java.lang.RuntimeException r13 = new java.lang.RuntimeException
            java.lang.String r14 = "Unexpected end of document"
            r13.<init>(r14)
            throw r13
        Lc6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.view.g.c(org.xmlpull.v1.XmlPullParser, android.util.AttributeSet, android.view.Menu):void");
    }

    Object b() {
        if (this.f4400d == null) {
            this.f4400d = a(this.f4399c);
        }
        return this.f4400d;
    }

    @Override // android.view.MenuInflater
    public void inflate(int i5, Menu menu) {
        if (!(menu instanceof O.a)) {
            super.inflate(i5, menu);
            return;
        }
        XmlResourceParser xmlResourceParser = null;
        boolean z5 = false;
        try {
            try {
                xmlResourceParser = this.f4399c.getResources().getLayout(i5);
                AttributeSet asAttributeSet = Xml.asAttributeSet(xmlResourceParser);
                if (menu instanceof androidx.appcompat.view.menu.e) {
                    androidx.appcompat.view.menu.e eVar = (androidx.appcompat.view.menu.e) menu;
                    if (eVar.F()) {
                        eVar.e0();
                        z5 = true;
                    }
                }
                c(xmlResourceParser, asAttributeSet, menu);
                if (z5) {
                    ((androidx.appcompat.view.menu.e) menu).d0();
                }
                if (xmlResourceParser != null) {
                    xmlResourceParser.close();
                }
            } catch (IOException e5) {
                throw new InflateException("Error inflating menu XML", e5);
            } catch (XmlPullParserException e6) {
                throw new InflateException("Error inflating menu XML", e6);
            }
        } catch (Throwable th) {
            if (z5) {
                ((androidx.appcompat.view.menu.e) menu).d0();
            }
            if (xmlResourceParser != null) {
                xmlResourceParser.close();
            }
            throw th;
        }
    }
}
