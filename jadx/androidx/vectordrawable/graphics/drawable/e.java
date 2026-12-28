package androidx.vectordrawable.graphics.drawable;

import L.k;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import y.C2504a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class e extends i implements Animatable {

    /* renamed from: b, reason: collision with root package name */
    private c f8488b;

    /* renamed from: c, reason: collision with root package name */
    private Context f8489c;

    /* renamed from: d, reason: collision with root package name */
    private ArgbEvaluator f8490d;

    /* renamed from: e, reason: collision with root package name */
    d f8491e;

    /* renamed from: f, reason: collision with root package name */
    private Animator.AnimatorListener f8492f;

    /* renamed from: g, reason: collision with root package name */
    ArrayList f8493g;

    /* renamed from: h, reason: collision with root package name */
    final Drawable.Callback f8494h;

    class a implements Drawable.Callback {
        a() {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
            e.this.invalidateSelf();
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(Drawable drawable, Runnable runnable, long j5) {
            e.this.scheduleSelf(runnable, j5);
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            e.this.unscheduleSelf(runnable);
        }
    }

    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ArrayList arrayList = new ArrayList(e.this.f8493g);
            int size = arrayList.size();
            for (int i5 = 0; i5 < size; i5++) {
                ((androidx.vectordrawable.graphics.drawable.b) arrayList.get(i5)).b(e.this);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            ArrayList arrayList = new ArrayList(e.this.f8493g);
            int size = arrayList.size();
            for (int i5 = 0; i5 < size; i5++) {
                ((androidx.vectordrawable.graphics.drawable.b) arrayList.get(i5)).c(e.this);
            }
        }
    }

    private static class c extends Drawable.ConstantState {

        /* renamed from: a, reason: collision with root package name */
        int f8497a;

        /* renamed from: b, reason: collision with root package name */
        j f8498b;

        /* renamed from: c, reason: collision with root package name */
        AnimatorSet f8499c;

        /* renamed from: d, reason: collision with root package name */
        ArrayList f8500d;

        /* renamed from: e, reason: collision with root package name */
        C2504a f8501e;

        public c(Context context, c cVar, Drawable.Callback callback, Resources resources) {
            if (cVar != null) {
                this.f8497a = cVar.f8497a;
                j jVar = cVar.f8498b;
                if (jVar != null) {
                    Drawable.ConstantState constantState = jVar.getConstantState();
                    if (resources != null) {
                        this.f8498b = (j) constantState.newDrawable(resources);
                    } else {
                        this.f8498b = (j) constantState.newDrawable();
                    }
                    j jVar2 = (j) this.f8498b.mutate();
                    this.f8498b = jVar2;
                    jVar2.setCallback(callback);
                    this.f8498b.setBounds(cVar.f8498b.getBounds());
                    this.f8498b.h(false);
                }
                ArrayList arrayList = cVar.f8500d;
                if (arrayList != null) {
                    int size = arrayList.size();
                    this.f8500d = new ArrayList(size);
                    this.f8501e = new C2504a(size);
                    for (int i5 = 0; i5 < size; i5++) {
                        Animator animator = (Animator) cVar.f8500d.get(i5);
                        Animator clone = animator.clone();
                        String str = (String) cVar.f8501e.get(animator);
                        clone.setTarget(this.f8498b.d(str));
                        this.f8500d.add(clone);
                        this.f8501e.put(clone, str);
                    }
                    a();
                }
            }
        }

        public void a() {
            if (this.f8499c == null) {
                this.f8499c = new AnimatorSet();
            }
            this.f8499c.playTogether(this.f8500d);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f8497a;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }
    }

    e() {
        this(null, null, null);
    }

    public static e a(Context context, int i5) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            e eVar = new e(context);
            Drawable e5 = L.h.e(context.getResources(), i5, context.getTheme());
            eVar.f8505a = e5;
            e5.setCallback(eVar.f8494h);
            eVar.f8491e = new d(eVar.f8505a.getConstantState());
            return eVar;
        }
        try {
            XmlResourceParser xml = context.getResources().getXml(i5);
            AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
            do {
                next = xml.next();
                if (next == 2) {
                    break;
                }
            } while (next != 1);
            if (next == 2) {
                return b(context, context.getResources(), xml, asAttributeSet, context.getTheme());
            }
            throw new XmlPullParserException("No start tag found");
        } catch (IOException e6) {
            Log.e("AnimatedVDCompat", "parser error", e6);
            return null;
        } catch (XmlPullParserException e7) {
            Log.e("AnimatedVDCompat", "parser error", e7);
            return null;
        }
    }

    public static e b(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        e eVar = new e(context);
        eVar.inflate(resources, xmlPullParser, attributeSet, theme);
        return eVar;
    }

    private static void d(AnimatedVectorDrawable animatedVectorDrawable, androidx.vectordrawable.graphics.drawable.b bVar) {
        animatedVectorDrawable.registerAnimationCallback(bVar.a());
    }

    private void e() {
        Animator.AnimatorListener animatorListener = this.f8492f;
        if (animatorListener != null) {
            this.f8488b.f8499c.removeListener(animatorListener);
            this.f8492f = null;
        }
    }

    private void f(String str, Animator animator) {
        animator.setTarget(this.f8488b.f8498b.d(str));
        c cVar = this.f8488b;
        if (cVar.f8500d == null) {
            cVar.f8500d = new ArrayList();
            this.f8488b.f8501e = new C2504a();
        }
        this.f8488b.f8500d.add(animator);
        this.f8488b.f8501e.put(animator, str);
    }

    private static boolean h(AnimatedVectorDrawable animatedVectorDrawable, androidx.vectordrawable.graphics.drawable.b bVar) {
        boolean unregisterAnimationCallback;
        unregisterAnimationCallback = animatedVectorDrawable.unregisterAnimationCallback(bVar.a());
        return unregisterAnimationCallback;
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        Drawable drawable = this.f8505a;
        if (drawable != null) {
            N.a.a(drawable, theme);
        }
    }

    public void c(androidx.vectordrawable.graphics.drawable.b bVar) {
        Drawable drawable = this.f8505a;
        if (drawable != null) {
            d((AnimatedVectorDrawable) drawable, bVar);
            return;
        }
        if (bVar == null) {
            return;
        }
        if (this.f8493g == null) {
            this.f8493g = new ArrayList();
        }
        if (this.f8493g.contains(bVar)) {
            return;
        }
        this.f8493g.add(bVar);
        if (this.f8492f == null) {
            this.f8492f = new b();
        }
        this.f8488b.f8499c.addListener(this.f8492f);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable = this.f8505a;
        if (drawable != null) {
            return N.a.b(drawable);
        }
        return false;
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f8505a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        this.f8488b.f8498b.draw(canvas);
        if (this.f8488b.f8499c.isStarted()) {
            invalidateSelf();
        }
    }

    public boolean g(androidx.vectordrawable.graphics.drawable.b bVar) {
        Drawable drawable = this.f8505a;
        if (drawable != null) {
            h((AnimatedVectorDrawable) drawable, bVar);
        }
        ArrayList arrayList = this.f8493g;
        if (arrayList == null || bVar == null) {
            return false;
        }
        boolean remove = arrayList.remove(bVar);
        if (this.f8493g.size() == 0) {
            e();
        }
        return remove;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.f8505a;
        return drawable != null ? N.a.d(drawable) : this.f8488b.f8498b.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.f8505a;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.f8488b.f8497a;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable drawable = this.f8505a;
        return drawable != null ? N.a.e(drawable) : this.f8488b.f8498b.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.f8505a == null || Build.VERSION.SDK_INT < 24) {
            return null;
        }
        return new d(this.f8505a.getConstantState());
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.f8505a;
        return drawable != null ? drawable.getIntrinsicHeight() : this.f8488b.f8498b.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.f8505a;
        return drawable != null ? drawable.getIntrinsicWidth() : this.f8488b.f8498b.getIntrinsicWidth();
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f8505a;
        return drawable != null ? drawable.getOpacity() : this.f8488b.f8498b.getOpacity();
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        Drawable drawable = this.f8505a;
        if (drawable != null) {
            N.a.g(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if ("animated-vector".equals(name)) {
                    TypedArray s5 = k.s(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f8478e);
                    int resourceId = s5.getResourceId(0, 0);
                    if (resourceId != 0) {
                        j b5 = j.b(resources, resourceId, theme);
                        b5.h(false);
                        b5.setCallback(this.f8494h);
                        j jVar = this.f8488b.f8498b;
                        if (jVar != null) {
                            jVar.setCallback(null);
                        }
                        this.f8488b.f8498b = b5;
                    }
                    s5.recycle();
                } else if ("target".equals(name)) {
                    TypedArray obtainAttributes = resources.obtainAttributes(attributeSet, androidx.vectordrawable.graphics.drawable.a.f8479f);
                    String string = obtainAttributes.getString(0);
                    int resourceId2 = obtainAttributes.getResourceId(1, 0);
                    if (resourceId2 != 0) {
                        Context context = this.f8489c;
                        if (context == null) {
                            obtainAttributes.recycle();
                            throw new IllegalStateException("Context can't be null when inflating animators");
                        }
                        f(string, g.i(context, resourceId2));
                    }
                    obtainAttributes.recycle();
                } else {
                    continue;
                }
            }
            eventType = xmlPullParser.next();
        }
        this.f8488b.a();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable = this.f8505a;
        return drawable != null ? N.a.h(drawable) : this.f8488b.f8498b.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        Drawable drawable = this.f8505a;
        return drawable != null ? ((AnimatedVectorDrawable) drawable).isRunning() : this.f8488b.f8499c.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        Drawable drawable = this.f8505a;
        return drawable != null ? drawable.isStateful() : this.f8488b.f8498b.isStateful();
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable drawable = this.f8505a;
        if (drawable != null) {
            drawable.mutate();
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f8505a;
        if (drawable != null) {
            drawable.setBounds(rect);
        } else {
            this.f8488b.f8498b.setBounds(rect);
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i5) {
        Drawable drawable = this.f8505a;
        return drawable != null ? drawable.setLevel(i5) : this.f8488b.f8498b.setLevel(i5);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f8505a;
        return drawable != null ? drawable.setState(iArr) : this.f8488b.f8498b.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i5) {
        Drawable drawable = this.f8505a;
        if (drawable != null) {
            drawable.setAlpha(i5);
        } else {
            this.f8488b.f8498b.setAlpha(i5);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z5) {
        Drawable drawable = this.f8505a;
        if (drawable != null) {
            N.a.j(drawable, z5);
        } else {
            this.f8488b.f8498b.setAutoMirrored(z5);
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i5) {
        super.setChangingConfigurations(i5);
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(int i5, PorterDuff.Mode mode) {
        super.setColorFilter(i5, mode);
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z5) {
        super.setFilterBitmap(z5);
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f5, float f6) {
        super.setHotspot(f5, f6);
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i5, int i6, int i7, int i8) {
        super.setHotspotBounds(i5, i6, i7, i8);
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
        return super.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i5) {
        Drawable drawable = this.f8505a;
        if (drawable != null) {
            N.a.n(drawable, i5);
        } else {
            this.f8488b.f8498b.setTint(i5);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f8505a;
        if (drawable != null) {
            N.a.o(drawable, colorStateList);
        } else {
            this.f8488b.f8498b.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f8505a;
        if (drawable != null) {
            N.a.p(drawable, mode);
        } else {
            this.f8488b.f8498b.setTintMode(mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z5, boolean z6) {
        Drawable drawable = this.f8505a;
        if (drawable != null) {
            return drawable.setVisible(z5, z6);
        }
        this.f8488b.f8498b.setVisible(z5, z6);
        return super.setVisible(z5, z6);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        Drawable drawable = this.f8505a;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).start();
        } else {
            if (this.f8488b.f8499c.isStarted()) {
                return;
            }
            this.f8488b.f8499c.start();
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        Drawable drawable = this.f8505a;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).stop();
        } else {
            this.f8488b.f8499c.end();
        }
    }

    private e(Context context) {
        this(context, null, null);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f8505a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f8488b.f8498b.setColorFilter(colorFilter);
        }
    }

    private static class d extends Drawable.ConstantState {

        /* renamed from: a, reason: collision with root package name */
        private final Drawable.ConstantState f8502a;

        public d(Drawable.ConstantState constantState) {
            this.f8502a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.f8502a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f8502a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            e eVar = new e();
            Drawable newDrawable = this.f8502a.newDrawable();
            eVar.f8505a = newDrawable;
            newDrawable.setCallback(eVar.f8494h);
            return eVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            e eVar = new e();
            Drawable newDrawable = this.f8502a.newDrawable(resources);
            eVar.f8505a = newDrawable;
            newDrawable.setCallback(eVar.f8494h);
            return eVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            e eVar = new e();
            Drawable newDrawable = this.f8502a.newDrawable(resources, theme);
            eVar.f8505a = newDrawable;
            newDrawable.setCallback(eVar.f8494h);
            return eVar;
        }
    }

    private e(Context context, c cVar, Resources resources) {
        this.f8490d = null;
        this.f8492f = null;
        this.f8493g = null;
        a aVar = new a();
        this.f8494h = aVar;
        this.f8489c = context;
        if (cVar != null) {
            this.f8488b = cVar;
        } else {
            this.f8488b = new c(context, cVar, aVar, resources);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) {
        inflate(resources, xmlPullParser, attributeSet, null);
    }
}
