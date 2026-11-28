package defpackage;

/* renamed from: di0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC3637di0 {
    public static final boolean a(int i) {
        return i == 2 || i == 3 || i == 4 || i == 7 || i == 8 || i == 13 || i == 14;
    }

    public static /* synthetic */ String b(int i) {
        switch (i) {
            case 1:
                return "-";
            case 2:
                return "hurt";
            case 3:
                return "relief";
            case 4:
                return "happy";
            case 5:
                return "with_him";
            case 6:
                return "missing";
            case 7:
                return "night";
            default:
                throw null;
        }
    }

    public static /* synthetic */ String c(int i) {
        switch (i) {
            case 1:
                return "campaign_plan";
            case 2:
                return "post";
            case 3:
                return "reel_script";
            case 4:
                return "carousel";
            case 5:
                return "repurpose";
            case 6:
                return "calendar";
            case 7:
                return "expand";
            case 8:
                return "blog_brief";
            case 9:
                return "seo_audit";
            case 10:
                return "keyword_research";
            case 11:
                return "competitor_research";
            case 12:
                return "trend_research";
            case TYPE_UINT32_VALUE:
                return "review_reply";
            case TYPE_ENUM_VALUE:
                return "review_themes";
            case 15:
                return "ads_plan";
            case 16:
                return "landing_page";
            case TYPE_SINT32_VALUE:
                return "n8n_workflow";
            case TYPE_SINT64_VALUE:
                return "kpi_summary";
            default:
                throw null;
        }
    }

    public static /* synthetic */ String d(int i) {
        if (i == 1) {
            return "unknown";
        }
        if (i == 2) {
            return "claimed";
        }
        if (i == 3) {
            return "confirmed";
        }
        if (i == 4) {
            return "none";
        }
        throw null;
    }

    public static /* synthetic */ String e(int i) {
        switch (i) {
            case 1:
                return "Marketing plan";
            case 2:
                return "Post";
            case 3:
                return "Reel script";
            case 4:
                return "Carousel";
            case 5:
                return "Repurpose";
            case 6:
                return "Content calendar";
            case 7:
                return "Content";
            case 8:
                return "Blog brief";
            case 9:
                return "SEO audit";
            case 10:
                return "Keyword research";
            case 11:
                return "Competitor research";
            case 12:
                return "Trend ideas";
            case TYPE_UINT32_VALUE:
                return "Review reply";
            case TYPE_ENUM_VALUE:
                return "Review themes";
            case 15:
                return "Ads plan";
            case 16:
                return "Landing page brief";
            case TYPE_SINT32_VALUE:
                return "n8n workflow";
            case TYPE_SINT64_VALUE:
                return "Marketing numbers";
            default:
                throw null;
        }
    }

    public static /* synthetic */ boolean f(int i) {
        if (i == 1) {
            return false;
        }
        if (i == 2 || i == 3) {
            return true;
        }
        throw null;
    }

    public static /* synthetic */ String g(int i) {
        switch (i) {
            case 1:
                return "ok";
            case 2:
                return "wrong_text";
            case 3:
                return "rejected";
            case 4:
                return "not_allowed";
            case 5:
                return "no_internet";
            case 6:
                return "busy";
            case 7:
                return "unknown";
            default:
                throw null;
        }
    }

    public static /* synthetic */ String h(int i) {
        if (i == 1) {
            return "keep";
        }
        if (i == 2) {
            return "low_conf";
        }
        if (i == 3) {
            return "far";
        }
        throw null;
    }

    public static int i(int i, int i2, int i3) {
        return (AbstractC8195vw.C(i) + i2) * i3;
    }

    public static C2957b0 j(C2980b50 c2980b50, C2980b50 c2980b502) {
        c2980b50.getClass();
        return new C2957b0(c2980b502, 0);
    }

    public static String k(int i, int i2, String str, String str2) {
        return str + i + str2 + i2;
    }

    public static String l(String str, int i, String str2, String str3, String str4) {
        return str + str2 + i + str3 + str4;
    }

    public static void m(int i, int i2, int i3, int i4, int i5) {
        AbstractC7102rY2.a(i);
        AbstractC7102rY2.a(i2);
        AbstractC7102rY2.a(i3);
        AbstractC7102rY2.a(i4);
        AbstractC7102rY2.a(i5);
    }

    public static /* synthetic */ void n(InterfaceC5079jT interfaceC5079jT) {
        if (interfaceC5079jT != null) {
            throw new ClassCastException();
        }
    }

    public static void o(StringBuilder sb, String str, String str2, String str3, String str4) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
    }

    public static /* synthetic */ String p(int i) {
        if (i == 1) {
            return "TWO_DAYS";
        }
        if (i == 2) {
            return "TOMORROW";
        }
        if (i == 3) {
            return "TODAY";
        }
        throw null;
    }

    public static /* synthetic */ String q(int i) {
        if (i == 1) {
            return "PLAIN";
        }
        if (i == 2) {
            return "PLAYBOOK";
        }
        if (i == 3) {
            return "TERMUX";
        }
        throw null;
    }

    public static /* synthetic */ String r(int i) {
        if (i == 1) {
            return "IMAGES";
        }
        if (i == 2) {
            return "CHAT";
        }
        throw null;
    }

    public static /* synthetic */ String s(int i) {
        switch (i) {
            case 1:
                return "PLAN";
            case 2:
                return "POST";
            case 3:
                return "REEL";
            case 4:
                return "CAROUSEL";
            case 5:
                return "REPURPOSE";
            case 6:
                return "CALENDAR";
            case 7:
                return "EXPAND";
            case 8:
                return "BLOG";
            case 9:
                return "SEO";
            case 10:
                return "KEYWORDS";
            case 11:
                return "COMPETITORS";
            case 12:
                return "TRENDS";
            case TYPE_UINT32_VALUE:
                return "REVIEW";
            case TYPE_ENUM_VALUE:
                return "REVIEW_THEMES";
            case 15:
                return "ADS";
            case 16:
                return "LANDING";
            case TYPE_SINT32_VALUE:
                return "N8N";
            case TYPE_SINT64_VALUE:
                return "KPI_SUMMARY";
            default:
                return "null";
        }
    }
}
