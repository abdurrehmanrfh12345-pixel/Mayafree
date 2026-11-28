package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;

/* renamed from: mK2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC5797mK2 {
    public static final C6364ob1 a = new C6364ob1();

    public static final void a(String str, EnumC5732m41 enumC5732m41, float f, long j, long j2, EnumC0576Fn1 enumC0576Fn1, EnumC1719Qn1 enumC1719Qn1, C0795Hq0 c0795Hq0, boolean z, InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i, int i2) {
        int i3;
        int i4;
        long b;
        to.d0(113450135);
        if ((i & 14) == 0) {
            i3 = (to.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 112) == 0) {
            i3 |= to.g(enumC5732m41) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i3 |= to.d(f) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i3 |= to.f(j) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i3 |= to.f(j2) ? 16384 : 8192;
        }
        if ((i & 458752) == 0) {
            i3 |= to.g(enumC0576Fn1) ? 131072 : 65536;
        }
        if ((i & 3670016) == 0) {
            i3 |= to.g(enumC1719Qn1) ? 1048576 : 524288;
        }
        if ((i & 29360128) == 0) {
            i3 |= to.g(c0795Hq0) ? 8388608 : 4194304;
        }
        if ((234881024 & i) == 0) {
            i3 |= to.h(z) ? 67108864 : 33554432;
        }
        if ((i & 1879048192) == 0) {
            i3 |= to.g(interfaceC0216Cb1) ? 536870912 : 268435456;
        }
        int i5 = i3;
        if ((i2 & 14) == 0) {
            i4 = i2 | (to.i(interfaceC0439Ef0) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i5 & 1533916891) == 306783378 && (i4 & 11) == 2 && to.F()) {
            to.V();
        } else {
            to.X();
            if ((i & 1) != 0 && !to.D()) {
                to.V();
            }
            to.s();
            int ordinal = enumC5732m41.ordinal();
            if (ordinal == 0) {
                b = ZK.b(0.55f, j);
            } else if (ordinal != 4) {
                b = j;
            } else {
                C1589Ph.a.a();
                b = C1589Ph.c().o;
            }
            J92 a2 = AbstractC4605hZ1.a(b, AbstractC4833iT2.q(600, 0, null, 6), "ring", to, 432, 8);
            boolean z2 = enumC0576Fn1.R >= 0;
            to.b0(-1444805754);
            Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            to.b0(-1282064924);
            Object Q = to.Q();
            if (Q == OO.a) {
                Q = new Object();
                to.l0(Q);
            }
            C1823Rn1 c1823Rn1 = (C1823Rn1) Q;
            to.r(false);
            BI0 f2 = ((InterfaceC9036zI0) to.l(AbstractC7048rL0.a)).f();
            AbstractC6793qJ2.c(Boolean.valueOf(z2), f2, new C4615hc(z2, c1823Rn1, context, f2), to);
            to.r(false);
            int i6 = i5 << 3;
            AbstractC6571pQ2.a(enumC0576Fn1, str, enumC5732m41, f, ((ZK) a2.getValue()).a, j2, z, enumC1719Qn1, true, c1823Rn1, c0795Hq0, interfaceC0216Cb1, interfaceC0439Ef0, to, ((i5 >> 15) & 14) | 100663296 | (i6 & 112) | (i6 & 896) | (i6 & 7168) | (i6 & 458752) | ((i5 >> 6) & 3670016) | (i6 & 29360128) | 1073741824, ((i5 >> 21) & 14) | ((i5 >> 24) & 112) | ((i4 << 6) & 896), 0);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C0544Ff1(str, enumC5732m41, f, j, j2, enumC0576Fn1, enumC1719Qn1, c0795Hq0, z, interfaceC0216Cb1, interfaceC0439Ef0, i, i2);
        }
    }

    public static final long b(float f, long j) {
        return (Float.isNaN(f) || f >= 1.0f) ? j : ZK.b(ZK.d(j) * f, j);
    }

    public static float c(float f) {
        if (f <= 1.0E-12f) {
            return -120.0f;
        }
        return (float) (Math.log10(f) * 10.0d);
    }
}
