package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* renamed from: zZ0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9104zZ0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ MayaForegroundService S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9104zZ0(CS cs, MayaForegroundService mayaForegroundService, String str) {
        super(2, cs);
        this.S = mayaForegroundService;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C9104zZ0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C9104zZ0 c9104zZ0 = new C9104zZ0(cs, this.S, this.T);
        c9104zZ0.R = obj;
        return c9104zZ0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        LX2.c(obj);
        MayaForegroundService mayaForegroundService = this.S;
        String str = this.T;
        C3160bo0 c3160bo0 = MayaForegroundService.p5;
        mayaForegroundService.getClass();
        try {
            rk1 = mayaForegroundService.getPackageManager().getApplicationLabel(mayaForegroundService.getPackageManager().getApplicationInfo(str, 0)).toString();
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        String str2 = (String) rk1;
        boolean b = TX2.b(this.T, (String) this.S.a5.getValue());
        C4506hA2 c4506hA2 = (C4506hA2) this.S.X4.getValue();
        String str3 = this.T;
        c4506hA2.getClass();
        c4506hA2.f = str2 == null ? str3 : str2;
        KX2.d(c4506hA2.b, AbstractC7349sY.b, 0, new C3503dA2(c4506hA2, str3, str2, b, null), 2);
        MayaForegroundService mayaForegroundService2 = this.S;
        U41 u41 = mayaForegroundService2.O;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (u41 != null && !mayaForegroundService2.d0 && !this.S.U0) {
            C1825Ro c1825Ro = (C1825Ro) AbstractC4088fV2.f(this.S.getApplicationContext()).c;
            if (c1825Ro.a && !c1825Ro.c) {
                return c0589Fq2;
            }
            long currentTimeMillis = System.currentTimeMillis();
            if (!TX2.b(this.T, this.S.Z4) && currentTimeMillis - this.S.Y4 >= 8000) {
                this.S.Y4 = currentTimeMillis;
                this.S.Z4 = this.T;
                if (b) {
                    str2 = "Home screen";
                } else if (str2 == null) {
                    str2 = this.T;
                }
                MayaForegroundService mayaForegroundService3 = this.S;
                try {
                    C1727Qp1[] c1727Qp1Arr = {new C1727Qp1("name", str2)};
                    mayaForegroundService3.getClass();
                    String r2 = MayaForegroundService.r2("serviceScreenContext", c1727Qp1Arr);
                    if (r2 != null) {
                        u41.W(r2);
                    }
                } catch (Throwable unused) {
                }
            }
        }
        return c0589Fq2;
    }
}
