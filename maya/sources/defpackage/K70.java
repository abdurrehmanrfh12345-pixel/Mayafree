package defpackage;

/* loaded from: classes.dex */
public final class K70 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C7996v80 P;
    public final /* synthetic */ C2663Zp1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ K70(C7996v80 c7996v80, C2663Zp1 c2663Zp1, int i) {
        super(0);
        this.O = i;
        this.P = c7996v80;
        this.Q = c2663Zp1;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        C2663Zp1 c2663Zp1 = this.Q;
        C7996v80 c7996v80 = this.P;
        switch (this.O) {
            case 0:
                AbstractC4244g8.p(c7996v80.a, "touch_guard_face", true);
                BP2.e(c2663Zp1.h() + 1, c2663Zp1);
                return c0589Fq2;
            case 1:
                AbstractC4244g8.p(c7996v80.a, "guardian_face", true);
                BP2.e(c2663Zp1.h() + 1, c2663Zp1);
                return c0589Fq2;
            case 2:
                C1310Mp0 c1310Mp0 = EnumC1879Sb1.P;
                c7996v80.c(5, 12);
                BP2.e(c2663Zp1.h() + 1, c2663Zp1);
                return c0589Fq2;
            case 3:
                C1310Mp0 c1310Mp02 = EnumC1879Sb1.P;
                c7996v80.c(4, 10);
                BP2.e(c2663Zp1.h() + 1, c2663Zp1);
                return c0589Fq2;
            case 4:
                C1310Mp0 c1310Mp03 = EnumC1879Sb1.P;
                c7996v80.c(0, 24);
                BP2.e(c2663Zp1.h() + 1, c2663Zp1);
                return c0589Fq2;
            case 5:
                c7996v80.a.edit().putString("watch_lens", "back".equals("front") ? "front" : "back").apply();
                BP2.e(c2663Zp1.h() + 1, c2663Zp1);
                return c0589Fq2;
            case 6:
                c7996v80.a.edit().putString("watch_lens", "front".equals("front") ? "front" : "back").apply();
                BP2.e(c2663Zp1.h() + 1, c2663Zp1);
                return c0589Fq2;
            case 7:
                AbstractC4244g8.p(c7996v80.a, "liveness", false);
                HP2.d(c2663Zp1.h() + 1, c2663Zp1);
                return c0589Fq2;
            case 8:
                UG ug = EnumC7496t80.P;
                c7996v80.a.edit().putString("relock", "every").apply();
                HP2.d(c2663Zp1.h() + 1, c2663Zp1);
                return c0589Fq2;
            case 9:
                UG ug2 = EnumC7496t80.P;
                c7996v80.a.edit().putString("relock", "1m").apply();
                HP2.d(c2663Zp1.h() + 1, c2663Zp1);
                return c0589Fq2;
            default:
                UG ug3 = EnumC7496t80.P;
                c7996v80.a.edit().putString("relock", "5m").apply();
                HP2.d(c2663Zp1.h() + 1, c2663Zp1);
                return c0589Fq2;
        }
    }
}
