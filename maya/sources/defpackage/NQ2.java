package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import androidx.compose.ui.focus.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public abstract class NQ2 {
    public static volatile boolean a;
    public static volatile BroadcastReceiver b;

    public static final void a(InterfaceC9036zI0 interfaceC9036zI0, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i) {
        int i2;
        to.d0(-1868327245);
        if ((i & 6) == 0) {
            i2 = (to.i(interfaceC9036zI0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= to.i(interfaceC0543Ff0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && to.F()) {
            to.V();
        } else {
            boolean i3 = ((i2 & 112) == 32) | to.i(interfaceC9036zI0) | ((i2 & 896) == 256);
            Object Q = to.Q();
            if (i3 || Q == OO.a) {
                Q = new A1(interfaceC9036zI0, interfaceC0543Ff0, interfaceC0439Ef0, 0);
                to.l0(Q);
            }
            AbstractC6793qJ2.b(interfaceC9036zI0, (InterfaceC0543Ff0) Q, to);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new B1((Object) interfaceC9036zI0, (Object) interfaceC0543Ff0, (Object) interfaceC0439Ef0, i, 0);
        }
    }

    public static final boolean b(C1882Sc0 c1882Sc0, boolean z, boolean z2) {
        int ordinal = c1882Sc0.R0().ordinal();
        EnumC1778Rc0 enumC1778Rc0 = EnumC1778Rc0.P;
        if (ordinal == 0) {
            c1882Sc0.V0(enumC1778Rc0);
            if (z2) {
                BQ2.h(c1882Sc0);
            }
        } else if (ordinal == 1) {
            C1882Sc0 c = PQ2.c(c1882Sc0);
            if (!(c != null ? b(c, z, z2) : true)) {
                return false;
            }
            c1882Sc0.V0(enumC1778Rc0);
            if (z2) {
                BQ2.h(c1882Sc0);
            }
        } else {
            if (ordinal == 2) {
                if (!z) {
                    return z;
                }
                c1882Sc0.V0(enumC1778Rc0);
                if (!z2) {
                    return z;
                }
                BQ2.h(c1882Sc0);
                return z;
            }
            if (ordinal != 3) {
                throw new RuntimeException();
            }
        }
        return true;
    }

    public static final void c(C1882Sc0 c1882Sc0) {
        BO2.a(c1882Sc0, new C2090Uc0(c1882Sc0, 0));
        int ordinal = c1882Sc0.R0().ordinal();
        if (ordinal == 1 || ordinal == 3) {
            c1882Sc0.V0(EnumC1778Rc0.N);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x03f6  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x040b  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x045c  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x049e  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x04be  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x04c1  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x04a4  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x04ac  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x047f  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0487  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0461  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0414  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final AbstractC1519Op1 d(int i, TO to) {
        TypedValue typedValue;
        long j;
        long j2;
        int i2;
        int i3;
        int i4;
        XmlResourceParser xmlResourceParser;
        int i5;
        C2166Uv0 c2166Uv0;
        C2062Tv0 c2062Tv0;
        C1750Qv0 c1750Qv0;
        Resources.Theme theme;
        char c;
        H30 h30;
        int i6;
        H30 h302;
        int i7;
        int i8;
        int i9;
        ColorStateList colorStateList;
        int i10 = 1;
        Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
        to.l(AndroidCompositionLocals_androidKt.a);
        Resources resources = context.getResources();
        C7295sK1 c7295sK1 = (C7295sK1) to.l(AndroidCompositionLocals_androidKt.d);
        synchronized (c7295sK1) {
            typedValue = (TypedValue) c7295sK1.a.f(i);
            if (typedValue == null) {
                typedValue = new TypedValue();
                resources.getValue(i, typedValue, true);
                C6622pd1 c6622pd1 = c7295sK1.a;
                int d = c6622pd1.d(i);
                Object[] objArr = c6622pd1.c;
                Object obj = objArr[d];
                c6622pd1.b[d] = i;
                objArr[d] = typedValue;
            }
        }
        CharSequence charSequence = typedValue.string;
        if (charSequence == null || !AbstractC1564Pa2.D(charSequence, ".xml")) {
            to.b0(-802884675);
            boolean g = to.g(context.getTheme()) | to.g(charSequence) | to.e(i);
            Object Q = to.Q();
            if (g || Q == OO.a) {
                try {
                    Q = new C4109fb(((BitmapDrawable) resources.getDrawable(i, null)).getBitmap());
                    to.l0(Q);
                } catch (Exception e) {
                    throw new RuntimeException("Error attempting to load resource: " + ((Object) charSequence), e);
                }
            }
            C4109fb c4109fb = (C4109fb) Q;
            C3163bp c3163bp = new C3163bp(c4109fb, 0L, OX2.a(c4109fb.a.getWidth(), c4109fb.a.getHeight()));
            to.r(false);
            return c3163bp;
        }
        to.b0(-803040357);
        Resources.Theme theme2 = context.getTheme();
        int i11 = typedValue.changingConfigurations;
        C2166Uv0 c2166Uv02 = (C2166Uv0) to.l(AndroidCompositionLocals_androidKt.c);
        C2062Tv0 c2062Tv02 = new C2062Tv0(theme2, i);
        WeakReference weakReference = (WeakReference) c2166Uv02.a.get(c2062Tv02);
        C1958Sv0 c1958Sv0 = weakReference != null ? (C1958Sv0) weakReference.get() : null;
        if (c1958Sv0 == null) {
            XmlResourceParser xml = resources.getXml(i);
            int next = xml.next();
            while (next != 2 && next != 1) {
                next = xml.next();
            }
            if (next != 2) {
                throw new XmlPullParserException("No start tag found");
            }
            if (!TX2.b(xml.getName(), "vector")) {
                throw new IllegalArgumentException("Only VectorDrawables and rasterized asset types are supported ex. PNG, JPG, WEBP");
            }
            AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
            C8365wc c8365wc = new C8365wc(xml);
            TypedArray f = AbstractC5821mQ2.f(resources, theme2, asAttributeSet, AbstractC6588pV.a);
            c8365wc.b(f.getChangingConfigurations());
            boolean z = !AbstractC5821mQ2.d(xml, "autoMirrored") ? false : f.getBoolean(5, false);
            c8365wc.b(f.getChangingConfigurations());
            float a2 = c8365wc.a(f, "viewportWidth", 7, 0.0f);
            float a3 = c8365wc.a(f, "viewportHeight", 8, 0.0f);
            if (a2 <= 0.0f) {
                throw new XmlPullParserException(f.getPositionDescription() + "<VectorGraphic> tag requires viewportWidth > 0");
            }
            if (a3 <= 0.0f) {
                throw new XmlPullParserException(f.getPositionDescription() + "<VectorGraphic> tag requires viewportHeight > 0");
            }
            float dimension = f.getDimension(3, 0.0f);
            c8365wc.b(f.getChangingConfigurations());
            float dimension2 = f.getDimension(2, 0.0f);
            c8365wc.b(f.getChangingConfigurations());
            if (f.hasValue(1)) {
                TypedValue typedValue2 = new TypedValue();
                f.getValue(1, typedValue2);
                if (typedValue2.type == 2) {
                    j2 = ZK.h;
                    i2 = f.getInt(6, -1);
                    c8365wc.b(f.getChangingConfigurations());
                    if (i2 != -1) {
                        if (i2 == 3) {
                            i3 = 3;
                        } else if (i2 != 5) {
                            if (i2 != 9) {
                                switch (i2) {
                                    case TYPE_ENUM_VALUE:
                                        i3 = 13;
                                        break;
                                    case 15:
                                        i3 = 14;
                                        break;
                                    case 16:
                                        i3 = 12;
                                        break;
                                }
                            } else {
                                i3 = 9;
                            }
                        }
                        float f2 = dimension / resources.getDisplayMetrics().density;
                        float f3 = dimension2 / resources.getDisplayMetrics().density;
                        f.recycle();
                        C1750Qv0 c1750Qv02 = new C1750Qv0(null, f2, f3, a2, a3, j2, i3, z, 1);
                        int i12 = 0;
                        while (xml.getEventType() != i10) {
                            if (xml.getDepth() < i10) {
                                i4 = 3;
                                if (xml.getEventType() == 3) {
                                    C2166Uv0 c2166Uv03 = c2166Uv02;
                                    C2062Tv0 c2062Tv03 = c2062Tv02;
                                    c1958Sv0 = new C1958Sv0(c1750Qv02.b(), i11);
                                    c2166Uv03.a.put(c2062Tv03, new WeakReference(c1958Sv0));
                                }
                            } else {
                                i4 = 3;
                            }
                            XmlPullParser xmlPullParser = c8365wc.a;
                            int eventType = xmlPullParser.getEventType();
                            if (eventType == 2) {
                                xmlResourceParser = xml;
                                C1750Qv0 c1750Qv03 = c1750Qv02;
                                Resources.Theme theme3 = theme2;
                                i5 = i11;
                                c2166Uv0 = c2166Uv02;
                                c2062Tv0 = c2062Tv02;
                                String name = xmlPullParser.getName();
                                if (name != null) {
                                    int hashCode = name.hashCode();
                                    H30 h303 = H30.N;
                                    C7700tx0 c7700tx0 = c8365wc.c;
                                    if (hashCode == -1649314686) {
                                        c1750Qv0 = c1750Qv03;
                                        theme = theme3;
                                        c = '\t';
                                        if (name.equals("clip-path")) {
                                            TypedArray f4 = AbstractC5821mQ2.f(resources, theme, asAttributeSet, AbstractC6588pV.d);
                                            c8365wc.b(f4.getChangingConfigurations());
                                            String string = f4.getString(0);
                                            c8365wc.b(f4.getChangingConfigurations());
                                            String str = string == null ? "" : string;
                                            String string2 = f4.getString(1);
                                            c8365wc.b(f4.getChangingConfigurations());
                                            if (string2 == null) {
                                                int i13 = AbstractC8936yt2.a;
                                                h30 = h303;
                                            } else {
                                                ArrayList arrayList = new ArrayList();
                                                c7700tx0.G(string2, arrayList);
                                                h30 = arrayList;
                                            }
                                            f4.recycle();
                                            c1750Qv0.c();
                                            c1750Qv0.i.add(new C1646Pv0(str, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, h30, 512));
                                            i6 = 1;
                                            i12++;
                                            xmlResourceParser.next();
                                            i10 = i6;
                                            theme2 = theme;
                                            c1750Qv02 = c1750Qv0;
                                            c2062Tv02 = c2062Tv0;
                                            c2166Uv02 = c2166Uv0;
                                            i11 = i5;
                                            xml = xmlResourceParser;
                                        }
                                    } else if (hashCode == 3433509) {
                                        c1750Qv0 = c1750Qv03;
                                        theme = theme3;
                                        if (name.equals("path")) {
                                            TypedArray f5 = AbstractC5821mQ2.f(resources, theme, asAttributeSet, AbstractC6588pV.c);
                                            c8365wc.b(f5.getChangingConfigurations());
                                            if (!AbstractC5821mQ2.d(xmlPullParser, "pathData")) {
                                                throw new IllegalArgumentException("No path data available");
                                            }
                                            String string3 = f5.getString(0);
                                            c8365wc.b(f5.getChangingConfigurations());
                                            String str2 = string3 == null ? "" : string3;
                                            String string4 = f5.getString(2);
                                            c8365wc.b(f5.getChangingConfigurations());
                                            if (string4 == null) {
                                                int i14 = AbstractC8936yt2.a;
                                                h302 = h303;
                                            } else {
                                                ArrayList arrayList2 = new ArrayList();
                                                c7700tx0.G(string4, arrayList2);
                                                h302 = arrayList2;
                                            }
                                            C8155vm c2 = AbstractC5821mQ2.c(f5, c8365wc.a, theme, "fillColor", 1);
                                            c8365wc.b(f5.getChangingConfigurations());
                                            float a4 = c8365wc.a(f5, "fillAlpha", 12, 1.0f);
                                            int i15 = !AbstractC5821mQ2.d(c8365wc.a, "strokeLineCap") ? -1 : f5.getInt(8, -1);
                                            c8365wc.b(f5.getChangingConfigurations());
                                            if (i15 != 0) {
                                                if (i15 != 1) {
                                                    i7 = 2;
                                                    if (i15 == 2) {
                                                        i8 = 2;
                                                    }
                                                } else {
                                                    i7 = 2;
                                                    i8 = 1;
                                                }
                                                if (AbstractC5821mQ2.d(c8365wc.a, "strokeLineJoin")) {
                                                    i9 = -1;
                                                    c = '\t';
                                                } else {
                                                    c = '\t';
                                                    i9 = f5.getInt(9, -1);
                                                }
                                                c8365wc.b(f5.getChangingConfigurations());
                                                int i16 = i9 == 0 ? i9 != 1 ? i7 : 1 : 0;
                                                float a5 = c8365wc.a(f5, "strokeMiterLimit", 10, 1.0f);
                                                C8155vm c3 = AbstractC5821mQ2.c(f5, c8365wc.a, theme, "strokeColor", 3);
                                                c8365wc.b(f5.getChangingConfigurations());
                                                float a6 = c8365wc.a(f5, "strokeAlpha", 11, 1.0f);
                                                float a7 = c8365wc.a(f5, "strokeWidth", 4, 1.0f);
                                                float a8 = c8365wc.a(f5, "trimPathEnd", 6, 1.0f);
                                                float a9 = c8365wc.a(f5, "trimPathOffset", 7, 0.0f);
                                                float a10 = c8365wc.a(f5, "trimPathStart", 5, 0.0f);
                                                int i17 = AbstractC5821mQ2.d(c8365wc.a, "fillType") ? 0 : f5.getInt(13, 0);
                                                c8365wc.b(f5.getChangingConfigurations());
                                                f5.recycle();
                                                Shader shader = (Shader) c2.b;
                                                AbstractC1321Ms c1425Ns = (shader == null && c2.a == 0) ? null : shader == null ? new C1425Ns(shader) : new L62(AbstractC5216k03.b(c2.a));
                                                Shader shader2 = (Shader) c3.b;
                                                AbstractC1321Ms c1425Ns2 = (shader2 == null && c3.a == 0) ? null : shader2 != null ? new C1425Ns(shader2) : new L62(AbstractC5216k03.b(c3.a));
                                                int i18 = i17 != 0 ? 0 : 1;
                                                c1750Qv0.c();
                                                ((C1646Pv0) AbstractC6454oy.d(c1750Qv0.i, 1)).j.add(new C0393Dt2(str2, h302, i18, c1425Ns, a4, c1425Ns2, a6, a7, i8, i16, a5, a10, a8, a9));
                                            } else {
                                                i7 = 2;
                                            }
                                            i8 = 0;
                                            if (AbstractC5821mQ2.d(c8365wc.a, "strokeLineJoin")) {
                                            }
                                            c8365wc.b(f5.getChangingConfigurations());
                                            if (i9 == 0) {
                                            }
                                            float a52 = c8365wc.a(f5, "strokeMiterLimit", 10, 1.0f);
                                            C8155vm c32 = AbstractC5821mQ2.c(f5, c8365wc.a, theme, "strokeColor", 3);
                                            c8365wc.b(f5.getChangingConfigurations());
                                            float a62 = c8365wc.a(f5, "strokeAlpha", 11, 1.0f);
                                            float a72 = c8365wc.a(f5, "strokeWidth", 4, 1.0f);
                                            float a82 = c8365wc.a(f5, "trimPathEnd", 6, 1.0f);
                                            float a92 = c8365wc.a(f5, "trimPathOffset", 7, 0.0f);
                                            float a102 = c8365wc.a(f5, "trimPathStart", 5, 0.0f);
                                            if (AbstractC5821mQ2.d(c8365wc.a, "fillType")) {
                                            }
                                            c8365wc.b(f5.getChangingConfigurations());
                                            f5.recycle();
                                            Shader shader3 = (Shader) c2.b;
                                            if (shader3 == null) {
                                                Shader shader22 = (Shader) c32.b;
                                                if (shader22 == null) {
                                                    if (i17 != 0) {
                                                    }
                                                    c1750Qv0.c();
                                                    ((C1646Pv0) AbstractC6454oy.d(c1750Qv0.i, 1)).j.add(new C0393Dt2(str2, h302, i18, c1425Ns, a4, c1425Ns2, a62, a72, i8, i16, a52, a102, a82, a92));
                                                }
                                                if (i17 != 0) {
                                                }
                                                c1750Qv0.c();
                                                ((C1646Pv0) AbstractC6454oy.d(c1750Qv0.i, 1)).j.add(new C0393Dt2(str2, h302, i18, c1425Ns, a4, c1425Ns2, a62, a72, i8, i16, a52, a102, a82, a92));
                                            }
                                            Shader shader222 = (Shader) c32.b;
                                            if (shader222 == null) {
                                            }
                                            if (i17 != 0) {
                                            }
                                            c1750Qv0.c();
                                            ((C1646Pv0) AbstractC6454oy.d(c1750Qv0.i, 1)).j.add(new C0393Dt2(str2, h302, i18, c1425Ns, a4, c1425Ns2, a62, a72, i8, i16, a52, a102, a82, a92));
                                        }
                                    } else if (hashCode == 98629247 && name.equals("group")) {
                                        theme = theme3;
                                        TypedArray f6 = AbstractC5821mQ2.f(resources, theme, asAttributeSet, AbstractC6588pV.b);
                                        c8365wc.b(f6.getChangingConfigurations());
                                        float a11 = c8365wc.a(f6, "rotation", 5, 0.0f);
                                        float f7 = f6.getFloat(1, 0.0f);
                                        c8365wc.b(f6.getChangingConfigurations());
                                        float f8 = f6.getFloat(2, 0.0f);
                                        c8365wc.b(f6.getChangingConfigurations());
                                        float a12 = c8365wc.a(f6, "scaleX", 3, 1.0f);
                                        float a13 = c8365wc.a(f6, "scaleY", 4, 1.0f);
                                        float a14 = c8365wc.a(f6, "translateX", 6, 0.0f);
                                        float a15 = c8365wc.a(f6, "translateY", 7, 0.0f);
                                        String string5 = f6.getString(0);
                                        c8365wc.b(f6.getChangingConfigurations());
                                        String str3 = string5 == null ? "" : string5;
                                        f6.recycle();
                                        int i19 = AbstractC8936yt2.a;
                                        c1750Qv03.c();
                                        c1750Qv0 = c1750Qv03;
                                        c1750Qv0.i.add(new C1646Pv0(str3, a11, f7, f8, a12, a13, a14, a15, h303, 512));
                                    }
                                    i6 = 1;
                                    xmlResourceParser.next();
                                    i10 = i6;
                                    theme2 = theme;
                                    c1750Qv02 = c1750Qv0;
                                    c2062Tv02 = c2062Tv0;
                                    c2166Uv02 = c2166Uv0;
                                    i11 = i5;
                                    xml = xmlResourceParser;
                                }
                                c1750Qv0 = c1750Qv03;
                                theme = theme3;
                            } else if (eventType != i4) {
                                xmlResourceParser = xml;
                                c1750Qv0 = c1750Qv02;
                                theme = theme2;
                                i5 = i11;
                                c2166Uv0 = c2166Uv02;
                                c2062Tv0 = c2062Tv02;
                            } else if ("group".equals(xmlPullParser.getName())) {
                                int i20 = 1;
                                int i21 = i12 + 1;
                                int i22 = 0;
                                while (i22 < i21) {
                                    c1750Qv02.c();
                                    ArrayList arrayList3 = c1750Qv02.i;
                                    C1646Pv0 c1646Pv0 = (C1646Pv0) arrayList3.remove(arrayList3.size() - i20);
                                    ((C1646Pv0) AbstractC6454oy.d(arrayList3, i20)).j.add(new C8686xt2(c1646Pv0.a, c1646Pv0.b, c1646Pv0.c, c1646Pv0.d, c1646Pv0.e, c1646Pv0.f, c1646Pv0.g, c1646Pv0.h, c1646Pv0.i, c1646Pv0.j));
                                    i22++;
                                    i20 = 1;
                                    i21 = i21;
                                    c2062Tv02 = c2062Tv02;
                                    c2166Uv02 = c2166Uv02;
                                    i11 = i11;
                                    xml = xml;
                                    c1750Qv02 = c1750Qv02;
                                    theme2 = theme2;
                                }
                                xmlResourceParser = xml;
                                i5 = i11;
                                c2166Uv0 = c2166Uv02;
                                c2062Tv0 = c2062Tv02;
                                i6 = i20;
                                c1750Qv0 = c1750Qv02;
                                theme = theme2;
                                i12 = 0;
                                c = '\t';
                                xmlResourceParser.next();
                                i10 = i6;
                                theme2 = theme;
                                c1750Qv02 = c1750Qv0;
                                c2062Tv02 = c2062Tv0;
                                c2166Uv02 = c2166Uv0;
                                i11 = i5;
                                xml = xmlResourceParser;
                            } else {
                                xmlResourceParser = xml;
                                i5 = i11;
                                c2166Uv0 = c2166Uv02;
                                c2062Tv0 = c2062Tv02;
                                c1750Qv0 = c1750Qv02;
                                theme = theme2;
                            }
                            i6 = 1;
                            c = '\t';
                            xmlResourceParser.next();
                            i10 = i6;
                            theme2 = theme;
                            c1750Qv02 = c1750Qv0;
                            c2062Tv02 = c2062Tv0;
                            c2166Uv02 = c2166Uv0;
                            i11 = i5;
                            xml = xmlResourceParser;
                        }
                        C2166Uv0 c2166Uv032 = c2166Uv02;
                        C2062Tv0 c2062Tv032 = c2062Tv02;
                        c1958Sv0 = new C1958Sv0(c1750Qv02.b(), i11);
                        c2166Uv032.a.put(c2062Tv032, new WeakReference(c1958Sv0));
                    }
                    i3 = 5;
                    float f22 = dimension / resources.getDisplayMetrics().density;
                    float f32 = dimension2 / resources.getDisplayMetrics().density;
                    f.recycle();
                    C1750Qv0 c1750Qv022 = new C1750Qv0(null, f22, f32, a2, a3, j2, i3, z, 1);
                    int i122 = 0;
                    while (xml.getEventType() != i10) {
                    }
                    C2166Uv0 c2166Uv0322 = c2166Uv02;
                    C2062Tv0 c2062Tv0322 = c2062Tv02;
                    c1958Sv0 = new C1958Sv0(c1750Qv022.b(), i11);
                    c2166Uv0322.a.put(c2062Tv0322, new WeakReference(c1958Sv0));
                } else {
                    if (AbstractC5821mQ2.d(xml, "tint")) {
                        TypedValue typedValue3 = new TypedValue();
                        f.getValue(1, typedValue3);
                        int i23 = typedValue3.type;
                        if (i23 == 2) {
                            throw new UnsupportedOperationException("Failed to resolve attribute at index 1: " + typedValue3);
                        }
                        if (i23 < 28 || i23 > 31) {
                            Resources resources2 = f.getResources();
                            int resourceId = f.getResourceId(1, 0);
                            ThreadLocal threadLocal = AbstractC6298oL.a;
                            try {
                                colorStateList = AbstractC6298oL.a(resources2, resources2.getXml(resourceId), theme2);
                            } catch (Exception unused) {
                            }
                        } else {
                            colorStateList = ColorStateList.valueOf(typedValue3.data);
                        }
                        c8365wc.b(f.getChangingConfigurations());
                        j = colorStateList == null ? AbstractC5216k03.b(colorStateList.getDefaultColor()) : ZK.h;
                    }
                    colorStateList = null;
                    c8365wc.b(f.getChangingConfigurations());
                    if (colorStateList == null) {
                    }
                }
            } else {
                j = ZK.h;
            }
            j2 = j;
            i2 = f.getInt(6, -1);
            c8365wc.b(f.getChangingConfigurations());
            if (i2 != -1) {
            }
            i3 = 5;
            float f222 = dimension / resources.getDisplayMetrics().density;
            float f322 = dimension2 / resources.getDisplayMetrics().density;
            f.recycle();
            C1750Qv0 c1750Qv0222 = new C1750Qv0(null, f222, f322, a2, a3, j2, i3, z, 1);
            int i1222 = 0;
            while (xml.getEventType() != i10) {
            }
            C2166Uv0 c2166Uv03222 = c2166Uv02;
            C2062Tv0 c2062Tv03222 = c2062Tv02;
            c1958Sv0 = new C1958Sv0(c1750Qv0222.b(), i11);
            c2166Uv03222.a.put(c2062Tv03222, new WeakReference(c1958Sv0));
        }
        C0289Ct2 j3 = AbstractC7574tR2.j(c1958Sv0.a, to);
        to.r(false);
        return j3;
    }

    public static final int e(C1882Sc0 c1882Sc0, int i) {
        int ordinal = c1882Sc0.R0().ordinal();
        int i2 = 1;
        if (ordinal == 0) {
            return 1;
        }
        if (ordinal == 1) {
            C1882Sc0 c = PQ2.c(c1882Sc0);
            if (c == null) {
                throw new IllegalArgumentException("ActiveParent with no focused child".toString());
            }
            int e = e(c, i);
            if (e == 1) {
                e = 0;
            }
            if (e != 0) {
                return e;
            }
            if (c1882Sc0.a0) {
                return 1;
            }
            c1882Sc0.a0 = true;
            try {
                C1466Oc0 c1466Oc0 = (C1466Oc0) c1882Sc0.Q0().k.l(new C8866yc0(i));
                if (c1466Oc0 != C1466Oc0.b) {
                    if (c1466Oc0 != C1466Oc0.c) {
                        i2 = c1466Oc0.a(C5501l90.g0) ? 3 : 4;
                    }
                }
                return i2;
            } finally {
                c1882Sc0.a0 = false;
            }
        }
        if (ordinal != 2) {
            if (ordinal == 3) {
                return 1;
            }
            throw new RuntimeException();
        }
        return 2;
    }

    public static final int f(C1882Sc0 c1882Sc0, int i) {
        if (!c1882Sc0.b0) {
            c1882Sc0.b0 = true;
            try {
                C1466Oc0 c1466Oc0 = (C1466Oc0) c1882Sc0.Q0().j.l(new C8866yc0(i));
                if (c1466Oc0 != C1466Oc0.b) {
                    if (c1466Oc0 != C1466Oc0.c) {
                        return c1466Oc0.a(C5501l90.g0) ? 3 : 4;
                    }
                    c1882Sc0.b0 = false;
                    return 2;
                }
            } finally {
                c1882Sc0.b0 = false;
            }
        }
        return 1;
    }

    public static final int g(C1882Sc0 c1882Sc0, int i) {
        AbstractC0112Bb1 abstractC0112Bb1;
        XO xo;
        int ordinal = c1882Sc0.R0().ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                C1882Sc0 c = PQ2.c(c1882Sc0);
                if (c != null) {
                    return e(c, i);
                }
                throw new IllegalArgumentException("ActiveParent with no focused child".toString());
            }
            if (ordinal != 2) {
                if (ordinal != 3) {
                    throw new RuntimeException();
                }
                AbstractC0112Bb1 abstractC0112Bb12 = c1882Sc0.N;
                if (!abstractC0112Bb12.Z) {
                    throw new IllegalStateException("visitAncestors called on an unattached node".toString());
                }
                AbstractC0112Bb1 abstractC0112Bb13 = abstractC0112Bb12.R;
                UD0 g = AbstractC4793iJ2.g(c1882Sc0);
                loop0: while (true) {
                    abstractC0112Bb1 = null;
                    if (g == null) {
                        break;
                    }
                    if ((((AbstractC0112Bb1) g.j0.f).Q & 1024) != 0) {
                        while (abstractC0112Bb13 != null) {
                            if ((abstractC0112Bb13.P & 1024) != 0) {
                                AbstractC0112Bb1 abstractC0112Bb14 = abstractC0112Bb13;
                                C2199Vd1 c2199Vd1 = null;
                                while (abstractC0112Bb14 != null) {
                                    if (abstractC0112Bb14 instanceof C1882Sc0) {
                                        abstractC0112Bb1 = abstractC0112Bb14;
                                        break loop0;
                                    }
                                    if ((abstractC0112Bb14.P & 1024) != 0 && (abstractC0112Bb14 instanceof AbstractC9091zW)) {
                                        int i2 = 0;
                                        for (AbstractC0112Bb1 abstractC0112Bb15 = ((AbstractC9091zW) abstractC0112Bb14).b0; abstractC0112Bb15 != null; abstractC0112Bb15 = abstractC0112Bb15.S) {
                                            if ((abstractC0112Bb15.P & 1024) != 0) {
                                                i2++;
                                                if (i2 == 1) {
                                                    abstractC0112Bb14 = abstractC0112Bb15;
                                                } else {
                                                    if (c2199Vd1 == null) {
                                                        c2199Vd1 = new C2199Vd1(new AbstractC0112Bb1[16]);
                                                    }
                                                    if (abstractC0112Bb14 != null) {
                                                        c2199Vd1.c(abstractC0112Bb14);
                                                        abstractC0112Bb14 = null;
                                                    }
                                                    c2199Vd1.c(abstractC0112Bb15);
                                                }
                                            }
                                        }
                                        if (i2 == 1) {
                                        }
                                    }
                                    abstractC0112Bb14 = AbstractC4793iJ2.b(c2199Vd1);
                                }
                            }
                            abstractC0112Bb13 = abstractC0112Bb13.R;
                        }
                    }
                    g = g.s();
                    abstractC0112Bb13 = (g == null || (xo = g.j0) == null) ? null : (C8630xf2) xo.e;
                }
                C1882Sc0 c1882Sc02 = (C1882Sc0) abstractC0112Bb1;
                if (c1882Sc02 == null) {
                    return 1;
                }
                int ordinal2 = c1882Sc02.R0().ordinal();
                if (ordinal2 == 0) {
                    return f(c1882Sc02, i);
                }
                if (ordinal2 == 1) {
                    return g(c1882Sc02, i);
                }
                if (ordinal2 == 2) {
                    return 2;
                }
                if (ordinal2 != 3) {
                    throw new RuntimeException();
                }
                int g2 = g(c1882Sc02, i);
                int i3 = g2 == 1 ? 0 : g2;
                return i3 == 0 ? f(c1882Sc02, i) : i3;
            }
        }
        return 1;
    }

    public static final boolean h(C1882Sc0 c1882Sc0) {
        AbstractC0112Bb1 abstractC0112Bb1;
        XO xo;
        int ordinal = c1882Sc0.R0().ordinal();
        boolean z = true;
        if (ordinal != 0) {
            if (ordinal == 1) {
                C1882Sc0 c = PQ2.c(c1882Sc0);
                if (c != null ? b(c, false, true) : true) {
                    c(c1882Sc0);
                }
                z = false;
            } else if (ordinal != 2) {
                if (ordinal != 3) {
                    throw new RuntimeException();
                }
                AbstractC0112Bb1 abstractC0112Bb12 = c1882Sc0.N;
                if (!abstractC0112Bb12.Z) {
                    throw new IllegalStateException("visitAncestors called on an unattached node".toString());
                }
                AbstractC0112Bb1 abstractC0112Bb13 = abstractC0112Bb12.R;
                UD0 g = AbstractC4793iJ2.g(c1882Sc0);
                loop0: while (true) {
                    if (g == null) {
                        abstractC0112Bb1 = null;
                        break;
                    }
                    if ((((AbstractC0112Bb1) g.j0.f).Q & 1024) != 0) {
                        while (abstractC0112Bb13 != null) {
                            if ((abstractC0112Bb13.P & 1024) != 0) {
                                abstractC0112Bb1 = abstractC0112Bb13;
                                C2199Vd1 c2199Vd1 = null;
                                while (abstractC0112Bb1 != null) {
                                    if (abstractC0112Bb1 instanceof C1882Sc0) {
                                        break loop0;
                                    }
                                    if ((abstractC0112Bb1.P & 1024) != 0 && (abstractC0112Bb1 instanceof AbstractC9091zW)) {
                                        int i = 0;
                                        for (AbstractC0112Bb1 abstractC0112Bb14 = ((AbstractC9091zW) abstractC0112Bb1).b0; abstractC0112Bb14 != null; abstractC0112Bb14 = abstractC0112Bb14.S) {
                                            if ((abstractC0112Bb14.P & 1024) != 0) {
                                                i++;
                                                if (i == 1) {
                                                    abstractC0112Bb1 = abstractC0112Bb14;
                                                } else {
                                                    if (c2199Vd1 == null) {
                                                        c2199Vd1 = new C2199Vd1(new AbstractC0112Bb1[16]);
                                                    }
                                                    if (abstractC0112Bb1 != null) {
                                                        c2199Vd1.c(abstractC0112Bb1);
                                                        abstractC0112Bb1 = null;
                                                    }
                                                    c2199Vd1.c(abstractC0112Bb14);
                                                }
                                            }
                                        }
                                        if (i == 1) {
                                        }
                                    }
                                    abstractC0112Bb1 = AbstractC4793iJ2.b(c2199Vd1);
                                }
                            }
                            abstractC0112Bb13 = abstractC0112Bb13.R;
                        }
                    }
                    g = g.s();
                    abstractC0112Bb13 = (g == null || (xo = g.j0) == null) ? null : (C8630xf2) xo.e;
                }
                C1882Sc0 c1882Sc02 = (C1882Sc0) abstractC0112Bb1;
                if (c1882Sc02 != null) {
                    EnumC1778Rc0 R0 = c1882Sc02.R0();
                    z = k(c1882Sc02, c1882Sc0);
                    if (z && R0 != c1882Sc02.R0()) {
                        BQ2.h(c1882Sc02);
                    }
                } else {
                    if (((Boolean) ((b) ((C4105fa) AbstractC4793iJ2.h(c1882Sc0)).getFocusOwner()).a.j(null, null)).booleanValue()) {
                        c(c1882Sc0);
                    }
                    z = false;
                }
            }
        }
        if (z) {
            BQ2.h(c1882Sc0);
        }
        return z;
    }

    public static final boolean i(C1882Sc0 c1882Sc0) {
        Boolean j = j(c1882Sc0, 7);
        if (j != null) {
            return j.booleanValue();
        }
        return false;
    }

    public static final Boolean j(C1882Sc0 c1882Sc0, int i) {
        Boolean valueOf;
        C4862ib h = KQ2.h(c1882Sc0);
        C2090Uc0 c2090Uc0 = new C2090Uc0(c1882Sc0, 1);
        try {
            if (h.O) {
                C4862ib.c(h);
            }
            h.O = true;
            ((C2199Vd1) h.Q).c(c2090Uc0);
            int C = AbstractC8195vw.C(g(c1882Sc0, i));
            if (C != 0) {
                if (C != 1) {
                    if (C == 2) {
                        valueOf = Boolean.TRUE;
                    } else if (C != 3) {
                        throw new RuntimeException();
                    }
                }
                valueOf = null;
            } else {
                valueOf = Boolean.valueOf(h(c1882Sc0));
            }
            return valueOf;
        } finally {
            C4862ib.d(h);
        }
    }

    public static final boolean k(C1882Sc0 c1882Sc0, C1882Sc0 c1882Sc02) {
        AbstractC0112Bb1 abstractC0112Bb1;
        AbstractC0112Bb1 abstractC0112Bb12;
        XO xo;
        XO xo2;
        AbstractC0112Bb1 abstractC0112Bb13 = c1882Sc02.N;
        if (!abstractC0112Bb13.Z) {
            throw new IllegalStateException("visitAncestors called on an unattached node".toString());
        }
        AbstractC0112Bb1 abstractC0112Bb14 = abstractC0112Bb13.R;
        UD0 g = AbstractC4793iJ2.g(c1882Sc02);
        loop0: while (true) {
            if (g == null) {
                abstractC0112Bb1 = null;
                break;
            }
            if ((((AbstractC0112Bb1) g.j0.f).Q & 1024) != 0) {
                while (abstractC0112Bb14 != null) {
                    if ((abstractC0112Bb14.P & 1024) != 0) {
                        abstractC0112Bb1 = abstractC0112Bb14;
                        C2199Vd1 c2199Vd1 = null;
                        while (abstractC0112Bb1 != null) {
                            if (abstractC0112Bb1 instanceof C1882Sc0) {
                                break loop0;
                            }
                            if ((abstractC0112Bb1.P & 1024) != 0 && (abstractC0112Bb1 instanceof AbstractC9091zW)) {
                                int i = 0;
                                for (AbstractC0112Bb1 abstractC0112Bb15 = ((AbstractC9091zW) abstractC0112Bb1).b0; abstractC0112Bb15 != null; abstractC0112Bb15 = abstractC0112Bb15.S) {
                                    if ((abstractC0112Bb15.P & 1024) != 0) {
                                        i++;
                                        if (i == 1) {
                                            abstractC0112Bb1 = abstractC0112Bb15;
                                        } else {
                                            if (c2199Vd1 == null) {
                                                c2199Vd1 = new C2199Vd1(new AbstractC0112Bb1[16]);
                                            }
                                            if (abstractC0112Bb1 != null) {
                                                c2199Vd1.c(abstractC0112Bb1);
                                                abstractC0112Bb1 = null;
                                            }
                                            c2199Vd1.c(abstractC0112Bb15);
                                        }
                                    }
                                }
                                if (i == 1) {
                                }
                            }
                            abstractC0112Bb1 = AbstractC4793iJ2.b(c2199Vd1);
                        }
                    }
                    abstractC0112Bb14 = abstractC0112Bb14.R;
                }
            }
            g = g.s();
            abstractC0112Bb14 = (g == null || (xo2 = g.j0) == null) ? null : (C8630xf2) xo2.e;
        }
        if (!TX2.b(abstractC0112Bb1, c1882Sc0)) {
            throw new IllegalStateException("Non child node cannot request focus.".toString());
        }
        int ordinal = c1882Sc0.R0().ordinal();
        EnumC1778Rc0 enumC1778Rc0 = EnumC1778Rc0.O;
        if (ordinal == 0) {
            c(c1882Sc02);
            c1882Sc0.V0(enumC1778Rc0);
        } else if (ordinal != 1) {
            if (ordinal == 2) {
                return false;
            }
            if (ordinal != 3) {
                throw new RuntimeException();
            }
            AbstractC0112Bb1 abstractC0112Bb16 = c1882Sc0.N;
            if (!abstractC0112Bb16.Z) {
                throw new IllegalStateException("visitAncestors called on an unattached node".toString());
            }
            AbstractC0112Bb1 abstractC0112Bb17 = abstractC0112Bb16.R;
            UD0 g2 = AbstractC4793iJ2.g(c1882Sc0);
            loop4: while (true) {
                if (g2 == null) {
                    abstractC0112Bb12 = null;
                    break;
                }
                if ((((AbstractC0112Bb1) g2.j0.f).Q & 1024) != 0) {
                    while (abstractC0112Bb17 != null) {
                        if ((abstractC0112Bb17.P & 1024) != 0) {
                            abstractC0112Bb12 = abstractC0112Bb17;
                            C2199Vd1 c2199Vd12 = null;
                            while (abstractC0112Bb12 != null) {
                                if (abstractC0112Bb12 instanceof C1882Sc0) {
                                    break loop4;
                                }
                                if ((abstractC0112Bb12.P & 1024) != 0 && (abstractC0112Bb12 instanceof AbstractC9091zW)) {
                                    int i2 = 0;
                                    for (AbstractC0112Bb1 abstractC0112Bb18 = ((AbstractC9091zW) abstractC0112Bb12).b0; abstractC0112Bb18 != null; abstractC0112Bb18 = abstractC0112Bb18.S) {
                                        if ((abstractC0112Bb18.P & 1024) != 0) {
                                            i2++;
                                            if (i2 == 1) {
                                                abstractC0112Bb12 = abstractC0112Bb18;
                                            } else {
                                                if (c2199Vd12 == null) {
                                                    c2199Vd12 = new C2199Vd1(new AbstractC0112Bb1[16]);
                                                }
                                                if (abstractC0112Bb12 != null) {
                                                    c2199Vd12.c(abstractC0112Bb12);
                                                    abstractC0112Bb12 = null;
                                                }
                                                c2199Vd12.c(abstractC0112Bb18);
                                            }
                                        }
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                abstractC0112Bb12 = AbstractC4793iJ2.b(c2199Vd12);
                            }
                        }
                        abstractC0112Bb17 = abstractC0112Bb17.R;
                    }
                }
                g2 = g2.s();
                abstractC0112Bb17 = (g2 == null || (xo = g2.j0) == null) ? null : (C8630xf2) xo.e;
            }
            C1882Sc0 c1882Sc03 = (C1882Sc0) abstractC0112Bb12;
            if (c1882Sc03 != null || !((Boolean) ((b) ((C4105fa) AbstractC4793iJ2.h(c1882Sc0)).getFocusOwner()).a.j(null, null)).booleanValue()) {
                if (c1882Sc03 == null || !k(c1882Sc03, c1882Sc0)) {
                    return false;
                }
                boolean k = k(c1882Sc0, c1882Sc02);
                if (c1882Sc0.R0() != enumC1778Rc0) {
                    throw new IllegalStateException("Deactivated node is focused".toString());
                }
                if (!k) {
                    return k;
                }
                BQ2.h(c1882Sc03);
                return k;
            }
            c(c1882Sc02);
            c1882Sc0.V0(enumC1778Rc0);
        } else {
            if (PQ2.c(c1882Sc0) == null) {
                throw new IllegalArgumentException("ActiveParent with no focused child".toString());
            }
            C1882Sc0 c = PQ2.c(c1882Sc0);
            if (!(c != null ? b(c, false, true) : true)) {
                return false;
            }
            c(c1882Sc02);
        }
        return true;
    }
}
