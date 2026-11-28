package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class NH extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ OH T;
    public final /* synthetic */ FI U;
    public final /* synthetic */ String V;
    public final /* synthetic */ List W;
    public final /* synthetic */ JK X;
    public final /* synthetic */ C6536pI Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NH(OH oh, FI fi, String str, List list, JK jk, C6536pI c6536pI, CS cs) {
        super(2, cs);
        this.T = oh;
        this.U = fi;
        this.V = str;
        this.W = list;
        this.X = jk;
        this.Y = c6536pI;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((NH) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        NH nh = new NH(this.T, this.U, this.V, this.W, this.X, this.Y, cs);
        nh.S = obj;
        return nh;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        try {
            if (i == 0) {
                LX2.c(obj);
                OH oh = this.T;
                FI fi = this.U;
                String str = this.V;
                List list = this.W;
                JK jk = this.X;
                C6536pI c6536pI = this.Y;
                this.R = 1;
                obj = OH.a(oh, fi, str, list, jk, c6536pI, this);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
            }
            rk1 = (JH) obj;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Throwable a = SK1.a(rk1);
        if (a != null) {
            rk1 = new IH(AbstractC5894mj.s("Kuchh toot gaya: ", a.getMessage()));
        }
        JH jh = (JH) rk1;
        if (jh instanceof GH) {
            OH.d.B(this.T.a, this.U.a, ((GH) jh).a);
        } else if (jh instanceof IH) {
            OH.d.B(this.T.a, this.U.a, ((IH) jh).a);
        } else if (jh instanceof HH) {
            InterfaceC0959Jf0 interfaceC0959Jf0 = this.T.c;
            HH hh = (HH) jh;
            if (!AbstractC2396Xa2.p(hh.b)) {
                OH.d.B(this.T.a, this.U.a, hh.b);
            }
            if (interfaceC0959Jf0 == null) {
                OH.d.B(this.T.a, this.U.a, "Build yahan se start nahi ho sakti - Maya se bolo \"us website me ye badal do\".");
            } else {
                interfaceC0959Jf0.j(this.U.a, hh.a);
                OH.d.B(this.T.a, this.U.a, "Build shuru kar di - Live tab me step-by-step dikhega.");
            }
        }
        C3841eW2 c3841eW2 = OH.d;
        OH.e = null;
        return C0589Fq2.a;
    }
}
