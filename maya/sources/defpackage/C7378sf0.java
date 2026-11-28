package defpackage;

/* renamed from: sf0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7378sf0 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C5879mf0 P;
    public final /* synthetic */ C0204By1 Q;
    public final /* synthetic */ InterfaceC7329sT R;
    public final /* synthetic */ InterfaceC1367Nd1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7378sf0(C5879mf0 c5879mf0, C0204By1 c0204By1, AS as, InterfaceC1367Nd1 interfaceC1367Nd1, int i) {
        super(0);
        this.O = i;
        this.P = c5879mf0;
        this.Q = c0204By1;
        this.R = as;
        this.S = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                C5879mf0 c5879mf0 = this.P;
                AbstractC7574tR2.d(this.R, this.S, AbstractC5894mj.s("req:", c5879mf0.a), new C7128rf0(this.Q, c5879mf0, null, 0));
                return C0589Fq2.a;
            default:
                C5879mf0 c5879mf02 = this.P;
                AbstractC7574tR2.d(this.R, this.S, AbstractC5894mj.s("req:", c5879mf02.a), new C7128rf0(this.Q, c5879mf02, null, 1));
                return C0589Fq2.a;
        }
    }
}
