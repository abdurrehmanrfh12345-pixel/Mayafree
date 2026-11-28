package defpackage;

import java.util.Map;
import java.util.Set;

/* renamed from: Wh1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2319Wh1 {
    public static final Set a = AbstractC7835uU1.h("invalid_grant", "invalid_client", "unauthorized_client", "invalid_token");

    public static String a(Map map) {
        return SK.R(map.entrySet(), "&", null, null, C0644Ge1.g0, 30);
    }

    public static String b(C2215Vh1 c2215Vh1, String str) {
        boolean p = AbstractC2396Xa2.p(str);
        String str2 = c2215Vh1.h;
        return p ? str2 : AbstractC3830eU.j(str2, "/", str);
    }
}
