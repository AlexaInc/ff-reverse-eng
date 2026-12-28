package X;

import X.L;
import android.R;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.FF.voiceengine.FFVoiceConst;
import com.appff.haptic.base.Utils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class I {

    /* renamed from: d, reason: collision with root package name */
    private static int f3323d;

    /* renamed from: a, reason: collision with root package name */
    private final AccessibilityNodeInfo f3324a;

    /* renamed from: b, reason: collision with root package name */
    public int f3325b = -1;

    /* renamed from: c, reason: collision with root package name */
    private int f3326c = -1;

    public static class a {

        /* renamed from: A, reason: collision with root package name */
        public static final a f3327A;

        /* renamed from: B, reason: collision with root package name */
        public static final a f3328B;

        /* renamed from: C, reason: collision with root package name */
        public static final a f3329C;

        /* renamed from: D, reason: collision with root package name */
        public static final a f3330D;

        /* renamed from: E, reason: collision with root package name */
        public static final a f3331E;

        /* renamed from: F, reason: collision with root package name */
        public static final a f3332F;

        /* renamed from: G, reason: collision with root package name */
        public static final a f3333G;

        /* renamed from: H, reason: collision with root package name */
        public static final a f3334H;

        /* renamed from: I, reason: collision with root package name */
        public static final a f3335I;

        /* renamed from: J, reason: collision with root package name */
        public static final a f3336J;

        /* renamed from: K, reason: collision with root package name */
        public static final a f3337K;

        /* renamed from: L, reason: collision with root package name */
        public static final a f3338L;

        /* renamed from: M, reason: collision with root package name */
        public static final a f3339M;

        /* renamed from: N, reason: collision with root package name */
        public static final a f3340N;

        /* renamed from: O, reason: collision with root package name */
        public static final a f3341O;

        /* renamed from: P, reason: collision with root package name */
        public static final a f3342P;

        /* renamed from: Q, reason: collision with root package name */
        public static final a f3343Q;

        /* renamed from: R, reason: collision with root package name */
        public static final a f3344R;

        /* renamed from: S, reason: collision with root package name */
        public static final a f3345S;

        /* renamed from: T, reason: collision with root package name */
        public static final a f3346T;

        /* renamed from: U, reason: collision with root package name */
        public static final a f3347U;

        /* renamed from: V, reason: collision with root package name */
        public static final a f3348V;

        /* renamed from: e, reason: collision with root package name */
        public static final a f3349e = new a(1, null);

        /* renamed from: f, reason: collision with root package name */
        public static final a f3350f = new a(2, null);

        /* renamed from: g, reason: collision with root package name */
        public static final a f3351g = new a(4, null);

        /* renamed from: h, reason: collision with root package name */
        public static final a f3352h = new a(8, null);

        /* renamed from: i, reason: collision with root package name */
        public static final a f3353i = new a(16, null);

        /* renamed from: j, reason: collision with root package name */
        public static final a f3354j = new a(32, null);

        /* renamed from: k, reason: collision with root package name */
        public static final a f3355k = new a(64, null);

        /* renamed from: l, reason: collision with root package name */
        public static final a f3356l = new a(128, null);

        /* renamed from: m, reason: collision with root package name */
        public static final a f3357m = new a(256, (CharSequence) null, L.b.class);

        /* renamed from: n, reason: collision with root package name */
        public static final a f3358n = new a(512, (CharSequence) null, L.b.class);

        /* renamed from: o, reason: collision with root package name */
        public static final a f3359o = new a(1024, (CharSequence) null, L.c.class);

        /* renamed from: p, reason: collision with root package name */
        public static final a f3360p = new a(2048, (CharSequence) null, L.c.class);

        /* renamed from: q, reason: collision with root package name */
        public static final a f3361q = new a(Utils.CONTINUOUS_EVENT, null);

        /* renamed from: r, reason: collision with root package name */
        public static final a f3362r = new a(8192, null);

        /* renamed from: s, reason: collision with root package name */
        public static final a f3363s = new a(16384, null);

        /* renamed from: t, reason: collision with root package name */
        public static final a f3364t = new a(32768, null);

        /* renamed from: u, reason: collision with root package name */
        public static final a f3365u = new a(65536, null);

        /* renamed from: v, reason: collision with root package name */
        public static final a f3366v = new a(131072, (CharSequence) null, L.g.class);

        /* renamed from: w, reason: collision with root package name */
        public static final a f3367w = new a(262144, null);

        /* renamed from: x, reason: collision with root package name */
        public static final a f3368x = new a(524288, null);

        /* renamed from: y, reason: collision with root package name */
        public static final a f3369y = new a(1048576, null);

        /* renamed from: z, reason: collision with root package name */
        public static final a f3370z = new a(2097152, (CharSequence) null, L.h.class);

        /* renamed from: a, reason: collision with root package name */
        final Object f3371a;

        /* renamed from: b, reason: collision with root package name */
        private final int f3372b;

        /* renamed from: c, reason: collision with root package name */
        private final Class f3373c;

        /* renamed from: d, reason: collision with root package name */
        protected final L f3374d;

        static {
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction2;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction3;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction4;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction5;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction6;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction7;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction8;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction9;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction10;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction11;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction12;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction13;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction14;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction15;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction16;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction17;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction18;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction19;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction20;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction21;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction22;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction23;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction24;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction25;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction26;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction27;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction28;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction29;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction30;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction31;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction32;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction33;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction34;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction35;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction36;
            int i5 = Build.VERSION.SDK_INT;
            if (i5 >= 23) {
                accessibilityAction36 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN;
                accessibilityAction = accessibilityAction36;
            } else {
                accessibilityAction = null;
            }
            f3327A = new a(accessibilityAction, R.id.accessibilityActionShowOnScreen, null, null, null);
            if (i5 >= 23) {
                accessibilityAction35 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION;
                accessibilityAction2 = accessibilityAction35;
            } else {
                accessibilityAction2 = null;
            }
            f3328B = new a(accessibilityAction2, R.id.accessibilityActionScrollToPosition, null, null, L.e.class);
            if (i5 >= 23) {
                accessibilityAction34 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP;
                accessibilityAction3 = accessibilityAction34;
            } else {
                accessibilityAction3 = null;
            }
            f3329C = new a(accessibilityAction3, R.id.accessibilityActionScrollUp, null, null, null);
            if (i5 >= 23) {
                accessibilityAction33 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT;
                accessibilityAction4 = accessibilityAction33;
            } else {
                accessibilityAction4 = null;
            }
            f3330D = new a(accessibilityAction4, R.id.accessibilityActionScrollLeft, null, null, null);
            if (i5 >= 23) {
                accessibilityAction32 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN;
                accessibilityAction5 = accessibilityAction32;
            } else {
                accessibilityAction5 = null;
            }
            f3331E = new a(accessibilityAction5, R.id.accessibilityActionScrollDown, null, null, null);
            if (i5 >= 23) {
                accessibilityAction31 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT;
                accessibilityAction6 = accessibilityAction31;
            } else {
                accessibilityAction6 = null;
            }
            f3332F = new a(accessibilityAction6, R.id.accessibilityActionScrollRight, null, null, null);
            f3333G = new a(i5 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP : null, R.id.accessibilityActionPageUp, null, null, null);
            if (i5 >= 29) {
                accessibilityAction30 = AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN;
                accessibilityAction7 = accessibilityAction30;
            } else {
                accessibilityAction7 = null;
            }
            f3334H = new a(accessibilityAction7, R.id.accessibilityActionPageDown, null, null, null);
            f3335I = new a(i5 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT : null, R.id.accessibilityActionPageLeft, null, null, null);
            if (i5 >= 29) {
                accessibilityAction29 = AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT;
                accessibilityAction8 = accessibilityAction29;
            } else {
                accessibilityAction8 = null;
            }
            f3336J = new a(accessibilityAction8, R.id.accessibilityActionPageRight, null, null, null);
            if (i5 >= 23) {
                accessibilityAction28 = AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK;
                accessibilityAction9 = accessibilityAction28;
            } else {
                accessibilityAction9 = null;
            }
            f3337K = new a(accessibilityAction9, R.id.accessibilityActionContextClick, null, null, null);
            if (i5 >= 24) {
                accessibilityAction27 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS;
                accessibilityAction10 = accessibilityAction27;
            } else {
                accessibilityAction10 = null;
            }
            f3338L = new a(accessibilityAction10, R.id.accessibilityActionSetProgress, null, null, L.f.class);
            if (i5 >= 26) {
                accessibilityAction26 = AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW;
                accessibilityAction11 = accessibilityAction26;
            } else {
                accessibilityAction11 = null;
            }
            f3339M = new a(accessibilityAction11, R.id.accessibilityActionMoveWindow, null, null, L.d.class);
            if (i5 >= 28) {
                accessibilityAction25 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP;
                accessibilityAction12 = accessibilityAction25;
            } else {
                accessibilityAction12 = null;
            }
            f3340N = new a(accessibilityAction12, R.id.accessibilityActionShowTooltip, null, null, null);
            if (i5 >= 28) {
                accessibilityAction24 = AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP;
                accessibilityAction13 = accessibilityAction24;
            } else {
                accessibilityAction13 = null;
            }
            f3341O = new a(accessibilityAction13, R.id.accessibilityActionHideTooltip, null, null, null);
            if (i5 >= 30) {
                accessibilityAction23 = AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD;
                accessibilityAction14 = accessibilityAction23;
            } else {
                accessibilityAction14 = null;
            }
            f3342P = new a(accessibilityAction14, R.id.accessibilityActionPressAndHold, null, null, null);
            if (i5 >= 30) {
                accessibilityAction22 = AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER;
                accessibilityAction15 = accessibilityAction22;
            } else {
                accessibilityAction15 = null;
            }
            f3343Q = new a(accessibilityAction15, R.id.accessibilityActionImeEnter, null, null, null);
            f3344R = new a(i5 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_START : null, R.id.accessibilityActionDragStart, null, null, null);
            if (i5 >= 32) {
                accessibilityAction21 = AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_DROP;
                accessibilityAction16 = accessibilityAction21;
            } else {
                accessibilityAction16 = null;
            }
            f3345S = new a(accessibilityAction16, R.id.accessibilityActionDragDrop, null, null, null);
            if (i5 >= 32) {
                accessibilityAction20 = AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_CANCEL;
                accessibilityAction17 = accessibilityAction20;
            } else {
                accessibilityAction17 = null;
            }
            f3346T = new a(accessibilityAction17, R.id.accessibilityActionDragCancel, null, null, null);
            if (i5 >= 33) {
                accessibilityAction19 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TEXT_SUGGESTIONS;
                accessibilityAction18 = accessibilityAction19;
            } else {
                accessibilityAction18 = null;
            }
            f3347U = new a(accessibilityAction18, R.id.accessibilityActionShowTextSuggestions, null, null, null);
            f3348V = new a(i5 >= 34 ? d.a() : null, R.id.accessibilityActionScrollInDirection, null, null, null);
        }

        public a(int i5, CharSequence charSequence) {
            this(null, i5, charSequence, null, null);
        }

        public a a(CharSequence charSequence, L l5) {
            return new a(null, this.f3372b, charSequence, l5, this.f3373c);
        }

        public int b() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.f3371a).getId();
        }

        public CharSequence c() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.f3371a).getLabel();
        }

        public boolean d(View view, Bundle bundle) {
            if (this.f3374d == null) {
                return false;
            }
            Class cls = this.f3373c;
            if (cls != null) {
                try {
                    android.support.v4.media.session.b.a(cls.getDeclaredConstructor(null).newInstance(null));
                    throw null;
                } catch (Exception e5) {
                    Class cls2 = this.f3373c;
                    Log.e("A11yActionCompat", "Failed to execute command with argument class ViewCommandArgument: " + (cls2 == null ? "null" : cls2.getName()), e5);
                }
            }
            return this.f3374d.a(view, null);
        }

        public boolean equals(Object obj) {
            if (obj == null || !(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            Object obj2 = this.f3371a;
            return obj2 == null ? aVar.f3371a == null : obj2.equals(aVar.f3371a);
        }

        public int hashCode() {
            Object obj = this.f3371a;
            if (obj != null) {
                return obj.hashCode();
            }
            return 0;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("AccessibilityActionCompat: ");
            String i5 = I.i(this.f3372b);
            if (i5.equals("ACTION_UNKNOWN") && c() != null) {
                i5 = c().toString();
            }
            sb.append(i5);
            return sb.toString();
        }

        public a(int i5, CharSequence charSequence, L l5) {
            this(null, i5, charSequence, l5, null);
        }

        a(Object obj) {
            this(obj, 0, null, null, null);
        }

        private a(int i5, CharSequence charSequence, Class cls) {
            this(null, i5, charSequence, null, cls);
        }

        a(Object obj, int i5, CharSequence charSequence, L l5, Class cls) {
            this.f3372b = i5;
            this.f3374d = l5;
            if (obj == null) {
                this.f3371a = new AccessibilityNodeInfo.AccessibilityAction(i5, charSequence);
            } else {
                this.f3371a = obj;
            }
            this.f3373c = cls;
        }
    }

    private static class b {
        public static CharSequence a(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getStateDescription();
        }

        public static void b(AccessibilityNodeInfo accessibilityNodeInfo, CharSequence charSequence) {
            accessibilityNodeInfo.setStateDescription(charSequence);
        }
    }

    private static class c {
        public static String a(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getUniqueId();
        }

        public static boolean b(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.isTextSelectable();
        }
    }

    private static class d {
        public static AccessibilityNodeInfo.AccessibilityAction a() {
            return AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_IN_DIRECTION;
        }

        public static void b(AccessibilityNodeInfo accessibilityNodeInfo, Rect rect) {
            accessibilityNodeInfo.getBoundsInWindow(rect);
        }

        public static CharSequence c(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getContainerTitle();
        }

        public static boolean d(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.isAccessibilityDataSensitive();
        }
    }

    public static class e {

        /* renamed from: a, reason: collision with root package name */
        final Object f3375a;

        e(Object obj) {
            this.f3375a = obj;
        }

        public static e a(int i5, int i6, boolean z5, int i7) {
            return new e(AccessibilityNodeInfo.CollectionInfo.obtain(i5, i6, z5, i7));
        }
    }

    public static class f {

        /* renamed from: a, reason: collision with root package name */
        final Object f3376a;

        f(Object obj) {
            this.f3376a = obj;
        }

        public static f a(int i5, int i6, int i7, int i8, boolean z5, boolean z6) {
            return new f(AccessibilityNodeInfo.CollectionItemInfo.obtain(i5, i6, i7, i8, z5, z6));
        }
    }

    private I(AccessibilityNodeInfo accessibilityNodeInfo) {
        this.f3324a = accessibilityNodeInfo;
    }

    private boolean E() {
        return !g("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").isEmpty();
    }

    private int F(ClickableSpan clickableSpan, SparseArray sparseArray) {
        if (sparseArray != null) {
            for (int i5 = 0; i5 < sparseArray.size(); i5++) {
                if (clickableSpan.equals((ClickableSpan) ((WeakReference) sparseArray.valueAt(i5)).get())) {
                    return sparseArray.keyAt(i5);
                }
            }
        }
        int i6 = f3323d;
        f3323d = i6 + 1;
        return i6;
    }

    public static I K0(AccessibilityNodeInfo accessibilityNodeInfo) {
        return new I(accessibilityNodeInfo);
    }

    public static I Y() {
        return K0(AccessibilityNodeInfo.obtain());
    }

    public static I Z(I i5) {
        return K0(AccessibilityNodeInfo.obtain(i5.f3324a));
    }

    public static I a0(View view) {
        return K0(AccessibilityNodeInfo.obtain(view));
    }

    private void d(ClickableSpan clickableSpan, Spanned spanned, int i5) {
        g("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").add(Integer.valueOf(spanned.getSpanStart(clickableSpan)));
        g("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY").add(Integer.valueOf(spanned.getSpanEnd(clickableSpan)));
        g("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY").add(Integer.valueOf(spanned.getSpanFlags(clickableSpan)));
        g("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY").add(Integer.valueOf(i5));
    }

    private void d0(View view) {
        SparseArray y5 = y(view);
        if (y5 != null) {
            ArrayList arrayList = new ArrayList();
            for (int i5 = 0; i5 < y5.size(); i5++) {
                if (((WeakReference) y5.valueAt(i5)).get() == null) {
                    arrayList.add(Integer.valueOf(i5));
                }
            }
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                y5.remove(((Integer) arrayList.get(i6)).intValue());
            }
        }
    }

    private void f() {
        this.f3324a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
        this.f3324a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
        this.f3324a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
        this.f3324a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
    }

    private void f0(int i5, boolean z5) {
        Bundle u5 = u();
        if (u5 != null) {
            int i6 = u5.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (~i5);
            if (!z5) {
                i5 = 0;
            }
            u5.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", i5 | i6);
        }
    }

    private List g(String str) {
        ArrayList<Integer> integerArrayList = this.f3324a.getExtras().getIntegerArrayList(str);
        if (integerArrayList != null) {
            return integerArrayList;
        }
        ArrayList<Integer> arrayList = new ArrayList<>();
        this.f3324a.getExtras().putIntegerArrayList(str, arrayList);
        return arrayList;
    }

    static String i(int i5) {
        if (i5 == 1) {
            return "ACTION_FOCUS";
        }
        if (i5 == 2) {
            return "ACTION_CLEAR_FOCUS";
        }
        switch (i5) {
            case 4:
                return "ACTION_SELECT";
            case 8:
                return "ACTION_CLEAR_SELECTION";
            case 16:
                return "ACTION_CLICK";
            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_SPEAKER_OFF /* 32 */:
                return "ACTION_LONG_CLICK";
            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_KICK_RESULT /* 64 */:
                return "ACTION_ACCESSIBILITY_FOCUS";
            case 128:
                return "ACTION_CLEAR_ACCESSIBILITY_FOCUS";
            case 256:
                return "ACTION_NEXT_AT_MOVEMENT_GRANULARITY";
            case 512:
                return "ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY";
            case 1024:
                return "ACTION_NEXT_HTML_ELEMENT";
            case 2048:
                return "ACTION_PREVIOUS_HTML_ELEMENT";
            case Utils.CONTINUOUS_EVENT /* 4096 */:
                return "ACTION_SCROLL_FORWARD";
            case 8192:
                return "ACTION_SCROLL_BACKWARD";
            case 16384:
                return "ACTION_COPY";
            case 32768:
                return "ACTION_PASTE";
            case 65536:
                return "ACTION_CUT";
            case 131072:
                return "ACTION_SET_SELECTION";
            case 262144:
                return "ACTION_EXPAND";
            case 524288:
                return "ACTION_COLLAPSE";
            case 2097152:
                return "ACTION_SET_TEXT";
            case R.id.accessibilityActionMoveWindow:
                return "ACTION_MOVE_WINDOW";
            case R.id.accessibilityActionScrollInDirection:
                return "ACTION_SCROLL_IN_DIRECTION";
            default:
                switch (i5) {
                    case R.id.accessibilityActionShowOnScreen:
                        return "ACTION_SHOW_ON_SCREEN";
                    case R.id.accessibilityActionScrollToPosition:
                        return "ACTION_SCROLL_TO_POSITION";
                    case R.id.accessibilityActionScrollUp:
                        return "ACTION_SCROLL_UP";
                    case R.id.accessibilityActionScrollLeft:
                        return "ACTION_SCROLL_LEFT";
                    case R.id.accessibilityActionScrollDown:
                        return "ACTION_SCROLL_DOWN";
                    case R.id.accessibilityActionScrollRight:
                        return "ACTION_SCROLL_RIGHT";
                    case R.id.accessibilityActionContextClick:
                        return "ACTION_CONTEXT_CLICK";
                    case R.id.accessibilityActionSetProgress:
                        return "ACTION_SET_PROGRESS";
                    default:
                        switch (i5) {
                            case R.id.accessibilityActionShowTooltip:
                                return "ACTION_SHOW_TOOLTIP";
                            case R.id.accessibilityActionHideTooltip:
                                return "ACTION_HIDE_TOOLTIP";
                            case R.id.accessibilityActionPageUp:
                                return "ACTION_PAGE_UP";
                            case R.id.accessibilityActionPageDown:
                                return "ACTION_PAGE_DOWN";
                            case R.id.accessibilityActionPageLeft:
                                return "ACTION_PAGE_LEFT";
                            case R.id.accessibilityActionPageRight:
                                return "ACTION_PAGE_RIGHT";
                            case R.id.accessibilityActionPressAndHold:
                                return "ACTION_PRESS_AND_HOLD";
                            default:
                                switch (i5) {
                                    case R.id.accessibilityActionImeEnter:
                                        return "ACTION_IME_ENTER";
                                    case R.id.accessibilityActionDragStart:
                                        return "ACTION_DRAG_START";
                                    case R.id.accessibilityActionDragDrop:
                                        return "ACTION_DRAG_DROP";
                                    case R.id.accessibilityActionDragCancel:
                                        return "ACTION_DRAG_CANCEL";
                                    default:
                                        return "ACTION_UNKNOWN";
                                }
                        }
                }
        }
    }

    private boolean k(int i5) {
        Bundle u5 = u();
        return u5 != null && (u5.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & i5) == i5;
    }

    public static ClickableSpan[] q(CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            return (ClickableSpan[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), ClickableSpan.class);
        }
        return null;
    }

    private SparseArray w(View view) {
        SparseArray y5 = y(view);
        if (y5 != null) {
            return y5;
        }
        SparseArray sparseArray = new SparseArray();
        view.setTag(J.c.f982I, sparseArray);
        return sparseArray;
    }

    private SparseArray y(View view) {
        return (SparseArray) view.getTag(J.c.f982I);
    }

    public CharSequence A() {
        if (!E()) {
            return this.f3324a.getText();
        }
        List g5 = g("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
        List g6 = g("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
        List g7 = g("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
        List g8 = g("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
        SpannableString spannableString = new SpannableString(TextUtils.substring(this.f3324a.getText(), 0, this.f3324a.getText().length()));
        for (int i5 = 0; i5 < g5.size(); i5++) {
            spannableString.setSpan(new C0401a(((Integer) g8.get(i5)).intValue(), this, u().getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY")), ((Integer) g5.get(i5)).intValue(), ((Integer) g6.get(i5)).intValue(), ((Integer) g7.get(i5)).intValue());
        }
        return spannableString;
    }

    public void A0(View view, int i5) {
        this.f3325b = i5;
        this.f3324a.setParent(view, i5);
    }

    public CharSequence B() {
        CharSequence tooltipText;
        if (Build.VERSION.SDK_INT < 28) {
            return this.f3324a.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.TOOLTIP_TEXT_KEY");
        }
        tooltipText = this.f3324a.getTooltipText();
        return tooltipText;
    }

    public void B0(boolean z5) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f3324a.setScreenReaderFocusable(z5);
        } else {
            f0(1, z5);
        }
    }

    public String C() {
        return Build.VERSION.SDK_INT >= 33 ? c.a(this.f3324a) : this.f3324a.getExtras().getString("androidx.view.accessibility.AccessibilityNodeInfoCompat.UNIQUE_ID_KEY");
    }

    public void C0(boolean z5) {
        this.f3324a.setScrollable(z5);
    }

    public String D() {
        return this.f3324a.getViewIdResourceName();
    }

    public void D0(boolean z5) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f3324a.setShowingHintText(z5);
        } else {
            f0(4, z5);
        }
    }

    public void E0(View view, int i5) {
        this.f3326c = i5;
        this.f3324a.setSource(view, i5);
    }

    public void F0(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 30) {
            b.b(this.f3324a, charSequence);
        } else {
            this.f3324a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", charSequence);
        }
    }

    public boolean G() {
        return Build.VERSION.SDK_INT >= 34 ? d.d(this.f3324a) : k(64);
    }

    public void G0(CharSequence charSequence) {
        this.f3324a.setText(charSequence);
    }

    public boolean H() {
        return this.f3324a.isCheckable();
    }

    public void H0(View view) {
        if (Build.VERSION.SDK_INT >= 22) {
            this.f3324a.setTraversalAfter(view);
        }
    }

    public boolean I() {
        return this.f3324a.isChecked();
    }

    public void I0(boolean z5) {
        this.f3324a.setVisibleToUser(z5);
    }

    public boolean J() {
        return this.f3324a.isClickable();
    }

    public AccessibilityNodeInfo J0() {
        return this.f3324a;
    }

    public boolean K() {
        boolean isContextClickable;
        if (Build.VERSION.SDK_INT < 23) {
            return false;
        }
        isContextClickable = this.f3324a.isContextClickable();
        return isContextClickable;
    }

    public boolean L() {
        return this.f3324a.isEnabled();
    }

    public boolean M() {
        return this.f3324a.getExtras().getBoolean("androidx.view.accessibility.AccessibilityNodeInfoCompat.IS_REQUIRED_KEY");
    }

    public boolean N() {
        return this.f3324a.isFocusable();
    }

    public boolean O() {
        return this.f3324a.isFocused();
    }

    public boolean P() {
        return k(67108864);
    }

    public boolean Q() {
        boolean isImportantForAccessibility;
        if (Build.VERSION.SDK_INT < 24) {
            return true;
        }
        isImportantForAccessibility = this.f3324a.isImportantForAccessibility();
        return isImportantForAccessibility;
    }

    public boolean R() {
        return this.f3324a.isLongClickable();
    }

    public boolean S() {
        return this.f3324a.isPassword();
    }

    public boolean T() {
        return this.f3324a.isScrollable();
    }

    public boolean U() {
        return this.f3324a.isSelected();
    }

    public boolean V() {
        boolean isShowingHintText;
        if (Build.VERSION.SDK_INT < 26) {
            return k(4);
        }
        isShowingHintText = this.f3324a.isShowingHintText();
        return isShowingHintText;
    }

    public boolean W() {
        return Build.VERSION.SDK_INT >= 33 ? c.b(this.f3324a) : k(8388608);
    }

    public boolean X() {
        return this.f3324a.isVisibleToUser();
    }

    public void a(int i5) {
        this.f3324a.addAction(i5);
    }

    public void b(a aVar) {
        this.f3324a.addAction((AccessibilityNodeInfo.AccessibilityAction) aVar.f3371a);
    }

    public boolean b0(int i5, Bundle bundle) {
        return this.f3324a.performAction(i5, bundle);
    }

    public void c(View view, int i5) {
        this.f3324a.addChild(view, i5);
    }

    public void e(CharSequence charSequence, View view) {
        if (Build.VERSION.SDK_INT < 26) {
            f();
            d0(view);
            ClickableSpan[] q5 = q(charSequence);
            if (q5 == null || q5.length <= 0) {
                return;
            }
            u().putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY", J.c.f994a);
            SparseArray w5 = w(view);
            for (int i5 = 0; i5 < q5.length; i5++) {
                int F5 = F(q5[i5], w5);
                w5.put(F5, new WeakReference(q5[i5]));
                d(q5[i5], (Spanned) charSequence, F5);
            }
        }
    }

    public void e0(boolean z5) {
        this.f3324a.setAccessibilityFocused(z5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof I)) {
            return false;
        }
        I i5 = (I) obj;
        AccessibilityNodeInfo accessibilityNodeInfo = this.f3324a;
        if (accessibilityNodeInfo == null) {
            if (i5.f3324a != null) {
                return false;
            }
        } else if (!accessibilityNodeInfo.equals(i5.f3324a)) {
            return false;
        }
        return this.f3326c == i5.f3326c && this.f3325b == i5.f3325b;
    }

    public void g0(Rect rect) {
        this.f3324a.setBoundsInParent(rect);
    }

    public List h() {
        List<AccessibilityNodeInfo.AccessibilityAction> actionList = this.f3324a.getActionList();
        ArrayList arrayList = new ArrayList();
        int size = actionList.size();
        for (int i5 = 0; i5 < size; i5++) {
            arrayList.add(new a(actionList.get(i5)));
        }
        return arrayList;
    }

    public void h0(Rect rect) {
        this.f3324a.setBoundsInScreen(rect);
    }

    public int hashCode() {
        AccessibilityNodeInfo accessibilityNodeInfo = this.f3324a;
        if (accessibilityNodeInfo == null) {
            return 0;
        }
        return accessibilityNodeInfo.hashCode();
    }

    public void i0(boolean z5) {
        this.f3324a.setCheckable(z5);
    }

    public int j() {
        return this.f3324a.getActions();
    }

    public void j0(boolean z5) {
        this.f3324a.setChecked(z5);
    }

    public void k0(CharSequence charSequence) {
        this.f3324a.setClassName(charSequence);
    }

    public void l(Rect rect) {
        this.f3324a.getBoundsInParent(rect);
    }

    public void l0(boolean z5) {
        this.f3324a.setClickable(z5);
    }

    public void m(Rect rect) {
        this.f3324a.getBoundsInScreen(rect);
    }

    public void m0(Object obj) {
        this.f3324a.setCollectionInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionInfo) ((e) obj).f3375a);
    }

    public void n(Rect rect) {
        if (Build.VERSION.SDK_INT >= 34) {
            d.b(this.f3324a, rect);
            return;
        }
        Rect rect2 = (Rect) this.f3324a.getExtras().getParcelable("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOUNDS_IN_WINDOW_KEY");
        if (rect2 != null) {
            rect.set(rect2.left, rect2.top, rect2.right, rect2.bottom);
        }
    }

    public void n0(Object obj) {
        this.f3324a.setCollectionItemInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionItemInfo) ((f) obj).f3376a);
    }

    public int o() {
        return this.f3324a.getChildCount();
    }

    public void o0(CharSequence charSequence) {
        this.f3324a.setContentDescription(charSequence);
    }

    public CharSequence p() {
        return this.f3324a.getClassName();
    }

    public void p0(boolean z5) {
        this.f3324a.setEnabled(z5);
    }

    public void q0(CharSequence charSequence) {
        this.f3324a.setError(charSequence);
    }

    public CharSequence r() {
        return Build.VERSION.SDK_INT >= 34 ? d.c(this.f3324a) : this.f3324a.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.CONTAINER_TITLE_KEY");
    }

    public void r0(boolean z5) {
        this.f3324a.setFocusable(z5);
    }

    public CharSequence s() {
        return this.f3324a.getContentDescription();
    }

    public void s0(boolean z5) {
        this.f3324a.setFocused(z5);
    }

    public CharSequence t() {
        return this.f3324a.getError();
    }

    public void t0(boolean z5) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f3324a.setHeading(z5);
        } else {
            f0(2, z5);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        Rect rect = new Rect();
        l(rect);
        sb.append("; boundsInParent: " + rect);
        m(rect);
        sb.append("; boundsInScreen: " + rect);
        n(rect);
        sb.append("; boundsInWindow: " + rect);
        sb.append("; packageName: ");
        sb.append(x());
        sb.append("; className: ");
        sb.append(p());
        sb.append("; text: ");
        sb.append(A());
        sb.append("; error: ");
        sb.append(t());
        sb.append("; maxTextLength: ");
        sb.append(v());
        sb.append("; stateDescription: ");
        sb.append(z());
        sb.append("; contentDescription: ");
        sb.append(s());
        sb.append("; tooltipText: ");
        sb.append(B());
        sb.append("; viewIdResName: ");
        sb.append(D());
        sb.append("; uniqueId: ");
        sb.append(C());
        sb.append("; checkable: ");
        sb.append(H());
        sb.append("; checked: ");
        sb.append(I());
        sb.append("; fieldRequired: ");
        sb.append(M());
        sb.append("; focusable: ");
        sb.append(N());
        sb.append("; focused: ");
        sb.append(O());
        sb.append("; selected: ");
        sb.append(U());
        sb.append("; clickable: ");
        sb.append(J());
        sb.append("; longClickable: ");
        sb.append(R());
        sb.append("; contextClickable: ");
        sb.append(K());
        sb.append("; enabled: ");
        sb.append(L());
        sb.append("; password: ");
        sb.append(S());
        sb.append("; scrollable: " + T());
        sb.append("; containerTitle: ");
        sb.append(r());
        sb.append("; granularScrollingSupported: ");
        sb.append(P());
        sb.append("; importantForAccessibility: ");
        sb.append(Q());
        sb.append("; visible: ");
        sb.append(X());
        sb.append("; isTextSelectable: ");
        sb.append(W());
        sb.append("; accessibilityDataSensitive: ");
        sb.append(G());
        sb.append("; [");
        List h5 = h();
        for (int i5 = 0; i5 < h5.size(); i5++) {
            a aVar = (a) h5.get(i5);
            String i6 = i(aVar.b());
            if (i6.equals("ACTION_UNKNOWN") && aVar.c() != null) {
                i6 = aVar.c().toString();
            }
            sb.append(i6);
            if (i5 != h5.size() - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public Bundle u() {
        return this.f3324a.getExtras();
    }

    public void u0(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f3324a.setHintText(charSequence);
        } else {
            this.f3324a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.HINT_TEXT_KEY", charSequence);
        }
    }

    public int v() {
        return this.f3324a.getMaxTextLength();
    }

    public void v0(View view) {
        this.f3324a.setLabelFor(view);
    }

    public void w0(int i5) {
        this.f3324a.setMaxTextLength(i5);
    }

    public CharSequence x() {
        return this.f3324a.getPackageName();
    }

    public void x0(CharSequence charSequence) {
        this.f3324a.setPackageName(charSequence);
    }

    public void y0(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f3324a.setPaneTitle(charSequence);
        } else {
            this.f3324a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY", charSequence);
        }
    }

    public CharSequence z() {
        return Build.VERSION.SDK_INT >= 30 ? b.a(this.f3324a) : this.f3324a.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY");
    }

    public void z0(View view) {
        this.f3325b = -1;
        this.f3324a.setParent(view);
    }

    public void c0() {
    }
}
