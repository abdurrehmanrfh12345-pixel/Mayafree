package defpackage;

/* loaded from: classes.dex */
public final class ZT0 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC7329sT P;
    public final /* synthetic */ C4536hI0 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ZT0(InterfaceC7329sT interfaceC7329sT, C4536hI0 c4536hI0, int i) {
        super(0);
        this.O = i;
        this.P = interfaceC7329sT;
        this.Q = c4536hI0;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                KX2.d(this.P, null, 0, new OT0(this.Q, null), 3);
                return C0589Fq2.a;
            default:
                KX2.d(this.P, null, 0, new C3831eU0(this.Q, null), 3);
                return C0589Fq2.a;
        }
    }
}
