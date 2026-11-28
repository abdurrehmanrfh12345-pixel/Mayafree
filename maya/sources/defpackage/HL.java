package defpackage;

/* loaded from: classes.dex */
public final class HL extends CL1 {
    public final C0640Gd1 k0;

    public HL(C7121rd1 c7121rd1, boolean z, float f, CW cw, DW dw) {
        super(c7121rd1, z, f, cw, dw);
        this.k0 = new C0640Gd1();
    }

    @Override // defpackage.AbstractC0112Bb1
    public final void J0() {
        this.k0.a();
    }

    @Override // defpackage.CL1
    public final void Q0(SB1 sb1, long j, float f) {
        C0640Gd1 c0640Gd1 = this.k0;
        Object[] objArr = c0640Gd1.b;
        Object[] objArr2 = c0640Gd1.c;
        long[] jArr = c0640Gd1.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j2 = jArr[i];
                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j2) < 128) {
                            int i4 = (i << 3) + i3;
                            Object obj = objArr[i4];
                            C7299sL1 c7299sL1 = (C7299sL1) objArr2[i4];
                            c7299sL1.k.setValue(Boolean.TRUE);
                            c7299sL1.i.h0(C0589Fq2.a);
                        }
                        j2 >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    }
                }
                if (i == length) {
                    break;
                } else {
                    i++;
                }
            }
        }
        boolean z = this.b0;
        C7299sL1 c7299sL12 = new C7299sL1(z ? new C7891ui1(sb1.a) : null, f, z);
        c0640Gd1.i(sb1, c7299sL12);
        KX2.d(E0(), null, 0, new GL(c7299sL12, this, sb1, null), 3);
        AbstractC4044fK2.d(this);
    }

    @Override // defpackage.CL1
    public final void R0(InterfaceC2712a10 interfaceC2712a10) {
        float f;
        long[] jArr;
        Object[] objArr;
        Object[] objArr2;
        float f2;
        long[] jArr2;
        Object[] objArr3;
        Object[] objArr4;
        int i;
        HL hl = this;
        float f3 = ((C5300kL1) hl.e0.a()).d;
        if (f3 == 0.0f) {
            return;
        }
        C0640Gd1 c0640Gd1 = hl.k0;
        Object[] objArr5 = c0640Gd1.b;
        Object[] objArr6 = c0640Gd1.c;
        long[] jArr3 = c0640Gd1.a;
        int length = jArr3.length - 2;
        if (length < 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            long j = jArr3[i2];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i3 = 8;
                int i4 = 8 - ((~(i2 - length)) >>> 31);
                int i5 = 0;
                while (i5 < i4) {
                    if ((255 & j) < 128) {
                        int i6 = (i2 << 3) + i5;
                        Object obj = objArr5[i6];
                        C7299sL1 c7299sL1 = (C7299sL1) objArr6[i6];
                        long b = ZK.b(f3, hl.d0.a());
                        if (c7299sL1.d == null) {
                            long d = interfaceC2712a10.d();
                            float f4 = AbstractC7549tL1.a;
                            c7299sL1.d = Float.valueOf(Math.max(C5716m02.d(d), C5716m02.b(d)) * 0.3f);
                        }
                        if (c7299sL1.a == null) {
                            f2 = f3;
                            c7299sL1.a = new C7891ui1(interfaceC2712a10.Y());
                        } else {
                            f2 = f3;
                        }
                        if (c7299sL1.e == null) {
                            c7299sL1.e = new C7891ui1(HO2.a(C5716m02.d(interfaceC2712a10.d()) / 2.0f, C5716m02.b(interfaceC2712a10.d()) / 2.0f));
                        }
                        float floatValue = (!((Boolean) c7299sL1.k.getValue()).booleanValue() || ((Boolean) c7299sL1.j.getValue()).booleanValue()) ? ((Number) c7299sL1.f.d()).floatValue() : 1.0f;
                        jArr2 = jArr3;
                        float k = G03.k(c7299sL1.d.floatValue(), c7299sL1.b, ((Number) c7299sL1.g.d()).floatValue());
                        float e = C7891ui1.e(c7299sL1.a.a);
                        objArr3 = objArr5;
                        float e2 = C7891ui1.e(c7299sL1.e.a);
                        C1569Pc c1569Pc = c7299sL1.h;
                        objArr4 = objArr6;
                        i = length;
                        long a = HO2.a(G03.k(e, e2, ((Number) c1569Pc.d()).floatValue()), G03.k(C7891ui1.f(c7299sL1.a.a), C7891ui1.f(c7299sL1.e.a), ((Number) c1569Pc.d()).floatValue()));
                        long b2 = ZK.b(ZK.d(b) * floatValue, b);
                        if (c7299sL1.c) {
                            float d2 = C5716m02.d(interfaceC2712a10.d());
                            float b3 = C5716m02.b(interfaceC2712a10.d());
                            C4526hF2 F = interfaceC2712a10.F();
                            long C = F.C();
                            F.t().o();
                            try {
                                ((CP) F.O).p(0.0f, 0.0f, d2, b3, 1);
                                interfaceC2712a10.D(b2, k, (r19 & 4) != 0 ? interfaceC2712a10.Y() : a, 1.0f, (r19 & 16) != 0 ? C1770Ra0.a : null, null, 3);
                            } finally {
                                AbstractC5894mj.r(F, C);
                            }
                        } else {
                            interfaceC2712a10.D(b2, k, (r19 & 4) != 0 ? interfaceC2712a10.Y() : a, 1.0f, (r19 & 16) != 0 ? C1770Ra0.a : null, null, 3);
                        }
                    } else {
                        f2 = f3;
                        jArr2 = jArr3;
                        objArr3 = objArr5;
                        objArr4 = objArr6;
                        i = length;
                    }
                    j >>= 8;
                    i5++;
                    hl = this;
                    objArr5 = objArr3;
                    jArr3 = jArr2;
                    length = i;
                    objArr6 = objArr4;
                    i3 = 8;
                    f3 = f2;
                }
                f = f3;
                jArr = jArr3;
                objArr2 = objArr6;
                int i7 = length;
                int i8 = i3;
                objArr = objArr5;
                if (i4 != i8) {
                    return;
                } else {
                    length = i7;
                }
            } else {
                f = f3;
                jArr = jArr3;
                objArr = objArr5;
                objArr2 = objArr6;
            }
            if (i2 == length) {
                return;
            }
            i2++;
            hl = this;
            f3 = f;
            objArr5 = objArr;
            jArr3 = jArr;
            objArr6 = objArr2;
        }
    }

    @Override // defpackage.CL1
    public final void T0(SB1 sb1) {
        C7299sL1 c7299sL1 = (C7299sL1) this.k0.e(sb1);
        if (c7299sL1 != null) {
            c7299sL1.k.setValue(Boolean.TRUE);
            c7299sL1.i.h0(C0589Fq2.a);
        }
    }
}
