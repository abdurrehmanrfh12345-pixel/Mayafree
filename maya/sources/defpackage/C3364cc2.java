package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.SubMenu;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: cc2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3364cc2 extends MenuInflater {
    public static final Class[] e;
    public static final Class[] f;
    public final Object[] a;
    public final Object[] b;
    public final Context c;
    public Object d;

    static {
        Class[] clsArr = {Context.class};
        e = clsArr;
        f = clsArr;
    }

    public C3364cc2(Context context) {
        super(context);
        this.c = context;
        Object[] objArr = {context};
        this.a = objArr;
        this.b = objArr;
    }

    public static Object a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r4v57 */
    public final void b(XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Menu menu) {
        ?? r4;
        int i;
        boolean z;
        ColorStateList colorStateList;
        int resourceId;
        C3114bc2 c3114bc2 = new C3114bc2(this, menu);
        int eventType = xmlResourceParser.getEventType();
        while (true) {
            r4 = 1;
            i = 2;
            if (eventType == 2) {
                String name = xmlResourceParser.getName();
                if (!name.equals("menu")) {
                    throw new RuntimeException("Expecting menu, got ".concat(name));
                }
                eventType = xmlResourceParser.next();
            } else {
                eventType = xmlResourceParser.next();
                if (eventType == 1) {
                    break;
                }
            }
        }
        boolean z2 = false;
        boolean z3 = false;
        String str = null;
        while (!z2) {
            if (eventType == r4) {
                throw new RuntimeException("Unexpected end of document");
            }
            if (eventType != i) {
                if (eventType == 3) {
                    String name2 = xmlResourceParser.getName();
                    if (z3 && name2.equals(str)) {
                        z = r4;
                        z3 = false;
                        str = null;
                        eventType = xmlResourceParser.next();
                        r4 = z;
                        i = 2;
                        z3 = z3;
                    } else if (name2.equals("group")) {
                        c3114bc2.b = 0;
                        c3114bc2.c = 0;
                        c3114bc2.d = 0;
                        c3114bc2.e = 0;
                        c3114bc2.f = r4;
                        c3114bc2.g = r4;
                    } else if (name2.equals("item")) {
                        if (!c3114bc2.h) {
                            c3114bc2.h = r4;
                            c3114bc2.b(c3114bc2.a.add(c3114bc2.b, c3114bc2.i, c3114bc2.j, c3114bc2.k));
                        }
                    } else if (name2.equals("menu")) {
                        z = r4;
                        z2 = z;
                    }
                }
                z = r4;
            } else {
                if (!z3) {
                    String name3 = xmlResourceParser.getName();
                    boolean equals = name3.equals("group");
                    C3364cc2 c3364cc2 = c3114bc2.D;
                    if (equals) {
                        TypedArray obtainStyledAttributes = c3364cc2.c.obtainStyledAttributes(attributeSet, AbstractC8521xE1.l);
                        c3114bc2.b = obtainStyledAttributes.getResourceId(r4, 0);
                        c3114bc2.c = obtainStyledAttributes.getInt(3, 0);
                        c3114bc2.d = obtainStyledAttributes.getInt(4, 0);
                        c3114bc2.e = obtainStyledAttributes.getInt(5, 0);
                        c3114bc2.f = obtainStyledAttributes.getBoolean(2, r4);
                        c3114bc2.g = obtainStyledAttributes.getBoolean(0, r4);
                        obtainStyledAttributes.recycle();
                    } else {
                        if (name3.equals("item")) {
                            Context context = c3364cc2.c;
                            TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, AbstractC8521xE1.m);
                            c3114bc2.i = obtainStyledAttributes2.getResourceId(2, 0);
                            c3114bc2.j = (obtainStyledAttributes2.getInt(5, c3114bc2.c) & (-65536)) | (obtainStyledAttributes2.getInt(6, c3114bc2.d) & 65535);
                            c3114bc2.k = obtainStyledAttributes2.getText(7);
                            c3114bc2.l = obtainStyledAttributes2.getText(8);
                            c3114bc2.m = obtainStyledAttributes2.getResourceId(0, 0);
                            String string = obtainStyledAttributes2.getString(9);
                            c3114bc2.n = string == null ? (char) 0 : string.charAt(0);
                            c3114bc2.o = obtainStyledAttributes2.getInt(16, 4096);
                            String string2 = obtainStyledAttributes2.getString(10);
                            c3114bc2.p = string2 == null ? (char) 0 : string2.charAt(0);
                            c3114bc2.q = obtainStyledAttributes2.getInt(20, 4096);
                            if (obtainStyledAttributes2.hasValue(11)) {
                                c3114bc2.r = obtainStyledAttributes2.getBoolean(11, false) ? 1 : 0;
                            } else {
                                c3114bc2.r = c3114bc2.e;
                            }
                            c3114bc2.s = obtainStyledAttributes2.getBoolean(3, false);
                            c3114bc2.t = obtainStyledAttributes2.getBoolean(4, c3114bc2.f);
                            c3114bc2.u = obtainStyledAttributes2.getBoolean(1, c3114bc2.g);
                            c3114bc2.v = obtainStyledAttributes2.getInt(21, -1);
                            c3114bc2.y = obtainStyledAttributes2.getString(12);
                            c3114bc2.w = obtainStyledAttributes2.getResourceId(13, 0);
                            c3114bc2.x = obtainStyledAttributes2.getString(15);
                            String string3 = obtainStyledAttributes2.getString(14);
                            if (string3 != null && c3114bc2.w == 0 && c3114bc2.x == null) {
                                AbstractC8232w42.l(c3114bc2.a(string3, f, c3364cc2.b));
                            }
                            c3114bc2.z = obtainStyledAttributes2.getText(17);
                            c3114bc2.A = obtainStyledAttributes2.getText(22);
                            if (obtainStyledAttributes2.hasValue(19)) {
                                c3114bc2.C = AbstractC4216g10.b(obtainStyledAttributes2.getInt(19, -1), c3114bc2.C);
                            } else {
                                c3114bc2.C = null;
                            }
                            if (obtainStyledAttributes2.hasValue(18)) {
                                if (!obtainStyledAttributes2.hasValue(18) || (resourceId = obtainStyledAttributes2.getResourceId(18, 0)) == 0 || (colorStateList = AbstractC9082zT2.i(context, resourceId)) == null) {
                                    colorStateList = obtainStyledAttributes2.getColorStateList(18);
                                }
                                c3114bc2.B = colorStateList;
                            } else {
                                c3114bc2.B = null;
                            }
                            obtainStyledAttributes2.recycle();
                            c3114bc2.h = false;
                            z = true;
                        } else if (name3.equals("menu")) {
                            z = true;
                            c3114bc2.h = true;
                            SubMenu addSubMenu = c3114bc2.a.addSubMenu(c3114bc2.b, c3114bc2.i, c3114bc2.j, c3114bc2.k);
                            c3114bc2.b(addSubMenu.getItem());
                            b(xmlResourceParser, attributeSet, addSubMenu);
                        } else {
                            z = true;
                            str = name3;
                            z3 = true;
                        }
                        eventType = xmlResourceParser.next();
                        r4 = z;
                        i = 2;
                        z3 = z3;
                    }
                }
                z = r4;
            }
            eventType = xmlResourceParser.next();
            r4 = z;
            i = 2;
            z3 = z3;
        }
    }

    @Override // android.view.MenuInflater
    public final void inflate(int i, Menu menu) {
        if (!(menu instanceof P81)) {
            super.inflate(i, menu);
            return;
        }
        XmlResourceParser xmlResourceParser = null;
        try {
            try {
                try {
                    xmlResourceParser = this.c.getResources().getLayout(i);
                    b(xmlResourceParser, Xml.asAttributeSet(xmlResourceParser), menu);
                    xmlResourceParser.close();
                } catch (IOException e2) {
                    throw new InflateException("Error inflating menu XML", e2);
                }
            } catch (XmlPullParserException e3) {
                throw new InflateException("Error inflating menu XML", e3);
            }
        } catch (Throwable th) {
            if (xmlResourceParser != null) {
                xmlResourceParser.close();
            }
            throw th;
        }
    }
}
