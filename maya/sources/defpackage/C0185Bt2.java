package defpackage;

/* renamed from: Bt2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0185Bt2 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0185Bt2(Object obj, int i) {
        super(0);
        this.O = i;
        this.P = obj;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                C0289Ct2 c0289Ct2 = (C0289Ct2) this.P;
                int i = c0289Ct2.k;
                C2663Zp1 c2663Zp1 = c0289Ct2.h;
                if (i == c2663Zp1.h()) {
                    c2663Zp1.i(c2663Zp1.h() + 1);
                }
                return C0589Fq2.a;
            case 1:
                C0979Jk0.a.g(((C9148zk0) this.P).a);
                return C0589Fq2.a;
            default:
                return new NQ[((InterfaceC1047Kb0[]) this.P).length];
        }
    }
}
