package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: kf1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5380kf1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C1620Po2 R;
    public final /* synthetic */ Map S;
    public final /* synthetic */ J92 T;
    public final /* synthetic */ AO U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5380kf1(C1620Po2 c1620Po2, Map map, J92 j92, AO ao, CS cs) {
        super(2, cs);
        this.R = c1620Po2;
        this.S = map;
        this.T = j92;
        this.U = ao;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C5380kf1 c5380kf1 = (C5380kf1) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c5380kf1.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C5380kf1(this.R, this.S, this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C1620Po2 c1620Po2 = this.R;
        if (TX2.b(c1620Po2.c(), c1620Po2.d.getValue())) {
            Iterator it = ((List) this.T.getValue()).iterator();
            while (it.hasNext()) {
                this.U.b().b((C1995Te1) it.next());
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Map map = this.S;
            for (Map.Entry entry : map.entrySet()) {
                if (!TX2.b(entry.getKey(), ((C1995Te1) r7.getValue()).S)) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            Iterator it2 = linkedHashMap.entrySet().iterator();
            while (it2.hasNext()) {
                map.remove(((Map.Entry) it2.next()).getKey());
            }
        }
        return C0589Fq2.a;
    }
}
