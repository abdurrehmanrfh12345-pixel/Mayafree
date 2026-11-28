package defpackage;

import android.content.Context;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: classes.dex */
public final class NF2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NF2(Context context, CS cs) {
        super(2, cs);
        this.T = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((NF2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        NF2 nf2 = new NF2(this.T, cs);
        nf2.S = obj;
        return nf2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Context context;
        Object obj2 = EnumC7579tT.N;
        int i = this.R;
        try {
            if (i == 0) {
                LX2.c(obj);
                Context context2 = this.T;
                Z71 l = Z71.r.l(context2);
                synchronized (l.e) {
                    List g = l.g();
                    if (g.size() != 0) {
                        l.o(true);
                        g.clear();
                        l.g.a.clear();
                        l.k(g);
                    }
                }
                G81 m = G81.o.m(context2);
                this.S = context2;
                this.R = 1;
                Object h = KX2.h(AbstractC7349sY.b, new C7247s81(m, null), this);
                if (h != obj2) {
                    h = C0589Fq2.a;
                }
                if (h == obj2) {
                    return obj2;
                }
                context = context2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                context = (Context) this.S;
                LX2.c(obj);
            }
            C5735m50.h.E(context).a();
            C4526hF2 n = C4526hF2.W.n(context);
            synchronized (n.Q) {
                try {
                    AbstractC1250Ma0.f((File) n.O);
                } catch (Throwable unused) {
                }
            }
            DC1 o = DC1.f.o(context);
            synchronized (o.c) {
                ((LinkedHashMap) o.c()).clear();
            }
            KX2.d(o.e, null, 0, new AC1(o, null), 3);
        } catch (Throwable unused2) {
        }
        return C0589Fq2.a;
    }
}
