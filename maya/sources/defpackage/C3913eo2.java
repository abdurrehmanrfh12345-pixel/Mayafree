package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: eo2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3913eo2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ List T;
    public final /* synthetic */ C5166jo2 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3913eo2(ArrayList arrayList, C5166jo2 c5166jo2, CS cs) {
        super(2, cs);
        this.T = arrayList;
        this.U = c5166jo2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3913eo2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C3913eo2 c3913eo2 = new C3913eo2((ArrayList) this.T, this.U, cs);
        c3913eo2.S = obj;
        return c3913eo2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.S;
            ET1 a = FT1.a(3);
            List list = this.T;
            ArrayList arrayList = new ArrayList(UK.t(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(KX2.b(interfaceC7329sT, null, new C3662do2(a, (String) it.next(), this.U, null), 3));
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
