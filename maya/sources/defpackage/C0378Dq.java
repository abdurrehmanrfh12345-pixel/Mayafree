package defpackage;

/* renamed from: Dq, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0378Dq extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ long P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0378Dq(Object obj, long j, long j2, Object obj2, int i) {
        super(1);
        this.O = i;
        this.R = obj;
        this.P = j;
        this.Q = j2;
        this.S = obj2;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                WD0 wd0 = (WD0) obj;
                wd0.b();
                InterfaceC2712a10.u0(wd0, (AbstractC1321Ms) this.R, this.P, this.Q, 0.0f, (AbstractC3213c10) this.S, 104);
                return C0589Fq2.a;
            default:
                AbstractC8443wv1 abstractC8443wv1 = (AbstractC8443wv1) obj;
                long j = this.P;
                long j2 = this.Q;
                abstractC8443wv1.getClass();
                long a = MX2.a(((int) (j >> 32)) + ((int) (j2 >> 32)), ((int) (j & 4294967295L)) + ((int) (j2 & 4294967295L)));
                AbstractC8693xv1 abstractC8693xv1 = (AbstractC8693xv1) this.R;
                AbstractC8443wv1.a(abstractC8443wv1, abstractC8693xv1);
                abstractC8693xv1.p0(C8454wy0.c(a, abstractC8693xv1.R), 0.0f, (InterfaceC0543Ff0) this.S);
                return C0589Fq2.a;
        }
    }
}
