package defpackage;

/* loaded from: classes.dex */
public final class XA1 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ TG1 O;
    public final /* synthetic */ YA1 P;
    public final /* synthetic */ C0099Ay0 Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ long S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XA1(TG1 tg1, YA1 ya1, C0099Ay0 c0099Ay0, long j, long j2) {
        super(0);
        this.O = tg1;
        this.P = ya1;
        this.Q = c0099Ay0;
        this.R = j;
        this.S = j2;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        YA1 ya1 = this.P;
        InterfaceC2754aB1 positionProvider = ya1.getPositionProvider();
        HD0 parentLayoutDirection = ya1.getParentLayoutDirection();
        this.O.N = positionProvider.a(this.Q, this.R, parentLayoutDirection, this.S);
        return C0589Fq2.a;
    }
}
