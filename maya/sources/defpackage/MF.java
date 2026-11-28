package defpackage;

/* loaded from: classes.dex */
public final class MF extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ AbstractC8693xv1 O;
    public final /* synthetic */ int P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ AbstractC8693xv1 R;
    public final /* synthetic */ int S;
    public final /* synthetic */ AbstractC8693xv1 T;
    public final /* synthetic */ int U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MF(AbstractC8693xv1 abstractC8693xv1, int i, int i2, AbstractC8693xv1 abstractC8693xv12, int i3, AbstractC8693xv1 abstractC8693xv13, int i4) {
        super(1);
        this.O = abstractC8693xv1;
        this.P = i;
        this.Q = i2;
        this.R = abstractC8693xv12;
        this.S = i3;
        this.T = abstractC8693xv13;
        this.U = i4;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        AbstractC8443wv1 abstractC8443wv1 = (AbstractC8443wv1) obj;
        int i = this.Q;
        AbstractC8693xv1 abstractC8693xv1 = this.O;
        if (abstractC8693xv1 != null) {
            AbstractC8443wv1.f(abstractC8443wv1, abstractC8693xv1, 0, Math.round((1 + 0.0f) * ((i - this.P) / 2.0f)));
        }
        AbstractC8693xv1 abstractC8693xv12 = this.R;
        int i2 = this.S;
        AbstractC8443wv1.f(abstractC8443wv1, abstractC8693xv12, i2, 0);
        AbstractC8693xv1 abstractC8693xv13 = this.T;
        if (abstractC8693xv13 != null) {
            AbstractC8443wv1.f(abstractC8443wv1, abstractC8693xv13, i2 + abstractC8693xv12.N, Math.round((1 + 0.0f) * ((i - this.U) / 2.0f)));
        }
        return C0589Fq2.a;
    }
}
