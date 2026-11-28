package defpackage;

import java.io.IOException;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: dp0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC3664dp0 {
    public static final C0571Fm0[] a;
    public static final Map b;

    static {
        C0571Fm0 c0571Fm0 = new C0571Fm0(C0571Fm0.i, "");
        C2677Zt c2677Zt = C0571Fm0.f;
        C0571Fm0 c0571Fm02 = new C0571Fm0(c2677Zt, "GET");
        C0571Fm0 c0571Fm03 = new C0571Fm0(c2677Zt, "POST");
        C2677Zt c2677Zt2 = C0571Fm0.g;
        C0571Fm0 c0571Fm04 = new C0571Fm0(c2677Zt2, "/");
        C0571Fm0 c0571Fm05 = new C0571Fm0(c2677Zt2, "/index.html");
        C2677Zt c2677Zt3 = C0571Fm0.h;
        C0571Fm0 c0571Fm06 = new C0571Fm0(c2677Zt3, "http");
        C0571Fm0 c0571Fm07 = new C0571Fm0(c2677Zt3, "https");
        C2677Zt c2677Zt4 = C0571Fm0.e;
        C0571Fm0[] c0571Fm0Arr = {c0571Fm0, c0571Fm02, c0571Fm03, c0571Fm04, c0571Fm05, c0571Fm06, c0571Fm07, new C0571Fm0(c2677Zt4, "200"), new C0571Fm0(c2677Zt4, "204"), new C0571Fm0(c2677Zt4, "206"), new C0571Fm0(c2677Zt4, "304"), new C0571Fm0(c2677Zt4, "400"), new C0571Fm0(c2677Zt4, "404"), new C0571Fm0(c2677Zt4, "500"), new C0571Fm0("accept-charset", ""), new C0571Fm0("accept-encoding", "gzip, deflate"), new C0571Fm0("accept-language", ""), new C0571Fm0("accept-ranges", ""), new C0571Fm0("accept", ""), new C0571Fm0("access-control-allow-origin", ""), new C0571Fm0("age", ""), new C0571Fm0("allow", ""), new C0571Fm0("authorization", ""), new C0571Fm0("cache-control", ""), new C0571Fm0("content-disposition", ""), new C0571Fm0("content-encoding", ""), new C0571Fm0("content-language", ""), new C0571Fm0("content-length", ""), new C0571Fm0("content-location", ""), new C0571Fm0("content-range", ""), new C0571Fm0("content-type", ""), new C0571Fm0("cookie", ""), new C0571Fm0("date", ""), new C0571Fm0("etag", ""), new C0571Fm0("expect", ""), new C0571Fm0("expires", ""), new C0571Fm0("from", ""), new C0571Fm0("host", ""), new C0571Fm0("if-match", ""), new C0571Fm0("if-modified-since", ""), new C0571Fm0("if-none-match", ""), new C0571Fm0("if-range", ""), new C0571Fm0("if-unmodified-since", ""), new C0571Fm0("last-modified", ""), new C0571Fm0("link", ""), new C0571Fm0("location", ""), new C0571Fm0("max-forwards", ""), new C0571Fm0("proxy-authenticate", ""), new C0571Fm0("proxy-authorization", ""), new C0571Fm0("range", ""), new C0571Fm0("referer", ""), new C0571Fm0("refresh", ""), new C0571Fm0("retry-after", ""), new C0571Fm0("server", ""), new C0571Fm0("set-cookie", ""), new C0571Fm0("strict-transport-security", ""), new C0571Fm0("transfer-encoding", ""), new C0571Fm0("user-agent", ""), new C0571Fm0("vary", ""), new C0571Fm0("via", ""), new C0571Fm0("www-authenticate", "")};
        a = c0571Fm0Arr;
        LinkedHashMap linkedHashMap = new LinkedHashMap(61);
        for (int i = 0; i < 61; i++) {
            if (!linkedHashMap.containsKey(c0571Fm0Arr[i].a)) {
                linkedHashMap.put(c0571Fm0Arr[i].a, Integer.valueOf(i));
            }
        }
        b = Collections.unmodifiableMap(linkedHashMap);
    }

    public static void a(C2677Zt c2677Zt) {
        int d = c2677Zt.d();
        for (int i = 0; i < d; i++) {
            byte i2 = c2677Zt.i(i);
            if (65 <= i2 && i2 < 91) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: ".concat(c2677Zt.p()));
            }
        }
    }
}
