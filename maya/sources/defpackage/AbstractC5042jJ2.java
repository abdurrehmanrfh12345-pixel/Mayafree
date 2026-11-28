package defpackage;

import android.view.View;
import java.util.concurrent.CancellationException;

/* renamed from: jJ2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC5042jJ2 {
    public static final R50 a = new R50("UNDEFINED", 2);
    public static final R50 b = new R50("REUSABLE_CLAIMED", 2);

    public static int a(int i) {
        if (i >= 29936) {
            int i2 = 30000 - i;
            return 2050 - (i2 <= 50 ? i2 : 50);
        }
        if (i > -29936) {
            return BU2.l(i, -1900, 1900);
        }
        int i3 = i + 30000;
        if (i3 > 50) {
            i3 = 50;
        }
        return (-2000) - (50 - i3);
    }

    public static boolean b(String str, String str2) {
        if (str.equals(str2)) {
            return true;
        }
        if (str.length() != 0) {
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (i < str.length()) {
                    char charAt = str.charAt(i);
                    int i4 = i3 + 1;
                    if (i3 == 0 && charAt != '(') {
                        break;
                    }
                    if (charAt != '(') {
                        if (charAt == ')' && i2 - 1 == 0 && i3 != str.length() - 1) {
                            break;
                        }
                    } else {
                        i2++;
                    }
                    i++;
                    i3 = i4;
                } else if (i2 == 0) {
                    return TX2.b(AbstractC1564Pa2.s0(str.substring(1, str.length() - 1)).toString(), str2);
                }
            }
        }
        return false;
    }

    public static final View c(InterfaceC8341wW interfaceC8341wW) {
        if (((AbstractC0112Bb1) interfaceC8341wW).N.Z) {
            return (View) XD0.a(AbstractC4793iJ2.g(interfaceC8341wW));
        }
        EX2.e("Cannot get View because the Modifier node is not currently attached.");
        throw null;
    }

    public static final void d(CS cs, Object obj, InterfaceC0543Ff0 interfaceC0543Ff0) {
        if (!(cs instanceof C6350oY)) {
            cs.k(obj);
            return;
        }
        C6350oY c6350oY = (C6350oY) cs;
        Throwable a2 = SK1.a(obj);
        Object sl = a2 == null ? interfaceC0543Ff0 != null ? new SL(obj, interfaceC0543Ff0) : obj : new RL(a2, false);
        CS cs2 = c6350oY.R;
        cs2.h();
        AbstractC5830mT abstractC5830mT = c6350oY.Q;
        if (abstractC5830mT.u0()) {
            c6350oY.S = sl;
            c6350oY.P = 1;
            abstractC5830mT.s0(cs2.h(), c6350oY);
            return;
        }
        AbstractC8234w50 a3 = AbstractC0465El2.a();
        if (a3.z0()) {
            c6350oY.S = sl;
            c6350oY.P = 1;
            a3.w0(c6350oY);
            return;
        }
        a3.y0(true);
        try {
            InterfaceC1974Sz0 interfaceC1974Sz0 = (InterfaceC1974Sz0) cs2.h().P(C1779Rc1.S);
            if (interfaceC1974Sz0 == null || interfaceC1974Sz0.c()) {
                Object obj2 = c6350oY.T;
                InterfaceC5580lT h = cs2.h();
                Object i = PP2.i(h, obj2);
                C9174zq2 h2 = i != PP2.a ? AbstractC6209nz0.h(cs2, h, i) : null;
                try {
                    cs2.k(obj);
                } finally {
                    if (h2 == null || h2.w0()) {
                        PP2.g(h, i);
                    }
                }
            } else {
                CancellationException W = interfaceC1974Sz0.W();
                c6350oY.b(sl, W);
                c6350oY.k(new RK1(W));
            }
            do {
            } while (a3.B0());
        } finally {
            try {
            } finally {
            }
        }
    }
}
