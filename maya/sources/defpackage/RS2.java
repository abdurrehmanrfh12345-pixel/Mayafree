package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;

/* loaded from: classes.dex */
public abstract class RS2 implements HR1 {
    public static final void a(EnumC4208fz2 enumC4208fz2, C5241k62 c5241k62, VZ1 vz1, InterfaceC0216Cb1 interfaceC0216Cb1, TO to, int i) {
        int i2;
        to.d0(1372636995);
        if ((i & 14) == 0) {
            i2 = (to.g(enumC4208fz2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.i(c5241k62) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.i(vz1) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= to.g(interfaceC0216Cb1) ? 2048 : 1024;
        }
        if ((i2 & 5851) == 1170 && to.F()) {
            to.V();
        } else {
            InterfaceC0216Cb1 d = d.d(interfaceC0216Cb1, 1.0f);
            float f = X51.d;
            float f2 = X51.c;
            HR2.b(d, null, null, 0L, null, 0.0f, new C9169zp1(f, f2, f, f2), AbstractC1416Np2.o(-1964274957, to, new C8131vg((Object) enumC4208fz2, (Object) c5241k62, (Object) vz1, 27, false)), to, 14155776, 62);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new L8(enumC4208fz2, c5241k62, vz1, interfaceC0216Cb1, i);
        }
    }

    public static final void c(EnumC4208fz2 enumC4208fz2, InterfaceC0216Cb1 interfaceC0216Cb1, TO to, int i) {
        int i2;
        to.d0(1987045636);
        if ((i & 14) == 0) {
            i2 = (to.g(enumC4208fz2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | 48;
        if ((i3 & 91) == 18 && to.F()) {
            to.V();
        } else {
            interfaceC0216Cb1 = C9113zb1.b;
            Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            AbstractC6793qJ2.e(to, new C3957ez2(context, enumC4208fz2, null), enumC4208fz2);
            a(enumC4208fz2, new C5241k62(context, (Enum) enumC4208fz2, (Object) AbstractC2819aR2.r(new H2(6), new C6401ok2(12, context, enumC4208fz2), to, 8), 14), new VZ1(19, context, enumC4208fz2), interfaceC0216Cb1, to, (i3 & 14) | ((i3 << 6) & 7168));
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C6126ne1(enumC4208fz2, interfaceC0216Cb1, i, 16);
        }
    }

    public static final boolean e(C6655pl2 c6655pl2) {
        C0196Bw1 c0196Bw1;
        C1235Lw1 c1235Lw1 = c6655pl2.c;
        C7976v30 c7976v30 = (c1235Lw1 == null || (c0196Bw1 = c1235Lw1.b) == null) ? null : new C7976v30(c0196Bw1.b);
        boolean z = false;
        if (c7976v30 != null && c7976v30.a == 1) {
            z = true;
        }
        return !z;
    }

    @Override // defpackage.HR1
    public int b(int i) {
        return i(i);
    }

    @Override // defpackage.HR1
    public int d(int i) {
        return g(i);
    }

    @Override // defpackage.HR1
    public int f(int i) {
        int g = g(i);
        if (g == -1 || g(g) == -1) {
            return -1;
        }
        return g;
    }

    public abstract int g(int i);

    @Override // defpackage.HR1
    public int h(int i) {
        int i2 = i(i);
        if (i2 == -1 || i(i2) == -1) {
            return -1;
        }
        return i2;
    }

    public abstract int i(int i);
}
