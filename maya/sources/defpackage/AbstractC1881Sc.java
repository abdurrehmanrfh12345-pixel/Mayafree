package defpackage;

import java.util.Map;

/* renamed from: Sc, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1881Sc {
    public static final C8498x82 a = AbstractC4833iT2.o(0.0f, 0.0f, null, 7);

    static {
        Map map = AbstractC2168Uv2.a;
        new LZ(0.1f);
        KZ2.a(0.5f, 0.5f);
        HO2.a(0.5f, 0.5f);
    }

    public static final J92 a(float f, S10 s10, String str, TO to, int i, int i2) {
        if ((i2 & 4) != 0) {
            str = "DpAnimation";
        }
        return c(new LZ(f), AbstractC7936ut2.c, s10, null, str, null, to, ((i << 3) & 896) | ((i << 6) & 57344), 8);
    }

    public static final J92 b(float f, C0793Hp2 c0793Hp2, String str, TO to, int i, int i2) {
        InterfaceC6370od interfaceC6370od;
        int i3 = i2 & 2;
        InterfaceC6370od interfaceC6370od2 = a;
        InterfaceC6370od interfaceC6370od3 = i3 != 0 ? interfaceC6370od2 : c0793Hp2;
        String str2 = (i2 & 8) != 0 ? "FloatAnimation" : str;
        if (interfaceC6370od3 == interfaceC6370od2) {
            to.b0(1125598679);
            boolean d = to.d(0.01f);
            Object Q = to.Q();
            if (d || Q == OO.a) {
                Q = AbstractC4833iT2.o(0.0f, 0.0f, Float.valueOf(0.01f), 3);
                to.l0(Q);
            }
            to.r(false);
            interfaceC6370od = (C8498x82) Q;
        } else {
            to.b0(1125708605);
            to.r(false);
            interfaceC6370od = interfaceC6370od3;
        }
        return c(Float.valueOf(f), AbstractC7936ut2.a, interfaceC6370od, Float.valueOf(0.01f), str2, null, to, (i << 3) & 57344, 0);
    }

    public static final J92 c(Object obj, C0897Ip2 c0897Ip2, InterfaceC6370od interfaceC6370od, Float f, String str, InterfaceC0543Ff0 interfaceC0543Ff0, TO to, int i, int i2) {
        Object obj2 = OO.a;
        if ((i2 & 8) != 0) {
            f = null;
        }
        Object Q = to.Q();
        if (Q == obj2) {
            Q = AbstractC6217o03.g(null, C7562tO2.d0);
            to.l0(Q);
        }
        InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q;
        Object Q2 = to.Q();
        if (Q2 == obj2) {
            Q2 = new C1569Pc(obj, c0897Ip2, f);
            to.l0(Q2);
        }
        C1569Pc c1569Pc = (C1569Pc) Q2;
        InterfaceC1367Nd1 m = AbstractC6217o03.m(interfaceC0543Ff0, to);
        if (f != null && (interfaceC6370od instanceof C8498x82)) {
            C8498x82 c8498x82 = (C8498x82) interfaceC6370od;
            if (!TX2.b(c8498x82.c, f)) {
                interfaceC6370od = new C8498x82(c8498x82.a, c8498x82.b, f);
            }
        }
        InterfaceC1367Nd1 m2 = AbstractC6217o03.m(interfaceC6370od, to);
        Object Q3 = to.Q();
        if (Q3 == obj2) {
            Q3 = AbstractC5607lZ2.a(-1, 0, 6);
            to.l0(Q3);
        }
        InterfaceC5262kC interfaceC5262kC = (InterfaceC5262kC) Q3;
        boolean i3 = ((((i & 14) ^ 6) > 4 && to.i(obj)) || (6 & i) == 4) | to.i(interfaceC5262kC);
        Object Q4 = to.Q();
        if (i3 || Q4 == obj2) {
            Q4 = new D1(4, interfaceC5262kC, obj);
            to.l0(Q4);
        }
        AbstractC6793qJ2.i((InterfaceC0439Ef0) Q4, to);
        boolean i4 = to.i(interfaceC5262kC) | to.i(c1569Pc) | to.g(m2) | to.g(m);
        Object Q5 = to.Q();
        if (i4 || Q5 == obj2) {
            Q5 = new C1777Rc(interfaceC5262kC, c1569Pc, m2, m, null);
            to.l0(Q5);
        }
        AbstractC6793qJ2.e(to, (InterfaceC0959Jf0) Q5, interfaceC5262kC);
        J92 j92 = (J92) interfaceC1367Nd1.getValue();
        return j92 == null ? c1569Pc.c : j92;
    }
}
