package defpackage;

import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.d;
import androidx.security.crypto.MasterKey;

/* loaded from: classes.dex */
public final class W02 {
    public static final W02 a = new Object();
    public static final float b;
    public static final float c;
    public static final C0526Fb d;

    /* JADX WARN: Type inference failed for: r0v0, types: [W02, java.lang.Object] */
    static {
        float f = AbstractC4218g12.e;
        b = f;
        c = f;
        d = TS2.a();
    }

    public static R02 c(long j, long j2, long j3, long j4, long j5, TO to, int i) {
        long j6 = (i & 4) != 0 ? ZK.h : j3;
        long j7 = (i & 8) != 0 ? ZK.h : j4;
        long j8 = (i & 16) != 0 ? ZK.h : j5;
        long j9 = ZK.h;
        R02 e = e((C4547hL) to.l(AbstractC4798iL.a));
        long j10 = j != 16 ? j : e.a;
        long j11 = j2 != 16 ? j2 : e.b;
        if (j6 == 16) {
            j6 = e.c;
        }
        long j12 = j6;
        if (j7 == 16) {
            j7 = e.d;
        }
        long j13 = j7;
        if (j8 == 16) {
            j8 = e.e;
        }
        long j14 = j8;
        long j15 = j9 != 16 ? j9 : e.f;
        long j16 = j9 != 16 ? j9 : e.g;
        long j17 = j9 != 16 ? j9 : e.h;
        long j18 = j9 != 16 ? j9 : e.i;
        if (j9 == 16) {
            j9 = e.j;
        }
        return new R02(j10, j11, j12, j13, j14, j15, j16, j17, j18, j9);
    }

    public static void d(InterfaceC2712a10 interfaceC2712a10, long j, long j2, long j3, float f, float f2) {
        long a2 = AbstractC7583tU.a(f, f);
        long a3 = AbstractC7583tU.a(f2, f2);
        WF1 a4 = XU2.a(HO2.a(C7891ui1.e(j), 0.0f), KZ2.a(C5716m02.d(j2), C5716m02.b(j2)));
        C5804mM1 c5804mM1 = new C5804mM1(a4.a, a4.b, a4.c, a4.d, a2, a3, a3, a2);
        C0526Fb c0526Fb = d;
        InterfaceC5424kq1.c(c0526Fb, c5804mM1);
        InterfaceC2712a10.O(interfaceC2712a10, c0526Fb, j3, null, 60);
        c0526Fb.a.rewind();
    }

    public static R02 e(C4547hL c4547hL) {
        R02 r02 = c4547hL.U;
        if (r02 != null) {
            return r02;
        }
        float f = AbstractC4218g12.a;
        R02 r022 = new R02(AbstractC4798iL.c(c4547hL, 26), AbstractC4798iL.c(c4547hL, 26), AbstractC4798iL.c(c4547hL, 32), AbstractC4798iL.c(c4547hL, 32), AbstractC4798iL.c(c4547hL, 26), AbstractC5216k03.g(ZK.b(0.38f, AbstractC4798iL.c(c4547hL, 18)), c4547hL.p), ZK.b(0.38f, AbstractC4798iL.c(c4547hL, 18)), ZK.b(0.12f, AbstractC4798iL.c(c4547hL, 18)), ZK.b(0.12f, AbstractC4798iL.c(c4547hL, 18)), ZK.b(0.38f, AbstractC4798iL.c(c4547hL, 18)));
        c4547hL.U = r022;
        return r022;
    }

