package defpackage;

import java.util.Map;

/* loaded from: classes.dex */
public abstract class S40 {
    public static final C0897Ip2 a;
    public static final C8498x82 b;
    public static final C8498x82 c;
    public static final C8498x82 d;

    static {
        C4718i10 c4718i10 = C4718i10.T;
        C4718i10 c4718i102 = C4718i10.U;
        C0897Ip2 c0897Ip2 = AbstractC7936ut2.a;
        a = new C0897Ip2(c4718i10, c4718i102);
        b = AbstractC4833iT2.o(0.0f, 400.0f, null, 5);
        Map map = AbstractC2168Uv2.a;
        c = AbstractC4833iT2.o(0.0f, 400.0f, new C8454wy0(MX2.a(1, 1)), 1);
        d = AbstractC4833iT2.o(0.0f, 400.0f, new C0411Dy0(OX2.a(1, 1)), 1);
    }

    public static W40 a(C0793Hp2 c0793Hp2, int i) {
        InterfaceC6113nb0 interfaceC6113nb0 = c0793Hp2;
        if ((i & 1) != 0) {
            interfaceC6113nb0 = AbstractC4833iT2.o(0.0f, 400.0f, null, 5);
        }
        return new W40(new C1724Qo2(new J90(0.0f, interfaceC6113nb0), null, null, null, false, null, 62));
    }

    public static C6489p60 b(C0793Hp2 c0793Hp2, int i) {
        InterfaceC6113nb0 interfaceC6113nb0 = c0793Hp2;
        if ((i & 1) != 0) {
            interfaceC6113nb0 = AbstractC4833iT2.o(0.0f, 400.0f, null, 5);
        }
        return new C6489p60(new C1724Qo2(new J90(0.0f, interfaceC6113nb0), null, null, null, false, null, 62));
    }

    public static W40 c(C0793Hp2 c0793Hp2, float f, int i) {
        InterfaceC6113nb0 interfaceC6113nb0 = c0793Hp2;
        if ((i & 1) != 0) {
            interfaceC6113nb0 = AbstractC4833iT2.o(0.0f, 400.0f, null, 5);
        }
        return new W40(new C1724Qo2(null, null, null, new EN1(f, C0269Co2.b, interfaceC6113nb0), false, null, 55));
    }

    public static C6489p60 d(C0793Hp2 c0793Hp2, int i) {
        InterfaceC6113nb0 interfaceC6113nb0 = c0793Hp2;
        if ((i & 1) != 0) {
            Map map = AbstractC2168Uv2.a;
            interfaceC6113nb0 = AbstractC4833iT2.o(0.0f, 400.0f, new C0411Dy0(OX2.a(1, 1)), 1);
        }
        C2553Yo c2553Yo = C7363sb1.Z;
        return new C6489p60(new C1724Qo2(null, null, new C4762iC(TX2.b(c2553Yo, C7363sb1.X) ? C7363sb1.P : TX2.b(c2553Yo, c2553Yo) ? C7363sb1.V : C7363sb1.S, new C3683du(3, C4718i10.Z), interfaceC6113nb0, true), null, false, null, 59));
    }
}
