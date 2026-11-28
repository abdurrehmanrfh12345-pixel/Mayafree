package defpackage;

import java.io.File;
import java.util.Iterator;
import java.util.Map;

/* renamed from: Vf, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2205Vf extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ String R;
    public final /* synthetic */ String S;
    public final /* synthetic */ C2876ag T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2205Vf(String str, String str2, C2876ag c2876ag, String str3, CS cs) {
        super(2, cs);
        this.R = str;
        this.S = str2;
        this.T = c2876ag;
        this.U = str3;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2205Vf) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2205Vf(this.R, this.S, this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object obj2;
        LX2.c(obj);
        Map map = AbstractC0862Ih.a;
        String a = AbstractC0862Ih.a(this.R);
        if (a.length() == 0 || AbstractC2396Xa2.p(this.S)) {
            return Boolean.FALSE;
        }
        C2876ag c2876ag = this.T;
        Object obj3 = c2876ag.c;
        String str = this.S;
        String str2 = this.U;
        synchronized (obj3) {
            try {
                c2876ag.d();
                c2876ag.f.put(a, new C1685Qf(0, System.currentTimeMillis(), a, str, str2));
                while (c2876ag.f.size() > 200) {
                    Iterator it = c2876ag.f.values().iterator();
                    if (it.hasNext()) {
                        Object next = it.next();
                        if (it.hasNext()) {
                            long j = ((C1685Qf) next).d;
                            do {
                                Object next2 = it.next();
                                long j2 = ((C1685Qf) next2).d;
                                if (j > j2) {
                                    next = next2;
                                    j = j2;
                                }
                            } while (it.hasNext());
                        }
                        obj2 = next;
                    } else {
                        obj2 = null;
                    }
                    C1685Qf c1685Qf = (C1685Qf) obj2;
                    if (c1685Qf == null) {
                        break;
                    }
                    c2876ag.f.remove(c1685Qf.a);
                }
                c2876ag.e();
            } catch (Throwable th) {
                throw th;
            }
        }
        File file = W5.a;
        String str3 = this.U;
        AbstractC8195vw.z(AbstractC8195vw.o("APPS learned \"", a, "\" -> ", str3, " ("), this.S, ")");
        return Boolean.TRUE;
    }
}
