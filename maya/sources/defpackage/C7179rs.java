package defpackage;

import com.getmaya.android.ui.browser.BrowserActivity;

/* renamed from: rs, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7179rs extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ BrowserActivity O;
    public final /* synthetic */ int P;
    public final /* synthetic */ C1854Rv0 Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ InterfaceC0439Ef0 S;
    public final /* synthetic */ int T;
    public final /* synthetic */ int U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7179rs(BrowserActivity browserActivity, int i, C1854Rv0 c1854Rv0, boolean z, InterfaceC0439Ef0 interfaceC0439Ef0, int i2, int i3) {
        super(2);
        this.O = browserActivity;
        this.P = i;
        this.Q = c1854Rv0;
        this.R = z;
        this.S = interfaceC0439Ef0;
        this.T = i2;
        this.U = i3;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int h = LU2.h(this.T | 1);
        boolean z = this.R;
        InterfaceC0439Ef0 interfaceC0439Ef0 = this.S;
        BrowserActivity.n(this.O, this.P, this.Q, z, interfaceC0439Ef0, (TO) obj, h, this.U);
        return C0589Fq2.a;
    }
}
