package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: xR0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8572xR0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ Context R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8572xR0(Context context, CS cs) {
        super(2, cs);
        this.R = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C8572xR0 c8572xR0 = (C8572xR0) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c8572xR0.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8572xR0(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        char c;
        LX2.c(obj);
        Context applicationContext = this.R.getApplicationContext();
        long currentTimeMillis = System.currentTimeMillis();
        List b = C3572dS.h.s(applicationContext).b();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : b) {
            C7571tR c7571tR = (C7571tR) obj2;
            if (c7571tR.n == UR.T) {
                long j = c7571tR.o;
                if (j > 0) {
                    c = j > currentTimeMillis ? (char) 2 : c7571tR.s >= j ? (char) 5 : currentTimeMillis - j > 7200000 ? (char) 4 : (char) 3;
                    if (c != 2 || c == 3 || c == 4) {
                        arrayList.add(obj2);
                    }
                }
            }
            c = 1;
            if (c != 2) {
            }
            arrayList.add(obj2);
        }
        ArrayList arrayList2 = new ArrayList(UK.t(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new Long(((C7571tR) it.next()).o));
        }
        AbstractC8195vw.e(0, applicationContext, "maya_marketing").putString("calendar_upcoming", SK.R(SK.l0(SK.j0(arrayList2), 40), ",", null, null, null, 62)).apply();
        List b2 = C6029nG0.i.u(applicationContext).b();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : b2) {
            VF0 vf0 = (VF0) obj3;
            if (!vf0.k.a() && vf0.p > 0) {
                arrayList3.add(obj3);
            }
        }
        ArrayList arrayList4 = new ArrayList(UK.t(arrayList3, 10));
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            arrayList4.add(new Long(((VF0) it2.next()).p));
        }
        AbstractC8195vw.e(0, applicationContext, "maya_marketing").putString("followups_upcoming", SK.R(SK.l0(SK.j0(arrayList4), 120), ",", null, null, null, 62)).apply();
        AbstractC9072zR0.a(applicationContext);
        return C0589Fq2.a;
    }
}
