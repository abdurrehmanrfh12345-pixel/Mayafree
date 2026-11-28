package defpackage;

/* renamed from: Cx0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0303Cx0 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ int P;
    public final /* synthetic */ AbstractC8693xv1 Q;
    public final /* synthetic */ int R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0303Cx0(int i, int i2, AbstractC8693xv1 abstractC8693xv1) {
        super(1);
        this.O = 1;
        this.P = i;
        this.Q = abstractC8693xv1;
        this.R = i2;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                AbstractC8443wv1.d((AbstractC8443wv1) obj, this.Q, this.P, this.R);
                return C0589Fq2.a;
            case 1:
                AbstractC8443wv1.d((AbstractC8443wv1) obj, this.Q, AbstractC4078fT0.e((this.P - r0.N) / 2.0f), AbstractC4078fT0.e((this.R - r0.O) / 2.0f));
                return C0589Fq2.a;
            case 2:
                AbstractC8443wv1.g((AbstractC8443wv1) obj, this.Q, this.P, this.R);
                return C0589Fq2.a;
            default:
                AbstractC8443wv1.d((AbstractC8443wv1) obj, this.Q, -this.P, -this.R);
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0303Cx0(AbstractC8693xv1 abstractC8693xv1, int i, int i2, int i3) {
        super(1);
        this.O = i3;
        this.Q = abstractC8693xv1;
        this.P = i;
        this.R = i2;
    }
}
