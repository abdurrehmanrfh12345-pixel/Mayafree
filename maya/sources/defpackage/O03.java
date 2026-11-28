package defpackage;

import java.util.Map;

/* loaded from: classes.dex */
public abstract class O03 {
    public static C1854Rv0 a;
    public static C1854Rv0 b;

    public static final String a(String str, boolean z) {
        return z ? "" : str;
    }

    public static String b(String str, boolean z) {
        return (z && GD1.a("capabilitiesAgentic")) ? AbstractC1668Qa2.h(GD1.c("capabilitiesAgentic", new C1727Qp1("callName", str))) : AbstractC1668Qa2.h(GD1.c("capabilities", new C1727Qp1("callName", str), new C1727Qp1("toolGateway", AbstractC1668Qa2.h(GD1.c("toolGateway", new C1727Qp1("callName", str)))), new C1727Qp1("officeWork", AbstractC1668Qa2.h(GD1.c("officeWork", new C1727Qp1("callName", str))))));
    }

    public static String c(int i, String str) {
        int l = BU2.l(i, 0, 2);
        return l != 0 ? l != 2 ? GD1.c("emotionBalanced", new C1727Qp1("callName", str)) : GD1.c("emotionFull", new C1727Qp1("callName", str)) : GD1.c("emotionLow", new C1727Qp1("callName", str));
    }

    public static String d(String str, String str2, String str3, String str4, boolean z) {
        Map map = GD1.a;
        return AbstractC1668Qa2.h(GD1.c("fridayPrompt", new C1727Qp1("callName", str), new C1727Qp1("capabilities", b(str, z)), new C1727Qp1("contextSection", str4), new C1727Qp1("memorySection", str2), new C1727Qp1("resumeSection", str3), new C1727Qp1("personaSwitchGuidance", h(str))));
    }

    public static final C1854Rv0 e() {
        C1854Rv0 c1854Rv0 = b;
        if (c1854Rv0 != null) {
            return c1854Rv0;
        }
        C1750Qv0 c1750Qv0 = new C1750Qv0("Rounded.Star", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = AbstractC8936yt2.a;
        L62 l62 = new L62(ZK.b);
        C0622Fz h = AbstractC3830eU.h(12.0f, 17.27f, 4.15f, 2.51f);
        h.g(0.76f, 0.46f, 1.69f, -0.22f, 1.49f, -1.08f);
        h.k(-1.1f, -4.72f);
        h.k(3.67f, -3.18f);
        h.g(0.67f, -0.58f, 0.31f, -1.68f, -0.57f, -1.75f);
        h.k(-4.83f, -0.41f);
        h.k(-1.89f, -4.46f);
        h.g(-0.34f, -0.81f, -1.5f, -0.81f, -1.84f, 0.0f);
        h.j(9.19f, 8.63f);
        h.j(4.36f, 9.04f);
        h.g(-0.88f, 0.07f, -1.24f, 1.17f, -0.57f, 1.75f);
        h.k(3.67f, 3.18f);
        h.k(-1.1f, 4.72f);
        h.g(-0.2f, 0.86f, 0.73f, 1.54f, 1.49f, 1.08f);
        h.j(12.0f, 17.27f);
        h.e();
        C1750Qv0.a(c1750Qv0, h.a, "", l62, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
        C1854Rv0 b2 = c1750Qv0.b();
        b = b2;
        return b2;
    }

    public static String f(String str, String str2, String str3, String str4, boolean z) {
        Map map = GD1.a;
        return AbstractC1668Qa2.h(GD1.c("mayaNormalPrompt", new C1727Qp1("callName", str), new C1727Qp1("capabilities", b(str, z)), new C1727Qp1("contextSection", str4), new C1727Qp1("memorySection", str2), new C1727Qp1("resumeSection", str3), new C1727Qp1("personaSwitchGuidance", h(str))));
    }

    public static String g(int i, String str, String str2, String str3, String str4, boolean z) {
        if (z && GD1.a("mayaPromptAgentic") && GD1.a("capabilitiesAgentic")) {
            return AbstractC1668Qa2.h(GD1.c("mayaPromptAgentic", new C1727Qp1("callName", str), new C1727Qp1("emotionBlock", c(i, str)), new C1727Qp1("capabilities", b(str, true)), new C1727Qp1("contextSection", str4), new C1727Qp1("memorySection", str2), new C1727Qp1("resumeSection", str3), new C1727Qp1("personaSwitchGuidance", h(str))));
        }
        Map map = GD1.a;
        return AbstractC1668Qa2.h(GD1.c("mayaPrompt", new C1727Qp1("callName", str), new C1727Qp1("emotionBlock", c(i, str)), new C1727Qp1("toolGateway", AbstractC1668Qa2.h(GD1.c("toolGateway", new C1727Qp1("callName", str)))), new C1727Qp1("officeWork", AbstractC1668Qa2.h(GD1.c("officeWork", new C1727Qp1("callName", str)))), new C1727Qp1("contextSection", str4), new C1727Qp1("memorySection", str2), new C1727Qp1("resumeSection", str3), new C1727Qp1("personaSwitchGuidance", h(str))));
    }

    public static String h(String str) {
        return AbstractC1668Qa2.h(GD1.c("personaSwitchGuidance", new C1727Qp1("callName", str)));
    }
}
