package defpackage;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Color;
import android.os.Build;
import android.util.AttributeSet;
import android.util.StateSet;
import android.util.TypedValue;
import android.util.Xml;
import com.getmaya.android.R;
import java.lang.reflect.Array;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: oL, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC6298oL {
    public static final ThreadLocal a = new ThreadLocal();

    public static ColorStateList a(Resources resources, XmlResourceParser xmlResourceParser, Resources.Theme theme) {
        int next;
        AttributeSet asAttributeSet = Xml.asAttributeSet(xmlResourceParser);
        do {
            next = xmlResourceParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return b(resources, xmlResourceParser, asAttributeSet, theme);
        }
        throw new XmlPullParserException("No start tag found");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0139  */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.content.res.Resources] */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r1v23, types: [java.lang.Object[], java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r9v30 */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference failed for: r9v5, types: [android.content.res.TypedArray] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ColorStateList b(Resources resources, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Resources.Theme theme) {
        int depth;
        int color;
        float f;
        int attributeCount;
        int i;
        boolean z;
        int alpha;
        int i2;
        int[] iArr;
        int i3;
        boolean z2;
        int b;
        float f2;
        float f3;
        float f4;
        float cbrt;
        float f5;
        int i4;
        TypedValue typedValue;
        ?? r0 = resources;
        AttributeSet attributeSet2 = attributeSet;
        Resources.Theme theme2 = theme;
        String name = xmlResourceParser.getName();
        if (!name.equals("selector")) {
            throw new XmlPullParserException(xmlResourceParser.getPositionDescription() + ": invalid color state list tag " + name);
        }
        boolean z3 = 1;
        int depth2 = xmlResourceParser.getDepth() + 1;
        int[][] iArr2 = new int[20];
        int[] iArr3 = new int[20];
        int i5 = 0;
        int i6 = 0;
        while (true) {
            int next = xmlResourceParser.next();
            if (next == z3 || ((depth = xmlResourceParser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2 && xmlResourceParser.getName().equals("item")) {
                int[] iArr4 = AbstractC8271wE1.a;
                ?? obtainAttributes = theme2 == null ? r0.obtainAttributes(attributeSet2, iArr4) : theme2.obtainStyledAttributes(attributeSet2, iArr4, i5, i5);
                int resourceId = obtainAttributes.getResourceId(i5, -1);
                if (resourceId != -1) {
                    ThreadLocal threadLocal = a;
                    TypedValue typedValue2 = (TypedValue) threadLocal.get();
                    if (typedValue2 == null) {
                        typedValue = new TypedValue();
                        threadLocal.set(typedValue);
                    } else {
                        typedValue = typedValue2;
                    }
                    r0.getValue(resourceId, typedValue, z3);
                    int i7 = typedValue.type;
                    if (i7 < 28 || i7 > 31) {
                        try {
                            color = a(r0, r0.getXml(resourceId), theme2).getDefaultColor();
                        } catch (Exception unused) {
                            color = obtainAttributes.getColor(i5, -65281);
                        }
                        f = !obtainAttributes.hasValue(z3) ? obtainAttributes.getFloat(z3, 1.0f) : obtainAttributes.hasValue(3) ? obtainAttributes.getFloat(3, 1.0f) : 1.0f;
                        float f6 = (Build.VERSION.SDK_INT >= 31 || !obtainAttributes.hasValue(2)) ? obtainAttributes.getFloat(4, -1.0f) : obtainAttributes.getFloat(2, -1.0f);
                        obtainAttributes.recycle();
                        attributeCount = attributeSet.getAttributeCount();
                        int[] iArr5 = new int[attributeCount];
                        int i8 = i5;
                        for (i = i8; i < attributeCount; i++) {
                            int attributeNameResource = attributeSet2.getAttributeNameResource(i);
                            if (attributeNameResource != 16843173 && attributeNameResource != 16843551 && attributeNameResource != R.attr.alpha && attributeNameResource != R.attr.lStar) {
                                int i9 = i8 + 1;
                                if (!attributeSet2.getAttributeBooleanValue(i, false)) {
                                    attributeNameResource = -attributeNameResource;
                                }
                                iArr5[i8] = attributeNameResource;
                                i8 = i9;
                            }
                        }
                        int[] trimStateSet = StateSet.trimStateSet(iArr5, i8);
                        float f7 = 0.0f;
                        float f8 = 100.0f;
                        z = f6 < 0.0f && f6 <= 100.0f;
                        if (f == 1.0f || z) {
                            alpha = (int) ((Color.alpha(color) * f) + 0.5f);
                            if (alpha >= 0) {
                                i2 = 0;
                            } else {
                                i2 = 255;
                                if (alpha <= 255) {
                                    i2 = alpha;
                                }
                            }
                            if (z) {
                                iArr = trimStateSet;
                                i3 = depth2;
                                z2 = true;
                            } else {
                                C2940aw a2 = C2940aw.a(color);
                                C1856Rv2 c1856Rv2 = C1856Rv2.k;
                                float f9 = a2.b;
                                if (f9 < 1.0d || Math.round(f6) <= 0.0d || Math.round(f6) >= 100.0d) {
                                    iArr = trimStateSet;
                                    i3 = depth2;
                                    z2 = true;
                                    b = AbstractC4078fT0.b(f6);
                                } else {
                                    float f10 = a2.a;
                                    float min = f10 < 0.0f ? 0.0f : Math.min(360.0f, f10);
                                    float f11 = 0.0f;
                                    float f12 = f9;
                                    C2940aw c2940aw = null;
                                    boolean z4 = true;
                                    while (true) {
                                        if (Math.abs(f11 - f9) >= 0.4f) {
                                            float f13 = 1000.0f;
                                            float f14 = f7;
                                            float f15 = f8;
                                            float f16 = 1000.0f;
                                            C2940aw c2940aw2 = null;
                                            while (true) {
                                                if (Math.abs(f14 - f15) <= 0.01f) {
                                                    i3 = depth2;
                                                    f2 = min;
                                                    f3 = f8;
                                                    z2 = true;
                                                    float f17 = f7;
                                                    iArr = trimStateSet;
                                                    f4 = f17;
                                                    break;
                                                }
                                                float f18 = ((f15 - f14) / 2.0f) + f14;
                                                int c = C2940aw.b(f18, f12, min).c(C1856Rv2.k);
                                                float c2 = AbstractC4078fT0.c(Color.red(c));
                                                float c3 = AbstractC4078fT0.c(Color.green(c));
                                                float c4 = AbstractC4078fT0.c(Color.blue(c));
                                                z2 = true;
                                                float[] fArr = AbstractC4078fT0.d[1];
                                                f3 = 100.0f;
                                                float f19 = ((c4 * fArr[2]) + ((c3 * fArr[1]) + (c2 * fArr[0]))) / 100.0f;
                                                if (f19 <= 0.008856452f) {
                                                    cbrt = f19 * 903.2963f;
                                                    i3 = depth2;
                                                } else {
                                                    i3 = depth2;
                                                    cbrt = (((float) Math.cbrt(f19)) * 116.0f) - 16.0f;
                                                }
                                                float abs = Math.abs(f6 - cbrt);
                                                if (abs < 0.2f) {
                                                    C2940aw a3 = C2940aw.a(c);
                                                    C2940aw b2 = C2940aw.b(a3.c, a3.b, min);
                                                    f5 = f18;
                                                    float f20 = a3.d - b2.d;
                                                    f2 = min;
                                                    float f21 = a3.e - b2.e;
                                                    float f22 = a3.f - b2.f;
                                                    double sqrt = Math.sqrt((f22 * f22) + (f21 * f21) + (f20 * f20));
                                                    iArr = trimStateSet;
                                                    float pow = (float) (Math.pow(sqrt, 0.63d) * 1.41d);
                                                    if (pow <= 1.0f) {
                                                        f16 = pow;
                                                        c2940aw2 = a3;
                                                        f13 = abs;
                                                    }
                                                } else {
                                                    f5 = f18;
                                                    f2 = min;
                                                    iArr = trimStateSet;
                                                }
                                                f4 = 0.0f;
                                                if (f13 == 0.0f && f16 == 0.0f) {
                                                    break;
                                                }
                                                if (cbrt < f6) {
                                                    f14 = f5;
                                                } else {
                                                    f15 = f5;
                                                }
                                                f8 = 100.0f;
                                                depth2 = i3;
                                                min = f2;
                                                int[] iArr6 = iArr;
                                                f7 = 0.0f;
                                                trimStateSet = iArr6;
                                            }
                                            C2940aw c2940aw3 = c2940aw2;
                                            if (!z4) {
                                                if (c2940aw3 == null) {
                                                    f9 = f12;
                                                } else {
                                                    c2940aw = c2940aw3;
                                                    f11 = f12;
                                                }
                                                f12 = ((f9 - f11) / 2.0f) + f11;
                                                f8 = f3;
                                                depth2 = i3;
                                                min = f2;
                                            } else {
                                                if (c2940aw3 != null) {
                                                    b = c2940aw3.c(c1856Rv2);
                                                    break;
                                                }
                                                f12 = ((f9 - f11) / 2.0f) + f11;
                                                f8 = f3;
                                                depth2 = i3;
                                                min = f2;
                                                z4 = false;
                                            }
                                            int[] iArr7 = iArr;
                                            f7 = f4;
                                            trimStateSet = iArr7;
                                        } else {
                                            iArr = trimStateSet;
                                            i3 = depth2;
                                            z2 = true;
                                            b = c2940aw == null ? AbstractC4078fT0.b(f6) : c2940aw.c(c1856Rv2);
                                        }
                                    }
                                }
                                color = b;
                            }
                            color = (16777215 & color) | (i2 << 24);
                        } else {
                            iArr = trimStateSet;
                            i3 = depth2;
                            z2 = true;
                        }
                        i4 = i6 + 1;
                        if (i4 > iArr3.length) {
                            int[] iArr8 = new int[i6 <= 4 ? 8 : i6 * 2];
                            System.arraycopy(iArr3, 0, iArr8, 0, i6);
                            iArr3 = iArr8;
                        }
                        iArr3[i6] = color;
                        if (i4 > iArr2.length) {
                            ?? r1 = (Object[]) Array.newInstance(iArr2.getClass().getComponentType(), i6 > 4 ? i6 * 2 : 8);
                            System.arraycopy(iArr2, 0, r1, 0, i6);
                            iArr2 = r1;
                        }
                        iArr2[i6] = iArr;
                        iArr2 = iArr2;
                        attributeSet2 = attributeSet;
                        theme2 = theme;
                        i6 = i4;
                        z3 = z2;
                        depth2 = i3;
                        i5 = 0;
                        r0 = resources;
                    }
                }
                color = obtainAttributes.getColor(i5, -65281);
                if (!obtainAttributes.hasValue(z3)) {
                }
                if (Build.VERSION.SDK_INT >= 31) {
                }
                obtainAttributes.recycle();
                attributeCount = attributeSet.getAttributeCount();
                int[] iArr52 = new int[attributeCount];
                int i82 = i5;
                while (i < attributeCount) {
                }
                int[] trimStateSet2 = StateSet.trimStateSet(iArr52, i82);
                float f72 = 0.0f;
                float f82 = 100.0f;
                if (f6 < 0.0f) {
                }
                if (f == 1.0f) {
                }
                alpha = (int) ((Color.alpha(color) * f) + 0.5f);
                if (alpha >= 0) {
                }
                if (z) {
                }
                color = (16777215 & color) | (i2 << 24);
                i4 = i6 + 1;
                if (i4 > iArr3.length) {
                }
                iArr3[i6] = color;
                if (i4 > iArr2.length) {
                }
                iArr2[i6] = iArr;
                iArr2 = iArr2;
                attributeSet2 = attributeSet;
                theme2 = theme;
                i6 = i4;
                z3 = z2;
                depth2 = i3;
                i5 = 0;
                r0 = resources;
            } else {
                r0 = resources;
                attributeSet2 = attributeSet;
                theme2 = theme;
                z3 = z3;
                depth2 = depth2;
                i5 = 0;
            }
        }
        int[] iArr9 = new int[i6];
        int[][] iArr10 = new int[i6];
        System.arraycopy(iArr3, 0, iArr9, 0, i6);
        System.arraycopy(iArr2, 0, iArr10, 0, i6);
        return new ColorStateList(iArr10, iArr9);
    }
}
