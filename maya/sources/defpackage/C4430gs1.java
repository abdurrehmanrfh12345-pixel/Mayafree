package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* renamed from: gs1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4430gs1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public C4625he1 R;
    public C5682ls1 S;
    public InterfaceC0959Jf0 T;
    public int U;
    public final /* synthetic */ C5682ls1 V;
    public final /* synthetic */ InterfaceC0959Jf0 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4430gs1(C5682ls1 c5682ls1, InterfaceC0959Jf0 interfaceC0959Jf0, CS cs) {
        super(2, cs);
        this.V = c5682ls1;
        this.W = interfaceC0959Jf0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4430gs1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C4430gs1(this.V, this.W, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        C5682ls1 c5682ls1;
        C4625he1 c4625he1;
        InterfaceC0959Jf0 interfaceC0959Jf0;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.U;
        if (i == 0) {
            LX2.c(obj);
            c5682ls1 = this.V;
            c4625he1 = c5682ls1.b;
            this.R = c4625he1;
            this.S = c5682ls1;
            InterfaceC0959Jf0 interfaceC0959Jf02 = this.W;
            this.T = interfaceC0959Jf02;
            this.U = 1;
            if (c4625he1.d(this, null) == enumC7579tT) {
                return enumC7579tT;
            }
            interfaceC0959Jf0 = interfaceC0959Jf02;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC0959Jf0 = this.T;
            c5682ls1 = this.S;
            c4625he1 = this.R;
            LX2.c(obj);
        }
        try {
            C3928es1 a = C5682ls1.a(c5682ls1);
            C1727Qp1 c1727Qp1 = (C1727Qp1) interfaceC0959Jf0.j(a, new Long(System.currentTimeMillis()));
            Object obj2 = c1727Qp1.N;
            if (((Boolean) c1727Qp1.O).booleanValue()) {
                c5682ls1.e(a);
            }
            M92 m92 = c5682ls1.f;
            Collection values = a.a.values();
            ArrayList arrayList = new ArrayList();
            for (Object obj3 : values) {
                if (!((C3677ds1) obj3).m) {
                    arrayList.add(obj3);
                }
            }
            List k0 = SK.k0(arrayList, new C8403wl1(4));
            m92.getClass();
            m92.j(null, k0);
            List list = c5682ls1.h;
            c5682ls1.h = H30.N;
            return new C1727Qp1(obj2, list);
        } finally {
            c4625he1.f(null);
        }
    }
}
