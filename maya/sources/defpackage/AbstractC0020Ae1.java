package defpackage;

import java.util.ArrayList;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* renamed from: Ae1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0020Ae1 {
    public static final Map a = CP0.f(new C1727Qp1("lead_generation", "n8nTemplateLeadGeneration"), new C1727Qp1("seo_research", "n8nTemplateSeoResearch"), new C1727Qp1("social_content", "n8nTemplateSocialContent"), new C1727Qp1("email", "n8nTemplateEmail"), new C1727Qp1("reporting", "n8nTemplateReporting"), new C1727Qp1("review_management", "n8nTemplateReviewManagement"));

    public static Map a() {
        Set<Map.Entry> entrySet = a.entrySet();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : entrySet) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            C6909qm2 c6909qm2 = C6909qm2.a;
            String c = C6909qm2.c(str2, new C1727Qp1[0]);
            C1727Qp1 c1727Qp1 = c != null ? new C1727Qp1(str, c) : null;
            if (c1727Qp1 != null) {
                arrayList.add(c1727Qp1);
            }
        }
        return CP0.l(arrayList);
    }

    public static boolean b(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        return AbstractC1564Pa2.x(lowerCase, "trigger", false) || AbstractC2396Xa2.m(lowerCase, ".webhook", false) || AbstractC2396Xa2.m(lowerCase, ".cron", false) || AbstractC2396Xa2.m(lowerCase, ".formtrigger", false) || AbstractC2396Xa2.m(lowerCase, ".start", false);
    }
}
