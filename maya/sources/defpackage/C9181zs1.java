package defpackage;

/* renamed from: zs1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9181zs1 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C3534dI1 P;
    public final /* synthetic */ int Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C9181zs1(C3534dI1 c3534dI1, int i, int i2) {
        super(2);
        this.O = i2;
        this.P = c3534dI1;
        this.Q = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        int i = this.O;
        TO to = (TO) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                AbstractC5825mR2.d(this.P, to, LU2.h(this.Q | 1));
                return C0589Fq2.a;
            default:
                AbstractC5825mR2.d(this.P, to, LU2.h(this.Q | 1));
                return C0589Fq2.a;
        }
    }
}
