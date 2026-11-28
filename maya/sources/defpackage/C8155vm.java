package defpackage;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import android.util.Xml;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: vm, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8155vm {
    public int a;
    public Object b;

    public /* synthetic */ C8155vm(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:111:0x01c8, code lost:
    
        throw new org.xmlpull.v1.XmlPullParserException(r3.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C8155vm b(Resources resources, int i, Resources.Theme theme) {
        int next;
        float f;
        int i2;
        float f2;
        float f3;
        float f4;
        float f5;
        int i3;
        Shader radialGradient;
        XmlResourceParser xml = resources.getXml(i);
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
        if (!name.equals("gradient")) {
            if (name.equals("selector")) {
                ColorStateList b = AbstractC6298oL.b(resources, xml, asAttributeSet, theme);
                return new C8155vm(null, b, b.getDefaultColor());
            }
            throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
        }
        String name2 = xml.getName();
        if (!name2.equals("gradient")) {
            throw new XmlPullParserException(xml.getPositionDescription() + ": invalid gradient color tag " + name2);
        }
        TypedArray f6 = AbstractC5821mQ2.f(resources, theme, asAttributeSet, AbstractC8271wE1.d);
        float f7 = !AbstractC5821mQ2.d(xml, "startX") ? 0.0f : f6.getFloat(8, 0.0f);
        float f8 = !AbstractC5821mQ2.d(xml, "startY") ? 0.0f : f6.getFloat(9, 0.0f);
        float f9 = !AbstractC5821mQ2.d(xml, "endX") ? 0.0f : f6.getFloat(10, 0.0f);
        float f10 = !AbstractC5821mQ2.d(xml, "endY") ? 0.0f : f6.getFloat(11, 0.0f);
        float f11 = !AbstractC5821mQ2.d(xml, "centerX") ? 0.0f : f6.getFloat(3, 0.0f);
        float f12 = !AbstractC5821mQ2.d(xml, "centerY") ? 0.0f : f6.getFloat(4, 0.0f);
        int i4 = !AbstractC5821mQ2.d(xml, "type") ? 0 : f6.getInt(2, 0);
        int color = !AbstractC5821mQ2.d(xml, "startColor") ? 0 : f6.getColor(0, 0);
        boolean d = AbstractC5821mQ2.d(xml, "centerColor");
        int color2 = !AbstractC5821mQ2.d(xml, "centerColor") ? 0 : f6.getColor(7, 0);
        int color3 = !AbstractC5821mQ2.d(xml, "endColor") ? 0 : f6.getColor(1, 0);
        if (AbstractC5821mQ2.d(xml, "tileMode")) {
            f = f11;
            i2 = f6.getInt(6, 0);
        } else {
            f = f11;
            i2 = 0;
        }
        if (AbstractC5821mQ2.d(xml, "gradientRadius")) {
            f2 = f12;
            f3 = f6.getFloat(5, 0.0f);
        } else {
            f2 = f12;
            f3 = 0.0f;
        }
        f6.recycle();
        int depth = xml.getDepth() + 1;
        float f13 = f3;
        ArrayList arrayList = new ArrayList(20);
        float f14 = f10;
        ArrayList arrayList2 = new ArrayList(20);
        while (true) {
            int next2 = xml.next();
            f4 = f9;
            if (next2 == 1) {
                f5 = f8;
                break;
            }
            int depth2 = xml.getDepth();
            f5 = f8;
            if (depth2 < depth && next2 == 3) {
                break;
            }
            if (next2 == 2 && depth2 <= depth && xml.getName().equals("item")) {
                TypedArray f15 = AbstractC5821mQ2.f(resources, theme, asAttributeSet, AbstractC8271wE1.e);
                boolean hasValue = f15.hasValue(0);
                boolean hasValue2 = f15.hasValue(1);
                if (!hasValue || !hasValue2) {
                    break;
                }
                int color4 = f15.getColor(0, 0);
                float f16 = f15.getFloat(1, 0.0f);
                f15.recycle();
                arrayList2.add(Integer.valueOf(color4));
                arrayList.add(Float.valueOf(f16));
            }
            f9 = f4;
            f8 = f5;
        }
        C4936iu c4936iu = arrayList2.size() > 0 ? new C4936iu(arrayList2, arrayList) : null;
        if (c4936iu == null) {
            c4936iu = d ? new C4936iu(color, color2, color3) : new C4936iu(color, color3);
        }
        if (i4 == 1) {
            float f17 = f;
            float f18 = f2;
            i3 = 0;
            if (f13 <= 0.0f) {
                throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
            }
            radialGradient = new RadialGradient(f17, f18, f13, c4936iu.a, c4936iu.b, i2 != 1 ? i2 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR : Shader.TileMode.REPEAT);
        } else if (i4 != 2) {
            i3 = 0;
            radialGradient = new LinearGradient(f7, f5, f4, f14, c4936iu.a, c4936iu.b, i2 != 1 ? i2 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR : Shader.TileMode.REPEAT);
        } else {
            i3 = 0;
            radialGradient = new SweepGradient(f, f2, c4936iu.a, c4936iu.b);
        }
        return new C8155vm(radialGradient, null, i3);
    }

    public C6763qC0 a(int i, Float f) {
        C6763qC0 c6763qC0 = new C6763qC0(f, AbstractC5473l20.d);
        c6763qC0.c = 0;
        ((C6622pd1) this.b).i(i, c6763qC0);
        return c6763qC0;
    }

    public synchronized List c(String str) {
        int lastIndexOf;
        int i = -1;
        synchronized (this) {
            try {
                if (str.length() == 0) {
                    return H30.N;
                }
                ((StringBuilder) this.b).append(str);
                ArrayList arrayList = new ArrayList();
                int length = ((StringBuilder) this.b).length() - 1;
                if (length >= 0) {
                    while (true) {
                        int i2 = length - 1;
                        if (AbstractC9155zm.b.contains(Character.valueOf(((StringBuilder) this.b).charAt(length)))) {
                            i = length + 1;
                            break;
                        }
                        if (i2 < 0) {
                            break;
                        }
                        length = i2;
                    }
                }
                if (i > 0) {
                    String substring = ((StringBuilder) this.b).substring(0, i);
                    ((StringBuilder) this.b).delete(0, i);
                    Iterator it = AbstractC9155zm.b(substring).iterator();
                    while (it.hasNext()) {
                        C8405wm e = AbstractC9155zm.e((String) it.next());
                        if (e != null) {
                            arrayList.add(e);
                        }
                    }
                }
                Set set = AbstractC9155zm.a;
                if (((List) AbstractC9155zm.l(((StringBuilder) this.b).toString()).N).size() > this.a && (lastIndexOf = ((StringBuilder) this.b).lastIndexOf(" ")) > 0) {
                    String substring2 = ((StringBuilder) this.b).substring(0, lastIndexOf);
                    ((StringBuilder) this.b).delete(0, lastIndexOf);
                    C8405wm e2 = AbstractC9155zm.e(substring2);
                    if (e2 != null) {
                        arrayList.add(e2);
                    }
                }
                return arrayList;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public synchronized ArrayList d() {
        ArrayList arrayList;
        String sb = ((StringBuilder) this.b).toString();
        ((StringBuilder) this.b).setLength(0);
        ArrayList b = AbstractC9155zm.b(sb);
        arrayList = new ArrayList();
        Iterator it = b.iterator();
        while (it.hasNext()) {
            C8405wm e = AbstractC9155zm.e((String) it.next());
            if (e != null) {
                arrayList.add(e);
            }
        }
        return arrayList;
    }

    public C8155vm(C8313wP c8313wP, int i) {
        AbstractC8082vT2.k(c8313wP);
        this.b = c8313wP;
        this.a = i;
    }

    public C8155vm(Shader shader, ColorStateList colorStateList, int i) {
        this.b = shader;
        this.a = i;
    }

    public C8155vm(C6421op2 c6421op2, int i) {
        this.b = c6421op2;
        this.a = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C8155vm(int i) {
        switch (i) {
            case 1:
                C9163zo[] c9163zoArr = new C9163zo[6];
                for (int i2 = 0; i2 < 6; i2++) {
                    c9163zoArr[i2] = new Object();
                }
                this.b = c9163zoArr;
                return;
            case 3:
                this.b = new Object();
                this.a = 0;
                return;
            case 6:
                this.a = 300;
                C6622pd1 c6622pd1 = AbstractC8204vy0.a;
                this.b = new C6622pd1();
                return;
            default:
                this.a = 12;
                this.b = new StringBuilder();
                return;
        }
    }
}
