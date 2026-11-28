package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class GK0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C7486t52 R;
    public final /* synthetic */ List S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GK0(C7486t52 c7486t52, List list, CS cs) {
        super(2, cs);
        this.R = c7486t52;
        this.S = list;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        GK0 gk0 = (GK0) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        gk0.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new GK0(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C7486t52 c7486t52 = this.R;
        for (String str : SK.q0(c7486t52.P)) {
            List list = this.S;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        C0623Fz0 c0623Fz0 = (C0623Fz0) it.next();
                        if (c0623Fz0.c && TX2.b(c0623Fz0.d.a, str)) {
                            c7486t52.remove(str);
                            break;
                        }
                    }
                }
            }
        }
        return C0589Fq2.a;
    }
}
