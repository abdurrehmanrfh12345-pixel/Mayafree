package defpackage;

/* renamed from: Ec, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0426Ec extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ AbstractC0530Fc P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0426Ec(C6445ov2 c6445ov2, int i) {
        super(0);
        this.O = i;
        this.P = c6445ov2;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        C2914ap1 snapshotObserver;
        switch (this.O) {
            case 0:
                this.P.getLayoutNode().y();
                return C0589Fq2.a;
            default:
                AbstractC0530Fc abstractC0530Fc = this.P;
                if (abstractC0530Fc.R && abstractC0530Fc.isAttachedToWindow() && abstractC0530Fc.getView().getParent() == abstractC0530Fc) {
                    snapshotObserver = ((C6445ov2) abstractC0530Fc).getSnapshotObserver();
                    snapshotObserver.a(abstractC0530Fc, C2085Ub.Q, abstractC0530Fc.getUpdate());
                }
                return C0589Fq2.a;
        }
    }
}
