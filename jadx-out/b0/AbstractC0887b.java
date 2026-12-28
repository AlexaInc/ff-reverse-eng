package b0;

/* renamed from: b0.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
abstract class AbstractC0887b {

    /* renamed from: b0.b$a */
    public interface a {
        void a(java.lang.Object obj, android.graphics.Rect rect);
    }

    /* renamed from: b0.b$b, reason: collision with other inner class name */
    public interface InterfaceC0202b {
        java.lang.Object a(java.lang.Object obj, int i9);

        int b(java.lang.Object obj);
    }

    /* renamed from: b0.b$c */
    private static class c implements java.util.Comparator {

        /* renamed from: a, reason: collision with root package name */
        private final android.graphics.Rect f11852a = new android.graphics.Rect();

        /* renamed from: b, reason: collision with root package name */
        private final android.graphics.Rect f11853b = new android.graphics.Rect();

        /* renamed from: c, reason: collision with root package name */
        private final boolean f11854c;

        /* renamed from: d, reason: collision with root package name */
        private final b0.AbstractC0887b.a f11855d;

        c(boolean z9, b0.AbstractC0887b.a aVar) {
            this.f11854c = z9;
            this.f11855d = aVar;
        }

        @Override // java.util.Comparator
        public int compare(java.lang.Object obj, java.lang.Object obj2) {
            android.graphics.Rect rect = this.f11852a;
            android.graphics.Rect rect2 = this.f11853b;
            this.f11855d.a(obj, rect);
            this.f11855d.a(obj2, rect2);
            int i9 = rect.top;
            int i10 = rect2.top;
            if (i9 < i10) {
                return -1;
            }
            if (i9 > i10) {
                return 1;
            }
            int i11 = rect.left;
            int i12 = rect2.left;
            if (i11 < i12) {
                return this.f11854c ? 1 : -1;
            }
            if (i11 > i12) {
                return this.f11854c ? -1 : 1;
            }
            int i13 = rect.bottom;
            int i14 = rect2.bottom;
            if (i13 < i14) {
                return -1;
            }
            if (i13 > i14) {
                return 1;
            }
            int i15 = rect.right;
            int i16 = rect2.right;
            if (i15 < i16) {
                return this.f11854c ? 1 : -1;
            }
            if (i15 > i16) {
                return this.f11854c ? -1 : 1;
            }
            return 0;
        }
    }

    private static boolean a(int i9, android.graphics.Rect rect, android.graphics.Rect rect2, android.graphics.Rect rect3) {
        boolean b9 = b(i9, rect, rect2);
        if (b(i9, rect, rect3) || !b9) {
            return false;
        }
        return !j(i9, rect, rect3) || i9 == 17 || i9 == 66 || k(i9, rect, rect2) < m(i9, rect, rect3);
    }

    private static boolean b(int i9, android.graphics.Rect rect, android.graphics.Rect rect2) {
        if (i9 != 17) {
            if (i9 != 33) {
                if (i9 != 66) {
                    if (i9 != 130) {
                        throw new java.lang.IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            return rect2.right >= rect.left && rect2.left <= rect.right;
        }
        return rect2.bottom >= rect.top && rect2.top <= rect.bottom;
    }

    public static java.lang.Object c(java.lang.Object obj, b0.AbstractC0887b.InterfaceC0202b interfaceC0202b, b0.AbstractC0887b.a aVar, java.lang.Object obj2, android.graphics.Rect rect, int i9) {
        android.graphics.Rect rect2 = new android.graphics.Rect(rect);
        if (i9 == 17) {
            rect2.offset(rect.width() + 1, 0);
        } else if (i9 == 33) {
            rect2.offset(0, rect.height() + 1);
        } else if (i9 == 66) {
            rect2.offset(-(rect.width() + 1), 0);
        } else {
            if (i9 != 130) {
                throw new java.lang.IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            rect2.offset(0, -(rect.height() + 1));
        }
        int b9 = interfaceC0202b.b(obj);
        android.graphics.Rect rect3 = new android.graphics.Rect();
        java.lang.Object obj3 = null;
        for (int i10 = 0; i10 < b9; i10++) {
            java.lang.Object a9 = interfaceC0202b.a(obj, i10);
            if (a9 != obj2) {
                aVar.a(a9, rect3);
                if (h(i9, rect, rect3, rect2)) {
                    rect2.set(rect3);
                    obj3 = a9;
                }
            }
        }
        return obj3;
    }

    public static java.lang.Object d(java.lang.Object obj, b0.AbstractC0887b.InterfaceC0202b interfaceC0202b, b0.AbstractC0887b.a aVar, java.lang.Object obj2, int i9, boolean z9, boolean z10) {
        int b9 = interfaceC0202b.b(obj);
        java.util.ArrayList arrayList = new java.util.ArrayList(b9);
        for (int i10 = 0; i10 < b9; i10++) {
            arrayList.add(interfaceC0202b.a(obj, i10));
        }
        java.util.Collections.sort(arrayList, new b0.AbstractC0887b.c(z9, aVar));
        if (i9 == 1) {
            return f(obj2, arrayList, z10);
        }
        if (i9 == 2) {
            return e(obj2, arrayList, z10);
        }
        throw new java.lang.IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD}.");
    }

    private static java.lang.Object e(java.lang.Object obj, java.util.ArrayList arrayList, boolean z9) {
        int size = arrayList.size();
        int lastIndexOf = (obj == null ? -1 : arrayList.lastIndexOf(obj)) + 1;
        if (lastIndexOf < size) {
            return arrayList.get(lastIndexOf);
        }
        if (!z9 || size <= 0) {
            return null;
        }
        return arrayList.get(0);
    }

    private static java.lang.Object f(java.lang.Object obj, java.util.ArrayList arrayList, boolean z9) {
        int size = arrayList.size();
        int indexOf = (obj == null ? size : arrayList.indexOf(obj)) - 1;
        if (indexOf >= 0) {
            return arrayList.get(indexOf);
        }
        if (!z9 || size <= 0) {
            return null;
        }
        return arrayList.get(size - 1);
    }

    private static int g(int i9, int i10) {
        return (i9 * 13 * i9) + (i10 * i10);
    }

    private static boolean h(int i9, android.graphics.Rect rect, android.graphics.Rect rect2, android.graphics.Rect rect3) {
        if (!i(rect, rect2, i9)) {
            return false;
        }
        if (i(rect, rect3, i9) && !a(i9, rect, rect2, rect3)) {
            return !a(i9, rect, rect3, rect2) && g(k(i9, rect, rect2), o(i9, rect, rect2)) < g(k(i9, rect, rect3), o(i9, rect, rect3));
        }
        return true;
    }

    private static boolean i(android.graphics.Rect rect, android.graphics.Rect rect2, int i9) {
        if (i9 == 17) {
            int i10 = rect.right;
            int i11 = rect2.right;
            return (i10 > i11 || rect.left >= i11) && rect.left > rect2.left;
        }
        if (i9 == 33) {
            int i12 = rect.bottom;
            int i13 = rect2.bottom;
            return (i12 > i13 || rect.top >= i13) && rect.top > rect2.top;
        }
        if (i9 == 66) {
            int i14 = rect.left;
            int i15 = rect2.left;
            return (i14 < i15 || rect.right <= i15) && rect.right < rect2.right;
        }
        if (i9 != 130) {
            throw new java.lang.IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        }
        int i16 = rect.top;
        int i17 = rect2.top;
        return (i16 < i17 || rect.bottom <= i17) && rect.bottom < rect2.bottom;
    }

    private static boolean j(int i9, android.graphics.Rect rect, android.graphics.Rect rect2) {
        if (i9 == 17) {
            return rect.left >= rect2.right;
        }
        if (i9 == 33) {
            return rect.top >= rect2.bottom;
        }
        if (i9 == 66) {
            return rect.right <= rect2.left;
        }
        if (i9 == 130) {
            return rect.bottom <= rect2.top;
        }
        throw new java.lang.IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
    }

    private static int k(int i9, android.graphics.Rect rect, android.graphics.Rect rect2) {
        return java.lang.Math.max(0, l(i9, rect, rect2));
    }

    private static int l(int i9, android.graphics.Rect rect, android.graphics.Rect rect2) {
        int i10;
        int i11;
        if (i9 == 17) {
            i10 = rect.left;
            i11 = rect2.right;
        } else if (i9 == 33) {
            i10 = rect.top;
            i11 = rect2.bottom;
        } else if (i9 == 66) {
            i10 = rect2.left;
            i11 = rect.right;
        } else {
            if (i9 != 130) {
                throw new java.lang.IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            i10 = rect2.top;
            i11 = rect.bottom;
        }
        return i10 - i11;
    }

    private static int m(int i9, android.graphics.Rect rect, android.graphics.Rect rect2) {
        return java.lang.Math.max(1, n(i9, rect, rect2));
    }

    private static int n(int i9, android.graphics.Rect rect, android.graphics.Rect rect2) {
        int i10;
        int i11;
        if (i9 == 17) {
            i10 = rect.left;
            i11 = rect2.left;
        } else if (i9 == 33) {
            i10 = rect.top;
            i11 = rect2.top;
        } else if (i9 == 66) {
            i10 = rect2.right;
            i11 = rect.right;
        } else {
            if (i9 != 130) {
                throw new java.lang.IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            i10 = rect2.bottom;
            i11 = rect.bottom;
        }
        return i10 - i11;
    }

    private static int o(int i9, android.graphics.Rect rect, android.graphics.Rect rect2) {
        if (i9 != 17) {
            if (i9 != 33) {
                if (i9 != 66) {
                    if (i9 != 130) {
                        throw new java.lang.IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            return java.lang.Math.abs((rect.left + (rect.width() / 2)) - (rect2.left + (rect2.width() / 2)));
        }
        return java.lang.Math.abs((rect.top + (rect.height() / 2)) - (rect2.top + (rect2.height() / 2)));
    }
}
