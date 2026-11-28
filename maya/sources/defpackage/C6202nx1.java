package defpackage;

/* renamed from: nx1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6202nx1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C0204By1 S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6202nx1(C0204By1 c0204By1, String str, CS cs) {
        super(2, cs);
        this.S = c0204By1;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6202nx1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C6202nx1(this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C0204By1 c0204By1 = this.S;
        if (i == 0) {
            LX2.c(obj);
            c0204By1.P();
            c0204By1.t("accept");
            this.R = 1;
            obj = this.S.d(this.T, true, 30000L, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        M92 m92 = c0204By1.W;
        C2275Vw1 c2275Vw1 = new C2275Vw1((AbstractC4701hx1) obj, this.T);
        m92.getClass();
        m92.j(null, c2275Vw1);
        return C0589Fq2.a;
    }
}
