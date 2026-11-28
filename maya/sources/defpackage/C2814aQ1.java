package defpackage;

/* renamed from: aQ1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2814aQ1 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C3065bQ1 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2814aQ1(C3065bQ1 c3065bQ1, int i) {
        super(0);
        this.O = i;
        this.P = c3065bQ1;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                return Float.valueOf(this.P.a0.g());
            default:
                return Float.valueOf(this.P.a0.f());
        }
    }
}