    public final void a(C7121rd1 c7121rd1, InterfaceC0216Cb1 interfaceC0216Cb1, R02 r02, boolean z, long j, TO to, int i) {
        int i2;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        long j2;
        long j3;
        InterfaceC0216Cb1 interfaceC0216Cb13;
        long j4;
        to.d0(-290277409);
        if ((i & 6) == 0) {
            i2 = (to.g(c7121rd1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | 48;
        if ((i & 384) == 0) {
            i3 |= to.g(r02) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= to.h(z) ? 2048 : 1024;
        }
        int i4 = i3 | 24576;
        if ((196608 & i) == 0) {
            i4 |= to.g(this) ? 131072 : 65536;
        }
        if ((74899 & i4) == 74898 && to.F()) {
            to.V();
            interfaceC0216Cb13 = interfaceC0216Cb1;
            j4 = j;
        } else {
            to.X();
            if ((i & 1) == 0 || to.D()) {
                interfaceC0216Cb12 = C9113zb1.b;
                j2 = AbstractC3466d12.c;
            } else {
                to.V();
                interfaceC0216Cb12 = interfaceC0216Cb1;
                j2 = j;
            }
            to.s();
            Object Q = to.Q();
            C0767Hj0 c0767Hj0 = OO.a;
            if (Q == c0767Hj0) {
                Q = AbstractC5894mj.f(to);
            }
            C6986r52 c6986r52 = (C6986r52) Q;
            boolean z2 = (i4 & 14) == 4;
            Object Q2 = to.Q();
            if (z2 || Q2 == c0767Hj0) {
                Q2 = new T02(c7121rd1, c6986r52, null);
                to.l0(Q2);
            }
            AbstractC6793qJ2.e(to, (InterfaceC0959Jf0) Q2, c7121rd1);
            if (true ^ c6986r52.isEmpty()) {
                j3 = (Float.floatToRawIntBits(OZ.b(j2) / 2) << 32) | (Float.floatToRawIntBits(OZ.a(j2)) & 4294967295L);
            } else {
                j3 = j2;
            }
            FillElement fillElement = d.a;
            InterfaceC0216Cb1 g = a.g(d.m(interfaceC0216Cb12, OZ.b(j3), OZ.a(j3)), c7121rd1);
            long j5 = z ? r02.a : r02.f;
            float f = AbstractC4218g12.a;
            AbstractC8216w03.a(to, a.b(g, j5, AbstractC6352oY1.a(5, to)));
            interfaceC0216Cb13 = interfaceC0216Cb12;
            j4 = j2;
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C8129vf1(this, c7121rd1, interfaceC0216Cb13, r02, z, j4, i);
        }
    }

    public final void b(C3967f12 c3967f12, InterfaceC0216Cb1 interfaceC0216Cb1, boolean z, R02 r02, InterfaceC0959Jf0 interfaceC0959Jf0, InterfaceC1063Kf0 interfaceC1063Kf0, float f, float f2, TO to, int i) {
        int i2;
        int i3;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        InterfaceC1063Kf0 interfaceC1063Kf02;
        float f3;
        float f4;
        InterfaceC0959Jf0 interfaceC0959Jf02;
        InterfaceC0959Jf0 interfaceC0959Jf03;
        long j;
        long j2;
        long j3;
        InterfaceC0959Jf0 interfaceC0959Jf04;
        InterfaceC0216Cb1 interfaceC0216Cb13;
        TO to2;
        InterfaceC1063Kf0 interfaceC1063Kf03;
        float f5;
        float f6;
        InterfaceC0216Cb1 interfaceC0216Cb14;
        InterfaceC0959Jf0 interfaceC0959Jf05;
        to.d0(49984771);
        if ((i & 6) == 0) {
            i2 = (to.i(c3967f12) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i4 = i2 | 48;
        if ((i & 384) == 0) {
            i4 |= to.h(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i4 |= to.g(r02) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i4 |= 8192;
        }
        int i5 = i4 | 14352384;
        if ((100663296 & i) == 0) {
            i5 |= to.g(this) ? 67108864 : 33554432;
        }
        if ((38347923 & i5) == 38347922 && to.F()) {
            to.V();
            interfaceC0216Cb14 = interfaceC0216Cb1;
            interfaceC0959Jf05 = interfaceC0959Jf0;
            interfaceC1063Kf03 = interfaceC1063Kf0;
            f5 = f;
            f6 = f2;
        } else {
            to.X();
            int i6 = i & 1;
            C0767Hj0 c0767Hj0 = OO.a;
            if (i6 == 0 || to.D()) {
                C9113zb1 c9113zb1 = C9113zb1.b;
                boolean z2 = ((i5 & 896) == 256) | ((((i5 & 7168) ^ 3072) > 2048 && to.g(r02)) || (i5 & 3072) == 2048);
                Object Q = to.Q();
                if (z2 || Q == c0767Hj0) {
                    Q = new C5023jF(r02, z, 1);
                    to.l0(Q);
                }
                InterfaceC0959Jf0 interfaceC0959Jf06 = (InterfaceC0959Jf0) Q;
                i3 = i5 & (-57345);
                interfaceC0216Cb12 = c9113zb1;
                interfaceC1063Kf02 = C7809uO.b0;
                f3 = AbstractC3466d12.d;
                f4 = AbstractC3466d12.e;
                interfaceC0959Jf02 = interfaceC0959Jf06;
            } else {
                to.V();
                i3 = i5 & (-57345);
                interfaceC0216Cb12 = interfaceC0216Cb1;
                interfaceC0959Jf02 = interfaceC0959Jf0;
                interfaceC1063Kf02 = interfaceC1063Kf0;
                f3 = f;
                f4 = f2;
            }
            to.s();
            long a2 = r02.a(z, false);
            InterfaceC0216Cb1 interfaceC0216Cb15 = interfaceC0216Cb12;
            long a3 = r02.a(z, true);
            if (z) {
                interfaceC0959Jf03 = interfaceC0959Jf02;
                j = r02.e;
            } else {
                interfaceC0959Jf03 = interfaceC0959Jf02;
                j = r02.j;
            }
            if (z) {
                j2 = a2;
                j3 = r02.c;
            } else {
                j2 = a2;
                j3 = r02.h;
            }
            long j4 = j3;
            InterfaceC0216Cb1 f7 = RX2.f(d.f(d.d(interfaceC0216Cb15, 1.0f), AbstractC3466d12.a), to.l(AbstractC3560dP.l) == HD0.O ? 180.0f : 0.0f);
            long j5 = j2;
            InterfaceC0959Jf0 interfaceC0959Jf07 = interfaceC0959Jf03;
            boolean i7 = ((i3 & 458752) == 131072) | to.i(c3967f12) | to.f(j5) | to.f(a3) | to.f(j) | to.f(j4) | ((3670016 & i3) == 1048576) | ((29360128 & i3) == 8388608) | to.g(interfaceC0959Jf07);
            Object Q2 = to.Q();
            if (i7 || Q2 == c0767Hj0) {
                interfaceC0959Jf04 = interfaceC0959Jf07;
                interfaceC0216Cb13 = interfaceC0216Cb15;
                to2 = to;
                U02 u02 = new U02(c3967f12, j5, a3, j, j4, f3, f4, interfaceC0959Jf04, interfaceC1063Kf02);
                to2.l0(u02);
                Q2 = u02;
            } else {
                interfaceC0216Cb13 = interfaceC0216Cb15;
                interfaceC0959Jf04 = interfaceC0959Jf07;
                to2 = to;
            }
            FY2.a(f7, (InterfaceC0543Ff0) Q2, to2, 0);
            interfaceC1063Kf03 = interfaceC1063Kf02;
            f5 = f3;
            f6 = f4;
            interfaceC0216Cb14 = interfaceC0216Cb13;
            interfaceC0959Jf05 = interfaceC0959Jf04;
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new V02(this, c3967f12, interfaceC0216Cb14, z, r02, interfaceC0959Jf05, interfaceC1063Kf03, f5, f6, i);
        }
    }
}
