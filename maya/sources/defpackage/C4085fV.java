package defpackage;

/* renamed from: fV, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4085fV extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ C4838iV T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4085fV(C4838iV c4838iV, CS cs) {
        super(2, cs);
        this.T = c4838iV;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4085fV) r((CS) obj2, (C6002n91) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C4085fV c4085fV = new C4085fV(this.T, cs);
        c4085fV.S = obj;
        return c4085fV;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C6002n91 c6002n91 = (C6002n91) this.S;
            this.R = 1;
            if (C4838iV.b(this.T, c6002n91, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        return C0589Fq2.a;
    }
}
