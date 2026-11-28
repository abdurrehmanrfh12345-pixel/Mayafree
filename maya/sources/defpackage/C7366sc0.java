package defpackage;

/* renamed from: sc0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7366sc0 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int[] O;
    public final /* synthetic */ int P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ AbstractC8693xv1[] S;
    public final /* synthetic */ C7616tc0 T;
    public final /* synthetic */ int U;
    public final /* synthetic */ K61 V;
    public final /* synthetic */ int[] W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7366sc0(int[] iArr, int i, int i2, int i3, AbstractC8693xv1[] abstractC8693xv1Arr, C7616tc0 c7616tc0, int i4, K61 k61, int[] iArr2) {
        super(1);
        this.O = iArr;
        this.P = i;
        this.Q = i2;
        this.R = i3;
        this.S = abstractC8693xv1Arr;
        this.T = c7616tc0;
        this.U = i4;
        this.V = k61;
        this.W = iArr2;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        AbstractC2127Ul1 abstractC2127Ul1;
        AbstractC8443wv1 abstractC8443wv1 = (AbstractC8443wv1) obj;
        int[] iArr = this.O;
        int i = iArr != null ? iArr[this.P] : 0;
        int i2 = this.Q;
        for (int i3 = i2; i3 < this.R; i3++) {
            AbstractC8693xv1 abstractC8693xv1 = this.S[i3];
            Object i4 = abstractC8693xv1.i();
            C8303wM1 c8303wM1 = i4 instanceof C8303wM1 ? (C8303wM1) i4 : null;
            this.V.getLayoutDirection();
            C7616tc0 c7616tc0 = this.T;
            if (c8303wM1 != null) {
                c7616tc0.getClass();
                abstractC2127Ul1 = c8303wM1.c;
                if (abstractC2127Ul1 != null) {
                    int h = abstractC2127Ul1.h(this.U - abstractC8693xv1.l0(), HD0.N) + i;
                    c7616tc0.getClass();
                    AbstractC8443wv1.d(abstractC8443wv1, abstractC8693xv1, this.W[i3 - i2], h);
                }
            }
            abstractC2127Ul1 = c7616tc0.d;
            int h2 = abstractC2127Ul1.h(this.U - abstractC8693xv1.l0(), HD0.N) + i;
            c7616tc0.getClass();
            AbstractC8443wv1.d(abstractC8443wv1, abstractC8693xv1, this.W[i3 - i2], h2);
        }
        return C0589Fq2.a;
    }
}
