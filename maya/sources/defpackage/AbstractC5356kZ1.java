package defpackage;

import android.content.Context;
import android.webkit.MimeTypeMap;
import android.webkit.WebResourceResponse;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.util.Collections;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* renamed from: kZ1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC5356kZ1 {
    public static final Map a = Collections.singletonMap("Cache-Control", "no-store");

    public static WebResourceResponse a(int i, String str) {
        return new WebResourceResponse("text/html", "utf-8", i, i == 404 ? "Not Found" : "Error", a, new ByteArrayInputStream(AbstractC1815Rl1.g("<!doctype html><meta name=viewport content='width=device-width,initial-scale=1'><body style='font-family:sans-serif;padding:24px'><p>", AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(str, "&", "&amp;", false), "<", "&lt;", false), ">", "&gt;", false), "</p></body>").getBytes(GC.a)));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x016e, code lost:
    
        if (r0.equals("mjs") == false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0188, code lost:
    
        r1 = "text/javascript";
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0183, code lost:
    
        if (r0.equals("js") == false) goto L68;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static WebResourceResponse b(Context context, C5105jZ1 c5105jZ1) {
        String str;
        Object obj;
        JK jk = new JK(context);
        Iterator it = jk.k().iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            str = c5105jZ1.a;
            if (!hasNext) {
                obj = null;
                break;
            }
            obj = it.next();
            if (TX2.b(((FI) obj).a, str)) {
                break;
            }
        }
        FI fi = (FI) obj;
        if (fi == null) {
            return a(404, "Ye website Maya ke projects me nahi mili: " + str);
        }
        String str2 = fi.a;
        File d = jk.d(str2);
        String str3 = c5105jZ1.b;
        int length = str3.length();
        String str4 = fi.b;
        if (length == 0) {
            str3 = fi.e;
            if (!(!AbstractC2396Xa2.p(str3)) || !new File(d, str3).isFile()) {
                str3 = null;
            }
            if (str3 == null) {
                Set set = BI.a;
                str3 = BI.e(JK.h(jk, str2));
                if (str3 == null) {
                    return a(404, "'" + str4 + "' me koi page (index.html) nahi hai.");
                }
            }
        }
        File file = new File(d, str3);
        if (!AbstractC2396Xa2.u(file.getCanonicalFile().getPath(), AbstractC5894mj.j(d.getCanonicalFile().getPath(), File.separator), false)) {
            return a(404, "Ye file project ke bahar hai.");
        }
        if (file.isDirectory()) {
            file = new File(file, "index.html");
        }
        if (!file.isFile()) {
            return a(404, "'" + str4 + "' me ye file nahi hai: " + str3);
        }
        Set set2 = BI.a;
        if (BI.b(file.getName())) {
            C6534pH1 c6534pH1 = C4166fp0.a;
            return new WebResourceResponse("text/html", "utf-8", 200, "OK", a, new ByteArrayInputStream(C4166fp0.c(AbstractC1250Ma0.k(file), jk.s(str2)).getBytes(GC.a)));
        }
        String lowerCase = AbstractC1564Pa2.j0(file.getName(), '.', "").toLowerCase(Locale.ROOT);
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(lowerCase);
        if (mimeTypeFromExtension == null) {
            switch (lowerCase.hashCode()) {
                case 3401:
                    break;
                case 98819:
                    if (lowerCase.equals("css")) {
                        mimeTypeFromExtension = "text/css";
                        break;
                    }
                    mimeTypeFromExtension = "application/octet-stream";
                    break;
                case 108150:
                    break;
                case 114276:
                    if (lowerCase.equals("svg")) {
                        mimeTypeFromExtension = "image/svg+xml";
                        break;
                    }
                    mimeTypeFromExtension = "application/octet-stream";
                    break;
                case 3271912:
                    if (lowerCase.equals("json")) {
                        mimeTypeFromExtension = "application/json";
                        break;
                    }
                    mimeTypeFromExtension = "application/octet-stream";
                    break;
                case 1631872387:
                    if (lowerCase.equals("webmanifest")) {
                        mimeTypeFromExtension = "application/manifest+json";
                        break;
                    }
                    mimeTypeFromExtension = "application/octet-stream";
                    break;
                default:
                    mimeTypeFromExtension = "application/octet-stream";
                    break;
            }
        }
        String str5 = mimeTypeFromExtension;
        return new WebResourceResponse(str5, (AbstractC2396Xa2.u(str5, "text/", false) || AbstractC2396Xa2.m(str5, "javascript", false) || AbstractC2396Xa2.m(str5, "json", false)) ? "utf-8" : null, 200, "OK", a, new FileInputStream(file));
    }
}
