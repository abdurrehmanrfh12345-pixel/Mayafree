package defpackage;

/* renamed from: dV, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3584dV extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C4838iV S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3584dV(C4838iV c4838iV, CS cs) {
        super(2, cs);
        this.S = c4838iV;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3584dV) r((CS) obj2, (InterfaceC1151Lb0) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3584dV(this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        C4838iV c4838iV = this.S;
        if (i == 0) {
            LX2.c(obj);
            C1476Oe2 c1476Oe2 = c4838iV.U;
            this.R = 1;
            Object x = ((NL) c1476Oe2.P).x(this);
            if (x != enumC7579tT) {
                x = c0589Fq2;
            }
            if (x == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                if (i == 2) {
                    LX2.c(obj);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        InterfaceC1047Kb0 b = AbstractC7070rQ2.b(c4838iV.f().c, -1);
        C5862mb c5862mb = new C5862mb(c4838iV, 2);
        this.R = 2;
        return b.a(c5862mb, this) == enumC7579tT ? enumC7579tT : c0589Fq2;
    }
}
