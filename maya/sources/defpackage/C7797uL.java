package defpackage;

import androidx.compose.foundation.layout.LayoutWeightElement;

/* renamed from: uL */
/* loaded from: classes.dex */
public final class C7797uL {
    public static final C7797uL a = new Object();

    public static /* synthetic */ InterfaceC0216Cb1 b(C7797uL c7797uL, InterfaceC0216Cb1 interfaceC0216Cb1) {
        return c7797uL.a(interfaceC0216Cb1, true);
    }

    public final InterfaceC0216Cb1 a(InterfaceC0216Cb1 interfaceC0216Cb1, boolean z) {
        if (1.0f > 0.0d) {
            return interfaceC0216Cb1.k(new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), z));
        }
        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
    }
}
