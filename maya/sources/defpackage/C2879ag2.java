package defpackage;

/* renamed from: ag2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2879ag2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ C0329Dd2 T;
    public final /* synthetic */ InterfaceC1063Kf0 U;
    public final /* synthetic */ InterfaceC0543Ff0 V;
    public final /* synthetic */ InterfaceC0543Ff0 W;
    public final /* synthetic */ InterfaceC0543Ff0 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2879ag2(C0329Dd2 c0329Dd2, InterfaceC1063Kf0 interfaceC1063Kf0, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0543Ff0 interfaceC0543Ff02, InterfaceC0543Ff0 interfaceC0543Ff03, CS cs) {
        super(2, cs);
        this.T = c0329Dd2;
        this.U = interfaceC1063Kf0;
        this.V = interfaceC0543Ff0;
        this.W = interfaceC0543Ff02;
        this.X = interfaceC0543Ff03;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2879ag2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C2879ag2 c2879ag2 = new C2879ag2(this.T, this.U, this.V, this.W, this.X, cs);
        c2879ag2.S = obj;
        return c2879ag2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.S;
            C0329Dd2 c0329Dd2 = this.T;
            QB1 qb1 = new QB1(c0329Dd2);
            C2624Zf2 c2624Zf2 = new C2624Zf2(interfaceC7329sT, this.U, this.V, this.W, this.X, qb1, null);
            this.R = 1;
            if (AbstractC4574hR2.b(c0329Dd2, c2624Zf2, this) == enumC7579tT) {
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
