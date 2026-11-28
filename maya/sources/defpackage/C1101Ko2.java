package defpackage;

/* renamed from: Ko2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1101Ko2 {
    public final C0897Ip2 a;
    public final C3419cq1 b = AbstractC6217o03.g(null, C7562tO2.d0);
    public final /* synthetic */ C1620Po2 c;

    public C1101Ko2(C1620Po2 c1620Po2, C0897Ip2 c0897Ip2, String str) {
        this.c = c1620Po2;
        this.a = c0897Ip2;
    }

    public final C0997Jo2 a(InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0543Ff0 interfaceC0543Ff02) {
        C3419cq1 c3419cq1 = this.b;
        C0997Jo2 c0997Jo2 = (C0997Jo2) c3419cq1.getValue();
        C1620Po2 c1620Po2 = this.c;
        if (c0997Jo2 == null) {
            Object l = interfaceC0543Ff02.l(c1620Po2.c());
            Object l2 = interfaceC0543Ff02.l(c1620Po2.c());
            C0897Ip2 c0897Ip2 = this.a;
            AbstractC7869ud abstractC7869ud = (AbstractC7869ud) c0897Ip2.a.l(l2);
            abstractC7869ud.d();
            C1412No2 c1412No2 = new C1412No2(c1620Po2, l, abstractC7869ud, c0897Ip2);
            c0997Jo2 = new C0997Jo2(this, c1412No2, interfaceC0543Ff0, interfaceC0543Ff02);
            c3419cq1.setValue(c0997Jo2);
            c1620Po2.i.add(c1412No2);
        }
        c0997Jo2.P = interfaceC0543Ff02;
        c0997Jo2.O = interfaceC0543Ff0;
        c0997Jo2.c(c1620Po2.f());
        return c0997Jo2;
    }
}
