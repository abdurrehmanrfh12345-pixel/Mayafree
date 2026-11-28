package defpackage;

/* renamed from: uk2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7900uk2 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C8400wk2 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7900uk2(C8400wk2 c8400wk2, int i) {
        super(0);
        this.O = i;
        this.P = c8400wk2;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                return Boolean.valueOf(this.P.a() > 0.0f);
            default:
                C8400wk2 c8400wk2 = this.P;
                return Boolean.valueOf(c8400wk2.a.h() < c8400wk2.b.h());
        }
    }
}
