package defpackage;

import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class FX2 {
    public static final void a(InterfaceC0216Cb1 interfaceC0216Cb1, P8 p8, boolean z, C5802mM c5802mM, TO to, int i) {
        int i2;
        to.d0(1781813501);
        if ((i & 6) == 0) {
            i2 = (to.g(interfaceC0216Cb1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | 432;
        if ((i & 3072) == 0) {
            i3 |= to.i(c5802mM) ? 2048 : 1024;
        }
        if ((i3 & 1171) == 1170 && to.F()) {
            to.V();
        } else {
            p8 = C7363sb1.O;
            z = false;
            I61 e = AbstractC5426kr.e(p8, false);
            boolean g = ((i3 & 7168) == 2048) | to.g(e);
            Object Q = to.Q();
            if (g || Q == OO.a) {
                Q = new K8(4, e, c5802mM);
                to.l0(Q);
            }
            BP2.c(interfaceC0216Cb1, (InterfaceC0959Jf0) Q, to, i3 & 14, 0);
        }
        P8 p82 = p8;
        boolean z2 = z;
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C6746q8(interfaceC0216Cb1, p82, z2, c5802mM, i);
        }
    }

    public static final Object b(Object obj, Object obj2) {
        if (obj == null) {
            return obj2;
        }
        if (obj instanceof ArrayList) {
            ((ArrayList) obj).add(obj2);
            return obj;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(obj2);
        return arrayList;
    }
}
