package defpackage;

import java.util.concurrent.ConcurrentHashMap;

/* renamed from: wv0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8442wv0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ C1438Nv0 S;
    public final /* synthetic */ C2262Vt0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8442wv0(C1438Nv0 c1438Nv0, C2262Vt0 c2262Vt0, CS cs) {
        super(2, cs);
        this.S = c1438Nv0;
        this.T = c2262Vt0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8442wv0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C8442wv0 c8442wv0 = new C8442wv0(this.S, this.T, cs);
        c8442wv0.R = obj;
        return c8442wv0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        LX2.c(obj);
        C1438Nv0 c1438Nv0 = this.S;
        C2262Vt0 c2262Vt0 = this.T;
        try {
            ConcurrentHashMap.KeySetView keySetView = AbstractC3184bu0.a;
            AbstractC3184bu0.e(c1438Nv0.a, new C2893ak0(c2262Vt0, 6));
            rk1 = C0589Fq2.a;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        return new SK1(rk1);
    }
}
