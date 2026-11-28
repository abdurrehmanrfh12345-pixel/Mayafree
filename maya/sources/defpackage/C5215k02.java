package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: k02, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5215k02 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ JK S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5215k02(JK jk, String str, CS cs) {
        super(2, cs);
        this.S = jk;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5215k02) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C5215k02 c5215k02 = new C5215k02(this.S, this.T, cs);
        c5215k02.R = obj;
        return c5215k02;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        LX2.c(obj);
        JK jk = this.S;
        String str = this.T;
        try {
            List k = jk.k();
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : k) {
                if (TX2.b(((FI) obj2).j, str)) {
                    arrayList.add(obj2);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                jk.r(FI.a((FI) it.next(), null, null, null, 0L, null, null, "", "", null, null, 6655));
            }
            rk1 = C0589Fq2.a;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        return new SK1(rk1);
    }
}
