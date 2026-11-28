package defpackage;

import java.util.concurrent.ConcurrentHashMap;

/* renamed from: tv0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7692tv0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ AI1 S;
    public final /* synthetic */ C1438Nv0 T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7692tv0(AI1 ai1, C1438Nv0 c1438Nv0, String str, CS cs) {
        super(2, cs);
        this.S = ai1;
        this.T = c1438Nv0;
        this.U = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7692tv0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C7692tv0 c7692tv0 = new C7692tv0(this.S, this.T, this.U, cs);
        c7692tv0.R = obj;
        return c7692tv0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        LX2.c(obj);
        try {
            boolean z = this.S instanceof C9037zI1;
            C1438Nv0 c1438Nv0 = this.T;
            String str = this.U;
            if (z) {
                ConcurrentHashMap.KeySetView keySetView = AbstractC3184bu0.a;
                AbstractC3184bu0.e(c1438Nv0.a, new J8(str, 22));
            } else {
                ConcurrentHashMap.KeySetView keySetView2 = AbstractC3184bu0.a;
                AbstractC3184bu0.b(c1438Nv0.a, str);
            }
            rk1 = C0589Fq2.a;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        return new SK1(rk1);
    }
}
