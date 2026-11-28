package defpackage;

/* renamed from: lX1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5598lX1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ IW1 R;
    public final /* synthetic */ InterfaceC1367Nd1 S;
    public final /* synthetic */ InterfaceC1367Nd1 T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ InterfaceC1367Nd1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5598lX1(IW1 iw1, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, CS cs) {
        super(2, cs);
        this.R = iw1;
        this.S = interfaceC1367Nd1;
        this.T = interfaceC1367Nd12;
        this.U = interfaceC1367Nd13;
        this.V = interfaceC1367Nd14;
        this.W = interfaceC1367Nd15;
        this.X = interfaceC1367Nd16;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C5598lX1 c5598lX1 = (C5598lX1) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c5598lX1.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C5598lX1(this.R, this.S, this.T, this.U, this.V, this.W, this.X, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        IW1 iw1 = this.R;
        String E = iw1.E("maps_api_key");
        if (E == null) {
            E = "";
        }
        this.S.setValue(E);
        String E2 = iw1.E("tavily_api_key");
        String obj2 = E2 != null ? AbstractC1564Pa2.s0(E2).toString() : null;
        if (obj2 == null) {
            obj2 = "";
        }
        this.T.setValue(obj2);
        String E3 = iw1.E("brave_api_key");
        String obj3 = E3 != null ? AbstractC1564Pa2.s0(E3).toString() : null;
        if (obj3 == null) {
            obj3 = "";
        }
        this.U.setValue(obj3);
        String E4 = iw1.E("serpapi_api_key");
        String obj4 = E4 != null ? AbstractC1564Pa2.s0(E4).toString() : null;
        if (obj4 == null) {
            obj4 = "";
        }
        this.V.setValue(obj4);
        String E5 = iw1.E("pollinations_token");
        String obj5 = E5 != null ? AbstractC1564Pa2.s0(E5).toString() : null;
        this.W.setValue(obj5 != null ? obj5 : "");
        this.X.setValue(Boolean.TRUE);
        return C0589Fq2.a;
    }
}
