package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: Kt, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1118Kt extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C1221Lt R;
    public final /* synthetic */ C8683xt S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1118Kt(C1221Lt c1221Lt, C8683xt c8683xt, CS cs) {
        super(2, cs);
        this.R = c1221Lt;
        this.S = c8683xt;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1118Kt) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C1118Kt(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        boolean z;
        Boolean valueOf;
        LX2.c(obj);
        C1221Lt c1221Lt = this.R;
        Object obj2 = c1221Lt.b;
        C8683xt c8683xt = this.S;
        synchronized (obj2) {
            try {
                c1221Lt.d();
                List<C8683xt> list = (List) c1221Lt.e.getValue();
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (((C8683xt) it.next()).a == c8683xt.a) {
                            ArrayList arrayList = new ArrayList(UK.t(list, 10));
                            for (C8683xt c8683xt2 : list) {
                                if (c8683xt2.a == c8683xt.a) {
                                    c8683xt2 = c8683xt;
                                }
                                arrayList.add(c8683xt2);
                            }
                            c1221Lt.e(arrayList, ((Number) c1221Lt.g.getValue()).longValue());
                            z = true;
                            valueOf = Boolean.valueOf(z);
                        }
                    }
                }
                z = false;
                valueOf = Boolean.valueOf(z);
            } catch (Throwable th) {
                throw th;
            }
        }
        return valueOf;
    }
}
