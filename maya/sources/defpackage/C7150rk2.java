package defpackage;

/* renamed from: rk2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7150rk2 extends AbstractC8122vd2 implements InterfaceC1063Kf0 {
    public int R;
    public /* synthetic */ QB1 S;
    public /* synthetic */ long T;
    public final /* synthetic */ InterfaceC7329sT U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ C7121rd1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7150rk2(AS as, InterfaceC1367Nd1 interfaceC1367Nd1, C7121rd1 c7121rd1, CS cs) {
        super(3, cs);
        this.U = as;
        this.V = interfaceC1367Nd1;
        this.W = c7121rd1;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        long j = ((C7891ui1) obj2).a;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.V;
        C7150rk2 c7150rk2 = new C7150rk2((AS) this.U, interfaceC1367Nd1, this.W, (CS) obj3);
        c7150rk2.S = (QB1) obj;
        c7150rk2.T = j;
        return c7150rk2.u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        InterfaceC7329sT interfaceC7329sT = this.U;
        if (i == 0) {
            LX2.c(obj);
            QB1 qb1 = this.S;
            KX2.d(interfaceC7329sT, null, 0, new C6651pk2(this.V, this.T, this.W, null), 3);
            this.R = 1;
            obj = qb1.c(this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        KX2.d(interfaceC7329sT, null, 0, new C6901qk2(this.V, ((Boolean) obj).booleanValue(), this.W, null), 3);
        return C0589Fq2.a;
    }
}
