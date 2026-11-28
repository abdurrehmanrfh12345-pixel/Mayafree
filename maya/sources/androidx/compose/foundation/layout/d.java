package androidx.compose.foundation.layout;

import defpackage.C2449Xo;
import defpackage.C2553Yo;
import defpackage.C2657Zo;
import defpackage.C2884ai;
import defpackage.C3135bi;
import defpackage.C7363sb1;
import defpackage.InterfaceC0216Cb1;
import defpackage.RM1;
import defpackage.TX2;

/* loaded from: classes.dex */
public abstract class d {
    public static final FillElement a = new FillElement(1.0f, 2);
    public static final FillElement b = new FillElement(1.0f, 1);
    public static final FillElement c = new FillElement(1.0f, 3);
    public static final WrapContentElement d;
    public static final WrapContentElement e;
    public static final WrapContentElement f;
    public static final WrapContentElement g;
    public static final WrapContentElement h;
    public static final WrapContentElement i;

    static {
        C2449Xo c2449Xo = C7363sb1.b0;
        d = new WrapContentElement(2, false, new C2884ai(c2449Xo), c2449Xo);
        C2449Xo c2449Xo2 = C7363sb1.a0;
        e = new WrapContentElement(2, false, new C2884ai(c2449Xo2), c2449Xo2);
        C2553Yo c2553Yo = C7363sb1.Y;
        f = new WrapContentElement(1, false, new C3135bi(c2553Yo, 1), c2553Yo);
        C2553Yo c2553Yo2 = C7363sb1.X;
        g = new WrapContentElement(1, false, new C3135bi(c2553Yo2, 1), c2553Yo2);
        C2657Zo c2657Zo = C7363sb1.S;
        h = new WrapContentElement(3, false, new RM1(c2657Zo, 16), c2657Zo);
        C2657Zo c2657Zo2 = C7363sb1.O;
        i = new WrapContentElement(3, false, new RM1(c2657Zo2, 16), c2657Zo2);
    }

    public static final InterfaceC0216Cb1 a(InterfaceC0216Cb1 interfaceC0216Cb1, float f2, float f3) {
        return interfaceC0216Cb1.k(new UnspecifiedConstraintsElement(f2, f3));
    }

    public static /* synthetic */ InterfaceC0216Cb1 b(InterfaceC0216Cb1 interfaceC0216Cb1, float f2, float f3, int i2) {
        if ((i2 & 1) != 0) {
            f2 = Float.NaN;
        }
        if ((i2 & 2) != 0) {
            f3 = Float.NaN;
        }
        return a(interfaceC0216Cb1, f2, f3);
    }

    public static InterfaceC0216Cb1 c(InterfaceC0216Cb1 interfaceC0216Cb1) {
        return interfaceC0216Cb1.k(c);
    }

    public static final InterfaceC0216Cb1 d(InterfaceC0216Cb1 interfaceC0216Cb1, float f2) {
        return interfaceC0216Cb1.k(f2 == 1.0f ? a : new FillElement(f2, 2));
    }

    public static /* synthetic */ InterfaceC0216Cb1 e(InterfaceC0216Cb1 interfaceC0216Cb1) {
        return d(interfaceC0216Cb1, 1.0f);
    }

    public static final InterfaceC0216Cb1 f(InterfaceC0216Cb1 interfaceC0216Cb1, float f2) {
        return interfaceC0216Cb1.k(new SizeElement(0.0f, f2, 0.0f, f2, 5));
    }

    public static final InterfaceC0216Cb1 g(InterfaceC0216Cb1 interfaceC0216Cb1, float f2, float f3) {
        return interfaceC0216Cb1.k(new SizeElement(0.0f, f2, 0.0f, f3, 5));
    }

    public static /* synthetic */ InterfaceC0216Cb1 h(InterfaceC0216Cb1 interfaceC0216Cb1, float f2, float f3, int i2) {
        if ((i2 & 1) != 0) {
            f2 = Float.NaN;
        }
        if ((i2 & 2) != 0) {
            f3 = Float.NaN;
        }
        return g(interfaceC0216Cb1, f2, f3);
    }

