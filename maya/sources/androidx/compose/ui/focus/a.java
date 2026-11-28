package androidx.compose.ui.focus;

import defpackage.C1466Oc0;
import defpackage.InterfaceC0216Cb1;
import defpackage.InterfaceC0543Ff0;

/* loaded from: classes.dex */
public abstract class a {
    public static final InterfaceC0216Cb1 a(InterfaceC0216Cb1 interfaceC0216Cb1, C1466Oc0 c1466Oc0) {
        return interfaceC0216Cb1.k(new FocusRequesterElement(c1466Oc0));
    }

    public static final InterfaceC0216Cb1 b(InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC0543Ff0 interfaceC0543Ff0) {
        return interfaceC0216Cb1.k(new FocusChangedElement(interfaceC0543Ff0));
    }
}
