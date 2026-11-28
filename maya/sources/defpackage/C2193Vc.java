package defpackage;

/* renamed from: Vc, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2193Vc extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ AbstractC8693xv1[] O;
    public final /* synthetic */ C2297Wc P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ int R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2193Vc(AbstractC8693xv1[] abstractC8693xv1Arr, C2297Wc c2297Wc, int i, int i2) {
        super(1);
        this.O = abstractC8693xv1Arr;
        this.P = c2297Wc;
        this.Q = i;
        this.R = i2;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        AbstractC8443wv1 abstractC8443wv1 = (AbstractC8443wv1) obj;
        for (AbstractC8693xv1 abstractC8693xv1 : this.O) {
            if (abstractC8693xv1 != null) {
                long a = this.P.a.b.a(OX2.a(abstractC8693xv1.N, abstractC8693xv1.O), OX2.a(this.Q, this.R), HD0.N);
                AbstractC8443wv1.d(abstractC8443wv1, abstractC8693xv1, (int) (a >> 32), (int) (a & 4294967295L));
            }
        }
        return C0589Fq2.a;
    }
}
