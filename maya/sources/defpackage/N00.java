package defpackage;

import androidx.compose.foundation.gestures.DraggableElement;

/* loaded from: classes.dex */
public abstract class N00 {
    public static final M00 a = new M00(3, 0, null);
    public static final M00 b = new M00(3, 1, null);

    public static InterfaceC0216Cb1 a(InterfaceC0216Cb1 interfaceC0216Cb1, S00 s00, EnumC2135Un1 enumC2135Un1, boolean z, C7121rd1 c7121rd1, boolean z2, InterfaceC1063Kf0 interfaceC1063Kf0, boolean z3, int i) {
        return interfaceC0216Cb1.k(new DraggableElement(s00, enumC2135Un1, (i & 4) != 0 ? true : z, (i & 8) != 0 ? null : c7121rd1, (i & 16) != 0 ? false : z2, a, interfaceC1063Kf0, (i & 128) != 0 ? false : z3));
    }
}
