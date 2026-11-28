package defpackage;

/* renamed from: Bx2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0201Bx2 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C1552Ox2 P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ FL R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0201Bx2(C1552Ox2 c1552Ox2, int i, FL fl, int i2) {
        super(0);
        this.O = i2;
        this.P = c1552Ox2;
        this.Q = i;
        this.R = fl;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                FL fl = this.R;
                C1552Ox2.b(this.P, this.Q, (fl.a ? fl.c : fl.b) - 1000);
                return C0589Fq2.a;
            default:
                FL fl2 = this.R;
                C1552Ox2.b(this.P, this.Q, (fl2.a ? fl2.c : fl2.b) - 1000);
                return C0589Fq2.a;
        }
    }
}
