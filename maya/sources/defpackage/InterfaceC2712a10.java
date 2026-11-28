package defpackage;

/* renamed from: a10 */
/* loaded from: classes.dex */
public interface InterfaceC2712a10 extends PW {
    static long C0(long j, long j2) {
        return KZ2.a(C5716m02.d(j) - C7891ui1.e(j2), C5716m02.b(j) - C7891ui1.f(j2));
    }

    static /* synthetic */ void G(InterfaceC2712a10 interfaceC2712a10, long j, float f, long j2, AbstractC3213c10 abstractC3213c10, int i) {
        interfaceC2712a10.D(j, f, (i & 4) != 0 ? interfaceC2712a10.Y() : j2, 1.0f, (i & 16) != 0 ? C1770Ra0.a : abstractC3213c10, null, 3);
    }

    static /* synthetic */ void O(InterfaceC2712a10 interfaceC2712a10, InterfaceC5424kq1 interfaceC5424kq1, long j, C2500Ya2 c2500Ya2, int i) {
        AbstractC3213c10 abstractC3213c10 = c2500Ya2;
        if ((i & 8) != 0) {
            abstractC3213c10 = C1770Ra0.a;
        }
        interfaceC2712a10.g0(interfaceC5424kq1, j, 1.0f, abstractC3213c10, null, 3);
    }

    static /* synthetic */ void U(InterfaceC2712a10 interfaceC2712a10, AbstractC4099fY1 abstractC4099fY1, float f, long j, int i) {
        if ((i & 4) != 0) {
            j = interfaceC2712a10.Y();
        }
        interfaceC2712a10.z0(abstractC4099fY1, f, j, 1.0f, C1770Ra0.a, null, 3);
    }

    static void a0(InterfaceC2712a10 interfaceC2712a10, long j, long j2, long j3, long j4, AbstractC3213c10 abstractC3213c10, int i) {
        long j5 = (i & 2) != 0 ? 0L : j2;
        interfaceC2712a10.P(j, j5, (i & 4) != 0 ? C0(interfaceC2712a10.d(), j5) : j3, j4, (i & 16) != 0 ? C1770Ra0.a : abstractC3213c10, 1.0f, null, 3);
    }

    static /* synthetic */ void b0(InterfaceC2712a10 interfaceC2712a10, long j, long j2, long j3, float f, C2500Ya2 c2500Ya2, int i) {
        long j4 = (i & 2) != 0 ? 0L : j2;
        interfaceC2712a10.S(j, j4, (i & 4) != 0 ? C0(interfaceC2712a10.d(), j4) : j3, (i & 8) != 0 ? 1.0f : f, (i & 16) != 0 ? C1770Ra0.a : c2500Ya2, null, (i & 64) != 0 ? 3 : 0);
    }

    static /* synthetic */ void j(InterfaceC2712a10 interfaceC2712a10, InterfaceC5424kq1 interfaceC5424kq1, AbstractC1321Ms abstractC1321Ms, float f, C2500Ya2 c2500Ya2, int i) {
        if ((i & 4) != 0) {
            f = 1.0f;
        }
        float f2 = f;
        AbstractC3213c10 abstractC3213c10 = c2500Ya2;
        if ((i & 8) != 0) {
            abstractC3213c10 = C1770Ra0.a;
        }
        interfaceC2712a10.R(interfaceC5424kq1, abstractC1321Ms, f2, abstractC3213c10, null, (i & 32) != 0 ? 3 : 0);
    }

    static void o0(InterfaceC2712a10 interfaceC2712a10, AbstractC1321Ms abstractC1321Ms, long j, long j2, long j3, float f, AbstractC3213c10 abstractC3213c10, int i) {
        long j4 = (i & 2) != 0 ? 0L : j;
        interfaceC2712a10.e0(abstractC1321Ms, j4, (i & 4) != 0 ? C0(interfaceC2712a10.d(), j4) : j2, j3, (i & 16) != 0 ? 1.0f : f, (i & 32) != 0 ? C1770Ra0.a : abstractC3213c10, null, 3);
    }

