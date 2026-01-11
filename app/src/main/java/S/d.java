package s;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.Base64;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p.AbstractC0377c;

/* loaded from: classes.dex */
public abstract class d {

    static class a {
        static int a(TypedArray typedArray, int i2) {
            return typedArray.getType(i2);
        }
    }

    public interface b {
    }

    public static final class c implements b {

        /* renamed from: a, reason: collision with root package name */
        private final C0063d[] f7241a;

        public c(C0063d[] c0063dArr) {
            this.f7241a = c0063dArr;
        }

        public C0063d[] a() {
            return this.f7241a;
        }
    }

    /* renamed from: s.d$d, reason: collision with other inner class name */
    public static final class C0063d {

        /* renamed from: a, reason: collision with root package name */
        private final String f7242a;

        /* renamed from: b, reason: collision with root package name */
        private final int f7243b;

        /* renamed from: c, reason: collision with root package name */
        private final boolean f7244c;

        /* renamed from: d, reason: collision with root package name */
        private final String f7245d;

        /* renamed from: e, reason: collision with root package name */
        private final int f7246e;

        /* renamed from: f, reason: collision with root package name */
        private final int f7247f;

        public C0063d(String str, int i2, boolean z2, String str2, int i3, int i4) {
            this.f7242a = str;
            this.f7243b = i2;
            this.f7244c = z2;
            this.f7245d = str2;
            this.f7246e = i3;
            this.f7247f = i4;
        }

        public int a() {
            return this.f7247f;
        }

        public int b() {
            return this.f7246e;
        }

        public String c() {
            return this.f7245d;
        }

        public int d() {
            return this.f7243b;
        }

        public boolean e() {
            return this.f7244c;
        }
    }

    public static final class e implements b {

        /* renamed from: a, reason: collision with root package name */
        private final y.e f7248a;

        /* renamed from: b, reason: collision with root package name */
        private final y.e f7249b;

        /* renamed from: c, reason: collision with root package name */
        private final int f7250c;

        /* renamed from: d, reason: collision with root package name */
        private final int f7251d;

        /* renamed from: e, reason: collision with root package name */
        private final String f7252e;

        public e(y.e eVar, y.e eVar2, int i2, int i3, String str) {
            this.f7248a = eVar;
            this.f7249b = eVar2;
            this.f7251d = i2;
            this.f7250c = i3;
            this.f7252e = str;
        }

        public y.e a() {
            return this.f7249b;
        }

        public int b() {
            return this.f7251d;
        }

        public y.e c() {
            return this.f7248a;
        }

        public String d() {
            return this.f7252e;
        }

        public int e() {
            return this.f7250c;
        }
    }

    private static int a(TypedArray typedArray, int i2) {
        return a.a(typedArray, i2);
    }

    public static b b(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        int next;
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return d(xmlPullParser, resources);
        }
        throw new XmlPullParserException("No start tag found");
    }

    public static List c(Resources resources, int i2) throws Resources.NotFoundException {
        if (i2 == 0) {
            return Collections.emptyList();
        }
        TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(i2);
        try {
            if (typedArrayObtainTypedArray.length() == 0) {
                return Collections.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            if (a(typedArrayObtainTypedArray, 0) == 1) {
                for (int i3 = 0; i3 < typedArrayObtainTypedArray.length(); i3++) {
                    int resourceId = typedArrayObtainTypedArray.getResourceId(i3, 0);
                    if (resourceId != 0) {
                        arrayList.add(h(resources.getStringArray(resourceId)));
                    }
                }
            } else {
                arrayList.add(h(resources.getStringArray(i2)));
            }
            return arrayList;
        } finally {
            typedArrayObtainTypedArray.recycle();
        }
    }

    private static b d(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, "font-family");
        if (xmlPullParser.getName().equals("font-family")) {
            return e(xmlPullParser, resources);
        }
        g(xmlPullParser);
        return null;
    }

    private static b e(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, Resources.NotFoundException, IOException {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), AbstractC0377c.f6142h);
        String string = typedArrayObtainAttributes.getString(AbstractC0377c.f6143i);
        String string2 = typedArrayObtainAttributes.getString(AbstractC0377c.f6148n);
        String string3 = typedArrayObtainAttributes.getString(AbstractC0377c.f6149o);
        String string4 = typedArrayObtainAttributes.getString(AbstractC0377c.f6145k);
        int resourceId = typedArrayObtainAttributes.getResourceId(AbstractC0377c.f6144j, 0);
        int integer = typedArrayObtainAttributes.getInteger(AbstractC0377c.f6146l, 1);
        int integer2 = typedArrayObtainAttributes.getInteger(AbstractC0377c.f6147m, 500);
        String string5 = typedArrayObtainAttributes.getString(AbstractC0377c.f6150p);
        typedArrayObtainAttributes.recycle();
        if (string != null && string2 != null && string3 != null) {
            while (xmlPullParser.next() != 3) {
                g(xmlPullParser);
            }
            List listC = c(resources, resourceId);
            return new e(new y.e(string, string2, string3, listC), string4 != null ? new y.e(string, string2, string4, listC) : null, integer, integer2, string5);
        }
        ArrayList arrayList = new ArrayList();
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if (xmlPullParser.getName().equals("font")) {
                    arrayList.add(f(xmlPullParser, resources));
                } else {
                    g(xmlPullParser);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new c((C0063d[]) arrayList.toArray(new C0063d[0]));
    }

    private static C0063d f(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), AbstractC0377c.f6151q);
        int i2 = AbstractC0377c.f6160z;
        if (!typedArrayObtainAttributes.hasValue(i2)) {
            i2 = AbstractC0377c.f6153s;
        }
        int i3 = typedArrayObtainAttributes.getInt(i2, 400);
        int i4 = AbstractC0377c.f6158x;
        if (!typedArrayObtainAttributes.hasValue(i4)) {
            i4 = AbstractC0377c.f6154t;
        }
        boolean z2 = 1 == typedArrayObtainAttributes.getInt(i4, 0);
        int i5 = AbstractC0377c.f6132A;
        if (!typedArrayObtainAttributes.hasValue(i5)) {
            i5 = AbstractC0377c.f6155u;
        }
        int i6 = AbstractC0377c.f6159y;
        if (!typedArrayObtainAttributes.hasValue(i6)) {
            i6 = AbstractC0377c.f6156v;
        }
        String string = typedArrayObtainAttributes.getString(i6);
        int i7 = typedArrayObtainAttributes.getInt(i5, 0);
        int i8 = AbstractC0377c.f6157w;
        if (!typedArrayObtainAttributes.hasValue(i8)) {
            i8 = AbstractC0377c.f6152r;
        }
        int resourceId = typedArrayObtainAttributes.getResourceId(i8, 0);
        String string2 = typedArrayObtainAttributes.getString(i8);
        typedArrayObtainAttributes.recycle();
        while (xmlPullParser.next() != 3) {
            g(xmlPullParser);
        }
        return new C0063d(string2, i3, z2, string, i7, resourceId);
    }

    private static void g(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int i2 = 1;
        while (i2 > 0) {
            int next = xmlPullParser.next();
            if (next == 2) {
                i2++;
            } else if (next == 3) {
                i2--;
            }
        }
    }

    private static List h(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            arrayList.add(Base64.decode(str, 0));
        }
        return arrayList;
    }
}
