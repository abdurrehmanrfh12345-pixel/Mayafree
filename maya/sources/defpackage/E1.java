package defpackage;

/* loaded from: classes.dex */
public final class E1 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ AbstractC8693xv1 P;
    public final /* synthetic */ int Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ E1(int i, int i2, AbstractC8693xv1 abstractC8693xv1) {
        super(1);
        this.O = i2;
        this.P = abstractC8693xv1;
        this.Q = i;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                AbstractC8443wv1.d((AbstractC8443wv1) obj, this.P, -this.Q, 0);
                return C0589Fq2.a;
            default:
                AbstractC8443wv1.d((AbstractC8443wv1) obj, this.P, 0, -this.Q);
                return C0589Fq2.a;
        }
    }
}
