package defpackage;

/* loaded from: classes.dex */
public final class GG0 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC0543Ff0 P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ VF0 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ GG0(A1 a1, long j, VF0 vf0, int i) {
        super(0);
        this.O = i;
        this.P = a1;
        this.Q = j;
        this.R = vf0;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                SG0.e((A1) this.P, this.Q, this.R, ZF0.U);
                return C0589Fq2.a;
            case 1:
                SG0.e((A1) this.P, this.Q, this.R, ZF0.V);
                return C0589Fq2.a;
            default:
                SG0.e((A1) this.P, this.Q, this.R, ZF0.R);
                return C0589Fq2.a;
        }
    }
}
