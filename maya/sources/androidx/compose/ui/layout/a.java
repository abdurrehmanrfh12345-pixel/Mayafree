package androidx.compose.ui.layout;

import defpackage.F61;
import defpackage.InterfaceC0216Cb1;
import defpackage.InterfaceC0543Ff0;
import defpackage.InterfaceC1063Kf0;
import defpackage.JD0;

/* loaded from: classes.dex */
public abstract class a {
    public static final Object a(F61 f61) {
        Object i = f61.i();
        JD0 jd0 = i instanceof JD0 ? (JD0) i : null;
        if (jd0 != null) {
            return jd0.a0;
        }
        return null;
    }

    public static final InterfaceC0216Cb1 b(InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC1063Kf0 interfaceC1063Kf0) {
        return interfaceC0216Cb1.k(new LayoutElement(interfaceC1063Kf0));
    }

    public static final InterfaceC0216Cb1 c(InterfaceC0216Cb1 interfaceC0216Cb1, Object obj) {
        return interfaceC0216Cb1.k(new LayoutIdElement(obj));
    }

    public static final InterfaceC0216Cb1 d(InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC0543Ff0 interfaceC0543Ff0) {
        return interfaceC0216Cb1.k(new OnGloballyPositionedElement(interfaceC0543Ff0));
    }

    public static final InterfaceC0216Cb1 e(InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC0543Ff0 interfaceC0543Ff0) {
        return interfaceC0216Cb1.k(new OnSizeChangedModifier(interfaceC0543Ff0));
    }
}
