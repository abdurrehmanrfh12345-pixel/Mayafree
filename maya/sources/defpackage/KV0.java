package defpackage;

import android.webkit.WebView;
import com.getmaya.android.ui.browser.BrowserActivity;

/* loaded from: classes.dex */
public final class KV0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ InterfaceC7838uV0 S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KV0(InterfaceC7838uV0 interfaceC7838uV0, String str, CS cs) {
        super(2, cs);
        this.S = interfaceC7838uV0;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((KV0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new KV0(this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        C8679xs u;
        WebView webView;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            InterfaceC7838uV0 interfaceC7838uV0 = this.S;
            String str = this.T;
            this.R = 1;
            C1865Ry c1865Ry = new C1865Ry(1, UX2.b(this));
            c1865Ry.w();
            try {
                u = ((BrowserActivity) interfaceC7838uV0).u();
            } catch (Exception unused) {
                if (c1865Ry.c()) {
                    c1865Ry.k(null);
                }
            }
            if (u == null || (webView = u.e) == null) {
                throw new IllegalStateException("no WebView".toString());
            }
            webView.evaluateJavascript(str, new JV0(c1865Ry));
            obj = c1865Ry.u();
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        return obj;
    }
}
