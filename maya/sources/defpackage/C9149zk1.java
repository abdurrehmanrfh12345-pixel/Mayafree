package defpackage;

import java.util.Iterator;
import java.util.List;

/* renamed from: zk1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9149zk1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public Iterator R;
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ C0460Ek1 U;
    public final /* synthetic */ InterfaceC0543Ff0 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9149zk1(C0460Ek1 c0460Ek1, InterfaceC0543Ff0 interfaceC0543Ff0, CS cs) {
        super(2, cs);
        this.U = c0460Ek1;
        this.V = interfaceC0543Ff0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C9149zk1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C9149zk1 c9149zk1 = new C9149zk1(this.U, this.V, cs);
        c9149zk1.T = obj;
        return c9149zk1;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0069  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0084 -> B:7:0x008e). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        Object rk1;
        Iterator it;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        C0460Ek1 c0460Ek1 = this.U;
        try {
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (i == 0) {
            LX2.c(obj);
            if (!(c0460Ek1.a.c() instanceof C8895yj1)) {
                return c0589Fq2;
            }
            InterfaceC0543Ff0 interfaceC0543Ff0 = this.V;
            this.S = 1;
            obj = interfaceC0543Ff0.l(this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Iterator it2 = this.R;
                Iterator it3 = (Iterator) this.T;
                LX2.c(obj);
                it = it3;
                while (it2.hasNext()) {
                    C2998b92 c2998b92 = (C2998b92) it2.next();
                    if (!C0460Ek1.f(c0460Ek1, c2998b92.a)) {
                        C8899yk1 c8899yk1 = new C8899yk1(c0460Ek1, c2998b92, null);
                        this.T = it;
                        this.R = it2;
                        this.S = 2;
                        if (AbstractC6067nP2.e(15000L, c8899yk1, this) == enumC7579tT) {
                            return enumC7579tT;
                        }
                    }
                }
                while (it.hasNext()) {
                    InterfaceC4000f92 c = AbstractC4251g92.c((W82) it.next(), new C7149rk1(c0460Ek1, 3));
                    C3499d92 c3499d92 = c instanceof C3499d92 ? (C3499d92) c : null;
                    if (c3499d92 != null) {
                        it2 = SK.l0(c3499d92.a, 4).iterator();
                        while (it2.hasNext()) {
                        }
                        while (it.hasNext()) {
                        }
                    }
                }
                return c0589Fq2;
            }
            LX2.c(obj);
        }
        rk1 = (List) obj;
        Object obj2 = H30.N;
        if (rk1 instanceof RK1) {
            rk1 = obj2;
        }
        it = SK.l0((Iterable) rk1, 4).iterator();
        while (it.hasNext()) {
        }
        return c0589Fq2;
    }
}