    public static final InterfaceC0216Cb1 i(InterfaceC0216Cb1 interfaceC0216Cb1, float f2) {
        return interfaceC0216Cb1.k(new SizeElement(f2, f2, f2, f2, false));
    }

    public static final InterfaceC0216Cb1 j(InterfaceC0216Cb1 interfaceC0216Cb1, float f2, float f3) {
        return interfaceC0216Cb1.k(new SizeElement(f2, f3, f2, f3, false));
    }

    public static InterfaceC0216Cb1 k(InterfaceC0216Cb1 interfaceC0216Cb1, float f2, float f3, float f4, float f5, int i2) {
        return interfaceC0216Cb1.k(new SizeElement(f2, (i2 & 2) != 0 ? Float.NaN : f3, (i2 & 4) != 0 ? Float.NaN : f4, (i2 & 8) != 0 ? Float.NaN : f5, false));
    }

    public static final InterfaceC0216Cb1 l(InterfaceC0216Cb1 interfaceC0216Cb1, float f2) {
        return interfaceC0216Cb1.k(new SizeElement(f2, f2, f2, f2, true));
    }

    public static final InterfaceC0216Cb1 m(InterfaceC0216Cb1 interfaceC0216Cb1, float f2, float f3) {
        return interfaceC0216Cb1.k(new SizeElement(f2, f3, f2, f3, true));
    }

    public static final InterfaceC0216Cb1 n(InterfaceC0216Cb1 interfaceC0216Cb1, float f2, float f3, float f4, float f5) {
        return interfaceC0216Cb1.k(new SizeElement(f2, f3, f4, f5, true));
    }

    public static /* synthetic */ InterfaceC0216Cb1 o(InterfaceC0216Cb1 interfaceC0216Cb1, float f2, float f3, float f4, int i2) {
        if ((i2 & 2) != 0) {
            f3 = Float.NaN;
        }
        return n(interfaceC0216Cb1, f2, f3, f4, Float.NaN);
    }

    public static final InterfaceC0216Cb1 p(InterfaceC0216Cb1 interfaceC0216Cb1, float f2) {
        return interfaceC0216Cb1.k(new SizeElement(f2, 0.0f, f2, 0.0f, 10));
    }

    public static InterfaceC0216Cb1 q(InterfaceC0216Cb1 interfaceC0216Cb1, float f2) {
        return interfaceC0216Cb1.k(new SizeElement(Float.NaN, 0.0f, f2, 0.0f, 10));
    }

    public static InterfaceC0216Cb1 r(InterfaceC0216Cb1 interfaceC0216Cb1) {
        C2553Yo c2553Yo = C7363sb1.Y;
        return interfaceC0216Cb1.k(TX2.b(c2553Yo, c2553Yo) ? f : TX2.b(c2553Yo, C7363sb1.X) ? g : new WrapContentElement(1, false, new C3135bi(c2553Yo, 1), c2553Yo));
    }

    public static InterfaceC0216Cb1 s(InterfaceC0216Cb1 interfaceC0216Cb1, C2657Zo c2657Zo) {
        return interfaceC0216Cb1.k(c2657Zo.equals(C7363sb1.S) ? h : c2657Zo.equals(C7363sb1.O) ? i : new WrapContentElement(3, false, new RM1(c2657Zo, 16), c2657Zo));
    }

    public static InterfaceC0216Cb1 t(InterfaceC0216Cb1 interfaceC0216Cb1) {
        C2449Xo c2449Xo = C7363sb1.b0;
        return interfaceC0216Cb1.k(TX2.b(c2449Xo, c2449Xo) ? d : TX2.b(c2449Xo, C7363sb1.a0) ? e : new WrapContentElement(2, false, new C2884ai(c2449Xo), c2449Xo));
    }
}
