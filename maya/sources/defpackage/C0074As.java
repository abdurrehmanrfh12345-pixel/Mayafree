package defpackage;

import com.getmaya.android.ui.browser.BrowserActivity;

/* renamed from: As, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0074As extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ BrowserActivity R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0074As(BrowserActivity browserActivity, CS cs) {
        super(2, cs);
        this.R = browserActivity;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C0074As c0074As = (C0074As) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c0074As.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C0074As(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        HT2.a(this.R, null);
        return C0589Fq2.a;
    }
}
