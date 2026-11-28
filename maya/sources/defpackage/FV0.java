package defpackage;

import com.getmaya.android.ui.browser.BrowserActivity;

/* loaded from: classes.dex */
public final class FV0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ InterfaceC7838uV0 R;
    public final /* synthetic */ String S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FV0(InterfaceC7838uV0 interfaceC7838uV0, String str, CS cs) {
        super(2, cs);
        this.R = interfaceC7838uV0;
        this.S = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        FV0 fv0 = (FV0) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        fv0.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new FV0(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        ((BrowserActivity) this.R).w(this.S);
        return C0589Fq2.a;
    }
}
