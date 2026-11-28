package defpackage;

import androidx.security.crypto.MasterKey;

/* loaded from: classes.dex */
public abstract class IY2 {
    public static C1854Rv0 a;

    public static final void a(InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC5352kY1 interfaceC5352kY1, C8957yz c8957yz, C9207zz c9207zz, C0794Hq c0794Hq, C5802mM c5802mM, TO to, int i) {
        int i2;
        to.d0(1179621553);
        if ((i & 6) == 0) {
            i2 = (to.g(interfaceC0216Cb1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= to.g(interfaceC5352kY1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= to.g(c8957yz) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= to.g(c9207zz) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= to.g(c0794Hq) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= to.i(c5802mM) ? 131072 : 65536;
        }
        if ((74899 & i2) == 74898 && to.F()) {
            to.V();
        } else {
            to.X();
            if ((i & 1) != 0 && !to.D()) {
                to.V();
            }
            to.s();
            long j = c8957yz.a;
            c9207zz.getClass();
            to.b0(-1763481333);
            to.b0(-734838460);
            C0767Hj0 c0767Hj0 = OO.a;
            Object Q = to.Q();
            if (Q == c0767Hj0) {
                Q = AbstractC6217o03.g(new LZ(c9207zz.a), C7562tO2.d0);
                to.l0(Q);
            }
            to.r(false);
            to.r(false);
            AbstractC3118bd2.a(interfaceC0216Cb1, interfaceC5352kY1, j, c8957yz.b, 0.0f, ((LZ) ((InterfaceC1367Nd1) Q).getValue()).N, c0794Hq, AbstractC1416Np2.o(664103990, to, new C2097Ue(c5802mM, 1)), to, (i2 & 14) | 12582912 | (i2 & 112) | ((i2 << 6) & 3670016), 16);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C0102Az(interfaceC0216Cb1, interfaceC5352kY1, c8957yz, c9207zz, c0794Hq, c5802mM, i, 0);
        }
    }

    public static final WF1 b(GD0 gd0) {
        GD0 k = gd0.k();
        return k != null ? k.N(gd0, true) : new WF1(0.0f, 0.0f, (int) (gd0.V() >> 32), (int) (gd0.V() & 4294967295L));
    }

    public static final WF1 c(GD0 gd0) {
        GD0 d = d(gd0);
        float V = (int) (d.V() >> 32);
        float V2 = (int) (d.V() & 4294967295L);
        WF1 N = d(gd0).N(gd0, true);
        float f = N.a;
        if (f < 0.0f) {
            f = 0.0f;
        }
        if (f > V) {
            f = V;
        }
        float f2 = N.b;
        if (f2 < 0.0f) {
            f2 = 0.0f;
        }
        if (f2 > V2) {
            f2 = V2;
        }
        float f3 = N.c;
        if (f3 < 0.0f) {
            f3 = 0.0f;
        }
        if (f3 <= V) {
            V = f3;
        }
        float f4 = N.d;
        float f5 = f4 >= 0.0f ? f4 : 0.0f;
        if (f5 <= V2) {
            V2 = f5;
        }
        if (f == V || f2 == V2) {
            return WF1.e;
        }
        long g = d.g(HO2.a(f, f2));
        long g2 = d.g(HO2.a(V, f2));
        long g3 = d.g(HO2.a(V, V2));
        long g4 = d.g(HO2.a(f, V2));
        float e = C7891ui1.e(g);
        float e2 = C7891ui1.e(g2);
        float e3 = C7891ui1.e(g4);
        float e4 = C7891ui1.e(g3);
        float min = Math.min(e, Math.min(e2, Math.min(e3, e4)));
        float max = Math.max(e, Math.max(e2, Math.max(e3, e4)));
        float f6 = C7891ui1.f(g);
        float f7 = C7891ui1.f(g2);
        float f8 = C7891ui1.f(g4);
        float f9 = C7891ui1.f(g3);
        return new WF1(min, Math.min(f6, Math.min(f7, Math.min(f8, f9))), max, Math.max(f6, Math.max(f7, Math.max(f8, f9))));
    }

    public static final GD0 d(GD0 gd0) {
        GD0 gd02;
        GD0 k = gd0.k();
        while (true) {
            GD0 gd03 = k;
            gd02 = gd0;
            gd0 = gd03;
            if (gd0 == null) {
                break;
            }
            k = gd0.k();
        }
        AbstractC8883yg1 abstractC8883yg1 = gd02 instanceof AbstractC8883yg1 ? (AbstractC8883yg1) gd02 : null;
        if (abstractC8883yg1 == null) {
            return gd02;
        }
        AbstractC8883yg1 abstractC8883yg12 = abstractC8883yg1.b0;
        while (true) {
            AbstractC8883yg1 abstractC8883yg13 = abstractC8883yg12;
            AbstractC8883yg1 abstractC8883yg14 = abstractC8883yg1;
            abstractC8883yg1 = abstractC8883yg13;
            if (abstractC8883yg1 == null) {
                return abstractC8883yg14;
            }
            abstractC8883yg12 = abstractC8883yg1.b0;
        }
    }

    public static final C1854Rv0 e() {
        C1854Rv0 c1854Rv0 = a;
        if (c1854Rv0 != null) {
            return c1854Rv0;
        }
        C1750Qv0 c1750Qv0 = new C1750Qv0("Rounded.Search", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = AbstractC8936yt2.a;
        L62 l62 = new L62(ZK.b);
        C0622Fz c0622Fz = new C0622Fz(3, false);
        c0622Fz.l(15.5f, 14.0f);
        c0622Fz.i(-0.79f);
        c0622Fz.k(-0.28f, -0.27f);
        c0622Fz.g(1.2f, -1.4f, 1.82f, -3.31f, 1.48f, -5.34f);
        c0622Fz.g(-0.47f, -2.78f, -2.79f, -5.0f, -5.59f, -5.34f);
        c0622Fz.g(-4.23f, -0.52f, -7.79f, 3.04f, -7.27f, 7.27f);
        c0622Fz.g(0.34f, 2.8f, 2.56f, 5.12f, 5.34f, 5.59f);
        c0622Fz.g(2.03f, 0.34f, 3.94f, -0.28f, 5.34f, -1.48f);
        c0622Fz.k(0.27f, 0.28f);
        c0622Fz.r(0.79f);
        c0622Fz.k(4.25f, 4.25f);
        c0622Fz.g(0.41f, 0.41f, 1.08f, 0.41f, 1.49f, 0.0f);
        c0622Fz.g(0.41f, -0.41f, 0.41f, -1.08f, 0.0f, -1.49f);
        c0622Fz.j(15.5f, 14.0f);
        c0622Fz.e();
        c0622Fz.l(9.5f, 14.0f);
        c0622Fz.f(7.01f, 14.0f, 5.0f, 11.99f, 5.0f, 9.5f);
        c0622Fz.m(7.01f, 5.0f, 9.5f, 5.0f);
        c0622Fz.m(14.0f, 7.01f, 14.0f, 9.5f);
        c0622Fz.m(11.99f, 14.0f, 9.5f, 14.0f);
        c0622Fz.e();
        C1750Qv0.a(c1750Qv0, c0622Fz.a, "", l62, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
        C1854Rv0 b = c1750Qv0.b();
        a = b;
        return b;
    }
}
