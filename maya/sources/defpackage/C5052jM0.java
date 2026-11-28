package defpackage;

/* renamed from: jM0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5052jM0 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC2640Zj2 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5052jM0(InterfaceC2640Zj2 interfaceC2640Zj2, int i) {
        super(0);
        this.O = i;
        this.P = interfaceC2640Zj2;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                this.P.a();
                return C0589Fq2.a;
            default:
                this.P.onCancel();
                return C0589Fq2.a;
        }
    }
}
