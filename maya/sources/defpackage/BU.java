package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class BU extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ List T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BU(List list, CS cs) {
        super(2, cs);
        this.T = list;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((BU) r((CS) obj2, (IU) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        BU bu = new BU(this.T, cs);
        bu.S = obj;
        return bu;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            IU iu = (IU) this.S;
            this.R = 1;
            if (C8356wZ2.m(this.T, iu, this) == enumC7579tT) {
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
