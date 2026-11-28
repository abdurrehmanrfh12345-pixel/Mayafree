package defpackage;

import androidx.compose.foundation.layout.d;
import androidx.security.crypto.MasterKey;
import java.util.ArrayList;
import java.util.List;

/* renamed from: Ht1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0808Ht1 {
    public static final List a = TK.m(TK.m(new C7891ui1(HO2.a(0.5f, 0.22f)), new C7891ui1(HO2.a(0.47f, 0.4f)), new C7891ui1(HO2.a(0.54f, 0.52f)), new C7891ui1(HO2.a(0.49f, 0.74f))), TK.m(new C7891ui1(HO2.a(0.47f, 0.4f)), new C7891ui1(HO2.a(0.3f, 0.44f)), new C7891ui1(HO2.a(0.22f, 0.36f))), TK.m(new C7891ui1(HO2.a(0.54f, 0.52f)), new C7891ui1(HO2.a(0.7f, 0.5f)), new C7891ui1(HO2.a(0.78f, 0.38f))), TK.m(new C7891ui1(HO2.a(0.49f, 0.62f)), new C7891ui1(HO2.a(0.36f, 0.68f))));

    public static final void a(EnumC1463Ob1 enumC1463Ob1, InterfaceC0216Cb1 interfaceC0216Cb1, TO to, int i) {
        int i2;
        long d;
        to.d0(900661381);
        if ((i & 14) == 0) {
            i2 = (to.g(enumC1463Ob1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.g(interfaceC0216Cb1) ? 32 : 16;
        }
        int i3 = i2;
        if ((i3 & 91) == 18 && to.F()) {
            to.V();
        } else {
            C2945ax0 a2 = BX2.a(BX2.e(0, to, "heart"), 0.55f, 1.0f, AbstractC4833iT2.m(AbstractC4833iT2.q(1600, 0, null, 6), 2, 4), "beat", to, 29112, 0);
            int ordinal = enumC1463Ob1.ordinal();
            if (ordinal == 0) {
                d = AbstractC5216k03.d(4294921613L);
            } else if (ordinal == 1) {
                d = AbstractC5216k03.d(4294947133L);
            } else if (ordinal == 2) {
                d = AbstractC5216k03.d(4294920732L);
            } else {
                if (ordinal != 3) {
                    throw new RuntimeException();
                }
                d = AbstractC5216k03.d(4283279103L);
            }
            to.b0(-1608205042);
            boolean f = to.f(d) | to.g(a2);
            Object Q = to.Q();
            if (f || Q == OO.a) {
                Q = new C5364kb1(d, a2, 1);
                to.l0(Q);
            }
            to.r(false);
            FY2.a(interfaceC0216Cb1, (InterfaceC0543Ff0) Q, to, (i3 >> 3) & 14);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C6126ne1(enumC1463Ob1, interfaceC0216Cb1, i, 6);
        }
    }

    public static final void b(EnumC0392Dt1 enumC0392Dt1, long j, boolean z, TO to, int i) {
        to.d0(882895847);
        int i2 = (i & 14) == 0 ? (to.g(enumC0392Dt1) ? 4 : 2) | i : i;
        if ((i & 112) == 0) {
            i2 |= to.f(j) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.h(z) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 731) == 146 && to.F()) {
            to.V();
        } else {
            to.b0(1970898453);
            int i3 = 0;
            boolean z2 = (i2 & 14) == 4;
            Object Q = to.Q();
            if (z2 || Q == OO.a) {
                MF2 a2 = AbstractC9086zU2.a((enumC0392Dt1.ordinal() * 7919) + 13);
                List m = TK.m(new C4310gO1((a2.d() * 0.06f) + 0.3f, a2.d(), 24, HO2.a(0.93f, 0.22f)), new C4310gO1((a2.d() * 0.05f) + 0.24f, a2.d(), 18, HO2.a(0.06f, 0.55f)), new C4310gO1((a2.d() * 0.05f) + 0.18f, a2.d(), 12, HO2.a(0.78f, 0.88f)));
                C5040jJ0 c5040jJ0 = new C5040jJ0();
                int i4 = 0;
                while (i4 < 5) {
                    int i5 = i4 % 2 == 0 ? 1 : i3;
                    float f = i5 != 0 ? -0.02f : 1.02f;
                    float d = (a2.d() * 0.84f) + 0.08f;
                    List list = m;
                    ArrayList o = TK.o(new C7891ui1(HO2.a(f, d)));
                    int i6 = i3;
                    for (int g = a2.g(i3, 3) + 4; i6 < g; g = g) {
                        f = (((a2.d() * 0.07f) + 0.05f) * (i5 != 0 ? 1.0f : -1.0f)) + f;
                        float d2 = ((a2.d() - 0.5f) * 0.16f) + d;
                        o.add(new C7891ui1(HO2.a(f, BU2.k(d2, -0.05f, 1.05f))));
                        i6++;
                        d = d2;
                        a2 = a2;
                    }
                    c5040jJ0.add(o);
                    i4++;
                    m = list;
                    i3 = 0;
                }
                Q = new C4561hO1(m, AbstractC4716i03.e(c5040jJ0));
                to.l0(Q);
            }
            to.r(false);
            FY2.a(d.c, new C0704Gt1(z, (C4561hO1) Q, j, BX2.a(BX2.e(0, to, "scenery"), 0.7f, 1.0f, AbstractC4833iT2.m(AbstractC4833iT2.q(6000, 0, null, 6), 2, 4), "breath", to, 29112, 0)), to, 6);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new H81(enumC0392Dt1, j, z, i);
        }
    }
}
