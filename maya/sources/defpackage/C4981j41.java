package defpackage;

/* renamed from: j41, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4981j41 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ boolean P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4981j41(boolean z, int i) {
        super(0);
        this.O = i;
        this.P = z;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                return this.P ? "live_hunter_stt" : "live";
            default:
                return AbstractC6217o03.g(Boolean.valueOf(!this.P), C7562tO2.d0);
        }
    }
}
