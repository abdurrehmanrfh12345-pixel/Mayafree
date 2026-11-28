package defpackage;

import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: Db2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0321Db2 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ boolean O;
    public final /* synthetic */ IW1 P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;
    public final /* synthetic */ InterfaceC1367Nd1 S;
    public final /* synthetic */ InterfaceC1367Nd1 T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ InterfaceC1367Nd1 X;
    public final /* synthetic */ InterfaceC7329sT Y;
    public final /* synthetic */ C6675pq2 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0321Db2(boolean z, IW1 iw1, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, InterfaceC1367Nd1 interfaceC1367Nd17, InterfaceC1367Nd1 interfaceC1367Nd18, AS as, C6675pq2 c6675pq2) {
        super(2);
        this.O = z;
        this.P = iw1;
        this.Q = interfaceC1367Nd1;
        this.R = interfaceC1367Nd12;
        this.S = interfaceC1367Nd13;
        this.T = interfaceC1367Nd14;
        this.U = interfaceC1367Nd15;
        this.V = interfaceC1367Nd16;
        this.W = interfaceC1367Nd17;
        this.X = interfaceC1367Nd18;
        this.Y = as;
        this.Z = c6675pq2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x03aa, code lost:
    
        if (defpackage.TX2.b(r7.Q(), java.lang.Integer.valueOf(r7)) == false) goto L57;
     */
    @Override // defpackage.InterfaceC0959Jf0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(Object obj, Object obj2) {
        int i;
        int i2;
        C9113zb1 c9113zb1;
        IW1 iw1;
        int i3;
        C6060nO c6060nO;
        C9113zb1 c9113zb12;
        String str;
        C6060nO c6060nO2;
        IW1 iw12;
        int i4;
        int i5;
        TO to = (TO) obj;
        if ((((Number) obj2).intValue() & 11) == 2 && to.F()) {
            to.V();
        } else {
            to.b0(185911244);
            C9113zb1 c9113zb13 = C9113zb1.b;
            if (this.O) {
                AbstractC4508hB0.b(0, to);
                AbstractC8216w03.a(to, d.f(c9113zb13, 10));
            }
            to.r(false);
            C2553Yo c2553Yo = C7363sb1.Y;
            C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, c2553Yo, to, 48);
            int i6 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, c9113zb13);
            KO.f.getClass();
            InterfaceC0439Ef0 interfaceC0439Ef0 = JO.b;
            boolean z = to.a instanceof InterfaceC1693Qh;
            if (!z) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(interfaceC0439Ef0);
            } else {
                to.o0();
            }
            C6060nO c6060nO3 = JO.f;
            YQ2.c(to, c6060nO3, b);
            C6060nO c6060nO4 = JO.e;
            YQ2.c(to, c6060nO4, n);
            C6060nO c6060nO5 = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i6))) {
                AbstractC4244g8.n(i6, to, i6, c6060nO5);
            }
            C6060nO c6060nO6 = JO.d;
            YQ2.c(to, c6060nO6, h);
            String str2 = "invalid weight 1.0; must be greater than zero";
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
            C3841eW2 c3841eW2 = AbstractC3385ci.c;
            C2449Xo c2449Xo = C7363sb1.a0;
            C7547tL a = AbstractC7047rL.a(c3841eW2, c2449Xo, to, 0);
            int i7 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, layoutWeightElement);
            if (!z) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(interfaceC0439Ef0);
            } else {
                to.o0();
            }
            YQ2.c(to, c6060nO3, a);
            YQ2.c(to, c6060nO4, n2);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i7))) {
                AbstractC4244g8.n(i7, to, i7, c6060nO5);
            }
            YQ2.c(to, c6060nO6, h2);
            InterfaceC1367Nd1 interfaceC1367Nd1 = this.Q;
            String g = p13.g(((Boolean) interfaceC1367Nd1.getValue()).booleanValue() ? R.string.settings_voice_subagents_custom : R.string.settings_voice_subagents_default, to);
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            long j = C1589Ph.c().p;
            C1779Rc1 c1779Rc1 = C1779Rc1.T;
            C2553Yo c2553Yo2 = c2553Yo;
            AbstractC2020Tk2.b(g, null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c1779Rc1.w(), to, 0, 0, 65530);
            String g2 = p13.g(R.string.settings_voice_subagents_applies, to);
            c1589Ph.a();
            AbstractC2020Tk2.b(g2, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.D(), to, 0, 0, 65530);
            to.r(true);
            boolean booleanValue = ((Boolean) interfaceC1367Nd1.getValue()).booleanValue();
            IW1 iw13 = this.P;
            C6916qo1 c6916qo1 = new C6916qo1(22, iw13, interfaceC1367Nd1);
            c1589Ph.a();
            long j2 = C1589Ph.c().k;
            c1589Ph.a();
            IW1 iw14 = iw13;
            AbstractC6028nG.h(booleanValue, c6916qo1, null, null, false, AbstractC5285kH2.e(j2, ZK.b(0.4f, C1589Ph.c().k), 0L, 0L, 0L, 0L, to, 65532), null, to, 0, 92);
            to.r(true);
            AbstractC8216w03.a(to, d.f(c9113zb13, 10));
            to.b0(185949477);
            if (((Boolean) interfaceC1367Nd1.getValue()).booleanValue()) {
                to.r(false);
                String g3 = p13.g(R.string.settings_voice_subagents_order_note, to);
                c1589Ph.a();
                AbstractC2020Tk2.b(g3, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c1779Rc1.y(), to, 0, 0, 65530);
                String h3 = IB0.h(c9113zb13, 4, to, R.string.settings_voice_subagents_applies_next, to);
                c1589Ph.a();
                AbstractC2020Tk2.b(h3, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c1779Rc1.y(), to, 0, 0, 65530);
                float f = 12;
                String h4 = IB0.h(c9113zb13, f, to, R.string.settings_voice_subagents_how_used, to);
                c1589Ph.a();
                C9113zb1 c9113zb14 = c9113zb13;
                AbstractC2020Tk2.b(h4, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c1779Rc1.w(), to, 0, 0, 65530);
                float f2 = 6;
                AbstractC8216w03.a(to, d.f(c9113zb14, f2));
                to.b0(186008609);
                Iterator it = EnumC5114jb2.S.iterator();
                while (it.hasNext()) {
                    EnumC5114jb2 enumC5114jb2 = (EnumC5114jb2) it.next();
                    InterfaceC0216Cb1 d = d.d(c9113zb14, 1.0f);
                    InterfaceC1367Nd1 interfaceC1367Nd12 = this.R;
                    IW1 iw15 = iw14;
                    InterfaceC0216Cb1 o = a.o(androidx.compose.foundation.a.e(d, false, null, null, new C0217Cb2(enumC5114jb2, iw15, interfaceC1367Nd12, 0), 7), 0.0f, f2, 1);
                    C2553Yo c2553Yo3 = c2553Yo2;
                    C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.a, c2553Yo3, to, 48);
                    int i8 = to.P;
                    InterfaceC3431ct1 n3 = to.n();
                    InterfaceC0216Cb1 h5 = CP0.h(to, o);
                    KO.f.getClass();
                    InterfaceC0439Ef0 interfaceC0439Ef02 = JO.b;
                    if (!z) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to.f0();
                    if (to.O) {
                        to.m(interfaceC0439Ef02);
                    } else {
                        to.o0();
                    }
                    C6060nO c6060nO7 = JO.f;
                    YQ2.c(to, c6060nO7, b2);
                    C6060nO c6060nO8 = JO.e;
                    YQ2.c(to, c6060nO8, n3);
                    C6060nO c6060nO9 = JO.g;
                    if (to.O) {
                        c6060nO = c6060nO7;
                    } else {
                        c6060nO = c6060nO7;
                    }
                    AbstractC4244g8.n(i8, to, i8, c6060nO9);
                    C6060nO c6060nO10 = JO.d;
                    YQ2.c(to, c6060nO10, h5);
                    boolean z2 = ((EnumC5114jb2) interfaceC1367Nd12.getValue()) == enumC5114jb2;
                    C0217Cb2 c0217Cb2 = new C0217Cb2(enumC5114jb2, iw15, interfaceC1367Nd12, 1);
                    C1589Ph c1589Ph2 = C1589Ph.a;
                    c1589Ph2.a();
                    long j3 = C1589Ph.c().k;
                    long j4 = ZK.h;
                    C4547hL c4547hL = (C4547hL) to.l(AbstractC4798iL.a);
                    c2553Yo2 = c2553Yo3;
                    C9021zE1 c9021zE1 = c4547hL.T;
                    if (c9021zE1 == null) {
                        float f3 = BE1.a;
                        c6060nO2 = c6060nO9;
                        c9113zb12 = c9113zb14;
                        str = str2;
                        iw12 = iw15;
                        c9021zE1 = new C9021zE1(AbstractC4798iL.c(c4547hL, 26), AbstractC4798iL.c(c4547hL, 19), ZK.b(0.38f, AbstractC4798iL.c(c4547hL, 18)), ZK.b(0.38f, AbstractC4798iL.c(c4547hL, 18)));
                        c4547hL.T = c9021zE1;
                    } else {
                        c9113zb12 = c9113zb14;
                        str = str2;
                        c6060nO2 = c6060nO9;
                        iw12 = iw15;
                    }
                    if (j3 == 16) {
                        j3 = c9021zE1.a;
                    }
                    C6060nO c6060nO11 = c6060nO2;
                    C6060nO c6060nO12 = c6060nO;
                    IW1 iw16 = iw12;
                    AE1.a(z2, c0217Cb2, null, false, new C9021zE1(j3, j4 != 16 ? j4 : c9021zE1.b, j4 != 16 ? j4 : c9021zE1.c, j4 != 16 ? j4 : c9021zE1.d), null, to, 0);
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException(str.toString());
                    }
                    LayoutWeightElement layoutWeightElement2 = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
                    C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.c, c2449Xo, to, 0);
                    int i9 = to.P;
                    InterfaceC3431ct1 n4 = to.n();
                    InterfaceC0216Cb1 h6 = CP0.h(to, layoutWeightElement2);
                    if (!z) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to.f0();
                    if (to.O) {
                        to.m(interfaceC0439Ef02);
                    } else {
                        to.o0();
                    }
                    YQ2.c(to, c6060nO12, a2);
                    YQ2.c(to, c6060nO8, n4);
                    if (to.O || !TX2.b(to.Q(), Integer.valueOf(i9))) {
                        AbstractC4244g8.n(i9, to, i9, c6060nO11);
                    }
                    YQ2.c(to, c6060nO10, h6);
                    int ordinal = enumC5114jb2.ordinal();
                    if (ordinal == 0) {
                        i4 = R.string.settings_voice_subagents_spread_best;
                    } else if (ordinal == 1) {
                        i4 = R.string.settings_voice_subagents_spread_ranked;
                    } else {
                        if (ordinal != 2) {
                            throw new RuntimeException();
                        }
                        i4 = R.string.settings_voice_subagents_spread_parallel;
                    }
                    String g4 = p13.g(i4, to);
                    c1589Ph2.a();
                    float f4 = f2;
                    AbstractC2020Tk2.b(g4, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c1779Rc1.w(), to, 0, 0, 65530);
                    int ordinal2 = enumC5114jb2.ordinal();
                    if (ordinal2 == 0) {
                        i5 = R.string.settings_voice_subagents_spread_best_note;
                    } else if (ordinal2 == 1) {
                        i5 = R.string.settings_voice_subagents_spread_ranked_note;
                    } else {
                        if (ordinal2 != 2) {
                            throw new RuntimeException();
                        }
                        i5 = R.string.settings_voice_subagents_spread_parallel_note;
                    }
                    String g5 = p13.g(i5, to);
                    c1589Ph2.a();
                    AbstractC2020Tk2.b(g5, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.D(), to, 0, 0, 65530);
                    to.r(true);
                    to.r(true);
                    iw14 = iw16;
                    f2 = f4;
                    str2 = str;
                    c9113zb14 = c9113zb12;
                }
                C9113zb1 c9113zb15 = c9113zb14;
                IW1 iw17 = iw14;
                to.r(false);
                to.b0(186037461);
                InterfaceC1367Nd1 interfaceC1367Nd13 = this.S;
                List list = (List) interfaceC1367Nd13.getValue();
                if ((list instanceof Collection) && list.isEmpty()) {
                    i2 = 2;
                    i = 0;
                } else {
                    Iterator it2 = list.iterator();
                    i = 0;
                    while (it2.hasNext()) {
                        if (((C4363gb2) it2.next()).g && (i = i + 1) < 0) {
                            TK.r();
                            throw null;
                        }
                    }
                    i2 = 2;
                }
                if (i < i2) {
                    String g6 = p13.g(R.string.settings_voice_subagents_one_enabled, to);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g6, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.D(), to, 0, 0, 65530);
                }
                to.r(false);
                C9113zb1 c9113zb16 = c9113zb15;
                AbstractC8216w03.a(to, d.f(c9113zb16, f));
                to.b0(186047857);
                Iterator it3 = ((List) interfaceC1367Nd13.getValue()).iterator();
                int i10 = 0;
                while (true) {
                    boolean hasNext = it3.hasNext();
                    Object obj3 = OO.a;
                    InterfaceC1367Nd1 interfaceC1367Nd14 = this.T;
                    InterfaceC1367Nd1 interfaceC1367Nd15 = this.W;
                    if (hasNext) {
                        Object next = it3.next();
                        int i11 = i10 + 1;
                        if (i10 < 0) {
                            TK.s();
                            throw null;
                        }
                        C4363gb2 c4363gb2 = (C4363gb2) next;
                        Integer num = (Integer) interfaceC1367Nd14.getValue();
                        if (num != null && num.intValue() == i10) {
                            to.b0(-1390227277);
                            C5689lu0 c5689lu0 = new C5689lu0(interfaceC1367Nd13, i10, iw17, interfaceC1367Nd14, 1);
                            to.b0(232258821);
                            Object Q = to.Q();
                            if (Q == obj3) {
                                Q = new C6348oX1(interfaceC1367Nd14, 23);
                                to.l0(Q);
                            }
                            to.r(false);
                            AbstractC4508hB0.c(iw17, c4363gb2, c5689lu0, (InterfaceC0439Ef0) Q, to, 3080, 0);
                            to.r(false);
                            iw1 = iw17;
                            c9113zb1 = c9113zb16;
                        } else {
                            to.b0(-1389819565);
                            boolean z3 = i10 > 0;
                            boolean z4 = i10 < TK.l((List) interfaceC1367Nd13.getValue());
                            InterfaceC1367Nd1 interfaceC1367Nd16 = this.U;
                            boolean b3 = TX2.b((String) interfaceC1367Nd16.getValue(), c4363gb2.a);
                            InterfaceC1367Nd1 interfaceC1367Nd17 = this.V;
                            C1727Qp1 c1727Qp1 = (C1727Qp1) ((Map) interfaceC1367Nd17.getValue()).get(c4363gb2.a);
                            IW1 iw18 = iw17;
                            C5939mu0 c5939mu0 = new C5939mu0(i10, 1, interfaceC1367Nd13, iw18);
                            c9113zb1 = c9113zb16;
                            C6189nu0 c6189nu0 = new C6189nu0(i10, 2, interfaceC1367Nd13, iw18);
                            C6189nu0 c6189nu02 = new C6189nu0(i10, 3, interfaceC1367Nd13, iw18);
                            to.b0(232287959);
                            boolean e = to.e(i10);
                            iw1 = iw18;
                            Object Q2 = to.Q();
                            if (e || Q2 == obj3) {
                                Q2 = new C6439ou0(i10, interfaceC1367Nd14, interfaceC1367Nd15, 1);
                                to.l0(Q2);
                            }
                            InterfaceC0439Ef0 interfaceC0439Ef03 = (InterfaceC0439Ef0) Q2;
                            to.r(false);
                            to.b0(232290309);
                            boolean g7 = to.g(c4363gb2);
                            Object Q3 = to.Q();
                            if (g7 || Q3 == obj3) {
                                i3 = 3;
                                Q3 = new VZ1(i3, c4363gb2, this.X);
                                to.l0(Q3);
                            } else {
                                i3 = 3;
                            }
                            to.r(false);
                            AbstractC4508hB0.e(c4363gb2, i11, z3, z4, b3, c1727Qp1, c5939mu0, c6189nu0, c6189nu02, interfaceC0439Ef03, (InterfaceC0439Ef0) Q3, new C6468p1(c4363gb2, (AS) this.Y, interfaceC1367Nd16, iw1, this.Z, interfaceC1367Nd17), to, 0, 0);
                            to.r(false);
                        }
                        C9113zb1 c9113zb17 = c9113zb1;
                        AbstractC8216w03.a(to, d.f(c9113zb17, 8));
                        c9113zb16 = c9113zb17;
                        i10 = i11;
                        iw17 = iw1;
                    } else {
                        IW1 iw19 = iw17;
                        C9113zb1 c9113zb18 = c9113zb16;
                        to.r(false);
                        if (((Boolean) interfaceC1367Nd15.getValue()).booleanValue()) {
                            to.b0(1474023524);
                            C6689pu0 c6689pu0 = new C6689pu0(1, interfaceC1367Nd13, interfaceC1367Nd15, iw19);
                            to.b0(186101538);
                            Object Q4 = to.Q();
                            if (Q4 == obj3) {
                                Q4 = new C6348oX1(interfaceC1367Nd15, 24);
                                to.l0(Q4);
                            }
                            to.r(false);
                            AbstractC4508hB0.c(iw19, null, c6689pu0, (InterfaceC0439Ef0) Q4, to, 3080, 2);
                            to.r(false);
                        } else {
                            Object h7 = AbstractC4244g8.h(1474236649, 186105014, to);
                            if (h7 == obj3) {
                                h7 = new C3131bh(interfaceC1367Nd15, interfaceC1367Nd14, 16);
                                to.l0(h7);
                            }
                            to.r(false);
                            AbstractC6028nG.g((InterfaceC0439Ef0) h7, d.d(c9113zb18, 1.0f), false, null, null, null, null, null, null, AbstractC3055bO.a, to, 805306422, 508);
                            to.r(false);
                        }
                    }
                }
            } else {
                String g8 = p13.g(R.string.settings_voice_subagents_default_note, to);
                c1589Ph.a();
                AbstractC2020Tk2.b(g8, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c1779Rc1.y(), to, 0, 0, 65530);
                to.r(false);
            }
        }
        return C0589Fq2.a;
    }
}
