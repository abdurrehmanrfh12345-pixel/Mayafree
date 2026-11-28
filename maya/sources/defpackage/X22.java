package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class X22 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ List T;
    public final /* synthetic */ C2723a32 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X22(List list, C2723a32 c2723a32, CS cs) {
        super(2, cs);
        this.T = list;
        this.U = c2723a32;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((X22) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        X22 x22 = new X22(this.T, this.U, cs);
        x22.S = obj;
        return x22;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.S;
            List list = this.T;
            ArrayList arrayList = new ArrayList(UK.t(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(KX2.b(interfaceC7329sT, null, new W22(this.U, (String) it.next(), null), 3));
            }
            this.R = 1;
            obj = LU2.b(arrayList, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        return SK.I((Iterable) obj);
    }
}
