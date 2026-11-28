package defpackage;

import androidx.compose.foundation.layout.LayoutWeightElement;

/* loaded from: classes.dex */
public final class AM1 implements InterfaceC9053zM1 {
    public static final AM1 a = new Object();

    @Override // defpackage.InterfaceC9053zM1
    public final InterfaceC0216Cb1 a(boolean z) {
        if (1.0f > 0.0d) {
            return new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), z);
        }
        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
    }
}
