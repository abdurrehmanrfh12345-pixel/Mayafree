package defpackage;

/* renamed from: rl0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7152rl0 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ long P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ Object R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7152rl0(long j, Object obj, int i, int i2) {
        super(2);
        this.O = i2;
        this.P = j;
        this.R = obj;
        this.Q = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        int i = this.O;
        TO to = (TO) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                AbstractC5833mT2.n(this.P, (InterfaceC0216Cb1) this.R, to, LU2.h(this.Q | 1));
                return C0589Fq2.a;
            case 1:
                VS2.a((C1633Ps) this.R, this.P, to, LU2.h(this.Q | 1));
                return C0589Fq2.a;
            case 2:
                AbstractC5401kk2.c(this.P, (InterfaceC0959Jf0) this.R, to, LU2.h(this.Q | 1));
                return C0589Fq2.a;
            default:
                int h = LU2.h(this.Q | 1);
                AbstractC6691pu2.a(this.P, (Q7) ((InterfaceC0543Ff0) this.R), to, h);
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7152rl0(C1633Ps c1633Ps, long j, int i) {
        super(2);
        this.O = 1;
        this.R = c1633Ps;
        this.P = j;
        this.Q = i;
    }
}
