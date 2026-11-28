package defpackage;

/* renamed from: qB0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6759qB0 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C4006fB0 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6759qB0(C4006fB0 c4006fB0, int i) {
        super(0);
        this.O = i;
        this.P = c4006fB0;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                this.P.b.setValue(Boolean.valueOf(!((Boolean) r0.b.getValue()).booleanValue()));
                return C0589Fq2.a;
            default:
                C4006fB0 c4006fB0 = this.P;
                c4006fB0.e.i(c4006fB0.e.h() + 1);
                return C0589Fq2.a;
        }
    }
}
