package defpackage;

import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: rD, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7015rD extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ boolean O;
    public final /* synthetic */ C3651dl2 P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ Map R;
    public final /* synthetic */ int S;
    public final /* synthetic */ List T;
    public final /* synthetic */ int[] U;
    public final /* synthetic */ C1569Pc V;
    public final /* synthetic */ int W;
    public final /* synthetic */ C1569Pc X;
    public final /* synthetic */ List Y;
    public final /* synthetic */ C1569Pc Z;
    public final /* synthetic */ C2663Zp1 a0;
    public final /* synthetic */ InterfaceC1367Nd1 b0;
    public final /* synthetic */ C2663Zp1 c0;
    public final /* synthetic */ InterfaceC1367Nd1 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7015rD(boolean z, C3651dl2 c3651dl2, int i, Map map, int i2, List list, int[] iArr, C1569Pc c1569Pc, int i3, C1569Pc c1569Pc2, List list2, C1569Pc c1569Pc3, C2663Zp1 c2663Zp1, InterfaceC1367Nd1 interfaceC1367Nd1, C2663Zp1 c2663Zp12, InterfaceC1367Nd1 interfaceC1367Nd12) {
        super(1);
        this.O = z;
        this.P = c3651dl2;
        this.Q = i;
        this.R = map;
        this.S = i2;
        this.T = list;
        this.U = iArr;
        this.V = c1569Pc;
        this.W = i3;
        this.X = c1569Pc2;
        this.Y = list2;
        this.Z = c1569Pc3;
        this.a0 = c2663Zp1;
        this.b0 = interfaceC1367Nd1;
        this.c0 = c2663Zp12;
        this.d0 = interfaceC1367Nd12;
    }

    public static final long c(float f, float f2, int i, boolean z) {
        long e = e(f2, f, i, z);
        float f3 = f / 2.0f;
        return C7891ui1.i(e, HO2.a(f3, f3));
    }

    public static final long e(float f, float f2, int i, boolean z) {
        int i2 = i & 7;
        int i3 = i >> 3;
        if (z) {
            i2 = 7 - i2;
        }
        if (!z) {
            i3 = 7 - i3;
        }
        return HO2.a((i2 * f2) + f, (i3 * f2) + f);
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0467  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x04fb  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0653  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0696  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0681  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0430  */
    @Override // defpackage.InterfaceC0543Ff0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(Object obj) {
        boolean z;
        C4766iD c4766iD;
        float f;
        float f2;
        C4766iD c4766iD2;
        long j;
        float f3;
        C2663Zp1 c2663Zp1;
        int h;
        int i;
        C2663Zp1 c2663Zp12;
        C0428Ec1 c0428Ec1;
        HashSet hashSet;
        int i2;
        int i3;
        float f4;
        int i4;
        C7015rD c7015rD;
        C7891ui1 c7891ui1;
        long j2;
        float f5;
        boolean z2;
        int i5;
        int i6;
        int i7;
        C1727Qp1 d;
        float f6;
        int i8;
        int i9;
        int i10;
        HashSet hashSet2;
        float f7;
        InterfaceC1367Nd1 interfaceC1367Nd1;
        char c;
        int[] iArr;
        int i11;
        C2663Zp1 c2663Zp13;
        long j3;
        C4526hF2 c4526hF2;
        C4109fb c4109fb;
        InterfaceC2712a10 interfaceC2712a10 = (InterfaceC2712a10) obj;
        float d2 = C5716m02.d(interfaceC2712a10.d()) * 0.0f;
        float d3 = (C5716m02.d(interfaceC2712a10.d()) - (2 * d2)) / 8.0f;
        C4515hD c4515hD = (C4515hD) AbstractC5266kD.a.getValue();
        int h2 = AbstractC5266kD.c.h();
        C4766iD c4766iD3 = (C4766iD) AbstractC5266kD.b.get(h2);
        boolean z3 = this.O;
        if (c4515hD == null || h2 != 0) {
            z = z3;
            c4766iD = c4766iD3;
            f = d3;
            f2 = d2;
            int i12 = 0;
            while (i12 < 64) {
                if (((i12 & 7) + (i12 >> 3)) % 2 == 1) {
                    c4766iD2 = c4766iD;
                    j = c4766iD2.a;
                } else {
                    c4766iD2 = c4766iD;
                    j = c4766iD2.b;
                }
                long j4 = j;
                boolean z4 = z;
                float f8 = f;
                float f9 = f2;
                float f10 = f8 + 0.5f;
                InterfaceC2712a10.b0(interfaceC2712a10, j4, e(f9, f8, i12, z4), KZ2.a(f10, f10), 0.0f, null, 120);
                i12++;
                f2 = f9;
                f = f8;
                z = z4;
                c4766iD = c4766iD2;
            }
        } else {
            C4526hF2 F = interfaceC2712a10.F();
            long C = F.C();
            F.t().o();
            try {
                CP cp = (CP) F.O;
                if (z3) {
                    cp.A(180.0f, HO2.a(C5716m02.d(((C4526hF2) cp.O).C()) / 2.0f, C5716m02.b(((C4526hF2) cp.O).C()) / 2.0f));
                }
                c4109fb = c4515hD.a;
                c4766iD = c4766iD3;
                z = z3;
                f = d3;
                f2 = d2;
            } catch (Throwable th) {
                th = th;
                j3 = C;
                c4526hF2 = F;
            }
            try {
                InterfaceC2712a10.s(interfaceC2712a10, c4109fb, 0L, OX2.a(c4109fb.a.getWidth(), c4515hD.a.a.getHeight()), 0L, OX2.a(AbstractC4078fT0.e(C5716m02.d(interfaceC2712a10.d())), AbstractC4078fT0.e(C5716m02.b(interfaceC2712a10.d()))), 0.0f, null, 3, 480);
                AbstractC5894mj.r(F, C);
            } catch (Throwable th2) {
                th = th2;
                j3 = C;
                c4526hF2 = F;
                AbstractC5894mj.r(c4526hF2, j3);
                throw th;
            }
        }
        C4766iD c4766iD4 = c4766iD;
        boolean z5 = z;
        float f11 = f;
        float f12 = f2;
        C6655pl2 c6655pl2 = new C6655pl2(0L, interfaceC2712a10.r0(f11 * 0.2f), C3370ce0.U, null, 0L, null, 0, 0L, null, 16777209);
        int i13 = 0;
        while (true) {
            if (i13 >= 8) {
                break;
            }
            int i14 = ((z5 ? 7 : 0) * 8) + (z5 ? 7 - i13 : i13);
            long e = e(f12, f11, i14, z5);
            int i15 = i14 & 7;
            float f13 = f12;
            HO2.c(interfaceC2712a10, this.P, String.valueOf((char) (i15 + 97)), HO2.a((f11 * 0.8f) + C7891ui1.e(e), (0.7f * f11) + C7891ui1.f(e)), C6655pl2.a(c6655pl2, ((i14 >> 3) + i15) % 2 == 1 ? c4766iD4.c : c4766iD4.d, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214));
            int i16 = ((z5 ? i13 : 7 - i13) * 8) + (z5 ? 7 : 0);
            long e2 = e(f13, f11, i16, z5);
            int i17 = i16 & 7;
            int i18 = i16 >> 3;
            HO2.c(interfaceC2712a10, this.P, String.valueOf((char) (i18 + 49)), HO2.a((f11 * 0.06f) + C7891ui1.e(e2), (0.03f * f11) + C7891ui1.f(e2)), C6655pl2.a(c6655pl2, (i17 + i18) % 2 == 1 ? c4766iD4.c : c4766iD4.d, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214));
            i13++;
            f12 = f13;
        }
        float f14 = f12;
        C7015rD c7015rD2 = this;
        int i19 = c7015rD2.Q;
        if (i19 != 0) {
            long j5 = AbstractC7515tD.a;
            f3 = f14;
            InterfaceC2712a10.b0(interfaceC2712a10, j5, e(f14, f11, i19 & 63, z5), KZ2.a(f11, f11), 0.0f, null, 120);
            InterfaceC2712a10.b0(interfaceC2712a10, j5, e(f3, f11, (i19 >> 6) & 63, z5), KZ2.a(f11, f11), 0.0f, null, 120);
        } else {
            f3 = f14;
        }
        for (Map.Entry entry : c7015rD2.R.entrySet()) {
            InterfaceC2712a10.b0(interfaceC2712a10, ((ZK) entry.getValue()).a, e(f3, f11, ((Number) entry.getKey()).intValue(), z5), KZ2.a(f11, f11), 0.0f, null, 120);
        }
        C2663Zp1 c2663Zp14 = c7015rD2.a0;
        if (c2663Zp14.h() >= 0) {
            c2663Zp1 = c2663Zp14;
            InterfaceC2712a10.b0(interfaceC2712a10, AbstractC7515tD.b, e(f3, f11, c2663Zp14.h(), z5), KZ2.a(f11, f11), 0.0f, null, 120);
        } else {
            c2663Zp1 = c2663Zp14;
        }
        int i20 = c7015rD2.S;
        if (i20 >= 0) {
            long j6 = AbstractC7023rF.d;
            float f15 = 0.62f * f11;
            InterfaceC2712a10.U(interfaceC2712a10, UG.T(TK.m(new ZK(ZK.b(0.95f, j6)), new ZK(ZK.b(0.35f, j6)), new ZK(ZK.g)), c(f11, f3, i20, z5), f15, 8), f15, c(f11, f3, i20, z5), 120);
        }
        InterfaceC1367Nd1 interfaceC1367Nd12 = c7015rD2.b0;
        C7891ui1 c7891ui12 = (C7891ui1) interfaceC1367Nd12.getValue();
        C2663Zp1 c2663Zp15 = c7015rD2.c0;
        if (c7891ui12 != null) {
            int h3 = c2663Zp15.h();
            Integer valueOf = Integer.valueOf(h3);
            if (h3 < 0) {
                valueOf = null;
            }
            if (valueOf != null) {
                h = valueOf.intValue();
                i = h;
                int[] iArr2 = c7015rD2.U;
                if (i >= 0) {
                    Iterator it = c7015rD2.T.iterator();
                    while (it.hasNext()) {
                        int intValue = ((Number) it.next()).intValue();
                        if ((intValue & 63) == i) {
                            int i21 = intValue >> 6;
                            int i22 = i21 & 63;
                            long j7 = ((i21 & 7) + (i22 >> 3)) % 2 == 1 ? c4766iD4.e : c4766iD4.f;
                            if (iArr2[i22] != 0 || ((intValue >> 15) & 3) == 2) {
                                iArr = iArr2;
                                i11 = i;
                                c2663Zp13 = c2663Zp15;
                                interfaceC2712a10.D(j7, f11 * 0.45f, (r19 & 4) != 0 ? interfaceC2712a10.Y() : c(f11, f3, i22, z5), 1.0f, (r19 & 16) != 0 ? C1770Ra0.a : new C2500Ya2(f11 * 0.08f, 0.0f, 0, 0, null, 30), null, 3);
                            } else {
                                iArr = iArr2;
                                i11 = i;
                                c2663Zp13 = c2663Zp15;
                                interfaceC2712a10.D(j7, f11 * 0.16f, (r19 & 4) != 0 ? interfaceC2712a10.Y() : c(f11, f3, i22, z5), 1.0f, (r19 & 16) != 0 ? C1770Ra0.a : null, null, 3);
                            }
                            iArr2 = iArr;
                            i = i11;
                            c2663Zp15 = c2663Zp13;
                        }
                    }
                }
                int[] iArr3 = iArr2;
                c2663Zp12 = c2663Zp15;
                char c2 = 26214;
                c0428Ec1 = (C0428Ec1) c7015rD2.d0.getValue();
                float floatValue = ((Number) c7015rD2.V.d()).floatValue();
                hashSet = new HashSet();
                if (c0428Ec1 != null) {
                    int i23 = c0428Ec1.b;
                    hashSet.add(Integer.valueOf((i23 >> 6) & 63));
                    C1727Qp1 d4 = AbstractC7515tD.d(i23);
                    if (d4 != null) {
                        hashSet.add(d4.O);
                    }
                }
                if (((C7891ui1) interfaceC1367Nd12.getValue()) != null && c2663Zp12.h() >= 0) {
                    hashSet.add(Integer.valueOf(c2663Zp12.h()));
                }
                i2 = 0;
                i3 = 8;
                while (i2 < i3) {
                    int i24 = 0;
                    while (i24 < i3) {
                        int i25 = ((z5 ? i2 : 7 - i2) * i3) + (z5 ? 7 - i24 : i24);
                        int i26 = iArr3[i25];
                        if (i26 == 0 || hashSet.contains(Integer.valueOf(i25))) {
                            i9 = i24;
                            i10 = i2;
                            hashSet2 = hashSet;
                            f7 = floatValue;
                            interfaceC1367Nd1 = interfaceC1367Nd12;
                            c = c2;
                        } else {
                            float floatValue2 = i25 == c7015rD2.W ? ((Number) c7015rD2.X.d()).floatValue() * (-82.0f) : 0.0f;
                            i9 = i24;
                            i10 = i2;
                            hashSet2 = hashSet;
                            f7 = floatValue;
                            interfaceC1367Nd1 = interfaceC1367Nd12;
                            c = c2;
                            C1779Rc1.r(interfaceC2712a10, i26, e(f3, f11, i25, z5), f11, 0.0f, 0.0f, 0.0f, floatValue2, 112);
                        }
                        i24 = i9 + 1;
                        i3 = 8;
                        c2 = c;
                        hashSet = hashSet2;
                        interfaceC1367Nd12 = interfaceC1367Nd1;
                        i2 = i10;
                        floatValue = f7;
                        c7015rD2 = this;
                    }
                    i2++;
                    i3 = 8;
                    c7015rD2 = this;
                }
                float f16 = floatValue;
                InterfaceC1367Nd1 interfaceC1367Nd13 = interfaceC1367Nd12;
                if (c0428Ec1 == null) {
                    int i27 = c0428Ec1.b;
                    int i28 = i27 >> 6;
                    int i29 = i28 & 63;
                    if (c0428Ec1.c != 0) {
                        int i30 = ((i27 >> 15) & 3) == 2 ? (((i27 & 63) >> 3) * 8) + (i28 & 7) : i29;
                        float k = BU2.k(1.0f - (1.4f * f16), 0.0f, 1.0f);
                        if (k > 0.0f) {
                            float f17 = (k * 0.25f) + 0.75f;
                            f6 = f16;
                            i8 = i30;
                            i6 = i29;
                            i7 = i27;
                            f4 = 1.0f;
                            C1779Rc1.r(interfaceC2712a10, c0428Ec1.c, e(f3, f11, i30, z5), f11, k, f17, 0.0f, 0.0f, 192);
                        } else {
                            f6 = f16;
                            i8 = i30;
                            i6 = i29;
                            i7 = i27;
                            f4 = 1.0f;
                        }
                        if (f6 > 0.55f) {
                            float f18 = (f6 - 0.55f) / 0.45f;
                            float f19 = f4 - f18;
                            int i31 = i8;
                            interfaceC2712a10.D(ZK.b(0.55f * f19, AbstractC7023rF.j), AbstractC4244g8.q(f18, 0.45f, 0.25f, f11), (r19 & 4) != 0 ? interfaceC2712a10.Y() : c(f11, f3, i31, z5), 1.0f, (r19 & 16) != 0 ? C1770Ra0.a : new C2500Ya2((0.07f * f11 * f19) + f4, 0.0f, 0, 0, null, 30), null, 3);
                            int i32 = 0;
                            int i33 = 8;
                            while (i32 < i33) {
                                double d5 = (i32 * 6.283185307179586d) / i33;
                                float q = AbstractC4244g8.q(f18, 0.35f, 0.3f, f11);
                                long c3 = c(f11, f3, i31, z5);
                                float f20 = f18;
                                double d6 = q;
                                interfaceC2712a10.D(ZK.b(f19 * 0.8f, AbstractC7023rF.j), f11 * 0.035f, (r19 & 4) != 0 ? interfaceC2712a10.Y() : HO2.a(C7891ui1.e(c3) + ((float) (Math.cos(d5) * d6)), C7891ui1.f(c3) + ((float) (Math.sin(d5) * d6))), 1.0f, (r19 & 16) != 0 ? C1770Ra0.a : null, null, 3);
                                i32++;
                                i33 = 8;
                                f18 = f20;
                                f19 = f19;
                                f6 = f6;
                            }
                            f16 = f6;
                            i4 = i33;
                            int i34 = i6;
                            float f21 = f16;
                            C1779Rc1.r(interfaceC2712a10, iArr3[i34], AbstractC7515tD.c(f21, e(f3, f11, i7 & 63, z5), e(f3, f11, i34, z5)), f11, 0.0f, 0.0f, ((float) Math.sin(f21 * 3.141592653589793d)) * 0.35f, 0.0f, 176);
                            d = AbstractC7515tD.d(i7);
                            if (d != null) {
                                int intValue2 = ((Number) d.N).intValue();
                                int intValue3 = ((Number) d.O).intValue();
                                C1779Rc1.r(interfaceC2712a10, iArr3[intValue3], AbstractC7515tD.c(f21, e(f3, f11, intValue2, z5), e(f3, f11, intValue3, z5)), f11, 0.0f, 0.0f, 0.0f, 0.0f, 240);
                            }
                            c7015rD = this;
                        } else {
                            f16 = f6;
                        }
                    } else {
                        i6 = i29;
                        i7 = i27;
                        f4 = 1.0f;
                    }
                    i4 = 8;
                    int i342 = i6;
                    float f212 = f16;
                    C1779Rc1.r(interfaceC2712a10, iArr3[i342], AbstractC7515tD.c(f212, e(f3, f11, i7 & 63, z5), e(f3, f11, i342, z5)), f11, 0.0f, 0.0f, ((float) Math.sin(f212 * 3.141592653589793d)) * 0.35f, 0.0f, 176);
                    d = AbstractC7515tD.d(i7);
                    if (d != null) {
                    }
                    c7015rD = this;
                } else {
                    f4 = 1.0f;
                    i4 = 8;
                    c7015rD = this;
                }
                for (C5171jq c5171jq : c7015rD.Y) {
                    C7891ui1 c7891ui13 = new C7891ui1(c(f11, f3, Integer.valueOf(c5171jq.a).intValue(), z5));
                    long j8 = new C7891ui1(c(f11, f3, Integer.valueOf(c5171jq.b).intValue(), z5)).a;
                    float f22 = C7891ui1.f(j8);
                    long j9 = c7891ui13.a;
                    float atan2 = (float) Math.atan2(f22 - C7891ui1.f(j9), C7891ui1.e(j8) - C7891ui1.e(j9));
                    if (((float) Math.hypot(C7891ui1.e(j8) - C7891ui1.e(j9), C7891ui1.f(j8) - C7891ui1.f(j9))) < f4) {
                        f5 = f3;
                        z2 = z5;
                        i5 = i4;
                    } else {
                        float f23 = 0.42f * f11;
                        double d7 = atan2;
                        f5 = f3;
                        z2 = z5;
                        i5 = i4;
                        interfaceC2712a10.w(c5171jq.c, HO2.a((((float) Math.cos(d7)) * f11 * 0.18f) + C7891ui1.e(j9), (((float) Math.sin(d7)) * f11 * 0.18f) + C7891ui1.f(j9)), HO2.a(C7891ui1.e(j8) - ((((float) Math.cos(d7)) * f23) * 0.8f), C7891ui1.f(j8) - ((((float) Math.sin(d7)) * f23) * 0.8f)), f11 * 0.17f, (r24 & 16) != 0 ? 0 : 1, (r24 & 32) != 0 ? null : null, 1.0f, null, 3);
                        C0526Fb a = TS2.a();
                        a.i(C7891ui1.e(j8), C7891ui1.f(j8));
                        double d8 = atan2 - 0.5f;
                        a.h(C7891ui1.e(j8) - (((float) Math.cos(d8)) * f23), C7891ui1.f(j8) - (((float) Math.sin(d8)) * f23));
                        double d9 = atan2 + 0.5f;
                        a.h(C7891ui1.e(j8) - (((float) Math.cos(d9)) * f23), C7891ui1.f(j8) - (((float) Math.sin(d9)) * f23));
                        a.e();
                        InterfaceC2712a10.O(interfaceC2712a10, a, c5171jq.c, null, 60);
                    }
                    i4 = i5;
                    f3 = f5;
                    z5 = z2;
                }
                float f24 = f3;
                int i35 = i4;
                c7891ui1 = (C7891ui1) interfaceC1367Nd13.getValue();
                if (c7891ui1 == null && c2663Zp12.h() >= 0) {
                    long j10 = c7891ui1.a;
                    int e3 = (int) ((C7891ui1.e(j10) - f24) / f11);
                    int f25 = (int) ((C7891ui1.f(j10) - f24) / f11);
                    if (e3 < 0 || e3 >= i35 || f25 < 0 || f25 >= i35) {
                        j2 = j10;
                    } else {
                        j2 = j10;
                        InterfaceC2712a10.b0(interfaceC2712a10, ZK.b(0.35f, AbstractC7023rF.c), HO2.a((e3 * f11) + f24, (f25 * f11) + f24), KZ2.a(f11, f11), 0.0f, new C2500Ya2(f11 * 0.06f, 0.0f, 0, 0, null, 30), 104);
                    }
                    C1779Rc1.r(interfaceC2712a10, iArr3[c2663Zp12.h()], HO2.a(C7891ui1.e(j2) - (f11 * 0.6f), C7891ui1.f(j2) - (f11 * 0.85f)), f11 * 1.2f, 0.0f, 0.0f, ((Number) this.Z.d()).floatValue(), 0.0f, 176);
                }
                return C0589Fq2.a;
            }
        }
        h = c2663Zp1.h();
        i = h;
        int[] iArr22 = c7015rD2.U;
        if (i >= 0) {
        }
        int[] iArr32 = iArr22;
        c2663Zp12 = c2663Zp15;
        char c22 = 26214;
        c0428Ec1 = (C0428Ec1) c7015rD2.d0.getValue();
        float floatValue3 = ((Number) c7015rD2.V.d()).floatValue();
        hashSet = new HashSet();
        if (c0428Ec1 != null) {
        }
        if (((C7891ui1) interfaceC1367Nd12.getValue()) != null) {
            hashSet.add(Integer.valueOf(c2663Zp12.h()));
        }
        i2 = 0;
        i3 = 8;
        while (i2 < i3) {
        }
        float f162 = floatValue3;
        InterfaceC1367Nd1 interfaceC1367Nd132 = interfaceC1367Nd12;
        if (c0428Ec1 == null) {
        }
        while (r16.hasNext()) {
        }
        float f242 = f3;
        int i352 = i4;
        c7891ui1 = (C7891ui1) interfaceC1367Nd132.getValue();
        if (c7891ui1 == null) {
        }
        return C0589Fq2.a;
    }
}
