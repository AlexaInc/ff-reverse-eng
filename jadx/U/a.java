package U;

import android.text.SpannableStringBuilder;
import java.util.Locale;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    static final r f2618d;

    /* renamed from: e, reason: collision with root package name */
    private static final String f2619e;

    /* renamed from: f, reason: collision with root package name */
    private static final String f2620f;

    /* renamed from: g, reason: collision with root package name */
    static final a f2621g;

    /* renamed from: h, reason: collision with root package name */
    static final a f2622h;

    /* renamed from: a, reason: collision with root package name */
    private final boolean f2623a;

    /* renamed from: b, reason: collision with root package name */
    private final int f2624b;

    /* renamed from: c, reason: collision with root package name */
    private final r f2625c;

    /* renamed from: U.a$a, reason: collision with other inner class name */
    public static final class C0052a {

        /* renamed from: a, reason: collision with root package name */
        private boolean f2626a;

        /* renamed from: b, reason: collision with root package name */
        private int f2627b;

        /* renamed from: c, reason: collision with root package name */
        private r f2628c;

        public C0052a() {
            c(a.e(Locale.getDefault()));
        }

        private static a b(boolean z5) {
            return z5 ? a.f2622h : a.f2621g;
        }

        private void c(boolean z5) {
            this.f2626a = z5;
            this.f2628c = a.f2618d;
            this.f2627b = 2;
        }

        public a a() {
            return (this.f2627b == 2 && this.f2628c == a.f2618d) ? b(this.f2626a) : new a(this.f2626a, this.f2627b, this.f2628c);
        }
    }

    private static class b {

        /* renamed from: f, reason: collision with root package name */
        private static final byte[] f2629f = new byte[1792];

        /* renamed from: a, reason: collision with root package name */
        private final CharSequence f2630a;

        /* renamed from: b, reason: collision with root package name */
        private final boolean f2631b;

        /* renamed from: c, reason: collision with root package name */
        private final int f2632c;

        /* renamed from: d, reason: collision with root package name */
        private int f2633d;

        /* renamed from: e, reason: collision with root package name */
        private char f2634e;

        static {
            for (int i5 = 0; i5 < 1792; i5++) {
                f2629f[i5] = Character.getDirectionality(i5);
            }
        }

        b(CharSequence charSequence, boolean z5) {
            this.f2630a = charSequence;
            this.f2631b = z5;
            this.f2632c = charSequence.length();
        }

        private static byte c(char c5) {
            return c5 < 1792 ? f2629f[c5] : Character.getDirectionality(c5);
        }

        private byte f() {
            char charAt;
            int i5 = this.f2633d;
            do {
                int i6 = this.f2633d;
                if (i6 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f2630a;
                int i7 = i6 - 1;
                this.f2633d = i7;
                charAt = charSequence.charAt(i7);
                this.f2634e = charAt;
                if (charAt == '&') {
                    return (byte) 12;
                }
            } while (charAt != ';');
            this.f2633d = i5;
            this.f2634e = ';';
            return (byte) 13;
        }

        private byte g() {
            char charAt;
            do {
                int i5 = this.f2633d;
                if (i5 >= this.f2632c) {
                    return (byte) 12;
                }
                CharSequence charSequence = this.f2630a;
                this.f2633d = i5 + 1;
                charAt = charSequence.charAt(i5);
                this.f2634e = charAt;
            } while (charAt != ';');
            return (byte) 12;
        }

        private byte h() {
            char charAt;
            int i5 = this.f2633d;
            while (true) {
                int i6 = this.f2633d;
                if (i6 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f2630a;
                int i7 = i6 - 1;
                this.f2633d = i7;
                char charAt2 = charSequence.charAt(i7);
                this.f2634e = charAt2;
                if (charAt2 == '<') {
                    return (byte) 12;
                }
                if (charAt2 == '>') {
                    break;
                }
                if (charAt2 == '\"' || charAt2 == '\'') {
                    do {
                        int i8 = this.f2633d;
                        if (i8 > 0) {
                            CharSequence charSequence2 = this.f2630a;
                            int i9 = i8 - 1;
                            this.f2633d = i9;
                            charAt = charSequence2.charAt(i9);
                            this.f2634e = charAt;
                        }
                    } while (charAt != charAt2);
                }
            }
            this.f2633d = i5;
            this.f2634e = '>';
            return (byte) 13;
        }

        private byte i() {
            char charAt;
            int i5 = this.f2633d;
            while (true) {
                int i6 = this.f2633d;
                if (i6 >= this.f2632c) {
                    this.f2633d = i5;
                    this.f2634e = '<';
                    return (byte) 13;
                }
                CharSequence charSequence = this.f2630a;
                this.f2633d = i6 + 1;
                char charAt2 = charSequence.charAt(i6);
                this.f2634e = charAt2;
                if (charAt2 == '>') {
                    return (byte) 12;
                }
                if (charAt2 == '\"' || charAt2 == '\'') {
                    do {
                        int i7 = this.f2633d;
                        if (i7 < this.f2632c) {
                            CharSequence charSequence2 = this.f2630a;
                            this.f2633d = i7 + 1;
                            charAt = charSequence2.charAt(i7);
                            this.f2634e = charAt;
                        }
                    } while (charAt != charAt2);
                }
            }
        }

        byte a() {
            char charAt = this.f2630a.charAt(this.f2633d - 1);
            this.f2634e = charAt;
            if (Character.isLowSurrogate(charAt)) {
                int codePointBefore = Character.codePointBefore(this.f2630a, this.f2633d);
                this.f2633d -= Character.charCount(codePointBefore);
                return Character.getDirectionality(codePointBefore);
            }
            this.f2633d--;
            byte c5 = c(this.f2634e);
            if (!this.f2631b) {
                return c5;
            }
            char c6 = this.f2634e;
            return c6 == '>' ? h() : c6 == ';' ? f() : c5;
        }

        byte b() {
            char charAt = this.f2630a.charAt(this.f2633d);
            this.f2634e = charAt;
            if (Character.isHighSurrogate(charAt)) {
                int codePointAt = Character.codePointAt(this.f2630a, this.f2633d);
                this.f2633d += Character.charCount(codePointAt);
                return Character.getDirectionality(codePointAt);
            }
            this.f2633d++;
            byte c5 = c(this.f2634e);
            if (!this.f2631b) {
                return c5;
            }
            char c6 = this.f2634e;
            return c6 == '<' ? i() : c6 == '&' ? g() : c5;
        }

        int d() {
            this.f2633d = 0;
            int i5 = 0;
            int i6 = 0;
            int i7 = 0;
            while (this.f2633d < this.f2632c && i5 == 0) {
                byte b5 = b();
                if (b5 != 0) {
                    if (b5 == 1 || b5 == 2) {
                        if (i7 == 0) {
                            return 1;
                        }
                    } else if (b5 != 9) {
                        switch (b5) {
                            case 14:
                            case 15:
                                i7++;
                                i6 = -1;
                                continue;
                            case 16:
                            case 17:
                                i7++;
                                i6 = 1;
                                continue;
                            case 18:
                                i7--;
                                i6 = 0;
                                continue;
                        }
                    }
                } else if (i7 == 0) {
                    return -1;
                }
                i5 = i7;
            }
            if (i5 == 0) {
                return 0;
            }
            if (i6 != 0) {
                return i6;
            }
            while (this.f2633d > 0) {
                switch (a()) {
                    case 14:
                    case 15:
                        if (i5 == i7) {
                            return -1;
                        }
                        break;
                    case 16:
                    case 17:
                        if (i5 == i7) {
                            return 1;
                        }
                        break;
                    case 18:
                        i7++;
                        continue;
                }
                i7--;
            }
            return 0;
        }

        int e() {
            this.f2633d = this.f2632c;
            int i5 = 0;
            int i6 = 0;
            while (this.f2633d > 0) {
                byte a5 = a();
                if (a5 != 0) {
                    if (a5 == 1 || a5 == 2) {
                        if (i5 == 0) {
                            return 1;
                        }
                        if (i6 == 0) {
                            i6 = i5;
                        }
                    } else if (a5 != 9) {
                        switch (a5) {
                            case 14:
                            case 15:
                                if (i6 == i5) {
                                    return -1;
                                }
                                i5--;
                                break;
                            case 16:
                            case 17:
                                if (i6 == i5) {
                                    return 1;
                                }
                                i5--;
                                break;
                            case 18:
                                i5++;
                                break;
                            default:
                                if (i6 != 0) {
                                    break;
                                } else {
                                    i6 = i5;
                                    break;
                                }
                        }
                    } else {
                        continue;
                    }
                } else {
                    if (i5 == 0) {
                        return -1;
                    }
                    if (i6 == 0) {
                        i6 = i5;
                    }
                }
            }
            return 0;
        }
    }

    static {
        r rVar = s.f2637c;
        f2618d = rVar;
        f2619e = Character.toString((char) 8206);
        f2620f = Character.toString((char) 8207);
        f2621g = new a(false, 2, rVar);
        f2622h = new a(true, 2, rVar);
    }

    a(boolean z5, int i5, r rVar) {
        this.f2623a = z5;
        this.f2624b = i5;
        this.f2625c = rVar;
    }

    private static int a(CharSequence charSequence) {
        return new b(charSequence, false).d();
    }

    private static int b(CharSequence charSequence) {
        return new b(charSequence, false).e();
    }

    public static a c() {
        return new C0052a().a();
    }

    static boolean e(Locale locale) {
        return t.a(locale) == 1;
    }

    private String f(CharSequence charSequence, r rVar) {
        boolean a5 = rVar.a(charSequence, 0, charSequence.length());
        return (this.f2623a || !(a5 || b(charSequence) == 1)) ? this.f2623a ? (!a5 || b(charSequence) == -1) ? f2620f : "" : "" : f2619e;
    }

    private String g(CharSequence charSequence, r rVar) {
        boolean a5 = rVar.a(charSequence, 0, charSequence.length());
        return (this.f2623a || !(a5 || a(charSequence) == 1)) ? this.f2623a ? (!a5 || a(charSequence) == -1) ? f2620f : "" : "" : f2619e;
    }

    public boolean d() {
        return (this.f2624b & 2) != 0;
    }

    public CharSequence h(CharSequence charSequence) {
        return i(charSequence, this.f2625c, true);
    }

    public CharSequence i(CharSequence charSequence, r rVar, boolean z5) {
        if (charSequence == null) {
            return null;
        }
        boolean a5 = rVar.a(charSequence, 0, charSequence.length());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (d() && z5) {
            spannableStringBuilder.append((CharSequence) g(charSequence, a5 ? s.f2636b : s.f2635a));
        }
        if (a5 != this.f2623a) {
            spannableStringBuilder.append(a5 ? (char) 8235 : (char) 8234);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append((char) 8236);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        if (z5) {
            spannableStringBuilder.append((CharSequence) f(charSequence, a5 ? s.f2636b : s.f2635a));
        }
        return spannableStringBuilder;
    }

    public String j(String str) {
        return k(str, this.f2625c, true);
    }

    public String k(String str, r rVar, boolean z5) {
        if (str == null) {
            return null;
        }
        return i(str, rVar, z5).toString();
    }
}
