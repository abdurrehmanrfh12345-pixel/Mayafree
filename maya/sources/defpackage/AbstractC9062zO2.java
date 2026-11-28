package defpackage;

import android.graphics.RectF;
import android.text.Layout;
import java.text.Bidi;

/* renamed from: zO2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC9062zO2 {
    public static final int[] a = {0, 100, 320, 330, 500, 900, 0};

    public static InterfaceC1367Nd1 a() {
        return AbstractC6217o03.g(C0589Fq2.a, UG.Y);
    }

    public static final float b(int i, int i2, float[] fArr) {
        return fArr[((i - i2) * 2) + 1];
    }

    public static final int c(C2124Uk2 c2124Uk2, Layout layout, C6484p5 c6484p5, int i, RectF rectF, HR1 hr1, K k, boolean z) {
        ID0[] id0Arr;
        int i2;
        ID0[] id0Arr2;
        int i3;
        int i4;
        int d;
        int i5;
        int b;
        Bidi createLineBidi;
        boolean z2;
        float a2;
        float a3;
        int lineTop = layout.getLineTop(i);
        int lineBottom = layout.getLineBottom(i);
        int lineStart = layout.getLineStart(i);
        int lineEnd = layout.getLineEnd(i);
        if (lineStart == lineEnd) {
            return -1;
        }
        int i6 = (lineEnd - lineStart) * 2;
        float[] fArr = new float[i6];
        Layout layout2 = c2124Uk2.f;
        int lineStart2 = layout2.getLineStart(i);
        int f = c2124Uk2.f(i);
        if (i6 < (f - lineStart2) * 2) {
            throw new IllegalArgumentException("array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 2".toString());
        }
        C0787Ho0 c0787Ho0 = new C0787Ho0(c2124Uk2);
        boolean z3 = false;
        boolean z4 = layout2.getParagraphDirection(i) == 1;
        int i7 = 0;
        while (lineStart2 < f) {
            boolean isRtlCharAt = layout2.isRtlCharAt(lineStart2);
            if (z4 && !isRtlCharAt) {
                a2 = c0787Ho0.a(lineStart2, z3, z3, true);
                a3 = c0787Ho0.a(lineStart2 + 1, true, true, true);
                z2 = z4;
            } else if (z4 && isRtlCharAt) {
                z2 = z4;
                a3 = c0787Ho0.a(lineStart2, false, false, false);
                a2 = c0787Ho0.a(lineStart2 + 1, true, true, false);
            } else {
                z2 = z4;
                if (isRtlCharAt) {
                    float a4 = c0787Ho0.a(lineStart2, false, false, true);
                    a2 = c0787Ho0.a(lineStart2 + 1, true, true, true);
                    a3 = a4;
                } else {
                    a2 = c0787Ho0.a(lineStart2, false, false, false);
                    a3 = c0787Ho0.a(lineStart2 + 1, true, true, false);
                }
            }
            fArr[i7] = a2;
            fArr[i7 + 1] = a3;
            i7 += 2;
            lineStart2++;
            z4 = z2;
            z3 = false;
        }
        Layout layout3 = (Layout) c6484p5.b;
        int lineStart3 = layout3.getLineStart(i);
        int lineEnd2 = layout3.getLineEnd(i);
        int p = c6484p5.p(lineStart3, false);
        int q = c6484p5.q(p);
        int i8 = lineStart3 - q;
        int i9 = lineEnd2 - q;
        Bidi e = c6484p5.e(p);
        if (e == null || (createLineBidi = e.createLineBidi(i8, i9)) == null) {
            id0Arr = new ID0[]{new ID0(lineStart3, lineEnd2, layout3.isRtlCharAt(lineStart3))};
        } else {
            int runCount = createLineBidi.getRunCount();
            id0Arr = new ID0[runCount];
            int i10 = 0;
            while (i10 < runCount) {
                int i11 = runCount;
                id0Arr[i10] = new ID0(createLineBidi.getRunStart(i10) + lineStart3, createLineBidi.getRunLimit(i10) + lineStart3, createLineBidi.getRunLevel(i10) % 2 == 1);
                i10++;
                runCount = i11;
            }
        }
        C8704xy0 c8704xy0 = z ? new C8704xy0(0, id0Arr.length - 1, 1) : new C8704xy0(id0Arr.length - 1, 0, -1);
        int i12 = c8704xy0.N;
        int i13 = c8704xy0.O;
        int i14 = c8704xy0.P;
        if ((i14 <= 0 || i12 > i13) && (i14 >= 0 || i13 > i12)) {
            return -1;
        }
        while (true) {
            ID0 id0 = id0Arr[i12];
            boolean z5 = id0.c;
            int i15 = id0.a;
            int i16 = id0.b;
            float f2 = z5 ? fArr[((i16 - 1) - lineStart) * 2] : fArr[(i15 - lineStart) * 2];
            float b2 = z5 ? b(i15, lineStart, fArr) : b(i16 - 1, lineStart, fArr);
            boolean z6 = id0.c;
            if (z) {
                float f3 = rectF.left;
                if (b2 >= f3) {
                    id0Arr2 = id0Arr;
                    float f4 = rectF.right;
                    if (f2 <= f4) {
                        if ((z6 || f3 > f2) && (!z6 || f4 < b2)) {
                            int i17 = i15;
                            i5 = i16;
                            while (true) {
                                i2 = i14;
                                if (i5 - i17 <= 1) {
                                    break;
                                }
                                int i18 = (i5 + i17) / 2;
                                float f5 = fArr[(i18 - lineStart) * 2];
                                if ((z6 || f5 <= rectF.left) && (!z6 || f5 >= rectF.right)) {
                                    i17 = i18;
                                } else {
                                    i5 = i18;
                                }
                                i14 = i2;
                            }
                            if (!z6) {
                                i5 = i17;
                            }
                        } else {
                            i2 = i14;
                            i5 = i15;
                        }
                        int d2 = hr1.d(i5);
                        if (d2 != -1 && (b = hr1.b(d2)) < i16) {
                            if (b >= i15) {
                                i15 = b;
                            }
                            if (d2 > i16) {
                                d2 = i16;
                            }
                            RectF rectF2 = new RectF(0.0f, lineTop, 0.0f, lineBottom);
                            int i19 = d2;
                            while (true) {
                                rectF2.left = z6 ? fArr[((i19 - 1) - lineStart) * 2] : fArr[(i15 - lineStart) * 2];
                                rectF2.right = z6 ? b(i15, lineStart, fArr) : b(i19 - 1, lineStart, fArr);
                                if (!((Boolean) k.j(rectF2, rectF)).booleanValue()) {
                                    i15 = hr1.f(i15);
                                    if (i15 == -1 || i15 >= i16) {
                                        break;
                                    }
                                    i19 = hr1.d(i15);
                                    if (i19 > i16) {
                                        i19 = i16;
                                    }
                                } else {
                                    break;
                                }
                            }
                        }
                    } else {
                        i2 = i14;
                    }
                } else {
                    i2 = i14;
                    id0Arr2 = id0Arr;
                }
                i15 = -1;
            } else {
                i2 = i14;
                id0Arr2 = id0Arr;
                float f6 = rectF.left;
                if (b2 >= f6) {
                    float f7 = rectF.right;
                    if (f2 <= f7) {
                        if ((z6 || f7 < b2) && (!z6 || f6 > f2)) {
                            int i20 = i15;
                            int i21 = i16;
                            while (i21 - i20 > 1) {
                                int i22 = (i21 + i20) / 2;
                                float f8 = fArr[(i22 - lineStart) * 2];
                                int i23 = i21;
                                if ((z6 || f8 <= rectF.right) && (!z6 || f8 >= rectF.left)) {
                                    i21 = i23;
                                    i20 = i22;
                                } else {
                                    i21 = i22;
                                }
                            }
                            i4 = z6 ? i21 : i20;
                        } else {
                            i4 = i16 - 1;
                        }
                        int b3 = hr1.b(i4 + 1);
                        if (b3 != -1 && (d = hr1.d(b3)) > i15) {
                            if (b3 < i15) {
                                b3 = i15;
                            }
                            if (d <= i16) {
                                i16 = d;
                            }
                            RectF rectF3 = new RectF(0.0f, lineTop, 0.0f, lineBottom);
                            int i24 = b3;
                            while (true) {
                                rectF3.left = z6 ? fArr[((i16 - 1) - lineStart) * 2] : fArr[(i24 - lineStart) * 2];
                                rectF3.right = z6 ? b(i24, lineStart, fArr) : b(i16 - 1, lineStart, fArr);
                                if (!((Boolean) k.j(rectF3, rectF)).booleanValue()) {
                                    i16 = hr1.h(i16);
                                    if (i16 == -1 || i16 <= i15) {
                                        break;
                                    }
                                    i24 = hr1.b(i16);
                                    if (i24 < i15) {
                                        i24 = i15;
                                    }
                                } else {
                                    i3 = i16;
                                    break;
                                }
                            }
                        }
                    }
                }
                i3 = -1;
                i15 = i3;
            }
            if (i15 >= 0) {
                return i15;
            }
            if (i12 == i13) {
                return -1;
            }
            i12 += i2;
            id0Arr = id0Arr2;
            i14 = i2;
        }
    }

    public abstract void d(Throwable th);

    public abstract void e(C1476Oe2 c1476Oe2);
}
