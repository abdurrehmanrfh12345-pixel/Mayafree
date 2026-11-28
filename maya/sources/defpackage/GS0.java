package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class GS0 extends AbstractC1790Rf0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int V;
    public final /* synthetic */ C0204By1 W;
    public final /* synthetic */ InterfaceC0439Ef0 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GS0(C0204By1 c0204By1, GU0 gu0, int i) {
        super(0, AbstractC6209nz0.class, "cancel", "MatchScreen$cancel(Lcom/getmaya/android/play/PlayClient;Lkotlin/jvm/functions/Function0;)V", 0);
        this.V = i;
        switch (i) {
            case 1:
                this.W = c0204By1;
                this.X = gu0;
                super(0, AbstractC6209nz0.class, "cancel", "MatchScreen$cancel(Lcom/getmaya/android/play/PlayClient;Lkotlin/jvm/functions/Function0;)V", 0);
                return;
            default:
                this.W = c0204By1;
                this.X = gu0;
                return;
        }
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.V) {
            case 0:
                GU0 gu0 = (GU0) this.X;
                this.W.k();
                gu0.a();
                return C0589Fq2.a;
            default:
                GU0 gu02 = (GU0) this.X;
                this.W.k();
                gu02.a();
                return C0589Fq2.a;
        }
    }
}
