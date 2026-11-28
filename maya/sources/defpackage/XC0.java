package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class XC0 {
    public static final C2366Wt0 Q;
    public static final XC0 R;
    public static final XC0 S;
    public static final XC0 T;
    public static final XC0 U;
    public static final XC0 V;
    public static final XC0 W;
    public static final XC0 X;
    public static final XC0 Y;
    public static final /* synthetic */ XC0[] Z;
    public static final /* synthetic */ C2980b50 a0;
    public final String N;
    public final String O;
    public final boolean P;

    static {
        XC0 xc0 = new XC0("REACH", "reach", "Reach", 0, false);
        R = xc0;
        XC0 xc02 = new XC0("IMPRESSIONS", "impressions", "Impressions", 1, false);
        S = xc02;
        XC0 xc03 = new XC0("ENGAGEMENT", "engagement", "Engagement", 2, false);
        T = xc03;
        XC0 xc04 = new XC0("SESSIONS", "sessions", "Website sessions", 3, false);
        U = xc04;
        XC0 xc05 = new XC0("LEADS", "leads", "Leads", 4, false);
        V = xc05;
        XC0 xc06 = new XC0("CONVERSIONS", "conversions", "Conversions", 5, false);
        W = xc06;
        XC0 xc07 = new XC0("SPEND", "spend", "Ad spend", 6, true);
        X = xc07;
        XC0 xc08 = new XC0("REVENUE", "revenue", "Revenue", 7, true);
        Y = xc08;
        XC0[] xc0Arr = {xc0, xc02, xc03, xc04, xc05, xc06, xc07, xc08};
        Z = xc0Arr;
        a0 = new C2980b50(xc0Arr);
        Q = new C2366Wt0(1);
    }

    public XC0(String str, String str2, String str3, int i, boolean z) {
        this.N = str2;
        this.O = str3;
        this.P = z;
    }

    public static XC0 valueOf(String str) {
        return (XC0) Enum.valueOf(XC0.class, str);
    }

    public static XC0[] values() {
        return (XC0[]) Z.clone();
    }
}
