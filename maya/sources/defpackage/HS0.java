package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class HS0 extends AbstractC1790Rf0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HS0(C3425cs c3425cs, GD0 gd0, InterfaceC0439Ef0 interfaceC0439Ef0) {
        super(0, AbstractC6209nz0.class, "localRect", "bringChildIntoView$localRect(Landroidx/compose/foundation/relocation/BringIntoViewResponderNode;Landroidx/compose/ui/layout/LayoutCoordinates;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/geometry/Rect;", 0);
        this.V = 2;
        this.W = c3425cs;
        this.X = gd0;
        this.Y = interfaceC0439Ef0;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        Object obj = this.X;
        Object obj2 = this.W;
        Object obj3 = this.Y;
        switch (this.V) {
            case 0:
                ((C0204By1) obj2).k();
                ((IU0) ((InterfaceC0543Ff0) obj)).l((String) obj3);
                return c0589Fq2;
            case 1:
                C4061fP c4061fP = TS0.a;
                ((C0204By1) obj2).k();
                ((IU0) ((InterfaceC0543Ff0) obj)).l((String) obj3);
                return c0589Fq2;
            default:
                return C3425cs.Q0((C3425cs) obj2, (GD0) obj, (InterfaceC0439Ef0) obj3);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HS0(C0204By1 c0204By1, IU0 iu0, String str, int i) {
        super(0, AbstractC6209nz0.class, "withMaya", "MatchScreen$withMaya(Lcom/getmaya/android/play/PlayClient;Lkotlin/jvm/functions/Function1;Ljava/lang/String;)V", 0);
        this.V = i;
        switch (i) {
            case 1:
                this.W = c0204By1;
                this.X = iu0;
                this.Y = str;
                super(0, AbstractC6209nz0.class, "withMaya", "MatchScreen$withMaya(Lcom/getmaya/android/play/PlayClient;Lkotlin/jvm/functions/Function1;Ljava/lang/String;)V", 0);
                return;
            default:
                this.W = c0204By1;
                this.X = iu0;
                this.Y = str;
                return;
        }
    }
}
