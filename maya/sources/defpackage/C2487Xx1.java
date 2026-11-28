package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* renamed from: Xx1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2487Xx1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C0204By1 R;
    public final /* synthetic */ String S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2487Xx1(C0204By1 c0204By1, String str, CS cs) {
        super(2, cs);
        this.R = c0204By1;
        this.S = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2487Xx1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2487Xx1(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Long l;
        LX2.c(obj);
        C0204By1 c0204By1 = this.R;
        Map map = ((C0308Cy1) c0204By1.d.getValue()).e;
        String str = this.S;
        MY my = (MY) map.get(str);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (my == null) {
            return c0589Fq2;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : my.b) {
            if (!((LY) obj2).b) {
                arrayList.add(obj2);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            l = new Long(((LY) it.next()).e);
            while (it.hasNext()) {
                Long l2 = new Long(((LY) it.next()).e);
                if (l.compareTo(l2) < 0) {
                    l = l2;
                }
            }
        } else {
            l = null;
        }
        long longValue = l != null ? l.longValue() : 0L;
        c0204By1.M(JS2.c((C0308Cy1) c0204By1.d.getValue(), str), false);
        if (longValue > 0) {
            KX2.d(c0204By1.w, null, 0, new C1551Ox1(c0204By1, new C2383Wx1(longValue, 0, str), null), 3);
        }
        return c0589Fq2;
    }
}
