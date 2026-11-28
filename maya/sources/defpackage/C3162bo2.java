package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: bo2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3162bo2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ List T;
    public final /* synthetic */ C5166jo2 U;
    public final /* synthetic */ String V;
    public final /* synthetic */ String W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3162bo2(C5040jJ0 c5040jJ0, C5166jo2 c5166jo2, String str, String str2, CS cs) {
        super(2, cs);
        this.T = c5040jJ0;
        this.U = c5166jo2;
        this.V = str;
        this.W = str2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3162bo2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C3162bo2 c3162bo2 = new C3162bo2((C5040jJ0) this.T, this.U, this.V, this.W, cs);
        c3162bo2.S = obj;
        return c3162bo2;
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
                arrayList.add(KX2.b(interfaceC7329sT, null, new C2911ao2(a, this.U, (C2448Xn2) it.next(), this.V, this.W, null), 3));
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
