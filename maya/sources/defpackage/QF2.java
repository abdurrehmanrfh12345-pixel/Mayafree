package defpackage;

import android.content.Context;
import java.util.List;

/* loaded from: classes.dex */
public final class QF2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ O71 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QF2(Context context, O71 o71, CS cs) {
        super(2, cs);
        this.S = context;
        this.T = o71;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        QF2 qf2 = (QF2) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        qf2.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        QF2 qf2 = new QF2(this.S, this.T, cs);
        qf2.R = obj;
        return qf2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        boolean y;
        InterfaceC0439Ef0 interfaceC0439Ef0;
        LX2.c(obj);
        Context context = this.S;
        O71 o71 = this.T;
        try {
            Z71 l = Z71.r.l(context);
            long j = o71.a;
            synchronized (l.e) {
                List g = l.g();
                y = YK.y(g, new C0938Ja(10, j));
                if (y) {
                    l.g.a(j);
                    l.k(g);
                }
            }
            if (y && (interfaceC0439Ef0 = l.n) != null) {
                interfaceC0439Ef0.a();
            }
            G81.o.m(context).f();
        } catch (Throwable unused) {
        }
        return C0589Fq2.a;
    }
}