    static void s(InterfaceC2712a10 interfaceC2712a10, C4109fb c4109fb, long j, long j2, long j3, long j4, float f, AbstractC3043bL abstractC3043bL, int i, int i2) {
        interfaceC2712a10.H(c4109fb, (i2 & 2) != 0 ? 0L : j, j2, (i2 & 8) != 0 ? 0L : j3, (i2 & 16) != 0 ? j2 : j4, (i2 & 32) != 0 ? 1.0f : f, C1770Ra0.a, (i2 & 128) != 0 ? null : abstractC3043bL, 3, (i2 & 512) != 0 ? 1 : i);
    }

    static /* synthetic */ void u0(InterfaceC2712a10 interfaceC2712a10, AbstractC1321Ms abstractC1321Ms, long j, long j2, float f, AbstractC3213c10 abstractC3213c10, int i) {
        long j3 = (i & 2) != 0 ? 0L : j;
        interfaceC2712a10.w0(abstractC1321Ms, j3, (i & 4) != 0 ? C0(interfaceC2712a10.d(), j3) : j2, (i & 8) != 0 ? 1.0f : f, (i & 16) != 0 ? C1770Ra0.a : abstractC3213c10, null, 3);
    }

    static /* synthetic */ void v0(InterfaceC2712a10 interfaceC2712a10, long j, long j2, long j3, float f, int i, C0630Gb c0630Gb, int i2) {
        interfaceC2712a10.w(j, j2, j3, f, (i2 & 16) != 0 ? 0 : i, (i2 & 32) != 0 ? null : c0630Gb, 1.0f, null, 3);
    }

    void A0(long j, long j2, long j3, float f, AbstractC3213c10 abstractC3213c10, AbstractC3043bL abstractC3043bL, int i);

    void D(long j, float f, long j2, float f2, AbstractC3213c10 abstractC3213c10, AbstractC3043bL abstractC3043bL, int i);

    void E(C4109fb c4109fb, long j, float f, AbstractC3213c10 abstractC3213c10, AbstractC3043bL abstractC3043bL, int i);

    C4526hF2 F();

    void H(C4109fb c4109fb, long j, long j2, long j3, long j4, float f, AbstractC3213c10 abstractC3213c10, AbstractC3043bL abstractC3043bL, int i, int i2);

    void P(long j, long j2, long j3, long j4, AbstractC3213c10 abstractC3213c10, float f, AbstractC3043bL abstractC3043bL, int i);

    void R(InterfaceC5424kq1 interfaceC5424kq1, AbstractC1321Ms abstractC1321Ms, float f, AbstractC3213c10 abstractC3213c10, AbstractC3043bL abstractC3043bL, int i);

    void S(long j, long j2, long j3, float f, AbstractC3213c10 abstractC3213c10, AbstractC3043bL abstractC3043bL, int i);

    default long Y() {
        return KZ2.f(F().C());
    }

    default long d() {
        return F().C();
    }

    void e0(AbstractC1321Ms abstractC1321Ms, long j, long j2, long j3, float f, AbstractC3213c10 abstractC3213c10, AbstractC3043bL abstractC3043bL, int i);

    void g0(InterfaceC5424kq1 interfaceC5424kq1, long j, float f, AbstractC3213c10 abstractC3213c10, AbstractC3043bL abstractC3043bL, int i);

    HD0 getLayoutDirection();

    void h0(long j, float f, float f2, long j2, long j3, float f3, AbstractC3213c10 abstractC3213c10, AbstractC3043bL abstractC3043bL, int i);

    void r(C0433Ed2 c0433Ed2, long j, long j2, float f, AbstractC3213c10 abstractC3213c10, AbstractC3043bL abstractC3043bL, int i);

    void w(long j, long j2, long j3, float f, int i, C0630Gb c0630Gb, float f2, AbstractC3043bL abstractC3043bL, int i2);

    void w0(AbstractC1321Ms abstractC1321Ms, long j, long j2, float f, AbstractC3213c10 abstractC3213c10, AbstractC3043bL abstractC3043bL, int i);

    void z0(AbstractC4099fY1 abstractC4099fY1, float f, long j, float f2, AbstractC3213c10 abstractC3213c10, AbstractC3043bL abstractC3043bL, int i);
}
