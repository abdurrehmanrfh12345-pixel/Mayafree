package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class Y71 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public List R;
    public int S;
    public final /* synthetic */ Z71 T;
    public final /* synthetic */ O71 U;
    public final /* synthetic */ InterfaceC1063Kf0 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y71(Z71 z71, O71 o71, InterfaceC1063Kf0 interfaceC1063Kf0, CS cs) {
        super(2, cs);
        this.T = z71;
        this.U = o71;
        this.V = interfaceC1063Kf0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((Y71) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new Y71(this.T, this.U, this.V, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        List c;
        List list;
        E71 d;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        try {
            if (i == 0) {
                LX2.c(obj);
                Z71 z71 = this.T;
                Object obj2 = z71.e;
                O71 o71 = this.U;
                synchronized (obj2) {
                    C6534pH1 c6534pH1 = F71.a;
                    c = F71.c(o71, z71.g(), System.currentTimeMillis());
                }
                if (c.isEmpty()) {
                    return C0589Fq2.a;
                }
                X71 x71 = new X71(this.V, F71.b(this.U.b, c), null);
                this.R = c;
                this.S = 1;
                Object e = AbstractC6067nP2.e(10000L, x71, this);
                if (e == enumC7579tT) {
                    return enumC7579tT;
                }
                list = c;
                obj = e;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list = this.R;
                LX2.c(obj);
            }
            d = F71.d((String) obj, list);
        } catch (Exception e2) {
            e2.getMessage();
        }
        if (d.a == 3) {
            return C0589Fq2.a;
        }
        Z71.a(this.T, this.U.a, d);
        return C0589Fq2.a;
    }
}
