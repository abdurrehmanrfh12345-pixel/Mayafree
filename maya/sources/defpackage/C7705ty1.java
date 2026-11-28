package defpackage;

import android.net.ConnectivityManager;

/* renamed from: ty1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7705ty1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ C0204By1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7705ty1(C0204By1 c0204By1, CS cs) {
        super(2, cs);
        this.S = c0204By1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7705ty1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C7705ty1 c7705ty1 = new C7705ty1(this.S, cs);
        c7705ty1.R = obj;
        return c7705ty1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        LX2.c(obj);
        boolean z = this.S.C;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (z) {
            return c0589Fq2;
        }
        this.S.C = true;
        C0204By1 c0204By1 = this.S;
        if (!c0204By1.D) {
            M92 m92 = c0204By1.d;
            try {
                rk1 = ((C0728Gz1) c0204By1.x.getValue()).a();
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            C0308Cy1 c0308Cy1 = new C0308Cy1();
            if (rk1 instanceof RK1) {
                rk1 = c0308Cy1;
            }
            m92.getClass();
            m92.j(null, rk1);
            this.S.D = true;
        }
        C0204By1 c0204By12 = this.S;
        if (c0204By12.N == null) {
            Object systemService = c0204By12.a.getSystemService("connectivity");
            ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
            if (connectivityManager != null) {
                FX fx = new FX(c0204By12, 4);
                try {
                    connectivityManager.registerDefaultNetworkCallback(fx);
                    c0204By12.N = fx;
                } catch (Throwable unused) {
                }
            }
        }
        C0204By1 c0204By13 = this.S;
        InterfaceC1974Sz0 interfaceC1974Sz0 = c0204By13.L;
        if (interfaceC1974Sz0 == null || !interfaceC1974Sz0.c()) {
            c0204By13.L = KX2.d(c0204By13.w, null, 0, new C0100Ay1(c0204By13, null), 3);
        }
        try {
            KE.a.h(this.S.a);
        } catch (Throwable unused2) {
        }
        try {
            C3479d42.a.g(this.S.a);
        } catch (Throwable unused3) {
        }
        try {
            KN0.a.f(this.S.a);
        } catch (Throwable unused4) {
        }
        try {
            CA.a.f(this.S.a);
        } catch (Throwable unused5) {
        }
        this.S.o("start");
        return c0589Fq2;
    }
}
