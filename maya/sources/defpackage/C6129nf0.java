package defpackage;

import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.List;
import java.util.Locale;

/* renamed from: nf0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6129nf0 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ C0623Fz0 O;
    public final /* synthetic */ C4628hf0 P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ InterfaceC0439Ef0 R;
    public final /* synthetic */ InterfaceC0439Ef0 S;
    public final /* synthetic */ InterfaceC0439Ef0 T;
    public final /* synthetic */ InterfaceC0439Ef0 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6129nf0(C0623Fz0 c0623Fz0, C4628hf0 c4628hf0, int i, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0439Ef0 interfaceC0439Ef02, InterfaceC0439Ef0 interfaceC0439Ef03, InterfaceC0439Ef0 interfaceC0439Ef04) {
        super(3);
        this.O = c0623Fz0;
        this.P = c4628hf0;
        this.Q = i;
        this.R = interfaceC0439Ef0;
        this.S = interfaceC0439Ef02;
        this.T = interfaceC0439Ef03;
        this.U = interfaceC0439Ef04;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        String str;
        C6060nO c6060nO;
        C6060nO c6060nO2;
        C6060nO c6060nO3;
        C6060nO c6060nO4;
        C6060nO c6060nO5;
        C0995Jo0 c0995Jo0;
        C9113zb1 c9113zb1;
        C6060nO c6060nO6;
        C0995Jo0 c0995Jo02;
        C6060nO c6060nO7;
        C6060nO c6060nO8;
        InterfaceC1367Nd1 interfaceC1367Nd1;
        C0995Jo0 c0995Jo03;
        C6060nO c6060nO9;
        TO to = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
            to.V();
        } else {
            C2553Yo c2553Yo = C7363sb1.Y;
            C2525Yh g = AbstractC3385ci.g(12);
            C9113zb1 c9113zb12 = C9113zb1.b;
            C8803yM1 b = AbstractC8553xM1.b(g, c2553Yo, to, 54);
            int i = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, c9113zb12);
            KO.f.getClass();
            C0995Jo0 c0995Jo04 = JO.b;
            boolean z = to.a instanceof InterfaceC1693Qh;
            if (!z) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo04);
            } else {
                to.o0();
            }
            C6060nO c6060nO10 = JO.f;
            YQ2.c(to, c6060nO10, b);
            C6060nO c6060nO11 = JO.e;
            YQ2.c(to, c6060nO11, n);
            C6060nO c6060nO12 = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i))) {
                AbstractC4244g8.n(i, to, i, c6060nO12);
            }
            C6060nO c6060nO13 = JO.d;
            YQ2.c(to, c6060nO13, h);
            AM1 am1 = AM1.a;
            C4628hf0 c4628hf0 = this.P;
            String str2 = c4628hf0.b;
            boolean p = AbstractC2396Xa2.p(str2);
            String str3 = c4628hf0.a;
            if (p) {
                str2 = str3;
            }
            int i2 = 0;
            while (true) {
                if (i2 >= str2.length()) {
                    str = "?";
                    break;
                }
                int codePointAt = str2.codePointAt(i2);
                if (Character.isLetterOrDigit(codePointAt)) {
                    str = new String(Character.toChars(codePointAt)).toUpperCase(Locale.ROOT);
                    break;
                }
                i2 += Character.charCount(codePointAt);
            }
            List list = C0651Gg0.H;
            int size = list.size();
            long j = ((ZK) list.get(size <= 0 ? 0 : Math.floorMod(str3.hashCode(), size))).a;
            NB1 nb1 = c4628hf0.c;
            String str4 = str3;
            AbstractC4331gT2.b(str, j, AbstractC4331gT2.d(nb1), EnumC1290Mk0.R, null, c4628hf0.c, to, 3072, 16);
            InterfaceC0216Cb1 a = am1.a(true);
            C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
            int i3 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, a);
            if (!z) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo04);
            } else {
                to.o0();
            }
            YQ2.c(to, c6060nO10, a2);
            YQ2.c(to, c6060nO11, n2);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                c6060nO = c6060nO12;
                AbstractC4244g8.n(i3, to, i3, c6060nO);
                c6060nO2 = c6060nO13;
            } else {
                c6060nO2 = c6060nO13;
                c6060nO = c6060nO12;
            }
            YQ2.c(to, c6060nO2, h2);
            String str5 = c4628hf0.b;
            if (!AbstractC2396Xa2.p(str5)) {
                str4 = str5;
            }
            C6060nO c6060nO14 = c6060nO;
            C6060nO c6060nO15 = c6060nO2;
            AbstractC2020Tk2.b(str4, null, C0651Gg0.i, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, AbstractC0547Fg0.t, to, 0, 1575984, 55290);
            AbstractC2020Tk2.b(YS2.j(c4628hf0, to), null, (nb1 == NB1.P || nb1 == NB1.Q) ? C0651Gg0.q : C0651Gg0.k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, AbstractC0547Fg0.M, to, 0, 1575936, 57338);
            to.r(true);
            to.b0(1375346780);
            int i4 = this.Q;
            if (i4 > 0) {
                InterfaceC0216Cb1 n3 = a.n(androidx.compose.foundation.a.b(c9113zb12, C0651Gg0.n, AbstractC6304oM1.a), 8, 2);
                I61 e = AbstractC5426kr.e(C7363sb1.S, false);
                int i5 = to.P;
                InterfaceC3431ct1 n4 = to.n();
                InterfaceC0216Cb1 h3 = CP0.h(to, n3);
                if (!z) {
                    AbstractC7216s03.c();
                    throw null;
                }
                to.f0();
                if (to.O) {
                    c0995Jo03 = c0995Jo04;
                    to.m(c0995Jo03);
                } else {
                    c0995Jo03 = c0995Jo04;
                    to.o0();
                }
                YQ2.c(to, c6060nO10, e);
                YQ2.c(to, c6060nO11, n4);
                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i5))) {
                    c6060nO9 = c6060nO14;
                    AbstractC4244g8.n(i5, to, i5, c6060nO9);
                } else {
                    c6060nO9 = c6060nO14;
                }
                YQ2.c(to, c6060nO15, h3);
                String valueOf = i4 <= 0 ? null : i4 > 99 ? "99+" : String.valueOf(i4);
                if (valueOf == null) {
                    valueOf = "";
                }
                c6060nO6 = c6060nO15;
                c6060nO3 = c6060nO9;
                c6060nO5 = c6060nO10;
                c6060nO4 = c6060nO11;
                c0995Jo0 = c0995Jo03;
                c9113zb1 = c9113zb12;
                AbstractC2020Tk2.b(valueOf, null, C0651Gg0.p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0547Fg0.Q, to, 0, 1572864, 65530);
                to.r(true);
            } else {
                c6060nO3 = c6060nO14;
                c6060nO4 = c6060nO11;
                c6060nO5 = c6060nO10;
                c0995Jo0 = c0995Jo04;
                c9113zb1 = c9113zb12;
                c6060nO6 = c6060nO15;
            }
            Object k = AbstractC2628Zg2.k(1375357565, to, false);
            C0767Hj0 c0767Hj0 = OO.a;
            if (k == c0767Hj0) {
                k = AbstractC6217o03.g(Boolean.FALSE, C7562tO2.d0);
                to.l0(k);
            }
            InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) k;
            to.r(false);
            I61 e2 = AbstractC5426kr.e(C7363sb1.O, false);
            int i6 = to.P;
            InterfaceC3431ct1 n5 = to.n();
            C9113zb1 c9113zb13 = c9113zb1;
            InterfaceC0216Cb1 h4 = CP0.h(to, c9113zb13);
            if (!z) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                c0995Jo02 = c0995Jo0;
                to.m(c0995Jo02);
            } else {
                c0995Jo02 = c0995Jo0;
                to.o0();
            }
            C6060nO c6060nO16 = c6060nO5;
            YQ2.c(to, c6060nO16, e2);
            C6060nO c6060nO17 = c6060nO4;
            YQ2.c(to, c6060nO17, n5);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i6))) {
                c6060nO7 = c6060nO3;
                AbstractC4244g8.n(i6, to, i6, c6060nO7);
                c6060nO8 = c6060nO6;
            } else {
                c6060nO8 = c6060nO6;
                c6060nO7 = c6060nO3;
            }
            YQ2.c(to, c6060nO8, h4);
            L62 l62 = C7402sl0.a;
            C1854Rv0 c1854Rv0 = (C1854Rv0) C7402sl0.h.getValue();
            String g2 = p13.g(R.string.toolsui_play_more, to);
            long j2 = C0651Gg0.j;
            float f = AbstractC0443Eg0.K0;
            float f2 = AbstractC0443Eg0.L0;
            to.b0(2086097769);
            Object Q = to.Q();
            if (Q == c0767Hj0) {
                Q = new C8750y90(interfaceC1367Nd12, 6);
                to.l0(Q);
            }
            to.r(false);
            C6060nO c6060nO18 = c6060nO8;
            C6060nO c6060nO19 = c6060nO7;
            C0995Jo0 c0995Jo05 = c0995Jo02;
            AbstractC5333kT2.e(c1854Rv0, g2, j2, f, f2, (InterfaceC0439Ef0) Q, null, 0L, to, 224256, 192);
            boolean booleanValue = ((Boolean) interfaceC1367Nd12.getValue()).booleanValue();
            to.b0(2086100394);
            Object Q2 = to.Q();
            if (Q2 == c0767Hj0) {
                interfaceC1367Nd1 = interfaceC1367Nd12;
                Q2 = new C8750y90(interfaceC1367Nd1, 7);
                to.l0(Q2);
            } else {
                interfaceC1367Nd1 = interfaceC1367Nd12;
            }
            to.r(false);
            AbstractC8611xb.a(booleanValue, (InterfaceC0439Ef0) Q2, androidx.compose.foundation.a.b(c9113zb13, C0651Gg0.c, PO2.a), 0L, null, null, null, 0L, 0.0f, 0.0f, null, AbstractC1416Np2.o(-1639721580, to, new C8131vg((Object) this.R, (Object) this.S, interfaceC1367Nd1, 11, false)), to, 48, 48, 2040);
            to.r(true);
            to.r(true);
            float f3 = 8;
            C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.g(f3), C7363sb1.X, to, 6);
            int i7 = to.P;
            InterfaceC3431ct1 n6 = to.n();
            InterfaceC0216Cb1 h5 = CP0.h(to, c9113zb13);
            if (!z) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo05);
            } else {
                to.o0();
            }
            YQ2.c(to, c6060nO16, b2);
            YQ2.c(to, c6060nO17, n6);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i7))) {
                AbstractC4244g8.n(i7, to, i7, c6060nO19);
            }
            YQ2.c(to, c6060nO18, h5);
            String g3 = p13.g(R.string.toolsui_play_message, to);
            C1914Sk0 c1914Sk0 = AbstractC2018Tk0.m;
            InterfaceC0216Cb1 a3 = am1.a(true);
            float f4 = AbstractC0443Eg0.k0;
            AbstractC8582xT2.f(g3, this.T, c1914Sk0, d.h(a3, f4, 0.0f, 2), false, false, new C9169zp1(f3, f3, f3, f3), to, 1573248, 48);
            String g4 = p13.g(R.string.toolsui_play_invite, to);
            C1914Sk0 c1914Sk02 = AbstractC2018Tk0.j;
            InterfaceC0216Cb1 h6 = d.h(am1.a(true), f4, 0.0f, 2);
            C0623Fz0 c0623Fz0 = this.O;
            AbstractC8582xT2.f(g4, this.U, c1914Sk02, h6, c0623Fz0 == null, false, new C9169zp1(f3, f3, f3, f3), to, 1573248, 32);
            to.r(true);
            if (c0623Fz0 != null) {
                AbstractC8082vT2.d(YS2.g(c0623Fz0.f, true, c0623Fz0.j, to), null, false, to, 0, 6);
            }
        }
        return C0589Fq2.a;
    }
}
