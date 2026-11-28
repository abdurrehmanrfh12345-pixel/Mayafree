package defpackage;

/* renamed from: Qr1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1735Qr1 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C1839Rr1 P;
    public final /* synthetic */ String Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1735Qr1(C1839Rr1 c1839Rr1, String str, int i) {
        super(0);
        this.O = i;
        this.P = c1839Rr1;
        this.Q = str;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                return WP2.a(this.P.a, "GET", "/files/" + this.Q, null, null, null, 28);
            case 1:
                return WP2.a(this.P.a, "POST", AbstractC6454oy.g(new StringBuilder("/files/"), this.Q, "/received"), null, null, null, 28);
            default:
                return WP2.a(this.P.a, "GET", "/files/" + this.Q, null, null, null, 28);
        }
    }
}
