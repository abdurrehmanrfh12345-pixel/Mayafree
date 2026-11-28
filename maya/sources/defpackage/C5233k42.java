package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: k42, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5233k42 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ Map R;
    public final /* synthetic */ C6986r52 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;
    public final /* synthetic */ J92 V;
    public final /* synthetic */ C2663Zp1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5233k42(Map map, C6986r52 c6986r52, String str, String str2, InterfaceC1367Nd1 interfaceC1367Nd1, C2663Zp1 c2663Zp1, CS cs) {
        super(2, cs);
        this.R = map;
        this.S = c6986r52;
        this.T = str;
        this.U = str2;
        this.V = interfaceC1367Nd1;
        this.W = c2663Zp1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C5233k42 c5233k42 = (C5233k42) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c5233k42.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C5233k42(this.R, this.S, this.T, this.U, (InterfaceC1367Nd1) this.V, this.W, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        C6986r52 c6986r52;
        LX2.c(obj);
        J92 j92 = this.V;
        int size = ((List) j92.getValue()).size();
        C2663Zp1 c2663Zp1 = this.W;
        if (size < c2663Zp1.h()) {
            c2663Zp1.i(0);
        }
        Iterator it = SK.F((List) j92.getValue(), c2663Zp1.h()).iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            c6986r52 = this.S;
            if (!hasNext) {
                break;
            }
            NL1 nl1 = (NL1) it.next();
            String q = VS2.q(nl1, this.R);
            if (q != null) {
                c6986r52.add(new C1633Ps(c2663Zp1.h() + c6986r52.size() + 1, System.currentTimeMillis(), q, VS2.p(nl1, this.T, this.U)));
            }
        }
        c2663Zp1.i(((List) j92.getValue()).size());
        while (c6986r52.size() > 4) {
            c6986r52.remove(0);
        }
        return C0589Fq2.a;
    }
}
