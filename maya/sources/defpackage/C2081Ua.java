package defpackage;

/* renamed from: Ua, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2081Ua extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ C2185Va T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2081Ua(C2185Va c2185Va, CS cs) {
        super(2, cs);
        this.T = c2185Va;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2081Ua) r((CS) obj2, (C0329Dd2) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C2081Ua c2081Ua = new C2081Ua(this.T, cs);
        c2081Ua.S = obj;
        return c2081Ua;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C0329Dd2 c0329Dd2 = (C0329Dd2) this.S;
            C1977Ta c1977Ta = new C1977Ta(this.T, null);
            this.R = 1;
            if (AbstractC4574hR2.b(c0329Dd2, c1977Ta, this) == enumC7579tT) {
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
