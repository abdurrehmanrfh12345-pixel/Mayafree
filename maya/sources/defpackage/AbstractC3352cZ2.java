package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import java.util.List;

/* renamed from: cZ2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC3352cZ2 {
    public static final void a(C6758qB c6758qB, int i, LY1 ly1, boolean z, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0216Cb1 interfaceC0216Cb1, KY1 ky1, int i2, KY1 ky12, String str, InterfaceC0543Ff0 interfaceC0543Ff02, TO to, int i3, int i4, int i5) {
        Integer num;
        C9113zb1 c9113zb1;
        to.d0(2095045436);
        C9113zb1 c9113zb12 = C9113zb1.b;
        KY1 ky13 = (i5 & 64) != 0 ? null : ky1;
        int i6 = (i5 & 128) != 0 ? 1 - i : i2;
        KY1 ky14 = (i5 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? null : ky12;
        InterfaceC0543Ff0 interfaceC0543Ff03 = (i5 & 1024) != 0 ? C2908ao.i0 : interfaceC0543Ff02;
        InterfaceC0259Cm0 interfaceC0259Cm0 = (InterfaceC0259Cm0) to.l(AbstractC3560dP.j);
        to.b0(537397109);
        Object Q = to.Q();
        Object obj = OO.a;
        if (Q == obj) {
            Q = AbstractC5717m03.i(500);
            to.l0(Q);
        }
        C2663Zp1 c2663Zp1 = (C2663Zp1) Q;
        Object k = AbstractC2628Zg2.k(537398899, to, false);
        if (k == obj) {
            k = AbstractC5717m03.i(0);
            to.l0(k);
        }
        C2663Zp1 c2663Zp12 = (C2663Zp1) k;
        Object k2 = AbstractC2628Zg2.k(537400627, to, false);
        if (k2 == obj) {
            k2 = AbstractC5717m03.i(0);
            to.l0(k2);
        }
        C2663Zp1 c2663Zp13 = (C2663Zp1) k2;
        Object k3 = AbstractC2628Zg2.k(537402292, to, false);
        if (k3 == obj) {
            k3 = AbstractC6217o03.g(Boolean.FALSE, C7562tO2.d0);
            to.l0(k3);
        }
        InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) k3;
        Object k4 = AbstractC2628Zg2.k(537404013, to, false);
        if (k4 == obj) {
            k4 = AbstractC6209nz0.a(0.0f);
            to.l0(k4);
        }
        C1569Pc c1569Pc = (C1569Pc) k4;
        Object k5 = AbstractC2628Zg2.k(537405590, to, false);
        if (k5 == obj) {
            k5 = AbstractC5967n03.i(-1L);
            to.l0(k5);
        }
        C2918aq1 c2918aq1 = (C2918aq1) k5;
        Object k6 = AbstractC2628Zg2.k(537411042, to, false);
        if (k6 == obj) {
            k6 = AbstractC5967n03.i(ly1 != null ? ly1.a : -1L);
            to.l0(k6);
        }
        C2918aq1 c2918aq12 = (C2918aq1) k6;
        to.r(false);
        InterfaceC1367Nd1 m = AbstractC6217o03.m(interfaceC0543Ff0, to);
        InterfaceC1367Nd1 m2 = AbstractC6217o03.m(c6758qB, to);
        boolean z2 = true;
        InterfaceC1367Nd1 m3 = AbstractC6217o03.m(Boolean.valueOf(z && c2918aq1.h() < 0), to);
        AbstractC6793qJ2.e(to, new C7257sB((Context) to.l(AndroidCompositionLocals_androidKt.b), null), C0589Fq2.a);
        AbstractC6793qJ2.e(to, new C8007vB(ly1, interfaceC0543Ff03, c1569Pc, c2918aq12, c2918aq1, interfaceC0259Cm0, null), ly1 != null ? Long.valueOf(ly1.a) : null);
        AbstractC6793qJ2.f(c6758qB, Boolean.valueOf(z), new C8257wB(z, c6758qB, i, c2663Zp1, null), to);
        InterfaceC0216Cb1 e = a.e(d.d(c9113zb12, 1.0f), 1.0f);
        to.b0(537481142);
        boolean z3 = (((i3 & 1879048192) ^ 805306368) > 536870912 && to.g(str)) || (i3 & 805306368) == 536870912;
        Object Q2 = to.Q();
        if (z3 || Q2 == obj) {
            Q2 = new J8(str, 5);
            to.l0(Q2);
        }
        to.r(false);
        InterfaceC0216Cb1 b = AbstractC6832qT1.b(e, false, (InterfaceC0543Ff0) Q2);
        Integer valueOf = Integer.valueOf(i);
        to.b0(537485646);
        boolean g = to.g(m3);
        if ((((i3 & 112) ^ 48) <= 32 || !to.e(i)) && (i3 & 48) != 32) {
            z2 = false;
        }
        boolean g2 = g | z2 | to.g(m2) | to.g(m);
        Object Q3 = to.Q();
        if (g2 || Q3 == obj) {
            num = valueOf;
            c9113zb1 = c9113zb12;
            Object c8757yB = new C8757yB(i, m3, c2663Zp1, interfaceC1367Nd1, c2663Zp12, c2663Zp13, m2, m, null);
            to.l0(c8757yB);
            Q3 = c8757yB;
        } else {
            num = valueOf;
            c9113zb1 = c9113zb12;
        }
        to.r(false);
        FY2.a(AbstractC8372wd2.a(b, num, (InterfaceC0959Jf0) Q3), new C9007zB(i, ly1, c1569Pc, c6758qB, z, ky14, ky13, i6, c2918aq1, c2918aq12, c2663Zp1, interfaceC1367Nd1, c2663Zp13, c2663Zp12), to, 0);
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new AB(c6758qB, i, ly1, z, interfaceC0543Ff0, c9113zb1, ky13, i6, ky14, str, interfaceC0543Ff03, i3, i4, i5);
        }
    }

    public static final C7581tT1 b(UD0 ud0, boolean z) {
        AbstractC0112Bb1 abstractC0112Bb1 = (AbstractC0112Bb1) ud0.j0.f;
        InterfaceC8341wW interfaceC8341wW = null;
        if ((abstractC0112Bb1.Q & 8) != 0) {
            loop0: while (true) {
                if (abstractC0112Bb1 == null) {
                    break;
                }
                if ((abstractC0112Bb1.P & 8) != 0) {
                    AbstractC0112Bb1 abstractC0112Bb12 = abstractC0112Bb1;
                    C2199Vd1 c2199Vd1 = null;
                    while (abstractC0112Bb12 != null) {
                        if (abstractC0112Bb12 instanceof InterfaceC7081rT1) {
                            interfaceC8341wW = abstractC0112Bb12;
                            break loop0;
                        }
                        if ((abstractC0112Bb12.P & 8) != 0 && (abstractC0112Bb12 instanceof AbstractC9091zW)) {
                            int i = 0;
                            for (AbstractC0112Bb1 abstractC0112Bb13 = ((AbstractC9091zW) abstractC0112Bb12).b0; abstractC0112Bb13 != null; abstractC0112Bb13 = abstractC0112Bb13.S) {
                                if ((abstractC0112Bb13.P & 8) != 0) {
                                    i++;
                                    if (i == 1) {
                                        abstractC0112Bb12 = abstractC0112Bb13;
                                    } else {
                                        if (c2199Vd1 == null) {
                                            c2199Vd1 = new C2199Vd1(new AbstractC0112Bb1[16]);
                                        }
                                        if (abstractC0112Bb12 != null) {
                                            c2199Vd1.c(abstractC0112Bb12);
                                            abstractC0112Bb12 = null;
                                        }
                                        c2199Vd1.c(abstractC0112Bb13);
                                    }
                                }
                            }
                            if (i == 1) {
                            }
                        }
                        abstractC0112Bb12 = AbstractC4793iJ2.b(c2199Vd1);
                    }
                }
                if ((abstractC0112Bb1.Q & 8) == 0) {
                    break;
                }
                abstractC0112Bb1 = abstractC0112Bb1.S;
            }
        }
        return new C7581tT1(((AbstractC0112Bb1) ((InterfaceC7081rT1) interfaceC8341wW)).N, z, ud0, ud0.o());
    }

    public static final void c(InterfaceC2712a10 interfaceC2712a10, C1902Sh0 c1902Sh0, int i, KY1 ky1, long j, float f, boolean z) {
        long j2 = ((ky1.a * 1794867) / 1000) + 618086;
        C1727Qp1 c1727Qp1 = i == 1 ? new C1727Qp1(Long.valueOf(3031040 - j2), 2550170L) : new C1727Qp1(Long.valueOf(j2), 480870L);
        long longValue = ((Number) c1727Qp1.N).longValue();
        long longValue2 = ((Number) c1727Qp1.O).longValue();
        List list = C3504dB.a;
        long j3 = (1000 * 18432) / 1000;
        int i2 = ky1.b;
        long c = (RY2.c(i2) * j3) / 16384;
        long c2 = (RY2.c(i2 + 9000) * j3) / 16384;
        C1727Qp1 c1727Qp12 = i == 1 ? new C1727Qp1(Long.valueOf(-c), Long.valueOf(-c2)) : new C1727Qp1(Long.valueOf(c), Long.valueOf(c2));
        double longValue3 = ((Number) c1727Qp12.N).longValue();
        double longValue4 = ((Number) c1727Qp12.O).longValue();
        double d = BU2.d(Math.hypot(longValue3, longValue4), 1.0d);
        double k = ((BU2.k(f, 0.0f, 1.0f) * 380) + 120) * 4096.0d;
        long a = c1902Sh0.a(longValue, longValue2);
        long a2 = c1902Sh0.a(((long) ((longValue3 / d) * k)) + longValue, ((long) ((longValue4 / d) * k)) + longValue2);
        interfaceC2712a10.w(j, a, a2, C5716m02.d(interfaceC2712a10.d()) * 0.007f, (r24 & 16) != 0 ? 0 : 1, (r24 & 32) != 0 ? null : z ? C7562tO2.n(new float[]{18.0f, 12.0f}) : null, 1.0f, null, 3);
        interfaceC2712a10.D(j, C5716m02.d(interfaceC2712a10.d()) * 0.009f, (r19 & 4) != 0 ? interfaceC2712a10.Y() : a2, 1.0f, (r19 & 16) != 0 ? C1770Ra0.a : null, null, 3);
    }

    public static final void d(InterfaceC2712a10 interfaceC2712a10, long j, float f, int i, float f2) {
        float f3 = f * f2;
        if (f3 <= 0.5f) {
            return;
        }
        interfaceC2712a10.D(AbstractC3500dA.r, f3, (r19 & 4) != 0 ? interfaceC2712a10.Y() : C7891ui1.i(j, HO2.a(0.12f * f3, 0.16f * f3)), 1.0f, (r19 & 16) != 0 ? C1770Ra0.a : null, null, 3);
        char c = i < 9 ? (char) 0 : i < 18 ? (char) 1 : (char) 2;
        C1727Qp1 c1727Qp1 = c != 0 ? c != 1 ? new C1727Qp1(new ZK(AbstractC3500dA.n), new ZK(AbstractC3500dA.o)) : new C1727Qp1(new ZK(AbstractC3500dA.l), new ZK(AbstractC3500dA.m)) : new C1727Qp1(new ZK(AbstractC3500dA.j), new ZK(AbstractC3500dA.k));
        long j2 = ((ZK) c1727Qp1.N).a;
        long j3 = ((ZK) c1727Qp1.O).a;
        List m = TK.m(new ZK(ZK.b(1.0f, j2)), new ZK(j2));
        float f4 = 0.3f * f3;
        InterfaceC2712a10.U(interfaceC2712a10, UG.T(m, C7891ui1.h(j, HO2.a(f4, f4)), 1.4f * f3, 8), f3, j, 120);
        interfaceC2712a10.D(j3, f3 * 0.72f, (r19 & 4) != 0 ? interfaceC2712a10.Y() : j, 1.0f, (r19 & 16) != 0 ? C1770Ra0.a : new C2500Ya2(f3 * 0.1f, 0.0f, 0, 0, null, 30), null, 3);
        interfaceC2712a10.D(ZK.b(0.6f, j3), f3 * 0.4f, (r19 & 4) != 0 ? interfaceC2712a10.Y() : j, 1.0f, (r19 & 16) != 0 ? C1770Ra0.a : new C2500Ya2(f3 * 0.07f, 0.0f, 0, 0, null, 30), null, 3);
    }

    public static final void e(InterfaceC2712a10 interfaceC2712a10, long j, float f, ZK zk) {
        interfaceC2712a10.D(AbstractC3500dA.r, f, (r19 & 4) != 0 ? interfaceC2712a10.Y() : C7891ui1.i(j, HO2.a(0.1f * f, 0.14f * f)), 1.0f, (r19 & 16) != 0 ? C1770Ra0.a : null, null, 3);
        interfaceC2712a10.D(zk != null ? zk.a : AbstractC3500dA.p, f, (r19 & 4) != 0 ? interfaceC2712a10.Y() : j, 1.0f, (r19 & 16) != 0 ? C1770Ra0.a : null, null, 3);
        long j2 = AbstractC3500dA.q;
        interfaceC2712a10.D(j2, f * 0.82f, (r19 & 4) != 0 ? interfaceC2712a10.Y() : j, 1.0f, (r19 & 16) != 0 ? C1770Ra0.a : new C2500Ya2(f * 0.08f, 0.0f, 0, 0, null, 30), null, 3);
        float f2 = f * 0.06f;
        interfaceC2712a10.D(j2, f * 0.45f, (r19 & 4) != 0 ? interfaceC2712a10.Y() : j, 1.0f, (r19 & 16) != 0 ? C1770Ra0.a : new C2500Ya2(f2, 0.0f, 0, 0, null, 30), null, 3);
        for (int i = 0; i < 4; i++) {
            double d = ((i * 3.141592653589793d) / 2) + 0.7853981633974483d;
            long j3 = AbstractC3500dA.q;
            double d2 = f;
            double d3 = 0.45f;
            long i2 = C7891ui1.i(j, HO2.a((float) (Math.cos(d) * d2 * d3), (float) (d3 * Math.sin(d) * d2)));
            double d4 = 0.78f;
            interfaceC2712a10.w(j3, i2, C7891ui1.i(j, HO2.a((float) (Math.cos(d) * d2 * d4), (float) (Math.sin(d) * d2 * d4))), f2, (r24 & 16) != 0 ? 0 : 0, (r24 & 32) != 0 ? null : null, 1.0f, null, 3);
        }
    }

    public static final long f(int i, C1902Sh0 c1902Sh0, double d, double d2) {
        return i != 0 ? i != 1 ? i != 2 ? c1902Sh0.b(d2, d) : c1902Sh0.b(d, 3031040 - d2) : c1902Sh0.b(3031040 - d2, d) : c1902Sh0.b(d, d2);
    }

    public static final InterfaceC7081rT1 g(UD0 ud0) {
        AbstractC0112Bb1 abstractC0112Bb1 = (AbstractC0112Bb1) ud0.j0.f;
        Object obj = null;
        if ((abstractC0112Bb1.Q & 8) != 0) {
            loop0: while (true) {
                if (abstractC0112Bb1 == null) {
                    break;
                }
                if ((abstractC0112Bb1.P & 8) != 0) {
                    AbstractC0112Bb1 abstractC0112Bb12 = abstractC0112Bb1;
                    C2199Vd1 c2199Vd1 = null;
                    while (abstractC0112Bb12 != null) {
                        if (abstractC0112Bb12 instanceof InterfaceC7081rT1) {
                            if (((InterfaceC7081rT1) abstractC0112Bb12).q0()) {
                                obj = abstractC0112Bb12;
                                break loop0;
                            }
                        } else if ((abstractC0112Bb12.P & 8) != 0 && (abstractC0112Bb12 instanceof AbstractC9091zW)) {
                            int i = 0;
                            for (AbstractC0112Bb1 abstractC0112Bb13 = ((AbstractC9091zW) abstractC0112Bb12).b0; abstractC0112Bb13 != null; abstractC0112Bb13 = abstractC0112Bb13.S) {
                                if ((abstractC0112Bb13.P & 8) != 0) {
                                    i++;
                                    if (i == 1) {
                                        abstractC0112Bb12 = abstractC0112Bb13;
                                    } else {
                                        if (c2199Vd1 == null) {
                                            c2199Vd1 = new C2199Vd1(new AbstractC0112Bb1[16]);
                                        }
                                        if (abstractC0112Bb12 != null) {
                                            c2199Vd1.c(abstractC0112Bb12);
                                            abstractC0112Bb12 = null;
                                        }
                                        c2199Vd1.c(abstractC0112Bb13);
                                    }
                                }
                            }
                            if (i == 1) {
                            }
                        }
                        abstractC0112Bb12 = AbstractC4793iJ2.b(c2199Vd1);
                    }
                }
                if ((abstractC0112Bb1.Q & 8) == 0) {
                    break;
                }
                abstractC0112Bb1 = abstractC0112Bb1.S;
            }
        }
        return (InterfaceC7081rT1) obj;
    }

    public static final InterfaceC0216Cb1 h(InterfaceC0216Cb1 interfaceC0216Cb1, YE0 ye0, C0123Be0 c0123Be0, boolean z, HD0 hd0, EnumC2135Un1 enumC2135Un1, boolean z2, TO to, int i) {
        if (!z2) {
            to.b0(-1890658823);
            to.r(false);
            return interfaceC0216Cb1;
        }
        to.b0(-1890632411);
        boolean z3 = true;
        boolean z4 = ((((i & 112) ^ 48) > 32 && to.g(ye0)) || (i & 48) == 32) | ((((i & 896) ^ 384) > 256 && to.g(c0123Be0)) || (i & 384) == 256) | ((((i & 7168) ^ 3072) > 2048 && to.h(z)) || (i & 3072) == 2048) | ((((57344 & i) ^ 24576) > 16384 && to.g(hd0)) || (i & 24576) == 16384);
        if ((((458752 & i) ^ 196608) <= 131072 || !to.g(enumC2135Un1)) && (i & 196608) != 131072) {
            z3 = false;
        }
        boolean z5 = z4 | z3;
        Object Q = to.Q();
        if (z5 || Q == OO.a) {
            Q = new XE0(ye0, c0123Be0, z, hd0, enumC2135Un1);
            to.l0(Q);
        }
        InterfaceC0216Cb1 k = interfaceC0216Cb1.k((XE0) Q);
        to.r(false);
        return k;
    }
}
