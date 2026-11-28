package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class TC extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ List S;
    public final /* synthetic */ JF0 T;
    public final /* synthetic */ J92 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TC(List list, JF0 jf0, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, CS cs) {
        super(2, cs);
        this.S = list;
        this.T = jf0;
        this.U = interfaceC1367Nd1;
        this.V = interfaceC1367Nd12;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((TC) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new TC(this.S, this.T, (InterfaceC1367Nd1) this.U, this.V, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            int size = this.S.size() + ((((Boolean) ((InterfaceC1367Nd1) this.U).getValue()).booleanValue() && ((FS) this.V.getValue()) == null) ? 1 : 0);
            if (size > 0) {
                this.R = 1;
                if (JF0.f(this.T, size - 1, this) == enumC7579tT) {
                    return enumC7579tT;
                }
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
