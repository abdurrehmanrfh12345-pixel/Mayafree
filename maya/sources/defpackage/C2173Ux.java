package defpackage;

/* renamed from: Ux, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C2173Ux implements PQ {
    public final /* synthetic */ int a;
    public final /* synthetic */ C3699dy b;

    public /* synthetic */ C2173Ux(C3699dy c3699dy, int i) {
        this.a = i;
        this.b = c3699dy;
    }

    @Override // defpackage.PQ
    public final void a(Object obj) {
        AbstractC1956Su2 abstractC1956Su2 = (AbstractC1956Su2) obj;
        switch (this.a) {
            case 0:
                if (abstractC1956Su2 instanceof C1748Qu2) {
                    C1748Qu2 c1748Qu2 = (C1748Qu2) abstractC1956Su2;
                    boolean z = c1748Qu2.c != 0;
                    C3699dy c3699dy = this.b;
                    if (z) {
                        c3699dy.f = true;
                        return;
                    } else {
                        c3699dy.e = c1748Qu2.b.a.toString();
                        return;
                    }
                }
                return;
            default:
                if (abstractC1956Su2 instanceof C1748Qu2) {
                    C1748Qu2 c1748Qu22 = (C1748Qu2) abstractC1956Su2;
                    boolean z2 = c1748Qu22.c != 0;
                    C3699dy c3699dy2 = this.b;
                    if (z2) {
                        c3699dy2.n = true;
                        return;
                    } else {
                        c3699dy2.m = c1748Qu22.b.a.toString();
                        return;
                    }
                }
                return;
        }
    }
}
