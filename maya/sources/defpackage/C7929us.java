package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.webkit.CookieManager;
import android.webkit.WebSettings;
import android.webkit.WebStorage;
import android.webkit.WebView;
import android.widget.Toast;
import com.getmaya.android.R;
import com.getmaya.android.ui.browser.BrowserActivity;
import java.util.Set;

/* renamed from: us, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7929us extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ BrowserActivity P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7929us(BrowserActivity browserActivity, InterfaceC1367Nd1 interfaceC1367Nd1, int i) {
        super(0);
        this.O = i;
        this.P = browserActivity;
        this.Q = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        WebView webView;
        WebView webView2;
        String b;
        String b2;
        String b3;
        WebView webView3;
        WebView webView4;
        String str = null;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        BrowserActivity browserActivity = this.P;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.Q;
        switch (this.O) {
            case 0:
                BrowserActivity.p(interfaceC1367Nd1, false);
                browserActivity.q("https://www.google.com/", false);
                return c0589Fq2;
            case 1:
                BrowserActivity.p(interfaceC1367Nd1, false);
                C8679xs u = browserActivity.u();
                if (u != null && (webView = u.e) != null) {
                    webView.reload();
                }
                return c0589Fq2;
            case 2:
                BrowserActivity.p(interfaceC1367Nd1, false);
                C8679xs u2 = browserActivity.u();
                if (u2 != null && (webView2 = u2.e) != null) {
                    u2.d.setValue(Boolean.valueOf(true ^ u2.a()));
                    WebSettings settings = webView2.getSettings();
                    if (u2.a()) {
                        C6534pH1 c6534pH1 = AbstractC1217Ls.a;
                        str = AbstractC2396Xa2.s(AbstractC1217Ls.a.g(WebSettings.getDefaultUserAgent(browserActivity), "(X11; Linux x86_64)"), " Mobile", "", false);
                    }
                    settings.setUserAgentString(str);
                    webView2.reload();
                }
                return c0589Fq2;
            case 3:
                BrowserActivity.p(interfaceC1367Nd1, false);
                C8679xs u3 = browserActivity.u();
                if (u3 != null && (b = u3.b()) != null) {
                    if (!AbstractC1217Ls.a(b) || JZ2.m(b) != null) {
                        b = null;
                    }
                    if (b != null) {
                        try {
                            browserActivity.startActivity(Intent.createChooser(new Intent("android.intent.action.SEND").setType("text/plain").putExtra("android.intent.extra.TEXT", b), null));
                        } catch (Throwable unused) {
                        }
                    }
                }
                return c0589Fq2;
            case 4:
                BrowserActivity.p(interfaceC1367Nd1, false);
                C8679xs u4 = browserActivity.u();
                if (u4 != null && (b2 = u4.b()) != null) {
                    if (!AbstractC1217Ls.a(b2) || JZ2.m(b2) != null) {
                        b2 = null;
                    }
                    if (b2 != null) {
                        Object systemService = browserActivity.getSystemService("clipboard");
                        ClipboardManager clipboardManager = systemService instanceof ClipboardManager ? (ClipboardManager) systemService : null;
                        if (clipboardManager != null) {
                            clipboardManager.setPrimaryClip(ClipData.newPlainText("link", b2));
                        }
                        Toast.makeText(browserActivity, AbstractC8320wQ2.h(browserActivity, R.string.toolsui_browser_copied, new Object[0]), 0).show();
                    }
                }
                return c0589Fq2;
            case 5:
                BrowserActivity.p(interfaceC1367Nd1, false);
                C8679xs u5 = browserActivity.u();
                if (u5 != null && (b3 = u5.b()) != null) {
                    KX2.d(AbstractC7356sZ2.b(browserActivity), null, 0, new C0386Ds(JZ2.m(b3), browserActivity, b3, null), 3);
                }
                return c0589Fq2;
            case 6:
                BrowserActivity.p(interfaceC1367Nd1, false);
                browserActivity.getClass();
                try {
                    browserActivity.startActivity(new Intent("android.intent.action.VIEW_DOWNLOADS").addFlags(268435456));
                } catch (Throwable unused2) {
                }
                return c0589Fq2;
            case 7:
                BrowserActivity.p(interfaceC1367Nd1, false);
                browserActivity.finish();
                return c0589Fq2;
            case 8:
                Set set = BrowserActivity.p0;
                interfaceC1367Nd1.setValue(Boolean.FALSE);
                C8679xs u6 = browserActivity.u();
                if (u6 != null && (webView3 = u6.e) != null) {
                    webView3.clearCache(true);
                }
                Toast.makeText(browserActivity, AbstractC8320wQ2.h(browserActivity, R.string.toolsui_browser_cleared, new Object[0]), 0).show();
                return c0589Fq2;
            default:
                Set set2 = BrowserActivity.p0;
                interfaceC1367Nd1.setValue(Boolean.FALSE);
                browserActivity.getClass();
                CookieManager.getInstance().removeAllCookies(null);
                CookieManager.getInstance().flush();
                WebStorage.getInstance().deleteAllData();
                C8679xs u7 = browserActivity.u();
                if (u7 != null && (webView4 = u7.e) != null) {
                    webView4.reload();
                }
                Toast.makeText(browserActivity, AbstractC8320wQ2.h(browserActivity, R.string.toolsui_browser_cleared, new Object[0]), 0).show();
                return c0589Fq2;
        }
    }
}
