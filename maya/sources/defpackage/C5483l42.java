package defpackage;

/* renamed from: l42, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5483l42 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ String S;
    public final /* synthetic */ InterfaceC1367Nd1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5483l42(String str, InterfaceC1367Nd1 interfaceC1367Nd1, CS cs) {
        super(2, cs);
        this.S = str;
        this.T = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5483l42) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C5483l42(this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C3479d42 c3479d42 = C3479d42.a;
            this.R = 1;
            obj = C3479d42.i("room.claim", this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        AbstractC4701hx1 abstractC4701hx1 = (AbstractC4701hx1) obj;
        this.T.setValue(((abstractC4701hx1 instanceof C3697dx1) && TX2.b(((C3697dx1) abstractC4701hx1).a, "bad_request")) ? this.S : null);
        return C0589Fq2.a;
    }
}
