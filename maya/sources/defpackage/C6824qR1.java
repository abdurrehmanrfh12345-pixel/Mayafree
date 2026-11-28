package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* renamed from: qR1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6824qR1 {
    public static final List a;
    public static final C6534pH1 b;
    public static final C6534pH1 c;
    public static final C6534pH1 d;
    public static final C6534pH1 e;
    public static final C6534pH1 f;
    public static final C6534pH1 g;
    public static final C6534pH1 h;
    public static final C6534pH1 i;
    public static final C6534pH1 j;
    public static final Set k;
    public static final List l;
    public static final C6534pH1 m;
    public static final C6534pH1 n;
    public static final ArrayList o;

    static {
        List m2 = TK.m(new C6574pR1("AIza", 30), new C6574pR1("sk-ant-", 16), new C6574pR1("sk-", 20), new C6574pR1("sk_live_", 16, "A-Za-z0-9"), new C6574pR1("sk_test_", 16, "A-Za-z0-9"), new C6574pR1("rk_live_", 16, "A-Za-z0-9"), new C6574pR1("ghp_", 20, "A-Za-z0-9"), new C6574pR1("gho_", 20, "A-Za-z0-9"), new C6574pR1("ghu_", 20, "A-Za-z0-9"), new C6574pR1("ghs_", 20, "A-Za-z0-9"), new C6574pR1("ghr_", 20, "A-Za-z0-9"), new C6574pR1("github_pat_", 20, "A-Za-z0-9_"), new C6574pR1("xoxb-", 10), new C6574pR1("xoxp-", 10), new C6574pR1("xoxa-", 10), new C6574pR1("xoxr-", 10), new C6574pR1("xoxs-", 10), new C6574pR1("xoxo-", 10), new C6574pR1("EAA", 20, "A-Za-z0-9"), new C6574pR1("AKIA", 16, "0-9A-Z"), new C6574pR1("ASIA", 16, "0-9A-Z"), new C6574pR1("hf_", 20, "A-Za-z0-9"), new C6574pR1("gsk_", 20, "A-Za-z0-9"), new C6574pR1("npm_", 30, "A-Za-z0-9"), new C6574pR1("glpat-", 16));
        a = m2;
        b = new C6534pH1(SK.R(SK.k0(m2, new C8403wl1(23)), "|", null, null, C3315cQ1.T, 30));
        c = new C6534pH1("eyJ[A-Za-z0-9_\\-]{8,}\\.[A-Za-z0-9_\\-]{8,}\\.[A-Za-z0-9_\\-]{6,}");
        d = new C6534pH1("(?i)\\bbearer\\s+([A-Za-z0-9._~+/=\\-]{8,})");
        e = new C6534pH1("(?i)[?&](?:key|api_key|apikey|token|access_token|auth_token|secret|client_secret|password|pass|sig|signature)=([^&\\s#'\"]+)");
        f = new C6534pH1("[A-Za-z][A-Za-z0-9+.\\-]*://[^/\\s:@]+:([^@\\s/]+)@");
        g = new C6534pH1("(?i)(?<![A-Za-z0-9_\\-])--(?:token|password|passwd|pass|api-key|apikey|api_key|secret|auth-token|access-token|key)(?:=|\\s+)(\"[^\"]*\"|'[^']*'|[^\\s\"']+)");
        h = new C6534pH1("(?<![A-Za-z0-9_])([A-Za-z_][A-Za-z0-9_.\\-]*)\\s*=\\s*(\"[^\"]*\"|'[^']*'|[^\\s;&|]+)");
        i = new C6534pH1("\"([A-Za-z_][A-Za-z0-9_.\\-]*)\"\\s*:\\s*\"([^\"]*)\"");
        j = new C6534pH1("^\\s*(?:-\\s+)?([A-Za-z_][A-Za-z0-9_.\\-]*)\\s*:\\s+(\\S.*?)\\s*$");
        k = AbstractC7835uU1.h("KEY", "APIKEY", "TOKEN", "SECRET", "PASS", "PASSWD", "PASSWORD", "PASSPHRASE", "PRIVATEKEY", "CREDENTIALS_JSON");
        l = TK.m(C3315cQ1.V, C3315cQ1.X, C3315cQ1.Y, C3315cQ1.Z, C3315cQ1.a0, C3315cQ1.c0, C3315cQ1.d0, C3315cQ1.e0, C3315cQ1.f0);
        m = new C6534pH1("-----BEGIN [A-Z0-9 ]*PRIVATE KEY-----");
        n = new C6534pH1("-----END [A-Z0-9 ]*PRIVATE KEY-----");
        ArrayList arrayList = new ArrayList(UK.t(m2, 10));
        Iterator it = m2.iterator();
        while (it.hasNext()) {
            arrayList.add(((C6574pR1) it.next()).a);
        }
        o = SK.e0("eyJ", arrayList);
    }

    public static final List a(C6534pH1 c6534pH1, String str) {
        return XT1.m(XT1.j(C6534pH1.c(c6534pH1, str), C3315cQ1.h0));
    }

    public static final boolean b(String str) {
        String t0 = AbstractC1564Pa2.t0(str, '\"', '\'');
        return t0.length() == 0 || AbstractC2396Xa2.u(t0, "$", false) || AbstractC2396Xa2.u(t0, "/", false) || AbstractC2396Xa2.u(t0, "~/", false) || AbstractC2396Xa2.u(t0, "./", false) || AbstractC2396Xa2.u(t0, "<", false) || AbstractC7835uU1.h("true", "false", "yes", "no", "null", "none", "on", "off").contains(t0.toLowerCase(Locale.ROOT));
    }

    public static boolean c(String str) {
        StringBuilder sb = new StringBuilder(str.length() + 4);
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char charAt = str.charAt(i2);
            if (i2 > 0 && Character.isUpperCase(charAt) && Character.isLowerCase(str.charAt(i2 - 1))) {
                sb.append('_');
            }
            sb.append(charAt);
        }
        List d0 = AbstractC1564Pa2.d0(sb.toString().toUpperCase(Locale.ROOT), new char[]{'_', '-', '.'}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : d0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (k.contains((String) it.next())) {
                    return true;
                }
            }
        }
        return false;
    }
}
