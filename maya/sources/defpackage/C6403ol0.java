package defpackage;

/* renamed from: ol0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6403ol0 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ float P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6403ol0(float f, int i) {
        super(0);
        this.O = i;
        this.P = f;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                return Float.valueOf(BU2.k(this.P, 0.0f, 1.0f));
            default:
                return Float.valueOf(this.P);
        }
    }
}
