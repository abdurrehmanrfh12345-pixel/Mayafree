package defpackage;

import com.getmaya.android.R;

/* loaded from: classes.dex */
public final class LS0 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ String O;
    public final /* synthetic */ InterfaceC0959Jf0 P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ String R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ String T;
    public final /* synthetic */ InterfaceC0439Ef0 U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ String W;
    public final /* synthetic */ boolean X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ InterfaceC0439Ef0 Z;
    public final /* synthetic */ InterfaceC7329sT a0;
    public final /* synthetic */ InterfaceC1367Nd1 b0;
    public final /* synthetic */ C0204By1 c0;
    public final /* synthetic */ String d0;
    public final /* synthetic */ C2663Zp1 e0;
    public final /* synthetic */ InterfaceC1367Nd1 f0;
    public final /* synthetic */ InterfaceC0543Ff0 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LS0(String str, C5802mM c5802mM, String str2, String str3, boolean z, String str4, C8584xU0 c8584xU0, boolean z2, String str5, boolean z3, String str6, GU0 gu0, AS as, InterfaceC1367Nd1 interfaceC1367Nd1, C0204By1 c0204By1, String str7, C2663Zp1 c2663Zp1, InterfaceC1367Nd1 interfaceC1367Nd12, IU0 iu0) {
        super(3);
        this.O = str;
        this.P = c5802mM;
        this.Q = str2;
        this.R = str3;
        this.S = z;
        this.T = str4;
        this.U = c8584xU0;
        this.V = z2;
        this.W = str5;
        this.X = z3;
        this.Y = str6;
        this.Z = gu0;
        this.a0 = as;
        this.b0 = interfaceC1367Nd1;
        this.c0 = c0204By1;
        this.d0 = str7;
        this.e0 = c2663Zp1;
        this.f0 = interfaceC1367Nd12;
        this.g0 = iu0;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x008c  */
    @Override // defpackage.InterfaceC1063Kf0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(Object obj, Object obj2, Object obj3) {
        InterfaceC0439Ef0 interfaceC0439Ef0;
        InterfaceC0439Ef0 ks0;
        TO to = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
            to.V();
        } else {
            AbstractC0151Bl0.d(this.O, null, null, to, 0, 6);
            this.P.j(to, 6);
            to.b0(1218291304);
            boolean z = this.S;
            String g = z ? p13.g(R.string.toolsui_pmatch_resume, to) : this.T;
            to.r(false);
            if (z) {
                ks0 = this.U;
            } else if (this.V) {
                ks0 = new KS0((AS) this.a0, this.b0, this.c0, this.d0, this.e0, this.f0);
            } else {
                interfaceC0439Ef0 = null;
                AbstractC0151Bl0.c(this.Q, this.R, null, g, interfaceC0439Ef0, this.W, !this.X ? new HS0(this.c0, (IU0) this.g0, this.d0, 1) : null, this.Y, this.Z, to, 0);
            }
            interfaceC0439Ef0 = ks0;
            AbstractC0151Bl0.c(this.Q, this.R, null, g, interfaceC0439Ef0, this.W, !this.X ? new HS0(this.c0, (IU0) this.g0, this.d0, 1) : null, this.Y, this.Z, to, 0);
        }
        return C0589Fq2.a;
    }
}
