package defpackage;

/* loaded from: classes.dex */
public final class TU0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ float T;
    public final /* synthetic */ InterfaceC7329sT U;
    public final /* synthetic */ C5218k10 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TU0(float f, InterfaceC7329sT interfaceC7329sT, C5218k10 c5218k10, CS cs) {
        super(2, cs);
        this.T = f;
        this.U = interfaceC7329sT;
        this.V = c5218k10;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((TU0) r((CS) obj2, (C0329Dd2) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        TU0 tu0 = new TU0(this.T, this.U, this.V, cs);
        tu0.S = obj;
        return tu0;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, RG1] */
    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (i == 0) {
            LX2.c(obj);
            C0329Dd2 c0329Dd2 = (C0329Dd2) this.S;
            ?? obj2 = new Object();
            C2893ak0 c2893ak0 = new C2893ak0((Object) obj2, 19);
            QU0 qu0 = new QU0(obj2, 0);
            QU0 qu02 = new QU0(obj2, 1);
            SU0 su0 = new SU0(obj2, this.T, this.U, this.V);
            this.R = 1;
            float f = AbstractC8463x00.a;
            Object b = AbstractC4574hR2.b(c0329Dd2, new C7713u00(c2893ak0, su0, qu0, qu02, null), this);
            if (b != enumC7579tT) {
                b = c0589Fq2;
            }
            if (b == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        return c0589Fq2;
    }
}
