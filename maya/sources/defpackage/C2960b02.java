package defpackage;

import java.io.File;
import java.util.List;

/* renamed from: b02, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2960b02 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ KZ1 S;
    public final /* synthetic */ InterfaceC1367Nd1 T;
    public final /* synthetic */ InterfaceC1367Nd1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2960b02(KZ1 kz1, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, CS cs) {
        super(2, cs);
        this.S = kz1;
        this.T = interfaceC1367Nd1;
        this.U = interfaceC1367Nd12;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2960b02) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2960b02(this.S, this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.T;
        if (i == 0) {
            LX2.c(obj);
            C9169zp1 c9169zp1 = AbstractC5466l02.a;
            interfaceC1367Nd1.setValue(Boolean.TRUE);
            this.R = 1;
            obj = AbstractC5466l02.i(this.S, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        BZ1 bz1 = (BZ1) obj;
        C9169zp1 c9169zp12 = AbstractC5466l02.a;
        this.U.setValue(bz1);
        interfaceC1367Nd1.setValue(Boolean.FALSE);
        if (bz1 instanceof C8605xZ1) {
            File file = W5.a;
            C8605xZ1 c8605xZ1 = (C8605xZ1) bz1;
            String str = c8605xZ1.a.a;
            List list = c8605xZ1.c;
            AbstractC8452wx2.k(AbstractC5894mj.q("SITES ui status plan=", list != null ? list.size() : -1, str, " sites=", " blocked="), c8605xZ1.d);
        }
        return C0589Fq2.a;
    }
}
