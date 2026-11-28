package defpackage;

/* renamed from: pU0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6585pU0 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC7329sT P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ C5129jf1 R;
    public final /* synthetic */ C5218k10 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6585pU0(InterfaceC7329sT interfaceC7329sT, String str, C5129jf1 c5129jf1, C5218k10 c5218k10, int i) {
        super(1);
        this.O = i;
        this.P = interfaceC7329sT;
        this.Q = str;
        this.R = c5129jf1;
        this.S = c5218k10;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                C5129jf1 c5129jf1 = this.R;
                C5218k10 c5218k10 = this.S;
                L7.k(this.P, this.Q, c5129jf1, c5218k10, (String) obj);
                return C0589Fq2.a;
            case 1:
                String concat = "play_match/".concat((String) obj);
                L7.e(this.P, this.Q, this.R, this.S, concat);
                return C0589Fq2.a;
            case 2:
                String concat2 = "play_chat/".concat((String) obj);
                L7.e(this.P, this.Q, this.R, this.S, concat2);
                return C0589Fq2.a;
            default:
                String concat3 = "play_chat/".concat((String) obj);
                L7.e(this.P, this.Q, this.R, this.S, concat3);
                return C0589Fq2.a;
        }
    }
}
