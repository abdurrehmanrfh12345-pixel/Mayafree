package defpackage;

/* renamed from: af2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2875af2 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ AbstractC8693xv1 O;
    public final /* synthetic */ AbstractC8693xv1 P;
    public final /* synthetic */ K61 Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ int S;
    public final /* synthetic */ Integer T;
    public final /* synthetic */ Integer U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2875af2(AbstractC8693xv1 abstractC8693xv1, AbstractC8693xv1 abstractC8693xv12, K61 k61, int i, int i2, Integer num, Integer num2) {
        super(1);
        this.O = abstractC8693xv1;
        this.P = abstractC8693xv12;
        this.Q = k61;
        this.R = i;
        this.S = i2;
        this.T = num;
        this.U = num2;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        AbstractC8443wv1 abstractC8443wv1 = (AbstractC8443wv1) obj;
        AbstractC8693xv1 abstractC8693xv1 = this.P;
        int i = this.S;
        AbstractC8693xv1 abstractC8693xv12 = this.O;
        if (abstractC8693xv12 != null && abstractC8693xv1 != null) {
            int intValue = this.T.intValue();
            int intValue2 = this.U.intValue();
            float f = intValue == intValue2 ? AbstractC3376cf2.d : AbstractC3376cf2.e;
            K61 k61 = this.Q;
            int T = k61.T(AbstractC7263sC1.a) + k61.T(f);
            int J = (k61.J(AbstractC3376cf2.f) + abstractC8693xv1.O) - intValue;
            int i2 = abstractC8693xv12.N;
            int i3 = this.R;
            int i4 = (i - intValue2) - T;
            AbstractC8443wv1.f(abstractC8443wv1, abstractC8693xv12, (i3 - i2) / 2, i4);
            AbstractC8443wv1.f(abstractC8443wv1, abstractC8693xv1, (i3 - abstractC8693xv1.N) / 2, i4 - J);
        } else if (abstractC8693xv12 != null) {
            float f2 = AbstractC3376cf2.a;
            AbstractC8443wv1.f(abstractC8443wv1, abstractC8693xv12, 0, (i - abstractC8693xv12.O) / 2);
        } else if (abstractC8693xv1 != null) {
            float f3 = AbstractC3376cf2.a;
            AbstractC8443wv1.f(abstractC8443wv1, abstractC8693xv1, 0, (i - abstractC8693xv1.O) / 2);
        }
        return C0589Fq2.a;
    }
}
