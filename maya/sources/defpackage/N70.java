package defpackage;

/* loaded from: classes.dex */
public final class N70 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C7996v80 P;
    public final /* synthetic */ C2663Zp1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ N70(C7996v80 c7996v80, C2663Zp1 c2663Zp1, int i) {
        super(1);
        this.O = i;
        this.P = c7996v80;
        this.Q = c2663Zp1;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                AbstractC4244g8.p(this.P.a, "guardian_photo", ((Boolean) obj).booleanValue());
                C2663Zp1 c2663Zp1 = this.Q;
                BP2.e(c2663Zp1.h() + 1, c2663Zp1);
                return C0589Fq2.a;
            case 1:
                AbstractC4244g8.p(this.P.a, "hello_on", ((Boolean) obj).booleanValue());
                C2663Zp1 c2663Zp12 = this.Q;
                BP2.e(c2663Zp12.h() + 1, c2663Zp12);
                return C0589Fq2.a;
            case 2:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                C7996v80 c7996v80 = this.P;
                AbstractC4244g8.p(c7996v80.a, "open_greet_on", booleanValue);
                if (booleanValue) {
                    c7996v80.a.edit().putLong("open_greet_at", 0L).apply();
                }
                C2663Zp1 c2663Zp13 = this.Q;
                BP2.e(c2663Zp13.h() + 1, c2663Zp13);
                return C0589Fq2.a;
            case 3:
                AbstractC4244g8.p(this.P.a, "hello_talk", ((Boolean) obj).booleanValue());
                C2663Zp1 c2663Zp14 = this.Q;
                BP2.e(c2663Zp14.h() + 1, c2663Zp14);
                return C0589Fq2.a;
            case 4:
                AbstractC4244g8.p(this.P.a, "watch_telegram", ((Boolean) obj).booleanValue());
                C2663Zp1 c2663Zp15 = this.Q;
                BP2.e(c2663Zp15.h() + 1, c2663Zp15);
                return C0589Fq2.a;
            case 5:
                AbstractC4244g8.p(this.P.a, "watch_known", ((Boolean) obj).booleanValue());
                C2663Zp1 c2663Zp16 = this.Q;
                BP2.e(c2663Zp16.h() + 1, c2663Zp16);
                return C0589Fq2.a;
            case 6:
                AbstractC4244g8.p(this.P.a, "watch_say_stranger", ((Boolean) obj).booleanValue());
                C2663Zp1 c2663Zp17 = this.Q;
                BP2.e(c2663Zp17.h() + 1, c2663Zp17);
                return C0589Fq2.a;
            default:
                AbstractC4244g8.p(this.P.a, "intruder_photos", ((Boolean) obj).booleanValue());
                C2663Zp1 c2663Zp18 = this.Q;
                HP2.d(c2663Zp18.h() + 1, c2663Zp18);
                return C0589Fq2.a;
        }
    }
}
