package defpackage;

import java.util.List;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: qt, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC6934qt {
    public static final EnumC6934qt Q;
    public static final EnumC6934qt R;
    public static final EnumC6934qt S;
    public static final EnumC6934qt T;
    public static final EnumC6934qt U;
    public static final /* synthetic */ EnumC6934qt[] V;
    public static final /* synthetic */ C2980b50 W;
    public final String N;
    public final boolean O;
    public final List P;

    static {
        EnumC6934qt enumC6934qt = new EnumC6934qt(0, "NAME", "name", TK.m("naam", "business name", "business", "brand", "brand name"), false);
        Q = enumC6934qt;
        EnumC6934qt enumC6934qt2 = new EnumC6934qt(1, "TYPE", "type", TK.m("category", "kind", "business type", "kaam", "industry", "niche"), false);
        EnumC6934qt enumC6934qt3 = new EnumC6934qt(2, "LOCATION", "location", TK.m("city", "sheher", "shehar", "jagah", "area", "address"), false);
        EnumC6934qt enumC6934qt4 = new EnumC6934qt(3, "AUDIENCE", "audience", TK.m("target audience", "target", "customers", "customer", "grahak"), false);
        EnumC6934qt enumC6934qt5 = new EnumC6934qt(4, "SERVICES", "services", TK.m("service", "products", "product", "sewa", "sevayein", "items"), true);
        R = enumC6934qt5;
        EnumC6934qt enumC6934qt6 = new EnumC6934qt(5, "USPS", "usps", TK.m("usp", "khaasiyat", "khasiyat", "speciality", "specialty", "strengths"), true);
        S = enumC6934qt6;
        EnumC6934qt enumC6934qt7 = new EnumC6934qt(6, "TONE", "tone", TK.m("voice", "style", "brand voice", "andaaz", "andaz"), false);
        EnumC6934qt enumC6934qt8 = new EnumC6934qt(7, "OFFERS", "offers", TK.m("offer", "discount", "discounts", "deal", "deals", "scheme"), true);
        EnumC6934qt enumC6934qt9 = new EnumC6934qt(8, "FAQS", "faqs", TK.m("faq", "questions", "sawaal", "sawal"), true);
        EnumC6934qt enumC6934qt10 = new EnumC6934qt(9, "HANDLE", "handle", TK.m("instagram handle", "insta handle", "username", "id"), false);
        EnumC6934qt enumC6934qt11 = new EnumC6934qt(10, "PLATFORMS", "platforms", TK.m("platform", "channels", "channel", "social media"), true);
        T = enumC6934qt11;
        EnumC6934qt enumC6934qt12 = new EnumC6934qt(11, "PILLARS", "pillars", TK.m("pillar", "content pillars", "themes", "topics"), true);
        U = enumC6934qt12;
        EnumC6934qt[] enumC6934qtArr = {enumC6934qt, enumC6934qt2, enumC6934qt3, enumC6934qt4, enumC6934qt5, enumC6934qt6, enumC6934qt7, enumC6934qt8, enumC6934qt9, enumC6934qt10, enumC6934qt11, enumC6934qt12, new EnumC6934qt(12, "LANGUAGE", "language", TK.m("bhasha", "bhasa", "lang"), false), new EnumC6934qt(13, "PHONE", "phone", TK.m("number", "mobile", "whatsapp", "contact", "whatsapp number"), false), new EnumC6934qt(14, "WEBSITE", "website", TK.m("site", "web", "url", "link"), false)};
        V = enumC6934qtArr;
        W = new C2980b50(enumC6934qtArr);
    }

    public EnumC6934qt(int i, String str, String str2, List list, boolean z) {
        this.N = str2;
        this.O = z;
        this.P = list;
    }

    public static EnumC6934qt valueOf(String str) {
        return (EnumC6934qt) Enum.valueOf(EnumC6934qt.class, str);
    }

    public static EnumC6934qt[] values() {
        return (EnumC6934qt[]) V.clone();
    }
}
