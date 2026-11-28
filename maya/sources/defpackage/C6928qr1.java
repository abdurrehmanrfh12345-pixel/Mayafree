package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* renamed from: qr1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6928qr1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public C4625he1 R;
    public C1631Pr1 S;
    public InterfaceC0959Jf0 T;
    public int U;
    public final /* synthetic */ C1631Pr1 V;
    public final /* synthetic */ InterfaceC0959Jf0 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6928qr1(C1631Pr1 c1631Pr1, InterfaceC0959Jf0 interfaceC0959Jf0, CS cs) {
        super(2, cs);
        this.V = c1631Pr1;
        this.W = interfaceC0959Jf0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6928qr1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C6928qr1(this.V, this.W, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        C1631Pr1 c1631Pr1;
        C4625he1 c4625he1;
        InterfaceC0959Jf0 interfaceC0959Jf0;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.U;
        if (i == 0) {
            LX2.c(obj);
            c1631Pr1 = this.V;
            c4625he1 = c1631Pr1.c;
            this.R = c4625he1;
            this.S = c1631Pr1;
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
            c1631Pr1 = this.S;
            c4625he1 = this.R;
            LX2.c(obj);
        }
        try {
            C6682ps1 c = C1631Pr1.c(c1631Pr1);
            C1727Qp1 c1727Qp1 = (C1727Qp1) interfaceC0959Jf0.j(c, new Long(System.currentTimeMillis()));
            Object obj2 = c1727Qp1.N;
            if (((Boolean) c1727Qp1.O).booleanValue()) {
                c1631Pr1.B(c);
            }
            M92 m92 = c1631Pr1.i;
            Collection values = c.a.values();
            ArrayList arrayList = new ArrayList();
            for (Object obj3 : values) {
                if (!((C6432os1) obj3).v) {
                    arrayList.add(obj3);
                }
            }
            List k0 = SK.k0(arrayList, new C8403wl1(6));
            m92.getClass();
            m92.j(null, k0);
            return obj2;
        } finally {
            c4625he1.f(null);
        }
    }
}
