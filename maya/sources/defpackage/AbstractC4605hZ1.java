package defpackage;

/* renamed from: hZ1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4605hZ1 {
    public static final C8498x82 a = AbstractC4833iT2.o(0.0f, 0.0f, null, 7);

    public static final J92 a(long j, InterfaceC6113nb0 interfaceC6113nb0, String str, TO to, int i, int i2) {
        if ((i2 & 2) != 0) {
            interfaceC6113nb0 = a;
        }
        InterfaceC6113nb0 interfaceC6113nb02 = interfaceC6113nb0;
        if ((i2 & 4) != 0) {
            str = "ColorAnimation";
        }
        String str2 = str;
        boolean g = to.g(ZK.f(j));
        Object Q = to.Q();
        if (g || Q == OO.a) {
            AbstractC5047jL f = ZK.f(j);
            EG eg = EG.i0;
            I i3 = new I(f, 16);
            C0897Ip2 c0897Ip2 = AbstractC7936ut2.a;
            C0897Ip2 c0897Ip22 = new C0897Ip2(eg, i3);
            to.l0(c0897Ip22);
            Q = c0897Ip22;
        }
        return AbstractC1881Sc.c(new ZK(j), (C0897Ip2) Q, interfaceC6113nb02, null, str2, null, to, ((i << 3) & 896) | ((i << 6) & 57344), 8);
    }
}
