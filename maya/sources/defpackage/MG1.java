package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final class MG1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ C3700dy0 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MG1(Context context, C3700dy0 c3700dy0, CS cs) {
        super(2, cs);
        this.T = context;
        this.U = c3700dy0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((MG1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        MG1 mg1 = new MG1(this.T, this.U, cs);
        mg1.S = obj;
        return mg1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.S;
            PG1 pg1 = PG1.a;
            this.R = 1;
            if (PG1.a(interfaceC7329sT, this.T, this.U, this) == enumC7579tT) {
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
