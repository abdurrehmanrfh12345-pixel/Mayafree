package defpackage;

import android.webkit.WebView;
import com.getmaya.android.ui.browser.BrowserActivity;

/* renamed from: xs, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8679xs {
    public final long a;
    public final C3419cq1 b;
    public final C3419cq1 c;
    public final C3419cq1 d;
    public WebView e;
    public boolean f;
    public int g;

    public C8679xs(BrowserActivity browserActivity, String str, String str2, boolean z) {
        long j = browserActivity.h0;
        browserActivity.h0 = 1 + j;
        this.a = j;
        C7562tO2 c7562tO2 = C7562tO2.d0;
        this.b = AbstractC6217o03.g(str, c7562tO2);
        this.c = AbstractC6217o03.g(str2, c7562tO2);
        this.d = AbstractC6217o03.g(Boolean.valueOf(z), c7562tO2);
    }

    public final boolean a() {
        return ((Boolean) this.d.getValue()).booleanValue();
    }

    public final String b() {
        return (String) this.b.getValue();
    }
}
