package defpackage;

/* renamed from: zT0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9080zT0 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ String P;
    public final /* synthetic */ InterfaceC0439Ef0 Q;
    public final /* synthetic */ int R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C9080zT0(String str, InterfaceC0439Ef0 interfaceC0439Ef0, int i, int i2) {
        super(2);
        this.O = i2;
        this.P = str;
        this.Q = interfaceC0439Ef0;
        this.R = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        int i = this.O;
        TO to = (TO) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                AbstractC4839iV0.f(this.P, this.Q, to, LU2.h(this.R | 1));
                return C0589Fq2.a;
            case 1:
                int h = LU2.h(this.R | 1);
                AbstractC4839iV0.i(this.P, (ZT0) this.Q, to, h);
                return C0589Fq2.a;
            case 2:
                AbstractC3312cP2.a(this.P, this.Q, to, LU2.h(this.R | 1));
                return C0589Fq2.a;
            case 3:
                AbstractC2842aX1.b(this.P, this.Q, to, LU2.h(this.R | 1));
                return C0589Fq2.a;
            default:
                LZ2.a(this.P, this.Q, to, LU2.h(this.R | 1));
                return C0589Fq2.a;
        }
    }
}
