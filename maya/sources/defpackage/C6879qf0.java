package defpackage;

/* renamed from: qf0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C6879qf0 extends AbstractC1790Rf0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ C0204By1 X;
    public final /* synthetic */ InterfaceC7329sT Y;
    public final /* synthetic */ InterfaceC1367Nd1 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6879qf0(InterfaceC1367Nd1 interfaceC1367Nd1, C0204By1 c0204By1, AS as, InterfaceC1367Nd1 interfaceC1367Nd12, int i) {
        super(0, AbstractC6209nz0.class, "add", "invoke$add(Landroidx/compose/runtime/MutableState;Lcom/getmaya/android/play/PlayClient;Lkotlinx/coroutines/CoroutineScope;Landroidx/compose/runtime/MutableState;)V", 0);
        this.V = i;
        switch (i) {
            case 1:
                this.W = interfaceC1367Nd1;
                this.X = c0204By1;
                this.Y = as;
                this.Z = interfaceC1367Nd12;
                super(0, AbstractC6209nz0.class, "add", "invoke$add(Landroidx/compose/runtime/MutableState;Lcom/getmaya/android/play/PlayClient;Lkotlinx/coroutines/CoroutineScope;Landroidx/compose/runtime/MutableState;)V", 0);
                return;
            default:
                this.W = interfaceC1367Nd1;
                this.X = c0204By1;
                this.Y = as;
                this.Z = interfaceC1367Nd12;
                return;
        }
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.V) {
            case 0:
                AS as = (AS) this.Y;
                InterfaceC1367Nd1 interfaceC1367Nd1 = this.W;
                String str = (String) interfaceC1367Nd1.getValue();
                if (!AbstractC2396Xa2.p(str)) {
                    AbstractC7574tR2.d(as, this.Z, "add", new C8229w4(this.X, str, interfaceC1367Nd1, null, 3));
                }
                return C0589Fq2.a;
            default:
                AS as2 = (AS) this.Y;
                InterfaceC1367Nd1 interfaceC1367Nd12 = this.W;
                String str2 = (String) interfaceC1367Nd12.getValue();
                if (!AbstractC2396Xa2.p(str2)) {
                    AbstractC7574tR2.d(as2, this.Z, "add", new C8229w4(this.X, str2, interfaceC1367Nd12, null, 3));
                }
                return C0589Fq2.a;
        }
    }
}
