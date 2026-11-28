package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* renamed from: f21, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3971f21 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ MayaForegroundService S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3971f21(MayaForegroundService mayaForegroundService, CS cs) {
        super(2, cs);
        this.S = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3971f21) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C3971f21 c3971f21 = new C3971f21(this.S, cs);
        c3971f21.R = obj;
        return c3971f21;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        LX2.c(obj);
        try {
            OC v = OC.k.v(this.S.getApplicationContext());
            synchronized (v) {
                v.c();
                v.b();
                v.i = System.currentTimeMillis();
                M92 m92 = v.e;
                H30 h30 = H30.N;
                m92.getClass();
                m92.j(null, h30);
                v.e();
            }
            rk1 = C0589Fq2.a;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        return new SK1(rk1);
    }
}
