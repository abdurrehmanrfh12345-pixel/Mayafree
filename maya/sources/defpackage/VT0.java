package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* loaded from: classes.dex */
public final class VT0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ C5129jf1 S;
    public final /* synthetic */ J92 T;
    public final /* synthetic */ InterfaceC7329sT U;
    public final /* synthetic */ String V;
    public final /* synthetic */ C5218k10 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VT0(CS cs, InterfaceC7329sT interfaceC7329sT, C5218k10 c5218k10, InterfaceC1367Nd1 interfaceC1367Nd1, C5129jf1 c5129jf1, String str) {
        super(2, cs);
        this.S = c5129jf1;
        this.T = interfaceC1367Nd1;
        this.U = interfaceC7329sT;
        this.V = str;
        this.W = c5218k10;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        VT0 vt0 = (VT0) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        vt0.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        VT0 vt0 = new VT0(cs, this.U, this.W, (InterfaceC1367Nd1) this.T, this.S, this.V);
        vt0.R = obj;
        return vt0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        LX2.c(obj);
        boolean booleanValue = ((Boolean) ((InterfaceC1367Nd1) this.T).getValue()).booleanValue();
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (booleanValue) {
            C5129jf1 c5129jf1 = this.S;
            if (c5129jf1.f() != null) {
                M92 m92 = MayaForegroundService.P6;
                Boolean bool = Boolean.FALSE;
                m92.getClass();
                m92.j(null, bool);
                try {
                    L7.k(this.U, this.V, c5129jf1, this.W, "license");
                    rk1 = c0589Fq2;
                } catch (Throwable th) {
                    rk1 = new RK1(th);
                }
                SK1.a(rk1);
            }
        }
        return c0589Fq2;
    }
}
