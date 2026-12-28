package U;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    static final U.r f4679d;

    /* renamed from: e, reason: collision with root package name */
    private static final java.lang.String f4680e;

    /* renamed from: f, reason: collision with root package name */
    private static final java.lang.String f4681f;

    /* renamed from: g, reason: collision with root package name */
    static final U.a f4682g;

    /* renamed from: h, reason: collision with root package name */
    static final U.a f4683h;

    /* renamed from: a, reason: collision with root package name */
    private final boolean f4684a;

    /* renamed from: b, reason: collision with root package name */
    private final int f4685b;

    /* renamed from: c, reason: collision with root package name */
    private final U.r f4686c;

    /* renamed from: U.a$a, reason: collision with other inner class name */
    public static final class C0097a {

        /* renamed from: a, reason: collision with root package name */
        private boolean f4687a;

        /* renamed from: b, reason: collision with root package name */
        private int f4688b;

        /* renamed from: c, reason: collision with root package name */
        private U.r f4689c;

        public C0097a() {
            c(U.a.e(java.util.Locale.getDefault()));
        }

        private static U.a b(boolean z9) {
            return z9 ? U.a.f4683h : U.a.f4682g;
        }

        private void c(boolean z9) {
            this.f4687a = z9;
            this.f4689c = U.a.f4679d;
            this.f4688b = 2;
        }

        public U.a a() {
            return (this.f4688b == 2 && this.f4689c == U.a.f4679d) ? b(this.f4687a) : new U.a(this.f4687a, this.f4688b, this.f4689c);
        }
    }

    private static class b {

        /* renamed from: f, reason: collision with root package name */
        private static final byte[] f4690f = new byte[1792];

        /* renamed from: a, reason: collision with root package name */
        private final java.lang.CharSequence f4691a;

        /* renamed from: b, reason: collision with root package name */
        private final boolean f4692b;

        /* renamed from: c, reason: collision with root package name */
        private final int f4693c;

        /* renamed from: d, reason: collision with root package name */
        private int f4694d;

        /* renamed from: e, reason: collision with root package name */
        private char f4695e;

        static {
            for (int i9 = 0; i9 < 1792; i9++) {
                f4690f[i9] = java.lang.Character.getDirectionality(i9);
            }
        }

        b(java.lang.CharSequence charSequence, boolean z9) {
            this.f4691a = charSequence;
            this.f4692b = z9;
            this.f4693c = charSequence.length();
        }

        private static byte c(char c9) {
            return c9 < 1792 ? f4690f[c9] : java.lang.Character.getDirectionality(c9);
        }

        private byte f() {
            char charAt;
            int i9 = this.f4694d;
            do {
                int i10 = this.f4694d;
                if (i10 <= 0) {
                    break;
                }
                java.lang.CharSequence charSequence = this.f4691a;
                int i11 = i10 - 1;
                this.f4694d = i11;
                charAt = charSequence.charAt(i11);
                this.f4695e = charAt;
                if (charAt == '&') {
                    return (byte) 12;
                }
            } while (charAt != ';');
            this.f4694d = i9;
            this.f4695e = ';';
            return (byte) 13;
        }

        private byte g() {
            char charAt;
            do {
                int i9 = this.f4694d;
                if (i9 >= this.f4693c) {
                    return (byte) 12;
                }
                java.lang.CharSequence charSequence = this.f4691a;
                this.f4694d = i9 + 1;
                charAt = charSequence.charAt(i9);
                this.f4695e = charAt;
            } while (charAt != ';');
            return (byte) 12;
        }

        private byte h() {
            char charAt;
            int i9 = this.f4694d;
            while (true) {
                int i10 = this.f4694d;
                if (i10 <= 0) {
                    break;
                }
                java.lang.CharSequence charSequence = this.f4691a;
                int i11 = i10 - 1;
                this.f4694d = i11;
                char charAt2 = charSequence.charAt(i11);
                this.f4695e = charAt2;
                if (charAt2 == '<') {
                    return (byte) 12;
                }
                if (charAt2 == '>') {
                    break;
                }
                if (charAt2 == '\"' || charAt2 == '\'') {
                    do {
                        int i12 = this.f4694d;
                        if (i12 > 0) {
                            java.lang.CharSequence charSequence2 = this.f4691a;
                            int i13 = i12 - 1;
                            this.f4694d = i13;
                            charAt = charSequence2.charAt(i13);
                            this.f4695e = charAt;
                        }
                    } while (charAt != charAt2);
                }
            }
            this.f4694d = i9;
            this.f4695e = '>';
            return (byte) 13;
        }

        private byte i() {
            char charAt;
            int i9 = this.f4694d;
            while (true) {
                int i10 = this.f4694d;
                if (i10 >= this.f4693c) {
                    this.f4694d = i9;
                    this.f4695e = '<';
                    return (byte) 13;
                }
                java.lang.CharSequence charSequence = this.f4691a;
                this.f4694d = i10 + 1;
                char charAt2 = charSequence.charAt(i10);
                this.f4695e = charAt2;
                if (charAt2 == '>') {
                    return (byte) 12;
                }
                if (charAt2 == '\"' || charAt2 == '\'') {
                    do {
                        int i11 = this.f4694d;
                        if (i11 < this.f4693c) {
                            java.lang.CharSequence charSequence2 = this.f4691a;
                            this.f4694d = i11 + 1;
                            charAt = charSequence2.charAt(i11);
                            this.f4695e = charAt;
                        }
                    } while (charAt != charAt2);
                }
            }
        }

        byte a() {
            char charAt = this.f4691a.charAt(this.f4694d - 1);
            this.f4695e = charAt;
            if (java.lang.Character.isLowSurrogate(charAt)) {
                int codePointBefore = java.lang.Character.codePointBefore(this.f4691a, this.f4694d);
                this.f4694d -= java.lang.Character.charCount(codePointBefore);
                return java.lang.Character.getDirectionality(codePointBefore);
            }
            this.f4694d--;
            byte c9 = c(this.f4695e);
            if (!this.f4692b) {
                return c9;
            }
            char c10 = this.f4695e;
            return c10 == '>' ? h() : c10 == ';' ? f() : c9;
        }

        byte b() {
            char charAt = this.f4691a.charAt(this.f4694d);
            this.f4695e = charAt;
            if (java.lang.Character.isHighSurrogate(charAt)) {
                int codePointAt = java.lang.Character.codePointAt(this.f4691a, this.f4694d);
                this.f4694d += java.lang.Character.charCount(codePointAt);
                return java.lang.Character.getDirectionality(codePointAt);
            }
            this.f4694d++;
            byte c9 = c(this.f4695e);
            if (!this.f4692b) {
                return c9;
            }
            char c10 = this.f4695e;
            return c10 == '<' ? i() : c10 == '&' ? g() : c9;
        }

        int d() {
            this.f4694d = 0;
            int i9 = 0;
            int i10 = 0;
            int i11 = 0;
            while (this.f4694d < this.f4693c && i9 == 0) {
                byte b9 = b();
                if (b9 != 0) {
                    if (b9 == 1 || b9 == 2) {
                        if (i11 == 0) {
                            return 1;
                        }
                    } else if (b9 != 9) {
                        switch (b9) {
                            case 14:
                            case 15:
                                i11++;
                                i10 = -1;
                                continue;
                            case 16:
                            case 17:
                                i11++;
                                i10 = 1;
                                continue;
                            case 18:
                                i11--;
                                i10 = 0;
                                continue;
                        }
                    }
                } else if (i11 == 0) {
                    return -1;
                }
                i9 = i11;
            }
            if (i9 == 0) {
                return 0;
            }
            if (i10 != 0) {
                return i10;
            }
            while (this.f4694d > 0) {
                switch (a()) {
                    case 14:
                    case 15:
                        if (i9 == i11) {
                            return -1;
                        }
                        break;
                    case 16:
                    case 17:
                        if (i9 == i11) {
                            return 1;
                        }
                        break;
                    case 18:
                        i11++;
                        continue;
                }
                i11--;
            }
            return 0;
        }

        int e() {
            this.f4694d = this.f4693c;
            int i9 = 0;
            int i10 = 0;
            while (this.f4694d > 0) {
                byte a9 = a();
                if (a9 != 0) {
                    if (a9 == 1 || a9 == 2) {
                        if (i9 == 0) {
                            return 1;
                        }
                        if (i10 == 0) {
                            i10 = i9;
                        }
                    } else if (a9 != 9) {
                        switch (a9) {
                            case 14:
                            case 15:
                                if (i10 == i9) {
                                    return -1;
                                }
                                i9--;
                                break;
                            case 16:
                            case 17:
                                if (i10 == i9) {
                                    return 1;
                                }
                                i9--;
                                break;
                            case 18:
                                i9++;
                                break;
                            default:
                                if (i10 != 0) {
                                    break;
                                } else {
                                    i10 = i9;
                                    break;
                                }
                        }
                    } else {
                        continue;
                    }
                } else {
                    if (i9 == 0) {
                        return -1;
                    }
                    if (i10 == 0) {
                        i10 = i9;
                    }
                }
            }
            return 0;
        }
    }

    static {
        U.r rVar = U.s.f4698c;
        f4679d = rVar;
        f4680e = java.lang.Character.toString((char) 8206);
        f4681f = java.lang.Character.toString((char) 8207);
        f4682g = new U.a(false, 2, rVar);
        f4683h = new U.a(true, 2, rVar);
    }

    a(boolean z9, int i9, U.r rVar) {
        this.f4684a = z9;
        this.f4685b = i9;
        this.f4686c = rVar;
    }

    private static int a(java.lang.CharSequence charSequence) {
        return new U.a.b(charSequence, false).d();
    }

    private static int b(java.lang.CharSequence charSequence) {
        return new U.a.b(charSequence, false).e();
    }

    public static U.a c() {
        return new U.a.C0097a().a();
    }

    static boolean e(java.util.Locale locale) {
        return U.t.a(locale) == 1;
    }

    private java.lang.String f(java.lang.CharSequence charSequence, U.r rVar) {
        boolean a9 = rVar.a(charSequence, 0, charSequence.length());
        return (this.f4684a || !(a9 || b(charSequence) == 1)) ? this.f4684a ? (!a9 || b(charSequence) == -1) ? f4681f : "" : "" : f4680e;
    }

    private java.lang.String g(java.lang.CharSequence charSequence, U.r rVar) {
        boolean a9 = rVar.a(charSequence, 0, charSequence.length());
        return (this.f4684a || !(a9 || a(charSequence) == 1)) ? this.f4684a ? (!a9 || a(charSequence) == -1) ? f4681f : "" : "" : f4680e;
    }

    public boolean d() {
        return (this.f4685b & 2) != 0;
    }

    public java.lang.CharSequence h(java.lang.CharSequence charSequence) {
        return i(charSequence, this.f4686c, true);
    }

    public java.lang.CharSequence i(java.lang.CharSequence charSequence, U.r rVar, boolean z9) {
        if (charSequence == null) {
            return null;
        }
        boolean a9 = rVar.a(charSequence, 0, charSequence.length());
        android.text.SpannableStringBuilder spannableStringBuilder = new android.text.SpannableStringBuilder();
        if (d() && z9) {
            spannableStringBuilder.append((java.lang.CharSequence) g(charSequence, a9 ? U.s.f4697b : U.s.f4696a));
        }
        if (a9 != this.f4684a) {
            spannableStringBuilder.append(a9 ? (char) 8235 : (char) 8234);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append((char) 8236);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        if (z9) {
            spannableStringBuilder.append((java.lang.CharSequence) f(charSequence, a9 ? U.s.f4697b : U.s.f4696a));
        }
        return spannableStringBuilder;
    }

    public java.lang.String j(java.lang.String str) {
        return k(str, this.f4686c, true);
    }

    public java.lang.String k(java.lang.String str, U.r rVar, boolean z9) {
        if (str == null) {
            return null;
        }
        return i(str, rVar, z9).toString();
    }
}
