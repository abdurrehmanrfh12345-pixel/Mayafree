package defpackage;

/* renamed from: Kg0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1067Kg0 extends AbstractC1790Rf0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ InterfaceC0439Ef0 V;
    public final /* synthetic */ InterfaceC0439Ef0 W;
    public final /* synthetic */ InterfaceC0439Ef0 X;
    public final /* synthetic */ InterfaceC0439Ef0 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1067Kg0(GU0 gu0, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0439Ef0 interfaceC0439Ef02, InterfaceC0439Ef0 interfaceC0439Ef03) {
        super(1, AbstractC6209nz0.class, "openWithMaya", "GamesScreen$openWithMaya(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ljava/lang/String;)V", 0);
        this.V = gu0;
        this.W = interfaceC0439Ef0;
        this.X = interfaceC0439Ef02;
        this.Y = interfaceC0439Ef03;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        String str = (String) obj;
        switch (str.hashCode()) {
            case -1367590532:
                if (str.equals("carrom")) {
                    this.Y.a();
                    break;
                }
                break;
            case -898031821:
                if (str.equals("snakes")) {
                    this.X.a();
                    break;
                }
                break;
            case 3333076:
                if (str.equals("ludo")) {
                    this.W.a();
                    break;
                }
                break;
            case 94627584:
                if (str.equals("chess")) {
                    this.V.a();
                    break;
                }
                break;
        }
        return C0589Fq2.a;
    }
}
