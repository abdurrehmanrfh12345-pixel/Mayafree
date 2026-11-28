package defpackage;

/* renamed from: tf0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7628tf0 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C4628hf0 P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7628tf0(C4628hf0 c4628hf0, InterfaceC1367Nd1 interfaceC1367Nd1, int i) {
        super(0);
        this.O = i;
        this.P = c4628hf0;
        this.Q = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                this.Q.setValue(this.P);
                return C0589Fq2.a;
            case 1:
                this.Q.setValue(new C1727Qp1("remove", this.P));
                return C0589Fq2.a;
            default:
                this.Q.setValue(new C1727Qp1("block", this.P));
                return C0589Fq2.a;
        }
    }
}
