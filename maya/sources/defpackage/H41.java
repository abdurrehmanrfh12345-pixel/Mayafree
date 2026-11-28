package defpackage;

import org.json.JSONArray;

/* loaded from: classes.dex */
public final class H41 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ U41 O;
    public final /* synthetic */ String P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ V41 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ EnumC0392Dt1 U;
    public final /* synthetic */ C7266sD0 V;
    public final /* synthetic */ YJ0 W;
    public final /* synthetic */ JSONArray X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ String Z;
    public final /* synthetic */ String a0;
    public final /* synthetic */ String b0;
    public final /* synthetic */ String c0;
    public final /* synthetic */ String d0;
    public final /* synthetic */ String e0;
    public final /* synthetic */ String f0;
    public final /* synthetic */ InterfaceC0439Ef0 g0;
    public final /* synthetic */ InterfaceC0439Ef0 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H41(U41 u41, String str, String str2, boolean z, V41 v41, String str3, EnumC0392Dt1 enumC0392Dt1, C7266sD0 c7266sD0, YJ0 yj0, JSONArray jSONArray, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, InterfaceC0439Ef0 interfaceC0439Ef0, C2824aT c2824aT) {
        super(3);
        this.O = u41;
        this.P = str;
        this.Q = str2;
        this.R = z;
        this.S = v41;
        this.T = str3;
        this.U = enumC0392Dt1;
        this.V = c7266sD0;
        this.W = yj0;
        this.X = jSONArray;
        this.Y = str4;
        this.Z = str5;
        this.a0 = str6;
        this.b0 = str7;
        this.c0 = str8;
        this.d0 = str9;
        this.e0 = str10;
        this.f0 = str11;
        this.g0 = interfaceC0439Ef0;
        this.h0 = c2824aT;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        InterfaceC3694dw2 interfaceC3694dw2 = (InterfaceC3694dw2) obj;
        String str = (String) obj2;
        boolean booleanValue = ((Boolean) obj3).booleanValue();
        U41 u41 = this.O;
        String str2 = this.P;
        if (booleanValue) {
            CharSequence charSequence = (CharSequence) u41.d.a();
            if (!AbstractC2396Xa2.p(charSequence)) {
                str2 = charSequence;
            }
            str2 = str2;
        }
        String str3 = str2;
        String str4 = this.Q.length() > 0 ? "relay" : "local";
        boolean z = this.R;
        V41 v41 = this.S;
        boolean z2 = z && !(GD1.a("actingMode") && v41.r0);
        String str5 = this.T;
        if (str5 == null) {
            IW1.g.getClass();
            str5 = UU1.j(v41, this.U);
        }
        String str6 = str5;
        C7266sD0 c7266sD0 = this.V;
        String str7 = c7266sD0.c;
        String str8 = (str7 == null || !this.W.R) ? null : str7;
        u41.getClass();
        C2824aT c2824aT = (C2824aT) this.h0;
        YJ0 yj0 = this.W;
        return new C1088Kl1(this.Q, yj0, str6, z2, new G41(str3, c7266sD0, yj0, this.U, this.S, u41, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, c2824aT), this.X, interfaceC3694dw2, str8, str, false, str4);
    }
}
