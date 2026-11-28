package defpackage;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.getmaya.android.ui.browser.BrowserActivity;
import java.io.File;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* renamed from: ps, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6680ps extends WebViewClient {
    public final C8679xs a;
    public final /* synthetic */ BrowserActivity b;

    public C6680ps(BrowserActivity browserActivity, C8679xs c8679xs) {
        this.b = browserActivity;
        this.a = c8679xs;
    }

    @Override // android.webkit.WebViewClient
    public final void doUpdateVisitedHistory(WebView webView, String str, boolean z) {
        this.a.b.setValue(str);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        Object value;
        C8838yV0 c8838yV0;
        C8679xs c8679xs = this.a;
        c8679xs.b.setValue(str);
        String title = webView.getTitle();
        if (title != null) {
            if (!(!AbstractC2396Xa2.p(title))) {
                title = null;
            }
            if (title != null) {
                c8679xs.c.setValue(title);
            }
        }
        c8679xs.f = false;
        c8679xs.g = 100;
        Set set = BrowserActivity.p0;
        if (this.b.v(c8679xs)) {
            MV0 mv0 = MV0.a;
            String title2 = webView.getTitle();
            M92 m92 = MV0.b;
            do {
                value = m92.getValue();
                c8838yV0 = (C8838yV0) value;
            } while (!m92.h(value, C8838yV0.a(c8838yV0, str, title2 == null ? c8838yV0.b : title2, false, 100, null, 16)));
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        Object value;
        C8679xs c8679xs = this.a;
        c8679xs.b.setValue(str);
        c8679xs.f = true;
        c8679xs.g = 0;
        Set set = BrowserActivity.p0;
        if (this.b.v(c8679xs)) {
            MV0.i.incrementAndGet();
            MV0.d.i(null);
            M92 m92 = MV0.b;
            do {
                value = m92.getValue();
            } while (!m92.h(value, C8838yV0.a((C8838yV0) value, str, null, true, 0, null, 2)));
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        Object value;
        if (webResourceRequest.isForMainFrame()) {
            Set set = BrowserActivity.p0;
            if (this.b.v(this.a)) {
                MV0 mv0 = MV0.a;
                CharSequence description = webResourceError.getDescription();
                String obj = description != null ? description.toString() : null;
                if (obj == null) {
                    obj = "";
                }
                M92 m92 = MV0.b;
                do {
                    value = m92.getValue();
                } while (!m92.h(value, C8838yV0.a((C8838yV0) value, null, null, false, 0, obj, 11)));
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        Object rk1;
        MV0 mv0 = MV0.a;
        String str = "renderer gone crashed=" + renderProcessGoneDetail.didCrash();
        MV0.g = str;
        File file = W5.a;
        W5.c("WEB screen failed: ".concat(str));
        C8679xs c8679xs = this.a;
        WebView webView2 = c8679xs.e;
        BrowserActivity browserActivity = this.b;
        if (webView2 == webView) {
            Set set = BrowserActivity.p0;
            browserActivity.getClass();
            BrowserActivity.s(c8679xs);
        } else {
            try {
                webView.destroy();
            } catch (Throwable unused) {
            }
        }
        Set set2 = BrowserActivity.p0;
        if (!browserActivity.v(c8679xs)) {
            return true;
        }
        try {
            browserActivity.x(c8679xs);
            rk1 = C0589Fq2.a;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (SK1.a(rk1) == null) {
            return true;
        }
        browserActivity.finish();
        return true;
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        C5105jZ1 m = JZ2.m(webResourceRequest.getUrl().toString());
        if (m == null) {
            return null;
        }
        Map map = AbstractC5356kZ1.a;
        try {
            return AbstractC5356kZ1.b(this.b.getApplicationContext(), m);
        } catch (Exception e) {
            return AbstractC5356kZ1.a(500, "Website khul nahi paayi (" + e.getClass().getSimpleName() + ").");
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        Object rk1;
        Intent addCategory;
        String scheme = webResourceRequest.getUrl().getScheme();
        String lowerCase = scheme != null ? scheme.toLowerCase(Locale.ROOT) : null;
        if (lowerCase == null) {
            lowerCase = "";
        }
        if (BrowserActivity.p0.contains(lowerCase)) {
            return false;
        }
        MV0 mv0 = MV0.a;
        Uri url = webResourceRequest.getUrl();
        try {
            if (AbstractC2396Xa2.o(url.getScheme(), "intent")) {
                addCategory = Intent.parseUri(url.toString(), 1);
                addCategory.addCategory("android.intent.category.BROWSABLE");
                addCategory.setComponent(null);
                addCategory.setSelector(null);
            } else {
                addCategory = new Intent("android.intent.action.VIEW", url).addCategory("android.intent.category.BROWSABLE");
            }
            BrowserActivity browserActivity = this.b;
            if (!(browserActivity instanceof Activity)) {
                addCategory.addFlags(268435456);
            }
            browserActivity.startActivity(addCategory);
        } catch (ActivityNotFoundException | SecurityException | Exception unused) {
            if (lowerCase.equals("intent")) {
                try {
                    rk1 = Intent.parseUri(webResourceRequest.getUrl().toString(), 1).getStringExtra("browser_fallback_url");
                } catch (Throwable th) {
                    rk1 = new RK1(th);
                }
                String str = (String) (rk1 instanceof RK1 ? null : rk1);
                if (str != null && (AbstractC2396Xa2.u(str, "https://", false) || AbstractC2396Xa2.u(str, "http://", false))) {
                    webView.loadUrl(str);
                }
            }
        }
        return true;
    }
}
