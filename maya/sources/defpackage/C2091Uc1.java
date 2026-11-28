package defpackage;

import android.graphics.Matrix;
import android.graphics.Shader;
import android.text.Layout;
import java.util.ArrayList;
import java.util.List;

/* renamed from: Uc1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2091Uc1 {
    public final C6484p5 a;
    public final int b;
    public final boolean c;
    public final float d;
    public final float e;
    public final int f;
    public final ArrayList g;
    public final ArrayList h;

    public C2091Uc1(C6484p5 c6484p5, long j, int i, boolean z) {
        boolean z2;
        int h;
        this.a = c6484p5;
        this.b = i;
        if (JQ.k(j) != 0 || JQ.j(j) != 0) {
            throw new IllegalArgumentException("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.".toString());
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = (ArrayList) c6484p5.f;
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        float f = 0.0f;
        while (i2 < size) {
            C2039Tp1 c2039Tp1 = (C2039Tp1) arrayList2.get(i2);
            InterfaceC2143Up1 interfaceC2143Up1 = c2039Tp1.a;
            int i4 = JQ.i(j);
            if (JQ.d(j)) {
                h = JQ.h(j) - ((int) Math.ceil(f));
                if (h < 0) {
                    h = 0;
                }
            } else {
                h = JQ.h(j);
            }
            C0006Ab c0006Ab = new C0006Ab((C0422Eb) interfaceC2143Up1, this.b - i3, z, I03.b(i4, h, 5));
            float b = c0006Ab.b() + f;
            C2124Uk2 c2124Uk2 = c0006Ab.d;
            int i5 = i3 + c2124Uk2.g;
            arrayList.add(new C1935Sp1(c0006Ab, c2039Tp1.b, c2039Tp1.c, i3, i5, f, b));
            if (c2124Uk2.d) {
                i3 = i5;
            } else {
                i3 = i5;
                if (i3 != this.b || i2 == TK.l((ArrayList) this.a.f)) {
                    i2++;
                    f = b;
                }
            }
            z2 = true;
            f = b;
            break;
        }
        z2 = false;
        this.e = f;
        this.f = i3;
        this.c = z2;
        this.h = arrayList;
        this.d = JQ.i(j);
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i6 = 0; i6 < size2; i6++) {
            C1935Sp1 c1935Sp1 = (C1935Sp1) arrayList.get(i6);
            List list = c1935Sp1.a.f;
            ArrayList arrayList4 = new ArrayList(list.size());
            int size3 = list.size();
            for (int i7 = 0; i7 < size3; i7++) {
                WF1 wf1 = (WF1) list.get(i7);
                arrayList4.add(wf1 != null ? wf1.l(HO2.a(0.0f, c1935Sp1.f)) : null);
            }
            YK.w(arrayList4, arrayList3);
        }
        if (arrayList3.size() < ((List) this.a.c).size()) {
            int size4 = ((List) this.a.c).size() - arrayList3.size();
            ArrayList arrayList5 = new ArrayList(size4);
            for (int i8 = 0; i8 < size4; i8++) {
                arrayList5.add(null);
            }
            arrayList3 = SK.d0(arrayList5, arrayList3);
        }
        this.g = arrayList3;
    }

    public static void h(C2091Uc1 c2091Uc1, InterfaceC2489Xy interfaceC2489Xy, long j, C4601hY1 c4601hY1, C2224Vj2 c2224Vj2, AbstractC3213c10 abstractC3213c10, int i, int i2) {
        c2091Uc1.g(interfaceC2489Xy, (i2 & 2) != 0 ? ZK.h : j, (i2 & 4) != 0 ? null : c4601hY1, (i2 & 8) != 0 ? null : c2224Vj2, (i2 & 16) != 0 ? null : abstractC3213c10, (i2 & 32) != 0 ? 3 : i);
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object, SG1] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Object, RG1] */
    public final void a(long j, float[] fArr) {
        j(C4904il2.e(j));
        k(C4904il2.d(j));
        ?? obj = new Object();
        obj.N = 0;
        GJ2.g(this.h, j, new C0482Eq(j, fArr, (SG1) obj, (RG1) new Object()));
    }

    public final float b(int i) {
        l(i);
        ArrayList arrayList = this.h;
        C1935Sp1 c1935Sp1 = (C1935Sp1) arrayList.get(GJ2.e(i, arrayList));
        C0006Ab c0006Ab = c1935Sp1.a;
        return c0006Ab.d.e(i - c1935Sp1.d) + c1935Sp1.f;
    }

    public final int c(float f) {
        ArrayList arrayList = this.h;
        C1935Sp1 c1935Sp1 = (C1935Sp1) arrayList.get(GJ2.f(f, arrayList));
        int i = c1935Sp1.c - c1935Sp1.b;
        int i2 = c1935Sp1.d;
        if (i == 0) {
            return i2;
        }
        float f2 = f - c1935Sp1.f;
        C2124Uk2 c2124Uk2 = c1935Sp1.a.d;
        return i2 + c2124Uk2.f.getLineForVertical(((int) f2) - c2124Uk2.h);
    }

    public final float d(int i) {
        l(i);
        ArrayList arrayList = this.h;
        C1935Sp1 c1935Sp1 = (C1935Sp1) arrayList.get(GJ2.e(i, arrayList));
        C0006Ab c0006Ab = c1935Sp1.a;
        return c0006Ab.d.g(i - c1935Sp1.d) + c1935Sp1.f;
    }

    public final int e(long j) {
        ArrayList arrayList = this.h;
        C1935Sp1 c1935Sp1 = (C1935Sp1) arrayList.get(GJ2.f(C7891ui1.f(j), arrayList));
        int i = c1935Sp1.c;
        int i2 = c1935Sp1.b;
        if (i - i2 == 0) {
            return i2;
        }
        long a = HO2.a(C7891ui1.e(j), C7891ui1.f(j) - c1935Sp1.f);
        C0006Ab c0006Ab = c1935Sp1.a;
        c0006Ab.getClass();
        int f = (int) C7891ui1.f(a);
        C2124Uk2 c2124Uk2 = c0006Ab.d;
        int i3 = f - c2124Uk2.h;
        Layout layout = c2124Uk2.f;
        int lineForVertical = layout.getLineForVertical(i3);
        return i2 + layout.getOffsetForHorizontal(lineForVertical, (c2124Uk2.b(lineForVertical) * (-1)) + C7891ui1.e(a));
    }

    public final long f(WF1 wf1, int i, C3229c5 c3229c5) {
        long j;
        long j2;
        ArrayList arrayList = this.h;
        int f = GJ2.f(wf1.b, arrayList);
        float f2 = ((C1935Sp1) arrayList.get(f)).g;
        float f3 = wf1.d;
        if (f2 >= f3 || f == TK.l(arrayList)) {
            C1935Sp1 c1935Sp1 = (C1935Sp1) arrayList.get(f);
            return c1935Sp1.a(c1935Sp1.a.c(wf1.l(HO2.a(0.0f, -c1935Sp1.f)), i, c3229c5), true);
        }
        int f4 = GJ2.f(f3, arrayList);
        long j3 = C4904il2.b;
        while (true) {
            j = C4904il2.b;
            if (!C4904il2.a(j3, j) || f > f4) {
                break;
            }
            C1935Sp1 c1935Sp12 = (C1935Sp1) arrayList.get(f);
            j3 = c1935Sp12.a(c1935Sp12.a.c(wf1.l(HO2.a(0.0f, -c1935Sp12.f)), i, c3229c5), true);
            f++;
        }
        if (C4904il2.a(j3, j)) {
            return j;
        }
        while (true) {
            j2 = C4904il2.b;
            if (!C4904il2.a(j, j2) || f > f4) {
                break;
            }
            C1935Sp1 c1935Sp13 = (C1935Sp1) arrayList.get(f4);
            j = c1935Sp13.a(c1935Sp13.a.c(wf1.l(HO2.a(0.0f, -c1935Sp13.f)), i, c3229c5), true);
            f4--;
        }
        return C4904il2.a(j, j2) ? j3 : JO2.a((int) (j3 >> 32), (int) (4294967295L & j));
    }

    public final void g(InterfaceC2489Xy interfaceC2489Xy, long j, C4601hY1 c4601hY1, C2224Vj2 c2224Vj2, AbstractC3213c10 abstractC3213c10, int i) {
        interfaceC2489Xy.o();
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            C1935Sp1 c1935Sp1 = (C1935Sp1) arrayList.get(i2);
            c1935Sp1.a.f(interfaceC2489Xy, j, c4601hY1, c2224Vj2, abstractC3213c10, i);
            interfaceC2489Xy.f(0.0f, c1935Sp1.a.b());
        }
        interfaceC2489Xy.k();
    }

    public final void i(InterfaceC2489Xy interfaceC2489Xy, AbstractC1321Ms abstractC1321Ms, float f, C4601hY1 c4601hY1, C2224Vj2 c2224Vj2, AbstractC3213c10 abstractC3213c10, int i) {
        interfaceC2489Xy.o();
        ArrayList arrayList = this.h;
        if (arrayList.size() <= 1) {
            MS2.a(this, interfaceC2489Xy, abstractC1321Ms, f, c4601hY1, c2224Vj2, abstractC3213c10, i);
        } else if (abstractC1321Ms instanceof L62) {
            MS2.a(this, interfaceC2489Xy, abstractC1321Ms, f, c4601hY1, c2224Vj2, abstractC3213c10, i);
        } else if (abstractC1321Ms instanceof AbstractC4099fY1) {
            int size = arrayList.size();
            float f2 = 0.0f;
            float f3 = 0.0f;
            for (int i2 = 0; i2 < size; i2++) {
                C1935Sp1 c1935Sp1 = (C1935Sp1) arrayList.get(i2);
                f3 += c1935Sp1.a.b();
                f2 = Math.max(f2, c1935Sp1.a.d());
            }
            Shader b = ((AbstractC4099fY1) abstractC1321Ms).b(KZ2.a(f2, f3));
            Matrix matrix = new Matrix();
            b.getLocalMatrix(matrix);
            int size2 = arrayList.size();
            for (int i3 = 0; i3 < size2; i3++) {
                C1935Sp1 c1935Sp12 = (C1935Sp1) arrayList.get(i3);
                c1935Sp12.a.g(interfaceC2489Xy, new C1425Ns(b), f, c4601hY1, c2224Vj2, abstractC3213c10, i);
                C0006Ab c0006Ab = c1935Sp12.a;
                interfaceC2489Xy.f(0.0f, c0006Ab.b());
                matrix.setTranslate(0.0f, -c0006Ab.b());
                b.setLocalMatrix(matrix);
            }
        }
        interfaceC2489Xy.k();
    }

    public final void j(int i) {
        C6484p5 c6484p5 = this.a;
        if (i < 0 || i >= ((C9119zd) c6484p5.b).N.length()) {
            StringBuilder h = AbstractC1815Rl1.h("offset(", i, ") is out of bounds [0, ");
            h.append(((C9119zd) c6484p5.b).N.length());
            h.append(')');
            throw new IllegalArgumentException(h.toString().toString());
        }
    }

    public final void k(int i) {
        C6484p5 c6484p5 = this.a;
        if (i < 0 || i > ((C9119zd) c6484p5.b).N.length()) {
            StringBuilder h = AbstractC1815Rl1.h("offset(", i, ") is out of bounds [0, ");
            h.append(((C9119zd) c6484p5.b).N.length());
            h.append(']');
            throw new IllegalArgumentException(h.toString().toString());
        }
    }

    public final void l(int i) {
        int i2 = this.f;
        if (i < 0 || i >= i2) {
            throw new IllegalArgumentException(("lineIndex(" + i + ") is out of bounds [0, " + i2 + ')').toString());
        }
    }
}
