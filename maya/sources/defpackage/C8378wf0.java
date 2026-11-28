package defpackage;

/* renamed from: wf0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8378wf0 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C0623Fz0 P;
    public final /* synthetic */ C0204By1 Q;
    public final /* synthetic */ InterfaceC7329sT R;
    public final /* synthetic */ InterfaceC1367Nd1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8378wf0(C0623Fz0 c0623Fz0, C0204By1 c0204By1, AS as, InterfaceC1367Nd1 interfaceC1367Nd1, int i) {
        super(0);
        this.O = i;
        this.P = c0623Fz0;
        this.Q = c0204By1;
        this.R = as;
        this.S = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                C0623Fz0 c0623Fz0 = this.P;
                AbstractC7574tR2.d(this.R, this.S, AbstractC5894mj.s("inv:", c0623Fz0.a), new C8128vf0(this.Q, c0623Fz0, null, 0));
                return C0589Fq2.a;
            default:
                C0623Fz0 c0623Fz02 = this.P;
                AbstractC7574tR2.d(this.R, this.S, AbstractC5894mj.s("inv:", c0623Fz02.a), new C8128vf0(this.Q, c0623Fz02, null, 1));
                return C0589Fq2.a;
        }
    }
}
