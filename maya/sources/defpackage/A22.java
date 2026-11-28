package defpackage;

/* loaded from: classes.dex */
public final class A22 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public String R;
    public int S;
    public final /* synthetic */ String T;
    public final /* synthetic */ long U;
    public final /* synthetic */ C2723a32 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A22(String str, long j, C2723a32 c2723a32, CS cs) {
        super(2, cs);
        this.T = str;
        this.U = j;
        this.V = c2723a32;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((A22) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new A22(this.T, this.U, this.V, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        String str;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        if (i == 0) {
            LX2.c(obj);
            C2723a32 c2723a32 = this.V;
            String str2 = this.T;
            C8974z22 c8974z22 = new C8974z22(c2723a32, str2, null);
            this.R = str2;
            this.S = 1;
            obj = AbstractC6067nP2.e(this.U, c8974z22, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
            str = str2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = this.R;
            LX2.c(obj);
        }
        return new C1727Qp1(str, obj);
    }
}
