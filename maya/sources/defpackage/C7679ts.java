package defpackage;

import com.getmaya.android.ui.browser.BrowserActivity;
import java.util.Set;

/* renamed from: ts, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7679ts extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ BrowserActivity P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7679ts(BrowserActivity browserActivity, int i) {
        super(0);
        this.O = i;
        this.P = browserActivity;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        BrowserActivity browserActivity = this.P;
        switch (this.O) {
            case 0:
                Set set = BrowserActivity.p0;
                C8679xs u = browserActivity.u();
                if (u != null) {
                    browserActivity.t(u).loadUrl("https://www.google.com/");
                }
                return c0589Fq2;
            case 1:
                browserActivity.moveTaskToBack(true);
                return c0589Fq2;
            default:
                return browserActivity.getSharedPreferences("maya_browser", 0);
        }
    }
}
