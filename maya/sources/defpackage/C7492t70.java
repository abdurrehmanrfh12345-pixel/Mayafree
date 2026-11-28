package defpackage;

/* renamed from: t70, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7492t70 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ boolean O;
    public final /* synthetic */ long P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ C8707xz R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ float T;
    public final /* synthetic */ J92 U;
    public final /* synthetic */ J92 V;
    public final /* synthetic */ J92 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7492t70(boolean z, long j, boolean z2, C8707xz c8707xz, boolean z3, float f, J92 j92, C2945ax0 c2945ax0, C2945ax0 c2945ax02) {
        super(1);
        this.O = z;
        this.P = j;
        this.Q = z2;
        this.R = c8707xz;
        this.S = z3;
        this.T = f;
        this.U = j92;
        this.V = c2945ax0;
        this.W = c2945ax02;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0398  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x00e9  */
    @Override // defpackage.InterfaceC0543Ff0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(Object obj) {
        long j;
        long j2;
        int i;
        long j3;
        float f;
        float f2;
        EnumC2343Wn1 enumC2343Wn1;
        float f3;
        float f4;
        int i2;
        long a;
        float f5;
        float g;
        int i3;
        InterfaceC2712a10 interfaceC2712a10 = (InterfaceC2712a10) obj;
        float d = C5716m02.d(interfaceC2712a10.d()) * 0.66f;
        float b = C5716m02.b(interfaceC2712a10.d()) * 0.62f;
        WF1 a2 = XU2.a(HO2.a((C5716m02.d(interfaceC2712a10.d()) - d) / 2.0f, ((C5716m02.b(interfaceC2712a10.d()) - b) / 2.0f) - (C5716m02.b(interfaceC2712a10.d()) * 0.03f)), KZ2.a(d, b));
        C0526Fb a3 = TS2.a();
        a3.l(1);
        InterfaceC5424kq1.b(a3, XU2.a(0L, interfaceC2712a10.d()));
        InterfaceC5424kq1.a(a3, a2);
        InterfaceC2712a10.O(interfaceC2712a10, a3, ZK.b(0.45f, ZK.b), null, 60);
        long j4 = this.P;
        J92 j92 = this.U;
        boolean z = this.Q;
        boolean z2 = this.O;
        C8707xz c8707xz = this.R;
        if (!z2) {
            j = ZK.b(0.8f, j4);
        } else if (z || ((Number) j92.getValue()).floatValue() >= 1.0f) {
            j = AbstractC8992z70.a;
        } else {
            if (c8707xz.e) {
                j2 = j4;
                interfaceC2712a10.A0(j2, a2.f(), a2.e(), 1.0f, (r20 & 16) != 0 ? C1770Ra0.a : new C2500Ya2(interfaceC2712a10.B(3), 0.0f, 0, 0, null, 30), null, 3);
                if (c8707xz.f != null) {
                    float floatValue = (((Number) this.V.getValue()).floatValue() * a2.d()) + a2.b;
                    float f6 = 8;
                    i = 2;
                    j3 = j4;
                    interfaceC2712a10.w(ZK.b(0.35f, j4), HO2.a(interfaceC2712a10.B(f6) + a2.a, floatValue), HO2.a(a2.c - interfaceC2712a10.B(f6), floatValue), interfaceC2712a10.B(2), (r24 & 16) != 0 ? 0 : 0, (r24 & 32) != 0 ? null : null, 1.0f, null, 3);
                } else {
                    i = 2;
                    j3 = j4;
                }
                if (z2) {
                    f = 0.0f;
                } else {
                    float f7 = 10;
                    float f8 = 20;
                    WF1 a4 = XU2.a(C7891ui1.h(a2.f(), HO2.a(interfaceC2712a10.B(f7), interfaceC2712a10.B(f7))), KZ2.a(interfaceC2712a10.B(f8) + a2.g(), interfaceC2712a10.B(f8) + a2.d()));
                    int i4 = J70.j;
                    float f9 = 360.0f / i4;
                    int i5 = 0;
                    while (true) {
                        enumC2343Wn1 = c8707xz.f;
                        if (i5 >= i4) {
                            break;
                        }
                        float f10 = (6.0f / i) + ((i5 * f9) - 90.0f);
                        float f11 = f9 - 6.0f;
                        float f12 = 5;
                        int i6 = i5;
                        int i7 = i4;
                        WF1 wf1 = a2;
                        interfaceC2712a10.h0(ZK.b(0.18f, ZK.d), f10, f11, a4.f(), a4.e(), 1.0f, new C2500Ya2(interfaceC2712a10.B(f12), 0.0f, 1, 0, null, 26), null, 3);
                        int i8 = c8707xz.b;
                        float floatValue2 = i6 < i8 ? 1.0f : (i6 == i8 && enumC2343Wn1 == null) ? ((Number) j92.getValue()).floatValue() : 0.0f;
                        if (floatValue2 > 0.0f) {
                            i3 = i6;
                            interfaceC2712a10.h0(i6 < i8 ? AbstractC8992z70.a : j3, f10, f11 * floatValue2, a4.f(), a4.e(), 1.0f, new C2500Ya2(interfaceC2712a10.B(f12), 0.0f, 1, 0, null, 26), null, 3);
                        } else {
                            i3 = i6;
                        }
                        i5 = i3 + 1;
                        a2 = wf1;
                        i4 = i7;
                        i = 2;
                    }
                    WF1 wf12 = a2;
                    if (enumC2343Wn1 == null) {
                        float floatValue3 = ((Number) this.W.getValue()).floatValue();
                        long j5 = z ? AbstractC8992z70.a : j3;
                        int ordinal = c8707xz.a.ordinal();
                        boolean z3 = this.S;
                        if (ordinal == 1) {
                            f3 = 0.0f;
                            f4 = 1.0f;
                            i2 = 3;
                            a = z3 ? HO2.a(-1.0f, 0.0f) : HO2.a(1.0f, 0.0f);
                        } else if (ordinal != 2) {
                            i2 = 3;
                            if (ordinal == 3) {
                                f3 = 0.0f;
                                f4 = 1.0f;
                                a = HO2.a(0.0f, -1.0f);
                            } else if (ordinal == 4) {
                                f3 = 0.0f;
                                f4 = 1.0f;
                                a = HO2.a(0.0f, 1.0f);
                            }
                        } else {
                            f3 = 0.0f;
                            f4 = 1.0f;
                            i2 = 3;
                            a = z3 ? HO2.a(1.0f, 0.0f) : HO2.a(-1.0f, 0.0f);
                        }
                        long j6 = a;
                        long c = wf12.c();
                        if (C7891ui1.e(j6) == f3) {
                            g = wf12.d();
                            f5 = 2.0f;
                        } else {
                            f5 = 2.0f;
                            g = wf12.g();
                        }
                        float f13 = g / f5;
                        float B = interfaceC2712a10.B(14);
                        int i9 = 0;
                        while (i9 < i2) {
                            float f14 = ((i9 / 3.0f) + floatValue3) % f4;
                            InterfaceC2712a10 interfaceC2712a102 = interfaceC2712a10;
                            long i10 = C7891ui1.i(c, C7891ui1.j((interfaceC2712a10.B(26) * f14) + interfaceC2712a10.B(12) + f13, j6));
                            float f15 = (f4 - f14) * 0.95f;
                            long j7 = j5;
                            long j8 = C7891ui1.j(-B, j6);
                            int i11 = i9;
                            long j9 = C7891ui1.j(B, HO2.a(-C7891ui1.f(j6), C7891ui1.e(j6)));
                            float f16 = 4;
                            interfaceC2712a10 = interfaceC2712a102;
                            interfaceC2712a102.w(ZK.b(f15, j7), i10, C7891ui1.i(C7891ui1.i(i10, j8), j9), interfaceC2712a102.B(f16), (r24 & 16) != 0 ? 0 : 1, (r24 & 32) != 0 ? null : null, 1.0f, null, 3);
                            interfaceC2712a10.w(ZK.b(f15, j7), i10, C7891ui1.h(C7891ui1.i(i10, j8), j9), interfaceC2712a10.B(f16), (r24 & 16) != 0 ? 0 : 1, (r24 & 32) != 0 ? null : null, 1.0f, null, 3);
                            i9 = i11 + 1;
                            j5 = j7;
                            c = c;
                            j6 = j6;
                            floatValue3 = floatValue3;
                            f3 = 0.0f;
                            B = B;
                            f4 = 1.0f;
                            i2 = 3;
                        }
                        f = f3;
                    }
                    f = 0.0f;
                }
                f2 = this.T;
                if (f2 > f) {
                    InterfaceC2712a10.b0(interfaceC2712a10, ZK.b(f2, ZK.d), 0L, 0L, 0.0f, null, 126);
                }
                return C0589Fq2.a;
            }
            j = ZK.b(0.55f, ZK.d);
        }
        j2 = j;
        interfaceC2712a10.A0(j2, a2.f(), a2.e(), 1.0f, (r20 & 16) != 0 ? C1770Ra0.a : new C2500Ya2(interfaceC2712a10.B(3), 0.0f, 0, 0, null, 30), null, 3);
        if (c8707xz.f != null) {
        }
        if (z2) {
        }
        f2 = this.T;
        if (f2 > f) {
        }
        return C0589Fq2.a;
    }
}
