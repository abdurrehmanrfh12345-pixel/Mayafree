package defpackage;

import java.util.Map;

/* loaded from: classes.dex */
public final class CR0 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C8683xt P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ CR0(C8683xt c8683xt, InterfaceC1367Nd1 interfaceC1367Nd1, int i) {
        super(0);
        this.O = i;
        this.P = c8683xt;
        this.Q = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        C8683xt c8683xt = this.P;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.Q;
        switch (this.O) {
            case 0:
                Map map = WR0.a;
                interfaceC1367Nd1.setValue(c8683xt);
                return c0589Fq2;
            case 1:
                Map map2 = WR0.a;
                interfaceC1367Nd1.setValue(c8683xt);
                return c0589Fq2;
            default:
                interfaceC1367Nd1.setValue(c8683xt);
                return c0589Fq2;
        }
    }
}
