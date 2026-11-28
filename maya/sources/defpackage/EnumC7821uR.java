package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: uR, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC7821uR {
    public static final C3841eW2 P;
    public static final EnumC7821uR Q;
    public static final EnumC7821uR R;
    public static final EnumC7821uR S;
    public static final EnumC7821uR T;
    public static final EnumC7821uR U;
    public static final EnumC7821uR V;
    public static final /* synthetic */ EnumC7821uR[] W;
    public static final /* synthetic */ C2980b50 X;
    public final String N;
    public final String O;

    static {
        EnumC7821uR enumC7821uR = new EnumC7821uR(0, "POST", "post", "Post");
        Q = enumC7821uR;
        EnumC7821uR enumC7821uR2 = new EnumC7821uR(1, "REEL", "reel_script", "Reel script");
        R = enumC7821uR2;
        EnumC7821uR enumC7821uR3 = new EnumC7821uR(2, "CAROUSEL", "carousel", "Carousel");
        S = enumC7821uR3;
        EnumC7821uR enumC7821uR4 = new EnumC7821uR(3, "STORY", "story", "Story");
        T = enumC7821uR4;
        EnumC7821uR enumC7821uR5 = new EnumC7821uR(4, "BLOG", "blog_brief", "Blog brief");
        U = enumC7821uR5;
        EnumC7821uR enumC7821uR6 = new EnumC7821uR(5, "EMAIL", "email", "Email");
        V = enumC7821uR6;
        EnumC7821uR[] enumC7821uRArr = {enumC7821uR, enumC7821uR2, enumC7821uR3, enumC7821uR4, enumC7821uR5, enumC7821uR6};
        W = enumC7821uRArr;
        X = new C2980b50(enumC7821uRArr);
        P = new C3841eW2(24);
    }

    public EnumC7821uR(int i, String str, String str2, String str3) {
        this.N = str2;
        this.O = str3;
    }

    public static EnumC7821uR valueOf(String str) {
        return (EnumC7821uR) Enum.valueOf(EnumC7821uR.class, str);
    }

    public static EnumC7821uR[] values() {
        return (EnumC7821uR[]) W.clone();
    }
}
