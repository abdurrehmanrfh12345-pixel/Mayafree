package defpackage;

/* renamed from: ss1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7431ss1 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC7329sT P;
    public final /* synthetic */ C1631Pr1 Q;
    public final /* synthetic */ C6432os1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7431ss1(AS as, C1631Pr1 c1631Pr1, C6432os1 c6432os1, int i) {
        super(0);
        this.O = i;
        this.P = as;
        this.Q = c1631Pr1;
        this.R = c6432os1;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                KX2.d(this.P, null, 0, new C7181rs1(this.Q, this.R, null), 3);
                return C0589Fq2.a;
            case 1:
                KX2.d(this.P, null, 0, new C7681ts1(this.Q, this.R, null), 3);
                return C0589Fq2.a;
            case 2:
                KX2.d(this.P, null, 0, new C7931us1(this.Q, this.R, null), 3);
                return C0589Fq2.a;
            default:
                KX2.d(this.P, null, 0, new C8181vs1(this.Q, this.R, null), 3);
                return C0589Fq2.a;
        }
    }
}
