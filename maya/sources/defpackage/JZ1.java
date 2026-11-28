package defpackage;

import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class JZ1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ String S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JZ1(String str, CS cs) {
        super(2, cs);
        this.S = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((JZ1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        JZ1 jz1 = new JZ1(this.S, cs);
        jz1.R = obj;
        return jz1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        LX2.c(obj);
        String str = this.S;
        try {
            C0764Hi1 a = C5637lh0.b.a();
            TimeUnit timeUnit = TimeUnit.SECONDS;
            a.b(8L, timeUnit);
            a.d(8L, timeUnit);
            a.a(12L, timeUnit);
            C0868Ii1 c0868Ii1 = new C0868Ii1(a);
            OJ1 oj1 = new OJ1();
            oj1.f(str);
            oj1.b();
            JK1 f = c0868Ii1.b(oj1.a()).f();
            try {
                boolean z = f.Q == 200;
                PZ2.s(f, null);
                rk1 = Boolean.valueOf(z);
            } finally {
            }
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        return rk1 instanceof RK1 ? Boolean.FALSE : rk1;
    }
}
