package defpackage;

import java.util.Iterator;
import java.util.List;

/* renamed from: zB, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9007zB extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ LY1 P;
    public final /* synthetic */ C1569Pc Q;
    public final /* synthetic */ C6758qB R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ KY1 T;
    public final /* synthetic */ KY1 U;
    public final /* synthetic */ int V;
    public final /* synthetic */ C2918aq1 W;
    public final /* synthetic */ C2918aq1 X;
    public final /* synthetic */ C2663Zp1 Y;
    public final /* synthetic */ InterfaceC1367Nd1 Z;
    public final /* synthetic */ C2663Zp1 a0;
    public final /* synthetic */ C2663Zp1 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9007zB(int i, LY1 ly1, C1569Pc c1569Pc, C6758qB c6758qB, boolean z, KY1 ky1, KY1 ky12, int i2, C2918aq1 c2918aq1, C2918aq1 c2918aq12, C2663Zp1 c2663Zp1, InterfaceC1367Nd1 interfaceC1367Nd1, C2663Zp1 c2663Zp12, C2663Zp1 c2663Zp13) {
        super(1);
        this.O = i;
        this.P = ly1;
        this.Q = c1569Pc;
        this.R = c6758qB;
        this.S = z;
        this.T = ky1;
        this.U = ky12;
        this.V = i2;
        this.W = c2918aq1;
        this.X = c2918aq12;
        this.Y = c2663Zp1;
        this.Z = interfaceC1367Nd1;
        this.a0 = c2663Zp12;
        this.b0 = c2663Zp13;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        float f;
        int i;
        long j;
        long[] jArr;
        long[] jArr2;
        C6758qB c6758qB;
        long j2;
        long j3;
        ZK zk;
        int i2;
        int i3;
        List list;
        Object obj2;
        long j4;
        boolean z;
        InterfaceC2712a10 interfaceC2712a10 = (InterfaceC2712a10) obj;
        float d = C5716m02.d(interfaceC2712a10.d());
        int i4 = this.O;
        C1902Sh0 c1902Sh0 = new C1902Sh0(d, i4);
        float d2 = C5716m02.d(interfaceC2712a10.d());
        long j5 = AbstractC3500dA.b;
        OI0 L = UG.L(8, HO2.a(d2, d2), TK.m(new ZK(j5), new ZK(AbstractC3500dA.a), new ZK(j5)));
        float f2 = 0.03f * d2;
        InterfaceC2712a10.o0(interfaceC2712a10, L, 0L, 0L, AbstractC7583tU.a(f2, f2), 0.0f, null, 246);
        float f3 = c1902Sh0.b;
        long a = HO2.a(f3, f3);
        List m = TK.m(new ZK(AbstractC3500dA.c), new ZK(AbstractC3500dA.d));
        float f4 = d2 / 2;
        long a2 = HO2.a(f4, f4);
        float f5 = c1902Sh0.c;
        InterfaceC2712a10.u0(interfaceC2712a10, UG.T(m, a2, 0.75f * f5, 8), a, KZ2.a(f5, f5), 0.0f, null, 120);
        int i5 = 0;
        while (i5 < 26) {
            float f6 = (((((i5 * 37) % 26) + 0.5f) * f5) / 26.0f) + f3;
            interfaceC2712a10.w(AbstractC3500dA.e, HO2.a(f3, f6), HO2.a(f3 + f5, f6 + (0.004f * f5 * (((i5 * 13) % 5) - 2))), ((i5 % 3) * 0.6f) + 1.2f, (r24 & 16) != 0 ? 0 : 0, (r24 & 32) != 0 ? null : null, 1.0f, null, 3);
            i5++;
            f5 = f5;
            f3 = f3;
        }
        float f7 = f5;
        InterfaceC2712a10.b0(interfaceC2712a10, AbstractC3500dA.f, a, KZ2.a(f7, f7), 0.0f, new C2500Ya2(d2 * 0.004f, 0.0f, 0, 0, null, 30), 104);
        float f8 = 0.0035f * d2;
        int i6 = 0;
        while (true) {
            f = c1902Sh0.d;
            i = 4;
            j = 4096;
            if (i6 >= 4) {
                break;
            }
            double d3 = 4096L;
            double d4 = d3 * 101.5d;
            double d5 = d3 * 133.3d;
            double d6 = d3 * 135.0d;
            double d7 = d3 * 605.0d;
            long j6 = AbstractC3500dA.f;
            int i7 = i6;
            int i8 = i6;
            interfaceC2712a10.w(j6, AbstractC3352cZ2.f(i7, c1902Sh0, d6, d4), AbstractC3352cZ2.f(i7, c1902Sh0, d7, d4), f8, (r24 & 16) != 0 ? 0 : 0, (r24 & 32) != 0 ? null : null, 1.0f, null, 3);
            interfaceC2712a10.w(j6, AbstractC3352cZ2.f(i8, c1902Sh0, d6, d5), AbstractC3352cZ2.f(i8, c1902Sh0, d7, d5), f8, (r24 & 16) != 0 ? 0 : 0, (r24 & 32) != 0 ? null : null, 1.0f, null, 3);
            float f9 = ((float) (651264 / 10)) * f;
            double d8 = d3 * 15.9d;
            Iterator it = TK.m(Double.valueOf(d6 + d8), Double.valueOf(d7 - d8)).iterator();
            while (it.hasNext()) {
                long f10 = AbstractC3352cZ2.f(i8, c1902Sh0, ((Number) it.next()).doubleValue(), (d4 + d5) / 2);
                interfaceC2712a10.D(AbstractC3500dA.g, f9 * 0.72f, (r19 & 4) != 0 ? interfaceC2712a10.Y() : f10, 1.0f, (r19 & 16) != 0 ? C1770Ra0.a : null, null, 3);
                interfaceC2712a10.D(AbstractC3500dA.f, f9, (r19 & 4) != 0 ? interfaceC2712a10.Y() : f10, 1.0f, (r19 & 16) != 0 ? C1770Ra0.a : new C2500Ya2(f8, 0.0f, 0, 0, null, 30), null, 3);
            }
            i6 = i8 + 1;
        }
        int i9 = 0;
        while (true) {
            jArr = AbstractC2127Ul1.b;
            jArr2 = AbstractC2127Ul1.a;
            if (i9 >= i) {
                break;
            }
            double d9 = jArr2[i9];
            double d10 = jArr[i9];
            double d11 = 1515520.0d - d9;
            double d12 = 1515520.0d - d10;
            float f11 = f8;
            long a3 = c1902Sh0.a((long) ((d11 * 0.17d) + d9), (long) ((0.17d * d12) + d10));
            long a4 = c1902Sh0.a((long) ((d11 * 0.52d) + d9), (long) ((d12 * 0.52d) + d10));
            long j7 = AbstractC3500dA.f;
            interfaceC2712a10.w(j7, a3, a4, f11, (r24 & 16) != 0 ? 0 : 0, (r24 & 32) != 0 ? null : null, 1.0f, null, 3);
            long b = C7891ui1.b(C7891ui1.d(C7891ui1.h(a4, a3)), C7891ui1.h(a4, a3));
            long a5 = HO2.a(-C7891ui1.f(b), C7891ui1.e(b));
            float f12 = ((float) (14 * 4096)) * f;
            interfaceC2712a10.w(j7, a4, C7891ui1.i(C7891ui1.h(a4, C7891ui1.j(f12, b)), C7891ui1.j(0.6f, C7891ui1.j(f12, a5))), f11, (r24 & 16) != 0 ? 0 : 1, (r24 & 32) != 0 ? null : null, 1.0f, null, 3);
            interfaceC2712a10.w(j7, a4, C7891ui1.h(C7891ui1.h(a4, C7891ui1.j(f12, b)), C7891ui1.j(0.6f, C7891ui1.j(f12, a5))), f11, (r24 & 16) != 0 ? 0 : 1, (r24 & 32) != 0 ? null : null, 1.0f, null, 3);
            interfaceC2712a10.D(j7, ((float) (10 * 4096)) * f, (r19 & 4) != 0 ? interfaceC2712a10.Y() : a3, 1.0f, (r19 & 16) != 0 ? C1770Ra0.a : new C2500Ya2(f11, 0.0f, 0, 0, null, 30), null, 3);
            i9++;
            i = 4;
            f8 = f11;
            j = 4096;
        }
        float f13 = f8;
        long j8 = j;
        long a6 = c1902Sh0.a(1515520L, 1515520L);
        long j9 = AbstractC3500dA.f;
        interfaceC2712a10.D(j9, ((float) (85 * j8)) * f, (r19 & 4) != 0 ? interfaceC2712a10.Y() : a6, 1.0f, (r19 & 16) != 0 ? C1770Ra0.a : new C2500Ya2(f13, 0.0f, 0, 0, null, 30), null, 3);
        interfaceC2712a10.D(j9, ((float) (80 * j8)) * f, (r19 & 4) != 0 ? interfaceC2712a10.Y() : a6, 1.0f, (r19 & 16) != 0 ? C1770Ra0.a : new C2500Ya2(f13 * 0.6f, 0.0f, 0, 0, null, 30), null, 3);
        int i10 = 0;
        for (int i11 = 8; i10 < i11; i11 = 8) {
            double d13 = (i10 * 3.141592653589793d) / 4;
            double d14 = ((float) (78 * j8)) * f;
            interfaceC2712a10.w(ZK.b(0.55f, AbstractC3500dA.g), a6, C7891ui1.i(a6, HO2.a((float) (Math.cos(d13) * d14), (float) (Math.sin(d13) * d14))), f13 * 0.8f, (r24 & 16) != 0 ? 0 : 0, (r24 & 32) != 0 ? null : null, 1.0f, null, 3);
            i10++;
        }
        interfaceC2712a10.D(AbstractC3500dA.g, ((float) (16 * j8)) * f, (r19 & 4) != 0 ? interfaceC2712a10.Y() : a6, 1.0f, (r19 & 16) != 0 ? C1770Ra0.a : new C2500Ya2(f13 * 1.4f, 0.0f, 0, 0, null, 30), null, 3);
        for (int i12 = 0; i12 < 4; i12++) {
            long a7 = c1902Sh0.a(jArr2[i12], jArr[i12]);
            float f14 = ((float) 91136) * f;
            interfaceC2712a10.D(AbstractC3500dA.i, f14 * 1.12f, (r19 & 4) != 0 ? interfaceC2712a10.Y() : a7, 1.0f, (r19 & 16) != 0 ? C1770Ra0.a : null, null, 3);
            InterfaceC2712a10.U(interfaceC2712a10, UG.T(TK.m(new ZK(ZK.b), new ZK(AbstractC3500dA.h)), a7, f14, 8), f14, a7, 120);
        }
        ZK zk2 = null;
        long j10 = 84582;
        LY1 ly1 = this.P;
        if (ly1 != null) {
            List list2 = ly1.d;
            if (list2.size() >= 2) {
                C2918aq1 c2918aq1 = this.W;
                long h = c2918aq1.h();
                long j11 = ly1.a;
                if (h == j11 || j11 != this.X.h()) {
                    float floatValue = c2918aq1.h() == j11 ? ((Number) this.Q.d()).floatValue() : 0.0f;
                    int size = list2.size();
                    int i13 = size - 1;
                    int l = BU2.l((int) floatValue, 0, i13);
                    int min = Math.min(l + 1, i13);
                    float f15 = floatValue - l;
                    int[] iArr = (int[]) list2.get(l);
                    int[] iArr2 = (int[]) list2.get(min);
                    List list3 = ly1.e;
                    int intValue = ((Number) list3.get(l)).intValue();
                    float f16 = ((float) 65126) * f;
                    int i14 = 0;
                    while (i14 < 20) {
                        int i15 = i14 * 2;
                        float f17 = ((iArr2[i15] - r4) * f15) + iArr[i15];
                        int i16 = iArr[i15 + 1];
                        long a8 = c1902Sh0.a(f17, ((iArr2[r3] - i16) * f15) + i16);
                        int i17 = 1 << i14;
                        if ((intValue & i17) != 0) {
                            if (i14 == 19) {
                                AbstractC3352cZ2.e(interfaceC2712a10, a8, ((float) j10) * f, zk2);
                                i2 = i14;
                            } else {
                                i2 = i14;
                                AbstractC3352cZ2.d(interfaceC2712a10, a8, f16, i14, 1.0f);
                            }
                            i3 = size;
                            list = list3;
                        } else {
                            i2 = i14;
                            if ((((Number) list3.get(0)).intValue() & i17) != 0) {
                                C8954yy0 it2 = BU2.v(0, size).iterator();
                                while (true) {
                                    if (!it2.P) {
                                        obj2 = null;
                                        break;
                                    }
                                    obj2 = it2.next();
                                    if ((((Number) list3.get(((Number) obj2).intValue())).intValue() & i17) == 0) {
                                        break;
                                    }
                                }
                                if (((Integer) obj2) != null) {
                                    float intValue2 = floatValue - r5.intValue();
                                    if (0.0f > intValue2 || intValue2 > 10.0f) {
                                        i3 = size;
                                        list = list3;
                                    } else {
                                        float max = Math.max(0.0f, 1.0f - (intValue2 / 10.0f));
                                        float f18 = i2 == 19 ? ((float) j10) * f : f16;
                                        if (i2 == 19) {
                                            AbstractC3352cZ2.e(interfaceC2712a10, a8, f18 * max, null);
                                            j4 = a8;
                                            z = false;
                                        } else {
                                            j4 = a8;
                                            z = false;
                                            AbstractC3352cZ2.d(interfaceC2712a10, a8, f18, i2, max);
                                        }
                                        i3 = size;
                                        list = list3;
                                        interfaceC2712a10.D(ZK.b(max * 0.5f, ZK.d), ((intValue2 / 8.0f) + 1.0f) * ((float) 91136) * f, (r19 & 4) != 0 ? interfaceC2712a10.Y() : j4, 1.0f, (r19 & 16) != 0 ? C1770Ra0.a : new C2500Ya2(3.0f, 0.0f, 0, 0, null, 30), null, 3);
                                    }
                                } else {
                                    i3 = size;
                                    list = list3;
                                }
                            } else {
                                i3 = size;
                                list = list3;
                            }
                        }
                        i14 = i2 + 1;
                        list3 = list;
                        size = i3;
                        zk2 = null;
                        j10 = 84582;
                    }
                    return C0589Fq2.a;
                }
            }
        }
        int i18 = 0;
        float f19 = ((float) 65126) * f;
        while (true) {
            c6758qB = this.R;
            if (i18 >= 19) {
                break;
            }
            if (c6758qB.c[i18]) {
                AbstractC3352cZ2.d(interfaceC2712a10, c1902Sh0.a(c6758qB.a[i18], c6758qB.b[i18]), f19, i18, 1.0f);
            }
            i18++;
        }
        if (this.S) {
            List list4 = C3504dB.a;
            C2663Zp1 c2663Zp1 = this.Y;
            boolean c = C3504dB.c(c6758qB, i4, c2663Zp1.h());
            long h2 = ((c2663Zp1.h() * 1794867) / 1000) + 618086;
            C1727Qp1 c1727Qp1 = i4 == 1 ? new C1727Qp1(Long.valueOf(3031040 - h2), 2550170L) : new C1727Qp1(Long.valueOf(h2), 480870L);
            long a9 = c1902Sh0.a(((Number) c1727Qp1.N).longValue(), ((Number) c1727Qp1.O).longValue());
            KY1 ky1 = this.T;
            if (ky1 != null) {
                j2 = a9;
                AbstractC3352cZ2.c(interfaceC2712a10, c1902Sh0, this.O, ky1, AbstractC3500dA.s, 0.75f, true);
            } else {
                j2 = a9;
            }
            if (((Boolean) this.Z.getValue()).booleanValue()) {
                C2663Zp1 c2663Zp12 = this.a0;
                if (c2663Zp12.h() > 0) {
                    KY1 ky12 = new KY1(c2663Zp1.h(), this.b0.h(), c2663Zp12.h());
                    float h3 = c2663Zp12.h() / 1000.0f;
                    AbstractC3352cZ2.c(interfaceC2712a10, c1902Sh0, this.O, ky12, AbstractC5216k03.a((0.7f * h3) + 0.3f, 0.9f - (h3 * 0.6f), 0.25f, 0.95f, C6048nL.c), c2663Zp12.h() / 1000.0f, false);
                }
            }
            float f20 = ((float) 84582) * f;
            if (c) {
                zk = new ZK(AbstractC3500dA.u);
                j3 = j2;
            } else {
                j3 = j2;
                zk = null;
            }
            AbstractC3352cZ2.e(interfaceC2712a10, j3, f20, zk);
        } else {
            KY1 ky13 = this.U;
            if (ky13 != null) {
                AbstractC3352cZ2.c(interfaceC2712a10, c1902Sh0, this.V, ky13, AbstractC3500dA.t, 0.6f, true);
                long j12 = ((ky13.a * 1794867) / 1000) + 618086;
                C1727Qp1 c1727Qp12 = this.V == 1 ? new C1727Qp1(Long.valueOf(3031040 - j12), 2550170L) : new C1727Qp1(Long.valueOf(j12), 480870L);
                AbstractC3352cZ2.e(interfaceC2712a10, c1902Sh0.a(((Number) c1727Qp12.N).longValue(), ((Number) c1727Qp12.O).longValue()), ((float) 84582) * f, null);
            }
        }
        return C0589Fq2.a;
    }
}
