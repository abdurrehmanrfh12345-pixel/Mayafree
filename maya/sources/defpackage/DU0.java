package defpackage;

/* loaded from: classes.dex */
public final class DU0 extends AbstractC5016jD0 implements InterfaceC1167Lf0 {
    public final /* synthetic */ IW1 O;
    public final /* synthetic */ InterfaceC7329sT P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ C5129jf1 R;
    public final /* synthetic */ C5218k10 S;
    public final /* synthetic */ InterfaceC0439Ef0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DU0(IW1 iw1, InterfaceC7329sT interfaceC7329sT, String str, C5129jf1 c5129jf1, C5218k10 c5218k10, C7450sx0 c7450sx0) {
        super(4);
        this.O = iw1;
        this.P = interfaceC7329sT;
        this.Q = str;
        this.R = c5129jf1;
        this.S = c5218k10;
        this.T = c7450sx0;
    }

    @Override // defpackage.InterfaceC1167Lf0
    public final Object q(Object obj, Object obj2, Object obj3, Object obj4) {
        ((Number) obj4).intValue();
        InterfaceC7329sT interfaceC7329sT = this.P;
        String str = this.Q;
        C5129jf1 c5129jf1 = this.R;
        C5218k10 c5218k10 = this.S;
        C9084zU0 c9084zU0 = new C9084zU0(interfaceC7329sT, str, c5129jf1, c5218k10, 15);
        C1461Ob c1461Ob = new C1461Ob((C7450sx0) this.T, interfaceC7329sT, str, c5129jf1, c5218k10);
        int i = IW1.h;
        AbstractC6603pY2.b(this.O, c9084zU0, c1461Ob, (TO) obj3, i);
        return C0589Fq2.a;
    }
}
