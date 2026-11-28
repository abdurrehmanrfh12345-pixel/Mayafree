package defpackage;

/* renamed from: Af0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0023Af0 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O = 0;
    public final /* synthetic */ C4628hf0 P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;
    public final /* synthetic */ String R;
    public final /* synthetic */ C0204By1 S;
    public final /* synthetic */ InterfaceC7329sT T;
    public final /* synthetic */ InterfaceC1367Nd1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0023Af0(InterfaceC7329sT interfaceC7329sT, InterfaceC1367Nd1 interfaceC1367Nd1, C0204By1 c0204By1, String str, C4628hf0 c4628hf0, InterfaceC1367Nd1 interfaceC1367Nd12) {
        super(0);
        this.T = interfaceC7329sT;
        this.Q = interfaceC1367Nd1;
        this.S = c0204By1;
        this.R = str;
        this.P = c4628hf0;
        this.U = interfaceC1367Nd12;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                this.Q.setValue(null);
                C4628hf0 c4628hf0 = this.P;
                AbstractC7574tR2.d(this.T, this.U, AbstractC5894mj.s("friend:", c4628hf0.a), new C9128zf0(this.S, c4628hf0, this.R, (CS) null));
                return C0589Fq2.a;
            case 1:
                this.Q.setValue(null);
                C4628hf0 c4628hf02 = this.P;
                AbstractC7574tR2.d(this.T, this.U, AbstractC5894mj.s("friend:", c4628hf02.a), new C9128zf0(this.R, this.S, c4628hf02, (CS) null));
                return C0589Fq2.a;
            default:
                this.Q.setValue(0);
                KX2.d(this.T, null, 0, new C1651Pw1(this.S, this.R, this.P, this.U, null), 3);
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0023Af0(C4628hf0 c4628hf0, InterfaceC1367Nd1 interfaceC1367Nd1, C0204By1 c0204By1, String str, AS as, InterfaceC1367Nd1 interfaceC1367Nd12) {
        super(0);
        this.P = c4628hf0;
        this.Q = interfaceC1367Nd1;
        this.S = c0204By1;
        this.R = str;
        this.T = as;
        this.U = interfaceC1367Nd12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0023Af0(C4628hf0 c4628hf0, InterfaceC1367Nd1 interfaceC1367Nd1, String str, C0204By1 c0204By1, AS as, InterfaceC1367Nd1 interfaceC1367Nd12) {
        super(0);
        this.P = c4628hf0;
        this.Q = interfaceC1367Nd1;
        this.R = str;
        this.S = c0204By1;
        this.T = as;
        this.U = interfaceC1367Nd12;
    }
}
