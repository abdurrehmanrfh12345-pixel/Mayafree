package defpackage;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class JN1 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ long O;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ J92 R;
    public final /* synthetic */ J92 S;
    public final /* synthetic */ J92 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JN1(long j, boolean z, boolean z2, C2945ax0 c2945ax0, C2945ax0 c2945ax02, C2945ax0 c2945ax03) {
        super(1);
        this.O = j;
        this.P = z;
        this.Q = z2;
        this.R = c2945ax0;
        this.S = c2945ax02;
        this.T = c2945ax03;
    }

    public static final void c(InterfaceC2712a10 interfaceC2712a10, long j, float f, long j2, float f2, float f3, float f4, float f5) {
        interfaceC2712a10.w(j, HO2.a(f2, f3), HO2.a((f * f4) + f2, f3), 6.0f, (r24 & 16) != 0 ? 0 : 0, (r24 & 32) != 0 ? null : null, 1.0f, null, 3);
        interfaceC2712a10.w(j, HO2.a(f2, f3), HO2.a(f2, (f * f5) + f3), 6.0f, (r24 & 16) != 0 ? 0 : 0, (r24 & 32) != 0 ? null : null, 1.0f, null, 3);
        long b = ZK.b(0.35f, j2);
        float f6 = f4 * 14.0f;
        float f7 = f2 + f6;
        float f8 = 14.0f * f5;
        float f9 = f3 + f8;
        float f10 = f * 0.6f;
        interfaceC2712a10.w(b, HO2.a(f7, f9), HO2.a((f10 * f4) + f2 + f6, f9), 2.5f, (r24 & 16) != 0 ? 0 : 0, (r24 & 32) != 0 ? null : null, 1.0f, null, 3);
        interfaceC2712a10.w(b, HO2.a(f7, f9), HO2.a(f7, (f10 * f5) + f3 + f8), 2.5f, (r24 & 16) != 0 ? 0 : 0, (r24 & 32) != 0 ? null : null, 1.0f, null, 3);
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        float f;
        long j;
        C4526hF2 c4526hF2;
        long j2;
        C4526hF2 c4526hF22;
        C2945ax0 c2945ax0;
        long j3;
        C4526hF2 c4526hF23;
        long j4;
        C4526hF2 c4526hF24;
        InterfaceC2712a10 interfaceC2712a10 = (InterfaceC2712a10) obj;
        float d = C5716m02.d(interfaceC2712a10.d());
        float b = C5716m02.b(interfaceC2712a10.d());
        float f2 = d / 2.0f;
        float f3 = b / 2.0f;
        long j5 = ZK.g;
        InterfaceC2712a10.u0(interfaceC2712a10, UG.T(TK.m(new ZK(j5), new ZK(j5), new ZK(AbstractC5216k03.b(1711276032))), HO2.a(f2, f3), Math.max(d, b) * 0.75f, 8), 0L, 0L, 0.0f, null, 126);
        long j6 = this.O;
        long b2 = ZK.b(0.07f, j6);
        float f4 = d / 8.0f;
        float f5 = f4;
        while (true) {
            f = 0.0f;
            if (f5 >= d) {
                break;
            }
            interfaceC2712a10.w(b2, HO2.a(f5, 0.0f), HO2.a(f5, b), 1.0f, (r24 & 16) != 0 ? 0 : 0, (r24 & 32) != 0 ? null : null, 1.0f, null, 3);
            f5 += f4;
            j6 = j6;
            f3 = f3;
            f2 = f2;
        }
        long j7 = j6;
        float f6 = f3;
        float f7 = f2;
        float f8 = f4;
        while (f8 < b) {
            interfaceC2712a10.w(b2, HO2.a(f, f8), HO2.a(d, f8), 1.0f, (r24 & 16) != 0 ? 0 : 0, (r24 & 32) != 0 ? null : null, 1.0f, null, 3);
            f8 += f4;
            f = 0.0f;
        }
        float f9 = b;
        interfaceC2712a10.w(ZK.b(0.16f, j7), HO2.a(f7, 0.0f), HO2.a(f7, b), 1.0f, (r24 & 16) != 0 ? 0 : 0, (r24 & 32) != 0 ? null : null, 1.0f, null, 3);
        float f10 = f6;
        interfaceC2712a10.w(ZK.b(0.16f, j7), HO2.a(0.0f, f10), HO2.a(d, f10), 1.0f, (r24 & 16) != 0 ? 0 : 0, (r24 & 32) != 0 ? null : null, 1.0f, null, 3);
        float f11 = d * 0.075f;
        float f12 = d * 0.11f;
        boolean z = this.P;
        J92 j92 = this.R;
        long b3 = ZK.b(z ? ((Number) ((C2945ax0) j92).Q.getValue()).floatValue() : 0.4f, j7);
        c(interfaceC2712a10, b3, f12, this.O, f11, f11, 1.0f, 1.0f);
        float f13 = d - f11;
        c(interfaceC2712a10, b3, f12, this.O, f13, f11, -1.0f, 1.0f);
        float f14 = f9 - f11;
        c(interfaceC2712a10, b3, f12, this.O, f11, f14, 1.0f, -1.0f);
        c(interfaceC2712a10, b3, f12, this.O, f13, f14, -1.0f, -1.0f);
        float f15 = d * 0.3f;
        float f16 = d * 0.24f;
        C0630Gb n = C7562tO2.n(new float[]{34.0f, 22.0f});
        C2945ax0 c2945ax02 = (C2945ax0) this.S;
        float floatValue = ((Number) c2945ax02.Q.getValue()).floatValue();
        float f17 = f7;
        long a = HO2.a(f17, f10);
        C4526hF2 F = interfaceC2712a10.F();
        long C = F.C();
        F.t().o();
        try {
            ((CP) F.O).A(floatValue, a);
            long j8 = j7;
            float f18 = f11;
            c4526hF2 = F;
            try {
                interfaceC2712a10.D(ZK.b(0.55f, j7), f15, (r19 & 4) != 0 ? interfaceC2712a10.Y() : HO2.a(f17, f10), 1.0f, (r19 & 16) != 0 ? C1770Ra0.a : new C2500Ya2(3.0f, 0.0f, 0, 0, n, 14), null, 3);
                AbstractC5894mj.r(c4526hF2, C);
                float f19 = (-((Number) c2945ax02.Q.getValue()).floatValue()) * 1.4f;
                long a2 = HO2.a(f17, f10);
                C4526hF2 F2 = interfaceC2712a10.F();
                long C2 = F2.C();
                F2.t().o();
                try {
                    ((CP) F2.O).A(f19, a2);
                    int i = 0;
                    while (i < 4) {
                        long j9 = j8;
                        try {
                            float f20 = 2 * f16;
                            int i2 = i;
                            j4 = C2;
                            float f21 = f17;
                            float f22 = f18;
                            c4526hF24 = F2;
                            float f23 = f9;
                            float f24 = f10;
                            float f25 = d;
                            try {
                                interfaceC2712a10.h0(ZK.b(0.8f, j9), (i * 90.0f) + 12.0f, 46.0f, HO2.a(f17 - f16, f10 - f16), KZ2.a(f20, f20), 1.0f, new C2500Ya2(5.0f, 0.0f, 0, 0, null, 30), null, 3);
                                i = i2 + 1;
                                F2 = c4526hF24;
                                f9 = f23;
                                d = f25;
                                j8 = j9;
                                C2 = j4;
                                f17 = f21;
                                f18 = f22;
                                f10 = f24;
                            } catch (Throwable th) {
                                th = th;
                                c4526hF22 = c4526hF24;
                                j2 = j4;
                                AbstractC5894mj.r(c4526hF22, j2);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            j4 = C2;
                            c4526hF24 = F2;
                        }
                    }
                    float f26 = f9;
                    float f27 = f17;
                    float f28 = f10;
                    float f29 = d;
                    float f30 = f18;
                    long j10 = j8;
                    C4526hF2 c4526hF25 = F2;
                    c4526hF25.t().k();
                    c4526hF25.U(C2);
                    Iterator it = TK.m(Float.valueOf(0.0f), Float.valueOf(90.0f), Float.valueOf(180.0f), Float.valueOf(270.0f)).iterator();
                    while (it.hasNext()) {
                        float floatValue2 = ((Number) it.next()).floatValue();
                        float f31 = f27;
                        float f32 = f28;
                        long a3 = HO2.a(f31, f32);
                        C4526hF2 F3 = interfaceC2712a10.F();
                        long C3 = F3.C();
                        F3.t().o();
                        try {
                            ((CP) F3.O).A(floatValue2, a3);
                            long j11 = j10;
                            float f33 = (f32 - f16) + 8.0f;
                            Iterator it2 = it;
                            try {
                                interfaceC2712a10.w(ZK.b(0.9f, j11), HO2.a(f31, f33), HO2.a(f31, f33 + 18.0f), 3.0f, (r24 & 16) != 0 ? 0 : 0, (r24 & 32) != 0 ? null : null, 1.0f, null, 3);
                                AbstractC5894mj.r(F3, C3);
                                f28 = f32;
                                f27 = f31;
                                j10 = j11;
                                it = it2;
                            } catch (Throwable th3) {
                                th = th3;
                                j3 = C3;
                                c4526hF23 = F3;
                                AbstractC5894mj.r(c4526hF23, j3);
                                throw th;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            j3 = C3;
                            c4526hF23 = F3;
                        }
                    }
                    long j12 = j10;
                    C2945ax0 c2945ax03 = (C2945ax0) j92;
                    interfaceC2712a10.D(ZK.b(((Number) c2945ax03.Q.getValue()).floatValue(), j12), 3.0f + (((Number) c2945ax03.Q.getValue()).floatValue() * 7.0f), (r19 & 4) != 0 ? interfaceC2712a10.Y() : HO2.a(f27, f28), 1.0f, (r19 & 16) != 0 ? C1770Ra0.a : null, null, 3);
                    if (z) {
                        float f34 = 2 * f30;
                        float floatValue3 = (((Number) this.T.getValue()).floatValue() * (f26 - f34)) + f30;
                        float f35 = floatValue3 - 170.0f;
                        InterfaceC2712a10.u0(interfaceC2712a10, UG.g0(TK.m(new ZK(ZK.g), new ZK(ZK.b(0.28f, j12))), f35, floatValue3, 8), HO2.a(f30, f35), KZ2.a(f29 - f34, 170.0f), 0.0f, null, 120);
                        c2945ax0 = c2945ax03;
                        interfaceC2712a10.w(this.O, HO2.a(f30, floatValue3), HO2.a(f13, floatValue3), 4.0f, (r24 & 16) != 0 ? 0 : 0, (r24 & 32) != 0 ? null : null, 1.0f, null, 3);
                        interfaceC2712a10.D(this.O, 6.0f, (r19 & 4) != 0 ? interfaceC2712a10.Y() : HO2.a(f30, floatValue3), 1.0f, (r19 & 16) != 0 ? C1770Ra0.a : null, null, 3);
                        interfaceC2712a10.D(this.O, 6.0f, (r19 & 4) != 0 ? interfaceC2712a10.Y() : HO2.a(f13, floatValue3), 1.0f, (r19 & 16) != 0 ? C1770Ra0.a : null, null, 3);
                    } else {
                        c2945ax0 = c2945ax03;
                    }
                    if (this.Q) {
                        C1589Ph.a.a();
                        InterfaceC2712a10.b0(interfaceC2712a10, ZK.b((((Number) c2945ax0.Q.getValue()).floatValue() * 0.45f) + 0.25f, C1589Ph.c().o), HO2.a(6.0f, 6.0f), KZ2.a(f29 - 12.0f, f26 - 12.0f), 0.0f, new C2500Ya2(6.0f, 0.0f, 0, 0, null, 30), 104);
                    }
                    return C0589Fq2.a;
                } catch (Throwable th5) {
                    th = th5;
                    j2 = C2;
                    c4526hF22 = F2;
                }
            } catch (Throwable th6) {
                th = th6;
                j = C;
                AbstractC5894mj.r(c4526hF2, j);
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
            j = C;
            c4526hF2 = F;
        }
    }
}
