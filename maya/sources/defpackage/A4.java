package defpackage;

/* loaded from: classes.dex */
public final class A4 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ Object R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ A4(Object obj, boolean z, int i, int i2) {
        super(2);
        this.O = i2;
        this.R = obj;
        this.P = z;
        this.Q = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        int i = this.O;
        TO to = (TO) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                AbstractC7074rR2.e((C6906qm) this.R, this.P, to, LU2.h(this.Q | 1));
                return C0589Fq2.a;
            case 1:
                AbstractC1417Nq.d((C8900yk2) this.R, this.P, to, LU2.h(this.Q | 1));
                return C0589Fq2.a;
            case 2:
                AbstractC8375we1.g((AbstractC1608Pl2) this.R, this.P, to, LU2.h(this.Q | 1));
                return C0589Fq2.a;
            default:
                HJ2.a((TJ0) this.R, this.P, to, LU2.h(this.Q | 1));
                return C0589Fq2.a;
        }
    }
}
