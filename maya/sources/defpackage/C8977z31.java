package defpackage;

/* renamed from: z31, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8977z31 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ InterfaceC9036zI0 S;
    public final /* synthetic */ C2723a32 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8977z31(InterfaceC9036zI0 interfaceC9036zI0, C2723a32 c2723a32, CS cs) {
        super(2, cs);
        this.S = interfaceC9036zI0;
        this.T = c2723a32;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8977z31) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8977z31(this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            BI0 f = this.S.f();
            EnumC6037nI0 enumC6037nI0 = EnumC6037nI0.Q;
            C8727y31 c8727y31 = new C8727y31(this.T, null);
            this.R = 1;
            if (CX2.b(f, enumC6037nI0, c8727y31, this) == enumC7579tT) {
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
