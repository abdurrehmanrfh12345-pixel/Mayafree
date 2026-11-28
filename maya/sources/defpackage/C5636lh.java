package defpackage;

/* renamed from: lh, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5636lh extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C2313Wg P;
    public final /* synthetic */ C2663Zp1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5636lh(C2313Wg c2313Wg, C2663Zp1 c2663Zp1, int i) {
        super(1);
        this.O = i;
        this.P = c2313Wg;
        this.Q = c2663Zp1;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                this.P.a.edit().putString("relock", ((EnumC7496t80) obj).N).apply();
                AbstractC4244g8.o(1, this.Q);
                return C0589Fq2.a;
            case 1:
                this.P.a.edit().putString("voice_mode", ((EnumC6882qg) obj).N).apply();
                AbstractC4244g8.o(1, this.Q);
                return C0589Fq2.a;
            case 2:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                AbstractC4244g8.p(this.P.a, "on", booleanValue);
                if (booleanValue) {
                    C0030Ah.N.h("settings");
                }
                JT2.j(this.Q);
                return C0589Fq2.a;
            case 3:
                this.P.a.edit().putString("relock", ((EnumC7496t80) obj).N).apply();
                JT2.j(this.Q);
                return C0589Fq2.a;
            case 4:
                this.P.a.edit().putString("voice_mode", ((EnumC6882qg) obj).N).apply();
                JT2.j(this.Q);
                return C0589Fq2.a;
            case 5:
                AbstractC4244g8.p(this.P.a, "shots_blocked", ((Boolean) obj).booleanValue());
                JT2.j(this.Q);
                return C0589Fq2.a;
            default:
                AbstractC4244g8.p(this.P.a, "hide_content", ((Boolean) obj).booleanValue());
                JT2.j(this.Q);
                return C0589Fq2.a;
        }
    }
}
