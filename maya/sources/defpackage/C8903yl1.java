package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: yl1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8903yl1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ Context R;
    public final /* synthetic */ String S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8903yl1(CS cs, Context context, String str) {
        super(2, cs);
        this.R = context;
        this.S = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C8903yl1 c8903yl1 = (C8903yl1) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c8903yl1.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8903yl1(cs, this.R, this.S);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C0048Al1 c0048Al1 = C0048Al1.a;
        HQ1 hq1 = C0048Al1.b;
        File p = C0048Al1.p(this.R, hq1);
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : hq1.c) {
            C4919ip1 c4919ip1 = (C4919ip1) obj2;
            File file = new File(p, c4919ip1.b);
            if (file.isFile() && file.length() == c4919ip1.c) {
                C0048Al1 c0048Al12 = C0048Al1.a;
                if (!C0048Al1.q(file).equals(c4919ip1.d)) {
                }
            }
            arrayList.add(obj2);
        }
        ArrayList arrayList2 = new ArrayList(UK.t(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((C4919ip1) it.next()).a);
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            C4919ip1 a = C0048Al1.b.a((String) it2.next());
            if (a != null) {
                new File(p, a.b).delete();
            }
        }
        C0048Al1 c0048Al13 = C0048Al1.a;
        C0048Al1.s("TTS-LOCAL pack damaged " + AbstractC1564Pa2.p0(120, this.S) + " removed=" + arrayList2.size());
        M92 m92 = C0048Al1.e;
        if (!(m92.getValue() instanceof C6154nl1)) {
            HQ1 hq12 = C0048Al1.b;
            InterfaceC7403sl1 r = C0048Al1.r(C0048Al1.j(p, hq12), hq12.f);
            m92.getClass();
            m92.j(null, r);
        }
        return C0589Fq2.a;
    }
}
