package defpackage;

/* loaded from: classes.dex */
public final class MK0 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC7329sT P;
    public final /* synthetic */ C0204By1 Q;
    public final /* synthetic */ C3299cM1 R;
    public final /* synthetic */ InterfaceC1367Nd1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MK0(AS as, C0204By1 c0204By1, C3299cM1 c3299cM1, InterfaceC1367Nd1 interfaceC1367Nd1, int i) {
        super(1);
        this.O = i;
        this.P = as;
        this.Q = c0204By1;
        this.R = c3299cM1;
        this.S = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                InterfaceC1367Nd1 interfaceC1367Nd1 = this.S;
                KX2.d(this.P, null, 0, new LK0(this.Q, (C4628hf0) obj, this.R, interfaceC1367Nd1, null), 3);
                return C0589Fq2.a;
            default:
                InterfaceC1367Nd1 interfaceC1367Nd12 = this.S;
                KX2.d(this.P, null, 0, new C4458gz1(this.Q, this.R, (String) obj, interfaceC1367Nd12, null), 3);
                return C0589Fq2.a;
        }
    }
}
