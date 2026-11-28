package defpackage;

/* renamed from: Li1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1180Li1 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C1283Mi1 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1180Li1(C1283Mi1 c1283Mi1, int i) {
        super(0);
        this.O = i;
        this.P = c1283Mi1;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                C1283Mi1 c1283Mi1 = this.P;
                C5173jq1 c5173jq1 = (C5173jq1) c1283Mi1.c.a();
                c5173jq1.getClass();
                if (AbstractC3206c.a(c5173jq1) != -1) {
                    return C3180bt0.l(c5173jq1.N.p(), true);
                }
                throw new IllegalStateException(("OkioStorage requires absolute paths, but did not get an absolute path from producePath = " + c1283Mi1.c + ", instead got " + c5173jq1).toString());
            default:
                C2366Wt0 c2366Wt0 = C1283Mi1.f;
                C1283Mi1 c1283Mi12 = this.P;
                synchronized (c2366Wt0) {
                    C1283Mi1.e.remove(((C5173jq1) c1283Mi12.d.getValue()).N.p());
                }
                return C0589Fq2.a;
        }
    }
}
