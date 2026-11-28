package defpackage;

import com.getmaya.android.ui.browser.BrowserActivity;

/* loaded from: classes.dex */
public final class DV0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ InterfaceC7838uV0 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DV0(InterfaceC7838uV0 interfaceC7838uV0, CS cs) {
        super(2, cs);
        this.S = interfaceC7838uV0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((DV0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        DV0 dv0 = new DV0(this.S, cs);
        dv0.R = obj;
        return dv0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        LX2.c(obj);
        try {
            ((BrowserActivity) this.S).finish();
            rk1 = C0589Fq2.a;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        return new SK1(rk1);
    }
}
