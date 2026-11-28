package defpackage;

/* loaded from: classes.dex */
public final class G41 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ String O;
    public final /* synthetic */ C7266sD0 P;
    public final /* synthetic */ YJ0 Q;
    public final /* synthetic */ EnumC0392Dt1 R;
    public final /* synthetic */ V41 S;
    public final /* synthetic */ U41 T;
    public final /* synthetic */ String U;
    public final /* synthetic */ String V;
    public final /* synthetic */ String W;
    public final /* synthetic */ String X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ String Z;
    public final /* synthetic */ String a0;
    public final /* synthetic */ String b0;
    public final /* synthetic */ InterfaceC0439Ef0 c0;
    public final /* synthetic */ InterfaceC0439Ef0 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G41(String str, C7266sD0 c7266sD0, YJ0 yj0, EnumC0392Dt1 enumC0392Dt1, V41 v41, U41 u41, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, InterfaceC0439Ef0 interfaceC0439Ef0, C2824aT c2824aT) {
        super(0);
        this.O = str;
        this.P = c7266sD0;
        this.Q = yj0;
        this.R = enumC0392Dt1;
        this.S = v41;
        this.T = u41;
        this.U = str2;
        this.V = str3;
        this.W = str4;
        this.X = str5;
        this.Y = str6;
        this.Z = str7;
        this.a0 = str8;
        this.b0 = str9;
        this.c0 = interfaceC0439Ef0;
        this.d0 = c2824aT;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        C7266sD0 c7266sD0 = this.P;
        boolean z = c7266sD0.e;
        YJ0 yj0 = this.Q;
        boolean z2 = z || !yj0.R;
        yj0.getClass();
        return U41.b(this.R, this.S, this.T, this.U, c7266sD0, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, (C2824aT) this.d0, this.O, z2, yj0 == YJ0.CONVERSATION, false);
    }
}
