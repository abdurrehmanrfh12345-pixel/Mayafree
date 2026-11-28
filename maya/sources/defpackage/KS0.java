package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class KS0 extends AbstractC1790Rf0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ InterfaceC7329sT V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ C0204By1 X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ C2663Zp1 Z;
    public final /* synthetic */ InterfaceC1367Nd1 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KS0(AS as, InterfaceC1367Nd1 interfaceC1367Nd1, C0204By1 c0204By1, String str, C2663Zp1 c2663Zp1, InterfaceC1367Nd1 interfaceC1367Nd12) {
        super(0, AbstractC6209nz0.class, "retry", "MatchScreen$retry(Lkotlinx/coroutines/CoroutineScope;Landroidx/compose/runtime/MutableState;Lcom/getmaya/android/play/PlayClient;Ljava/lang/String;Landroidx/compose/runtime/MutableIntState;Landroidx/compose/runtime/MutableState;)V", 0);
        this.V = as;
        this.W = interfaceC1367Nd1;
        this.X = c0204By1;
        this.Y = str;
        this.Z = c2663Zp1;
        this.a0 = interfaceC1367Nd12;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        C4061fP c4061fP = TS0.a;
        this.W.setValue(Boolean.TRUE);
        String str = this.Y;
        C2663Zp1 c2663Zp1 = this.Z;
        C0204By1 c0204By1 = this.X;
        PS0 ps0 = new PS0(c0204By1, str, c2663Zp1, null);
        InterfaceC7329sT interfaceC7329sT = this.V;
        KX2.d(interfaceC7329sT, null, 0, ps0, 3);
        KX2.d(interfaceC7329sT, null, 0, new QS0(c0204By1, this.a0, null), 3);
        return C0589Fq2.a;
    }
}
