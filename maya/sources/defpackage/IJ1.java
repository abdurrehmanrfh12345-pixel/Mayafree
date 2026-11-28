package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class IJ1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ MJ1 R;
    public final /* synthetic */ DJ1 S;
    public final /* synthetic */ Map T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IJ1(MJ1 mj1, DJ1 dj1, Map map, String str, CS cs) {
        super(2, cs);
        this.R = mj1;
        this.S = dj1;
        this.T = map;
        this.U = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        IJ1 ij1 = (IJ1) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        ij1.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new IJ1(this.R, this.S, this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        CJ1 cj1 = this.R.a;
        String str = this.S.a;
        Map map = this.T;
        String str2 = this.U;
        synchronized (cj1.b) {
            cj1.e();
            Iterator it = cj1.d.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                }
                if (TX2.b(((DJ1) it.next()).a, str)) {
                    break;
                }
                i++;
            }
            int i2 = i;
            if (i2 >= 0) {
                DJ1 dj1 = (DJ1) cj1.d.get(i2);
                ArrayList arrayList = cj1.d;
                Map map2 = dj1.f;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : map.entrySet()) {
                    if (!AbstractC2396Xa2.p((String) entry.getValue())) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(map2);
                linkedHashMap2.putAll(linkedHashMap);
                arrayList.set(i2, DJ1.a(dj1, null, null, null, null, linkedHashMap2, System.currentTimeMillis(), str2, 31));
                cj1.f();
            }
        }
        return C0589Fq2.a;
    }
}
