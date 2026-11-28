package defpackage;

import android.content.Context;
import android.webkit.JavascriptInterface;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: Gs, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0698Gs {
    public final Context a;

    public C0698Gs(Context context) {
        this.a = context;
    }

    @JavascriptInterface
    public final void fail(String str) {
        C1727Qp1 c1727Qp1;
        ConcurrentHashMap concurrentHashMap = AbstractC0906Is.b;
        if (str == null || (c1727Qp1 = (C1727Qp1) concurrentHashMap.remove(str)) == null) {
            return;
        }
        AbstractC0906Is.b(this.a, (C0802Hs) c1727Qp1.N, false);
    }

    @JavascriptInterface
    public final void save(String str, String str2) {
        C1727Qp1 c1727Qp1;
        boolean z;
        ConcurrentHashMap concurrentHashMap = AbstractC0906Is.b;
        if (str == null || (c1727Qp1 = (C1727Qp1) concurrentHashMap.remove(str)) == null) {
            return;
        }
        C0802Hs c0802Hs = (C0802Hs) c1727Qp1.N;
        String str3 = (String) c1727Qp1.O;
        C7700tx0 c7700tx0 = null;
        if (str2 != null) {
            if (str2.length() > 48000000) {
                str2 = null;
            }
            if (str2 != null) {
                c7700tx0 = WJ2.b(str2);
            }
        }
        Context context = this.a;
        if (c7700tx0 != null) {
            String str4 = c0802Hs.a;
            if (str3.length() == 0) {
                str3 = (String) c7700tx0.O;
            }
            z = AbstractC0906Is.c(context, str4, str3, (byte[]) c7700tx0.P);
        } else {
            z = false;
        }
        AbstractC0906Is.b(context, c0802Hs, z);
    }
}
