package defpackage;

/* renamed from: qb, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6862qb extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ InterfaceC0543Ff0 T;
    public final /* synthetic */ C7111rb U;
    public final /* synthetic */ C5783mH0 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6862qb(P2 p2, C7111rb c7111rb, C5783mH0 c5783mH0, CS cs) {
        super(2, cs);
        this.T = p2;
        this.U = c7111rb;
        this.V = c5783mH0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((C6862qb) r((CS) obj2, (C1253Mb) obj)).u(C0589Fq2.a);
        return EnumC7579tT.N;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C6862qb c6862qb = new C6862qb((P2) this.T, this.U, this.V, cs);
        c6862qb.S = obj;
        return c6862qb;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C6612pb c6612pb = new C6612pb((C1253Mb) this.S, (P2) this.T, this.U, this.V, null);
            this.R = 1;
            if (AbstractC5815mP0.c(c6612pb, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        throw new RuntimeException();
    }
}
