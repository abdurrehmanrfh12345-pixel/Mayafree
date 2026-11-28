package defpackage;

import android.webkit.GeolocationPermissions;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.getmaya.android.ui.browser.BrowserActivity;
import java.util.Set;

/* renamed from: os, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6430os extends WebChromeClient {
    public final C8679xs a;
    public final /* synthetic */ BrowserActivity b;

    public C6430os(BrowserActivity browserActivity, C8679xs c8679xs) {
        this.b = browserActivity;
        this.a = c8679xs;
    }

    @Override // android.webkit.WebChromeClient
    public final void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        callback.invoke(str, false, false);
    }

    @Override // android.webkit.WebChromeClient
    public final void onPermissionRequest(PermissionRequest permissionRequest) {
        permissionRequest.deny();
    }

    @Override // android.webkit.WebChromeClient
    public final void onProgressChanged(WebView webView, int i) {
        Object value;
        C8679xs c8679xs = this.a;
        c8679xs.g = i;
        c8679xs.f = i < 100;
        Set set = BrowserActivity.p0;
        if (this.b.v(c8679xs)) {
            M92 m92 = MV0.b;
            do {
                value = m92.getValue();
            } while (!m92.h(value, C8838yV0.a((C8838yV0) value, null, null, i < 100, i, null, 19)));
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onReceivedTitle(WebView webView, String str) {
        Object value;
        C8679xs c8679xs = this.a;
        if (str != null && !AbstractC2396Xa2.p(str)) {
            c8679xs.c.setValue(str);
        }
        Set set = BrowserActivity.p0;
        if (this.b.v(c8679xs)) {
            MV0 mv0 = MV0.a;
            if (str == null || AbstractC2396Xa2.p(str)) {
                return;
            }
            M92 m92 = MV0.b;
            do {
                value = m92.getValue();
            } while (!m92.h(value, C8838yV0.a((C8838yV0) value, null, str, false, 0, null, 29)));
        }
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onShowFileChooser(WebView webView, ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        BrowserActivity browserActivity = this.b;
        ValueCallback valueCallback2 = browserActivity.m0;
        if (valueCallback2 != null) {
            valueCallback2.onReceiveValue(null);
        }
        browserActivity.m0 = valueCallback;
        try {
            browserActivity.n0.b(fileChooserParams.createIntent());
            return true;
        } catch (Exception unused) {
            browserActivity.m0 = null;
            valueCallback.onReceiveValue(null);
            return true;
        }
    }
}
