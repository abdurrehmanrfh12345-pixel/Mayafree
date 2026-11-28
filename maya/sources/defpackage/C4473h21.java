package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* renamed from: h21, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4473h21 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ MayaForegroundService S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;
    public final /* synthetic */ String V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4473h21(MayaForegroundService mayaForegroundService, String str, String str2, String str3, CS cs) {
        super(2, cs);
        this.S = mayaForegroundService;
        this.T = str;
        this.U = str2;
        this.V = str3;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4473h21) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C4473h21 c4473h21 = new C4473h21(this.S, this.T, this.U, this.V, cs);
        c4473h21.R = obj;
        return c4473h21;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        LX2.c(obj);
        MayaForegroundService mayaForegroundService = this.S;
        try {
            AbstractC1250Ma0.o(new C2848aZ(mayaForegroundService.getApplicationContext()).b(this.T, this.U), this.V);
            rk1 = C0589Fq2.a;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        return Boolean.valueOf(!(rk1 instanceof RK1));
    }
}
