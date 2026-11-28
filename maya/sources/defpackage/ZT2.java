package defpackage;

import androidx.compose.foundation.layout.d;
import androidx.security.crypto.MasterKey;

/* loaded from: classes.dex */
public abstract class ZT2 {
    public static final int a = 9;
    public static final int b = 6;
    public static final int c = 10;
    public static final int d = 5;
    public static final int e = 15;
    public static final int f = 48;

    public static final void a(C6819qQ0 c6819qQ0, C6819qQ0 c6819qQ02, InterfaceC0216Cb1 interfaceC0216Cb1, TO to, int i) {
        int i2;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        to.d0(-768171322);
        if ((i & 14) == 0) {
            i2 = (to.i(c6819qQ0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.i(c6819qQ02) ? 32 : 16;
        }
        if (((i2 | 384) & 731) == 146 && to.F()) {
            to.V();
            interfaceC0216Cb12 = interfaceC0216Cb1;
        } else {
            C9113zb1 c9113zb1 = C9113zb1.b;
            InterfaceC0216Cb1 d2 = d.d(c9113zb1, 1.0f);
            float f2 = X51.d;
            float f3 = X51.c;
            HR2.b(d2, null, null, 0L, null, 0.0f, new C9169zp1(f2, f3, f2, f3), AbstractC1416Np2.o(800012918, to, new B4(c6819qQ0, c6819qQ02, 1)), to, 14155776, 62);
            interfaceC0216Cb12 = c9113zb1;
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new B1(c6819qQ0, c6819qQ02, interfaceC0216Cb12, i);
        }
    }

    public static final void b(long j, C6655pl2 c6655pl2, InterfaceC0959Jf0 interfaceC0959Jf0, TO to, int i) {
        int i2;
        to.d0(-716124955);
        if ((i & 6) == 0) {
            i2 = (to.f(j) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= to.g(c6655pl2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= to.i(interfaceC0959Jf0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 147) == 146 && to.F()) {
            to.V();
        } else {
            C4061fP c4061fP = AbstractC2020Tk2.a;
            AbstractC8466x03.b(new SD1[]{AbstractC4244g8.e(j, AbstractC6072nR.a), c4061fP.a(((C6655pl2) to.l(c4061fP)).d(c6655pl2))}, interfaceC0959Jf0, to, ((i2 >> 3) & 112) | 8);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new RD1(j, c6655pl2, interfaceC0959Jf0, i, 0);
        }
    }

    public static final long c(float f2, boolean z) {
        return ((z ? 1L : 0L) & 4294967295L) | (Float.floatToIntBits(f2) << 32);
    }

    public static final void d(StringBuilder sb, String str) {
        if (sb.length() > 0) {
            sb.append('+');
        }
        sb.append(str);
    }
}
