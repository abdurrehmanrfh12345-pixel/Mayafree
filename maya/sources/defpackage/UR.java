package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class UR {
    public static final C1779Rc1 P;
    public static final UR Q;
    public static final UR R;
    public static final UR S;
    public static final UR T;
    public static final UR U;
    public static final /* synthetic */ UR[] V;
    public static final /* synthetic */ C2980b50 W;
    public final String N;
    public final String O;

    static {
        UR ur = new UR(0, "DRAFT", "draft", "Draft");
        Q = ur;
        UR ur2 = new UR(1, "REVIEW", "review", "Review");
        R = ur2;
        UR ur3 = new UR(2, "APPROVED", "approved", "Approved");
        S = ur3;
        UR ur4 = new UR(3, "SCHEDULED", "scheduled", "Scheduled");
        T = ur4;
        UR ur5 = new UR(4, "PUBLISHED", "published", "Published");
        U = ur5;
        UR[] urArr = {ur, ur2, ur3, ur4, ur5};
        V = urArr;
        W = new C2980b50(urArr);
        P = new C1779Rc1(25);
    }

    public UR(int i, String str, String str2, String str3) {
        this.N = str2;
        this.O = str3;
    }

    public static UR valueOf(String str) {
        return (UR) Enum.valueOf(UR.class, str);
    }

    public static UR[] values() {
        return (UR[]) V.clone();
    }
}
