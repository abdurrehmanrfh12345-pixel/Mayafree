package androidx.compose.ui.draw;

import defpackage.AbstractC1519Op1;
import defpackage.AbstractC3043bL;
import defpackage.C7363sb1;
import defpackage.InterfaceC0216Cb1;
import defpackage.InterfaceC0543Ff0;
import defpackage.KR;
import defpackage.P8;

/* loaded from: classes.dex */
public abstract class a {
    public static final InterfaceC0216Cb1 a(InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC0543Ff0 interfaceC0543Ff0) {
        return interfaceC0216Cb1.k(new DrawBehindElement(interfaceC0543Ff0));
    }

    public static final InterfaceC0216Cb1 b(InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC0543Ff0 interfaceC0543Ff0) {
        return interfaceC0216Cb1.k(new DrawWithCacheElement(interfaceC0543Ff0));
    }

    public static final InterfaceC0216Cb1 c(InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC0543Ff0 interfaceC0543Ff0) {
        return interfaceC0216Cb1.k(new DrawWithContentElement(interfaceC0543Ff0));
    }

    public static InterfaceC0216Cb1 d(InterfaceC0216Cb1 interfaceC0216Cb1, AbstractC1519Op1 abstractC1519Op1, P8 p8, KR kr, float f, AbstractC3043bL abstractC3043bL, int i) {
        if ((i & 4) != 0) {
            p8 = C7363sb1.S;
        }
        P8 p82 = p8;
        if ((i & 16) != 0) {
            f = 1.0f;
        }
        return interfaceC0216Cb1.k(new PainterElement(abstractC1519Op1, true, p82, kr, f, abstractC3043bL));
    }
}
