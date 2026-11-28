package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class DR {
    public static final C8356wZ2 P;
    public static final DR Q;
    public static final DR R;
    public static final DR S;
    public static final DR T;
    public static final DR U;
    public static final DR V;
    public static final DR W;
    public static final DR X;
    public static final /* synthetic */ DR[] Y;
    public static final /* synthetic */ C2980b50 Z;
    public final String N;
    public final String O;

    static {
        DR dr = new DR(0, "INSTAGRAM", "instagram", "Instagram");
        Q = dr;
        DR dr2 = new DR(1, "FACEBOOK", "facebook", "Facebook");
        R = dr2;
        DR dr3 = new DR(2, "LINKEDIN", "linkedin", "LinkedIn");
        S = dr3;
        DR dr4 = new DR(3, "X", "x", "X");
        T = dr4;
        DR dr5 = new DR(4, "WHATSAPP", "whatsapp", "WhatsApp");
        U = dr5;
        DR dr6 = new DR(5, "YOUTUBE", "youtube", "YouTube");
        V = dr6;
        DR dr7 = new DR(6, "WEBSITE", "website", "Website");
        W = dr7;
        DR dr8 = new DR(7, "EMAIL", "email", "Email");
        X = dr8;
        DR[] drArr = {dr, dr2, dr3, dr4, dr5, dr6, dr7, dr8};
        Y = drArr;
        Z = new C2980b50(drArr);
        P = new C8356wZ2(24);
    }

    public DR(int i, String str, String str2, String str3) {
        this.N = str2;
        this.O = str3;
    }

    public static DR valueOf(String str) {
        return (DR) Enum.valueOf(DR.class, str);
    }

    public static DR[] values() {
        return (DR[]) Y.clone();
    }
}
