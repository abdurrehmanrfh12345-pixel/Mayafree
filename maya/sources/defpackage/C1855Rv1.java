package defpackage;

/* renamed from: Rv1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1855Rv1 extends AbstractC6829qS2 {
    public static final C1855Rv1 b = new C1855Rv1(0);
    public static final C1855Rv1 c = new C1855Rv1(1);
    public static final C1855Rv1 d = new C1855Rv1(2);
    public static final C1855Rv1 e = new C1855Rv1(3);
    public static final C1855Rv1 f = new C1855Rv1(4);
    public static final C1855Rv1 g = new C1855Rv1(5);
    public final /* synthetic */ int a;

    public /* synthetic */ C1855Rv1(int i) {
        this.a = i;
    }

    @Override // defpackage.AbstractC6829qS2
    public final String d() {
        switch (this.a) {
            case 0:
                return "active";
            case 1:
                return "clock_skew";
            case 2:
                return "plan_none";
            case 3:
                return "not_asked";
            case 4:
                return "plan_not_configured";
            default:
                return "plan_testers_only";
        }
    }
}
