package defpackage;

/* renamed from: Vr1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2255Vr1 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC7329sT P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;
    public final /* synthetic */ C3534dI1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2255Vr1(InterfaceC7329sT interfaceC7329sT, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, C3534dI1 c3534dI1, int i) {
        super(0);
        this.O = i;
        this.P = interfaceC7329sT;
        this.Q = interfaceC1367Nd1;
        this.R = interfaceC1367Nd12;
        this.S = c3534dI1;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                AbstractC2819aR2.l(this.P, this.Q, this.R, this.S, "status");
                return C0589Fq2.a;
            case 1:
                AbstractC2819aR2.l(this.P, this.Q, this.R, this.S, "maya_wake");
                return C0589Fq2.a;
            case 2:
                AbstractC2819aR2.l(this.P, this.Q, this.R, this.S, "lock");
                return C0589Fq2.a;
            case 3:
                AbstractC2819aR2.l(this.P, this.Q, this.R, this.S, "volume_down");
                return C0589Fq2.a;
            case 4:
                AbstractC2819aR2.l(this.P, this.Q, this.R, this.S, "volume_up");
                return C0589Fq2.a;
            case 5:
                AbstractC2819aR2.l(this.P, this.Q, this.R, this.S, "pc_sleep");
                return C0589Fq2.a;
            case 6:
                AbstractC2819aR2.l(this.P, this.Q, this.R, this.S, "shutdown");
                return C0589Fq2.a;
            default:
                AbstractC2819aR2.l(this.P, this.Q, this.R, this.S, "cancel_shutdown");
                return C0589Fq2.a;
        }
    }
}
