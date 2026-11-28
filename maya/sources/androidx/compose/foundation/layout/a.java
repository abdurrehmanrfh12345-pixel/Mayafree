package androidx.compose.foundation.layout;

import defpackage.C9169zp1;
import defpackage.HD0;
import defpackage.InterfaceC0216Cb1;
import defpackage.InterfaceC0543Ff0;
import defpackage.InterfaceC8669xp1;

/* loaded from: classes.dex */
public abstract class a {
    public static final C9169zp1 a(float f, float f2) {
        return new C9169zp1(f, f2, f, f2);
    }

    public static C9169zp1 b(float f, float f2, int i) {
        if ((i & 1) != 0) {
            f = 0;
        }
        if ((i & 2) != 0) {
            f2 = 0;
        }
        return new C9169zp1(f, f2, f, f2);
    }

    public static final C9169zp1 c(float f, float f2, float f3, float f4) {
        return new C9169zp1(f, f2, f3, f4);
    }

    public static C9169zp1 d(float f, float f2, float f3, float f4, int i) {
        if ((i & 1) != 0) {
            f = 0;
        }
        if ((i & 2) != 0) {
            f2 = 0;
        }
        if ((i & 4) != 0) {
            f3 = 0;
        }
        return new C9169zp1(f, f2, f3, f4);
    }

    public static InterfaceC0216Cb1 e(InterfaceC0216Cb1 interfaceC0216Cb1, float f) {
        return interfaceC0216Cb1.k(new AspectRatioElement(f, false));
    }

    public static final float f(InterfaceC8669xp1 interfaceC8669xp1, HD0 hd0) {
        return hd0 == HD0.N ? interfaceC8669xp1.b(hd0) : interfaceC8669xp1.a(hd0);
    }

    public static final float g(InterfaceC8669xp1 interfaceC8669xp1, HD0 hd0) {
        return hd0 == HD0.N ? interfaceC8669xp1.a(hd0) : interfaceC8669xp1.b(hd0);
    }

    public static final InterfaceC0216Cb1 h(InterfaceC0216Cb1 interfaceC0216Cb1) {
        return interfaceC0216Cb1.k(new IntrinsicHeightElement());
    }

    public static final InterfaceC0216Cb1 i(InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC0543Ff0 interfaceC0543Ff0) {
        return interfaceC0216Cb1.k(new OffsetPxElement(interfaceC0543Ff0));
    }

    public static final InterfaceC0216Cb1 j(InterfaceC0216Cb1 interfaceC0216Cb1, float f, float f2) {
        return interfaceC0216Cb1.k(new OffsetElement(f, f2));
    }

    public static InterfaceC0216Cb1 k(InterfaceC0216Cb1 interfaceC0216Cb1, float f, float f2, int i) {
        if ((i & 1) != 0) {
            f = 0;
        }
        if ((i & 2) != 0) {
            f2 = 0;
        }
        return j(interfaceC0216Cb1, f, f2);
    }

    public static final InterfaceC0216Cb1 l(InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC8669xp1 interfaceC8669xp1) {
        return interfaceC0216Cb1.k(new PaddingValuesElement(interfaceC8669xp1));
    }

    public static final InterfaceC0216Cb1 m(InterfaceC0216Cb1 interfaceC0216Cb1, float f) {
        return interfaceC0216Cb1.k(new PaddingElement(f, f, f, f));
    }

    public static final InterfaceC0216Cb1 n(InterfaceC0216Cb1 interfaceC0216Cb1, float f, float f2) {
        return interfaceC0216Cb1.k(new PaddingElement(f, f2, f, f2));
    }

    public static InterfaceC0216Cb1 o(InterfaceC0216Cb1 interfaceC0216Cb1, float f, float f2, int i) {
        if ((i & 1) != 0) {
            f = 0;
        }
        if ((i & 2) != 0) {
            f2 = 0;
        }
        return n(interfaceC0216Cb1, f, f2);
    }

    public static final InterfaceC0216Cb1 p(InterfaceC0216Cb1 interfaceC0216Cb1, float f, float f2, float f3, float f4) {
        return interfaceC0216Cb1.k(new PaddingElement(f, f2, f3, f4));
    }

    public static InterfaceC0216Cb1 q(InterfaceC0216Cb1 interfaceC0216Cb1, float f, float f2, float f3, float f4, int i) {
        if ((i & 1) != 0) {
            f = 0;
        }
        if ((i & 2) != 0) {
            f2 = 0;
        }
        if ((i & 4) != 0) {
            f3 = 0;
        }
        if ((i & 8) != 0) {
            f4 = 0;
        }
        return p(interfaceC0216Cb1, f, f2, f3, f4);
    }

    public static final InterfaceC0216Cb1 r(InterfaceC0216Cb1 interfaceC0216Cb1) {
        return interfaceC0216Cb1.k(new IntrinsicWidthElement());
    }
}
