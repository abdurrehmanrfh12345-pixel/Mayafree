package defpackage;

/* renamed from: Ve, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2201Ve extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ AbstractC8693xv1 O;
    public final /* synthetic */ int P;
    public final /* synthetic */ AbstractC8693xv1 Q;
    public final /* synthetic */ InterfaceC2421Xh R;
    public final /* synthetic */ long S;
    public final /* synthetic */ AbstractC8693xv1 T;
    public final /* synthetic */ K61 U;
    public final /* synthetic */ InterfaceC2629Zh V;
    public final /* synthetic */ int W;
    public final /* synthetic */ int X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2201Ve(AbstractC8693xv1 abstractC8693xv1, int i, AbstractC8693xv1 abstractC8693xv12, InterfaceC2421Xh interfaceC2421Xh, long j, AbstractC8693xv1 abstractC8693xv13, K61 k61, InterfaceC2629Zh interfaceC2629Zh, int i2, int i3) {
        super(1);
        this.O = abstractC8693xv1;
        this.P = i;
        this.Q = abstractC8693xv12;
        this.R = interfaceC2421Xh;
        this.S = j;
        this.T = abstractC8693xv13;
        this.U = k61;
        this.V = interfaceC2629Zh;
        this.W = i2;
        this.X = i3;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        int max;
        int i;
        AbstractC8443wv1 abstractC8443wv1 = (AbstractC8443wv1) obj;
        AbstractC8693xv1 abstractC8693xv1 = this.O;
        int i2 = abstractC8693xv1.O;
        int i3 = this.P;
        int i4 = 0;
        AbstractC8443wv1.f(abstractC8443wv1, abstractC8693xv1, 0, (i3 - i2) / 2);
        C2317Wh c2317Wh = AbstractC3385ci.e;
        InterfaceC2421Xh interfaceC2421Xh = this.R;
        boolean b = TX2.b(interfaceC2421Xh, c2317Wh);
        AbstractC8693xv1 abstractC8693xv12 = this.Q;
        AbstractC8693xv1 abstractC8693xv13 = this.T;
        long j = this.S;
        if (b) {
            int i5 = JQ.i(j);
            int i6 = abstractC8693xv12.N;
            max = (i5 - i6) / 2;
            int i7 = abstractC8693xv1.N;
            if (max < i7) {
                i = i7 - max;
            } else if (i6 + max > JQ.i(j) - abstractC8693xv13.N) {
                i = (JQ.i(j) - abstractC8693xv13.N) - (abstractC8693xv12.N + max);
            }
            max += i;
        } else if (TX2.b(interfaceC2421Xh, AbstractC3385ci.b)) {
            max = (JQ.i(j) - abstractC8693xv12.N) - abstractC8693xv13.N;
        } else {
            max = Math.max(this.U.T(AbstractC2513Ye.b), abstractC8693xv1.N);
        }
        InterfaceC2629Zh interfaceC2629Zh = this.V;
        if (TX2.b(interfaceC2629Zh, c2317Wh)) {
            i4 = (i3 - abstractC8693xv12.O) / 2;
        } else if (TX2.b(interfaceC2629Zh, AbstractC3385ci.d)) {
            int i8 = this.W;
            if (i8 == 0) {
                i4 = i3 - abstractC8693xv12.O;
            } else {
                int i9 = abstractC8693xv12.O;
                int i10 = i8 - (i9 - this.X);
                int i11 = i9 + i10;
                if (i11 > JQ.h(j)) {
                    i10 -= i11 - JQ.h(j);
                }
                i4 = (i3 - abstractC8693xv12.O) - Math.max(0, i10);
            }
        }
        AbstractC8443wv1.f(abstractC8443wv1, abstractC8693xv12, max, i4);
        AbstractC8443wv1.f(abstractC8443wv1, abstractC8693xv13, JQ.i(j) - abstractC8693xv13.N, (i3 - abstractC8693xv13.O) / 2);
        return C0589Fq2.a;
    }
}
