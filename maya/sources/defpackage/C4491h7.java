package defpackage;

/* renamed from: h7, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4491h7 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ C8741y7 T;
    public final /* synthetic */ C8237w6 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4491h7(C8237w6 c8237w6, C8741y7 c8741y7, CS cs) {
        super(2, cs);
        this.T = c8741y7;
        this.U = c8237w6;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4491h7) r((CS) obj2, (C5260kB1) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C4491h7 c4491h7 = new C4491h7(this.U, this.T, cs);
        c4491h7.S = obj;
        return c4491h7;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C5260kB1 c5260kB1 = (C5260kB1) this.S;
            this.R = 1;
            if (C8741y7.N(this.T, this.U, c5260kB1, this) == enumC7579tT) {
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
