package defpackage;

import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;

/* renamed from: Bb2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0113Bb2 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C4363gb2 P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ InterfaceC0439Ef0 R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ InterfaceC0439Ef0 T;
    public final /* synthetic */ InterfaceC0439Ef0 U;
    public final /* synthetic */ InterfaceC0439Ef0 V;
    public final /* synthetic */ InterfaceC0543Ff0 W;
    public final /* synthetic */ InterfaceC0439Ef0 X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ C1727Qp1 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0113Bb2(int i, C4363gb2 c4363gb2, boolean z, C6189nu0 c6189nu0, boolean z2, C6189nu0 c6189nu02, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0439Ef0 interfaceC0439Ef02, C5939mu0 c5939mu0, C6468p1 c6468p1, boolean z3, C1727Qp1 c1727Qp1) {
        super(3);
        this.O = i;
        this.P = c4363gb2;
        this.Q = z;
        this.R = c6189nu0;
        this.S = z2;
        this.T = c6189nu02;
        this.U = interfaceC0439Ef0;
        this.V = interfaceC0439Ef02;
        this.W = c5939mu0;
        this.X = c6468p1;
        this.Y = z3;
        this.Z = c1727Qp1;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x046a  */
    @Override // defpackage.InterfaceC1063Kf0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(Object obj, Object obj2, Object obj3) {
        C0995Jo0 c0995Jo0;
        C6060nO c6060nO;
        C6060nO c6060nO2;
        C4363gb2 c4363gb2;
        String X;
        String str;
        C0995Jo0 c0995Jo02;
        C6060nO c6060nO3;
        C6060nO c6060nO4;
        long j;
        TO to;
        TO to2 = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
            to2.V();
        } else {
            String g = p13.g(R.string.settings_voice_subagents_model_default, to2);
            C9113zb1 c9113zb1 = C9113zb1.b;
            float f = 12;
            float f2 = 10;
            InterfaceC0216Cb1 q = a.q(c9113zb1, f, f2, f, 0.0f, 8);
            C2553Yo c2553Yo = C7363sb1.X;
            C7562tO2 c7562tO2 = AbstractC3385ci.a;
            C8803yM1 b = AbstractC8553xM1.b(c7562tO2, c2553Yo, to2, 48);
            int i = to2.P;
            InterfaceC3431ct1 n = to2.n();
            InterfaceC0216Cb1 h = CP0.h(to2, q);
            KO.f.getClass();
            C0995Jo0 c0995Jo03 = JO.b;
            boolean z = to2.a instanceof InterfaceC1693Qh;
            if (!z) {
                AbstractC7216s03.c();
                throw null;
            }
            to2.f0();
            if (to2.O) {
                to2.m(c0995Jo03);
            } else {
                to2.o0();
            }
            C6060nO c6060nO5 = JO.f;
            YQ2.c(to2, c6060nO5, b);
            C6060nO c6060nO6 = JO.e;
            YQ2.c(to2, c6060nO6, n);
            C6060nO c6060nO7 = JO.g;
            if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i))) {
                AbstractC4244g8.n(i, to2, i, c6060nO7);
            }
            C6060nO c6060nO8 = JO.d;
            YQ2.c(to2, c6060nO8, h);
            AM1 am1 = AM1.a;
            String m = AbstractC5894mj.m(new StringBuilder(), this.O, ".");
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            AbstractC2020Tk2.b(m, a.q(c9113zb1, 0.0f, 0.0f, 6, 0.0f, 11), C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.D(), to2, 48, 0, 65528);
            InterfaceC0216Cb1 a = am1.a(true);
            C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to2, 0);
            int i2 = to2.P;
            InterfaceC3431ct1 n2 = to2.n();
            InterfaceC0216Cb1 h2 = CP0.h(to2, a);
            if (!z) {
                AbstractC7216s03.c();
                throw null;
            }
            to2.f0();
            if (to2.O) {
                c0995Jo0 = c0995Jo03;
                to2.m(c0995Jo0);
            } else {
                c0995Jo0 = c0995Jo03;
                to2.o0();
            }
            YQ2.c(to2, c6060nO5, a2);
            YQ2.c(to2, c6060nO6, n2);
            if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i2))) {
                c6060nO = c6060nO7;
                AbstractC4244g8.n(i2, to2, i2, c6060nO);
                c6060nO2 = c6060nO8;
            } else {
                c6060nO2 = c6060nO8;
                c6060nO = c6060nO7;
            }
            YQ2.c(to2, c6060nO2, h2);
            String g2 = p13.g(R.string.settings_voice_common_unnamed, to2);
            C4363gb2 c4363gb22 = this.P;
            String str2 = c4363gb22.b;
            if (!AbstractC2396Xa2.p(str2)) {
                g2 = str2;
            }
            c1589Ph.a();
            C6060nO c6060nO9 = c6060nO2;
            C6060nO c6060nO10 = c6060nO;
            C0995Jo0 c0995Jo04 = c0995Jo0;
            AbstractC2020Tk2.b(g2, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f), to2, 0, 0, 65530);
            if (c4363gb22.b()) {
                X = "Gemini";
            } else if (c4363gb22.a()) {
                X = "Anthropic";
            } else {
                c4363gb2 = c4363gb22;
                X = AbstractC1564Pa2.X("https://", c4363gb2.c);
                str = c4363gb2.e;
                if (AbstractC2396Xa2.p(str)) {
                    str = g;
                }
                c1589Ph.a();
                C4363gb2 c4363gb23 = c4363gb2;
                AbstractC2020Tk2.b(X + "  ·  " + ((Object) str), null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.D(), to2, 0, 0, 65530);
                to2.r(true);
                to2.r(true);
                InterfaceC0216Cb1 n3 = a.n(c9113zb1, f, 4);
                C2553Yo c2553Yo2 = C7363sb1.Y;
                C8803yM1 b2 = AbstractC8553xM1.b(c7562tO2, c2553Yo2, to2, 48);
                int i3 = to2.P;
                InterfaceC3431ct1 n4 = to2.n();
                InterfaceC0216Cb1 h3 = CP0.h(to2, n3);
                if (z) {
                    AbstractC7216s03.c();
                    throw null;
                }
                to2.f0();
                if (to2.O) {
                    c0995Jo02 = c0995Jo04;
                    to2.m(c0995Jo02);
                } else {
                    c0995Jo02 = c0995Jo04;
                    to2.o0();
                }
                YQ2.c(to2, c6060nO5, b2);
                YQ2.c(to2, c6060nO6, n4);
                if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i3))) {
                    c6060nO3 = c6060nO10;
                    AbstractC4244g8.n(i3, to2, i3, c6060nO3);
                    c6060nO4 = c6060nO9;
                } else {
                    c6060nO4 = c6060nO9;
                    c6060nO3 = c6060nO10;
                }
                YQ2.c(to2, c6060nO4, h3);
                AbstractC4508hB0.g("↑", this.Q, this.R, to2, 6);
                AbstractC4508hB0.g("↓", this.S, this.T, to2, 6);
                float f3 = 36;
                C6060nO c6060nO11 = c6060nO4;
                C6060nO c6060nO12 = c6060nO3;
                C0995Jo0 c0995Jo05 = c0995Jo02;
                LU2.a(this.U, d.l(c9113zb1, f3), false, null, null, AbstractC3055bO.e, to2, 196656, 28);
                LU2.a(this.V, d.l(c9113zb1, f3), false, null, null, AbstractC3055bO.f, to2, 196656, 28);
                AbstractC8216w03.a(to2, am1.a(true));
                c1589Ph.a();
                long j2 = C1589Ph.c().k;
                c1589Ph.a();
                AbstractC6028nG.h(c4363gb23.g, this.W, null, null, false, AbstractC5285kH2.e(j2, ZK.b(0.4f, C1589Ph.c().k), 0L, 0L, 0L, 0L, to2, 65532), null, to2, 0, 92);
                to2.r(true);
                InterfaceC0216Cb1 q2 = a.q(c9113zb1, f, 0.0f, f, 8, 2);
                C8803yM1 b3 = AbstractC8553xM1.b(c7562tO2, c2553Yo2, to2, 48);
                int i4 = to2.P;
                InterfaceC3431ct1 n5 = to2.n();
                InterfaceC0216Cb1 h4 = CP0.h(to2, q2);
                if (!z) {
                    AbstractC7216s03.c();
                    throw null;
                }
                to2.f0();
                if (to2.O) {
                    to2.m(c0995Jo05);
                } else {
                    to2.o0();
                }
                YQ2.c(to2, c6060nO5, b3);
                YQ2.c(to2, c6060nO6, n5);
                if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i4))) {
                    AbstractC4244g8.n(i4, to2, i4, c6060nO12);
                }
                YQ2.c(to2, c6060nO11, h4);
                boolean z2 = this.Y;
                AbstractC6028nG.g(this.X, null, !z2, null, null, null, null, null, null, AbstractC1416Np2.o(475010347, to2, new C8135vh(z2, 4)), to2, 805306368, 506);
                to2.b0(-1025239314);
                C1727Qp1 c1727Qp1 = this.Z;
                if (c1727Qp1 == null) {
                    to = to2;
                } else {
                    AbstractC8216w03.a(to2, d.p(c9113zb1, f2));
                    String str3 = (String) c1727Qp1.O;
                    if (((Boolean) c1727Qp1.N).booleanValue()) {
                        c1589Ph.a();
                        j = C1589Ph.c().q;
                    } else {
                        c1589Ph.a();
                        j = C1589Ph.c().k;
                    }
                    AbstractC2020Tk2.b(str3, am1.a(true), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.D(), to2, 0, 0, 65528);
                    to = to2;
                }
                to.r(false);
                to.r(true);
            }
            c4363gb2 = c4363gb22;
            str = c4363gb2.e;
            if (AbstractC2396Xa2.p(str)) {
            }
            c1589Ph.a();
            C4363gb2 c4363gb232 = c4363gb2;
            AbstractC2020Tk2.b(X + "  ·  " + ((Object) str), null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.D(), to2, 0, 0, 65530);
            to2.r(true);
            to2.r(true);
            InterfaceC0216Cb1 n32 = a.n(c9113zb1, f, 4);
            C2553Yo c2553Yo22 = C7363sb1.Y;
            C8803yM1 b22 = AbstractC8553xM1.b(c7562tO2, c2553Yo22, to2, 48);
            int i32 = to2.P;
            InterfaceC3431ct1 n42 = to2.n();
            InterfaceC0216Cb1 h32 = CP0.h(to2, n32);
            if (z) {
            }
        }
        return C0589Fq2.a;
    }
}
