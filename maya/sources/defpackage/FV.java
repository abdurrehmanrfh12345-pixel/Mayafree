package defpackage;

import java.util.concurrent.CancellationException;

/* loaded from: classes.dex */
public final class FV extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public RG1 R;
    public C6620pd S;
    public int T;
    public final /* synthetic */ float U;
    public final /* synthetic */ GV V;
    public final /* synthetic */ ZP1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FV(float f, GV gv, AQ1 aq1, CS cs) {
        super(2, cs);
        this.U = f;
        this.V = gv;
        this.W = aq1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((FV) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new FV(this.U, this.V, (AQ1) this.W, cs);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, RG1] */
    /* JADX WARN: Type inference failed for: r1v4, types: [RG1] */
    /* JADX WARN: Type inference failed for: r1v6, types: [RG1] */
    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        float f;
        RG1 obj2;
        C6620pd c6620pd;
        Object obj3 = EnumC7579tT.N;
        int i = this.T;
        if (i == 0) {
            LX2.c(obj);
            f = this.U;
            if (Math.abs(f) > 1.0f) {
                obj2 = new Object();
                obj2.N = f;
                Object obj4 = new Object();
                C6620pd a = AbstractC5333kT2.a(f, 28);
                try {
                    GV gv = this.V;
                    C7087rV c7087rV = gv.a;
                    C5480l4 c5480l4 = new C5480l4(obj4, (AQ1) this.W, (Object) obj2, gv, 6);
                    this.R = obj2;
                    this.S = a;
                    this.T = 1;
                    Object b = AbstractC1416Np2.b(a, new C6838qV(c7087rV, a.N, a.O.getValue(), a.P), Long.MIN_VALUE, c5480l4, this);
                    if (b != obj3) {
                        b = C0589Fq2.a;
                    }
                    if (b == obj3) {
                        return obj3;
                    }
                } catch (CancellationException unused) {
                    c6620pd = a;
                    obj2.N = ((Number) c6620pd.N.b.l(c6620pd.P)).floatValue();
                    f = obj2.N;
                    return new Float(f);
                }
            }
            return new Float(f);
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        c6620pd = this.S;
        obj2 = this.R;
        try {
            LX2.c(obj);
        } catch (CancellationException unused2) {
            obj2.N = ((Number) c6620pd.N.b.l(c6620pd.P)).floatValue();
            f = obj2.N;
            return new Float(f);
        }
        f = obj2.N;
        return new Float(f);
    }
}
