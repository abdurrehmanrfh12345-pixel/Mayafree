package defpackage;

/* renamed from: ax0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2945ax0 implements J92 {
    public Object N;
    public Object O;
    public final C0897Ip2 P;
    public final C3419cq1 Q;
    public C4884ig2 R;
    public boolean S;
    public boolean T;
    public long U;
    public final /* synthetic */ C3696dx0 V;

    public C2945ax0(C3696dx0 c3696dx0, Number number, Number number2, C0897Ip2 c0897Ip2, InterfaceC6370od interfaceC6370od) {
        this.V = c3696dx0;
        this.N = number;
        this.O = number2;
        this.P = c0897Ip2;
        this.Q = AbstractC6217o03.g(number, C7562tO2.d0);
        this.R = new C4884ig2(interfaceC6370od, c0897Ip2, this.N, this.O, null);
    }

    @Override // defpackage.J92
    public final Object getValue() {
        return this.Q.getValue();
    }
}
