package defpackage;

/* loaded from: classes.dex */
public final class KA extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ String R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ int U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ KA(C3299cM1 c3299cM1, C0204By1 c0204By1, String str, boolean z, boolean z2, int i, int i2) {
        super(2);
        this.O = i2;
        this.P = c3299cM1;
        this.Q = c0204By1;
        this.R = str;
        this.S = z;
        this.T = z2;
        this.U = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                ((Number) obj2).intValue();
                int h = LU2.h(this.U | 1);
                boolean z = this.S;
                boolean z2 = this.T;
                VY2.a((C3299cM1) this.P, (C0204By1) this.Q, this.R, z, z2, (TO) obj, h);
                return C0589Fq2.a;
            case 1:
                ((Number) obj2).intValue();
                int h2 = LU2.h(this.U | 1);
                boolean z3 = this.S;
                boolean z4 = this.T;
                VY2.a((C3299cM1) this.P, (C0204By1) this.Q, this.R, z3, z4, (TO) obj, h2);
                return C0589Fq2.a;
            case 2:
                ((Number) obj2).intValue();
                int h3 = LU2.h(this.U | 1);
                boolean z5 = this.S;
                boolean z6 = this.T;
                AbstractC4965j03.a((C3299cM1) this.P, (C0204By1) this.Q, this.R, z5, z6, (TO) obj, h3);
                return C0589Fq2.a;
            case 3:
                ((Number) obj2).intValue();
                int h4 = LU2.h(this.U | 1);
                boolean z7 = this.S;
                boolean z8 = this.T;
                AbstractC4965j03.a((C3299cM1) this.P, (C0204By1) this.Q, this.R, z7, z8, (TO) obj, h4);
                return C0589Fq2.a;
            default:
                ((Number) obj2).intValue();
                int h5 = LU2.h(this.U | 1);
                boolean z9 = this.S;
                F3 f3 = (F3) ((InterfaceC0543Ff0) this.Q);
                AbstractC7074rR2.p(this.R, (String) this.P, z9, this.T, f3, (TO) obj, h5);
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KA(String str, String str2, boolean z, boolean z2, F3 f3, int i) {
        super(2);
        this.O = 4;
        this.R = str;
        this.P = str2;
        this.S = z;
        this.T = z2;
        this.Q = f3;
        this.U = i;
    }
}
