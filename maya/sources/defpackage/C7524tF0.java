package defpackage;

/* renamed from: tF0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7524tF0 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C8274wF0 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7524tF0(C8274wF0 c8274wF0, int i) {
        super(0);
        this.O = i;
        this.P = c8274wF0;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                C8274wF0 c8274wF0 = this.P;
                return Float.valueOf(c8274wF0.b0.b() - c8274wF0.b0.e());
            case 1:
                return Float.valueOf(this.P.b0.c());
            default:
                return Float.valueOf(this.P.b0.f());
        }
    }
}
