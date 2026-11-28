package defpackage;

import android.content.Context;
import android.text.Layout;
import androidx.compose.foundation.gestures.a;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;

/* loaded from: classes.dex */
public abstract class HY2 {
    public static C8957yz a(long j, TO to) {
        long j2;
        long b = AbstractC4798iL.b(j, to);
        long j3 = ZK.h;
        long b2 = ZK.b(0.38f, b);
        C4547hL c4547hL = (C4547hL) to.l(AbstractC4798iL.a);
        C8957yz c8957yz = c4547hL.N;
        if (c8957yz == null) {
            float f = AbstractC2082Ua0.a;
            j2 = b2;
            c8957yz = new C8957yz(AbstractC4798iL.c(c4547hL, 39), AbstractC4798iL.a(c4547hL, AbstractC4798iL.c(c4547hL, 39)), AbstractC5216k03.g(ZK.b(AbstractC2082Ua0.d, AbstractC4798iL.c(c4547hL, AbstractC2082Ua0.b)), AbstractC4798iL.c(c4547hL, 39)), ZK.b(0.38f, AbstractC4798iL.a(c4547hL, AbstractC4798iL.c(c4547hL, 39))));
            c4547hL.N = c8957yz;
        } else {
            j2 = b2;
        }
        long j4 = j != 16 ? j : c8957yz.a;
        if (b == 16) {
            b = c8957yz.b;
        }
        long j5 = b;
        if (j3 == 16) {
            j3 = c8957yz.c;
        }
        return new C8957yz(j4, j5, j3, j2 != 16 ? j2 : c8957yz.d);
    }

    public static final int b(Layout layout, int i, boolean z) {
        if (i <= 0) {
            return 0;
        }
        if (i >= layout.getText().length()) {
            return layout.getLineCount() - 1;
        }
        int lineForOffset = layout.getLineForOffset(i);
        int lineStart = layout.getLineStart(lineForOffset);
        return (lineStart == i || layout.getLineEnd(lineForOffset) == i) ? lineStart == i ? z ? lineForOffset - 1 : lineForOffset : z ? lineForOffset : lineForOffset + 1 : lineForOffset;
    }

    public static final InterfaceC0216Cb1 c(InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC8069vQ1 interfaceC8069vQ1, EnumC2135Un1 enumC2135Un1, boolean z, boolean z2, GV gv, C7121rd1 c7121rd1, TO to) {
        InterfaceC1307Mo1 interfaceC1307Mo1;
        Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
        C1100Ko1 c1100Ko1 = (C1100Ko1) to.l(AbstractC1204Lo1.a);
        if (c1100Ko1 != null) {
            to.b0(1586021609);
            boolean g = to.g(context) | to.g(c1100Ko1);
            Object Q = to.Q();
            if (g || Q == OO.a) {
                Q = new C2185Va(context, c1100Ko1);
                to.l0(Q);
            }
            to.r(false);
            interfaceC1307Mo1 = (C2185Va) Q;
        } else {
            to.b0(1586120933);
            to.r(false);
            interfaceC1307Mo1 = C1779Rc1.U;
        }
        EnumC2135Un1 enumC2135Un12 = EnumC2135Un1.N;
        InterfaceC0216Cb1 k = interfaceC0216Cb1.k(enumC2135Un1 == enumC2135Un12 ? SG.c : SG.b).k(interfaceC1307Mo1.d());
        boolean z3 = !z2;
        if (((HD0) to.l(AbstractC3560dP.l)) == HD0.O && enumC2135Un1 != enumC2135Un12) {
            z3 = z2;
        }
        return a.b(k, interfaceC8069vQ1, enumC2135Un1, interfaceC1307Mo1, z, z3, gv, c7121rd1, null);
    }
}
