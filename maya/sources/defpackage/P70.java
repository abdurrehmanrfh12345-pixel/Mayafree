package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class P70 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ Context R;
    public final /* synthetic */ InterfaceC1367Nd1 S;
    public final /* synthetic */ InterfaceC1367Nd1 T;
    public final /* synthetic */ C2663Zp1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P70(CS cs, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, C2663Zp1 c2663Zp1, Context context) {
        super(2, cs);
        this.R = context;
        this.S = interfaceC1367Nd1;
        this.T = interfaceC1367Nd12;
        this.U = c2663Zp1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        P70 p70 = (P70) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        p70.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new P70(cs, this.S, this.T, this.U, this.R);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        int i;
        LX2.c(obj);
        C5751m90 c5751m90 = C5751m90.a;
        C5751m90.e(this.R);
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.S;
        List list = C5751m90.j;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (TX2.b(((C8610xa2) obj2).d, "yunet640-sfacew8-v1")) {
                arrayList.add(obj2);
            }
        }
        Context context = this.R;
        ArrayList arrayList2 = new ArrayList(UK.t(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C8610xa2 c8610xa2 = (C8610xa2) it.next();
            arrayList2.add(new C1727Qp1(c8610xa2, new Integer(QJ2.j(context, c8610xa2.a).size())));
        }
        interfaceC1367Nd1.setValue(arrayList2);
        C2663Zp1 c2663Zp1 = this.U;
        if (((Boolean) this.T.getValue()).booleanValue()) {
            C6383og0 c6383og0 = C6383og0.a;
            i = C6383og0.d(this.R);
        } else {
            i = 0;
        }
        c2663Zp1.i(i);
        return C0589Fq2.a;
    }
}
