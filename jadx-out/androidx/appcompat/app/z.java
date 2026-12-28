package androidx.appcompat.app;

/* loaded from: /home/user/ff_apk/classes.dex */
class z {

    /* renamed from: a, reason: collision with root package name */
    private final java.util.Deque f7315a = new java.util.ArrayDeque();

    z() {
    }

    private static boolean b(org.xmlpull.v1.XmlPullParser xmlPullParser) {
        if (xmlPullParser != null) {
            try {
                if (xmlPullParser.getEventType() != 3) {
                    if (xmlPullParser.getEventType() != 1) {
                        return false;
                    }
                }
            } catch (org.xmlpull.v1.XmlPullParserException unused) {
            }
        }
        return true;
    }

    private static org.xmlpull.v1.XmlPullParser c(java.util.Deque deque) {
        while (!deque.isEmpty()) {
            org.xmlpull.v1.XmlPullParser xmlPullParser = (org.xmlpull.v1.XmlPullParser) ((java.lang.ref.WeakReference) deque.peek()).get();
            if (!b(xmlPullParser)) {
                return xmlPullParser;
            }
            deque.pop();
        }
        return null;
    }

    private static boolean d(org.xmlpull.v1.XmlPullParser xmlPullParser, org.xmlpull.v1.XmlPullParser xmlPullParser2) {
        if (xmlPullParser2 == null || xmlPullParser == xmlPullParser2) {
            return false;
        }
        try {
            if (xmlPullParser2.getEventType() == 2) {
                return "include".equals(xmlPullParser2.getName());
            }
            return false;
        } catch (org.xmlpull.v1.XmlPullParserException unused) {
            return false;
        }
    }

    boolean a(android.util.AttributeSet attributeSet) {
        if (!(attributeSet instanceof org.xmlpull.v1.XmlPullParser)) {
            return false;
        }
        org.xmlpull.v1.XmlPullParser xmlPullParser = (org.xmlpull.v1.XmlPullParser) attributeSet;
        if (xmlPullParser.getDepth() != 1) {
            return false;
        }
        org.xmlpull.v1.XmlPullParser c9 = c(this.f7315a);
        this.f7315a.push(new java.lang.ref.WeakReference(xmlPullParser));
        return d(xmlPullParser, c9);
    }
}
