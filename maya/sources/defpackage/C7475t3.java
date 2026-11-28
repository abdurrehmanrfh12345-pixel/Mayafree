package defpackage;

/* renamed from: t3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7475t3 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC0439Ef0 P;
    public final /* synthetic */ InterfaceC0439Ef0 Q;
    public final /* synthetic */ int R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7475t3(InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0439Ef0 interfaceC0439Ef02, int i, int i2) {
        super(2);
        this.O = i2;
        this.P = interfaceC0439Ef0;
        this.Q = interfaceC0439Ef02;
        this.R = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        int i = this.O;
        TO to = (TO) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                int h = LU2.h(this.R | 1);
                AbstractC5325kR2.d(this.P, (C2571Ys1) this.Q, to, h);
                return C0589Fq2.a;
            case 1:
                AbstractC5325kR2.e(this.P, this.Q, to, LU2.h(this.R | 1));
                return C0589Fq2.a;
            case 2:
                int h2 = LU2.h(this.R | 1);
                AbstractC7074rR2.f((KU0) this.P, this.Q, to, h2);
                return C0589Fq2.a;
            case 3:
                FT2.f(this.P, this.Q, to, LU2.h(this.R | 1));
                return C0589Fq2.a;
            case 4:
                JT2.b(this.P, this.Q, to, LU2.h(this.R | 1));
                return C0589Fq2.a;
            case 5:
                int h3 = LU2.h(this.R | 1);
                AbstractC9107za.a((C6468p1) this.P, this.Q, to, h3);
                return C0589Fq2.a;
            case 6:
                AbstractC8992z70.b((C3417cq) this.P, (C8584xU0) this.Q, to, LU2.h(this.R | 1));
                return C0589Fq2.a;
            case 7:
                int h4 = LU2.h(this.R | 1);
                AbstractC8992z70.g(this.P, (C8584xU0) this.Q, to, h4);
                return C0589Fq2.a;
            case 8:
                int h5 = LU2.h(this.R | 1);
                I90.b((KU0) this.P, this.Q, to, h5);
                return C0589Fq2.a;
            case 9:
                TU2.a(this.P, this.Q, to, LU2.h(this.R | 1));
                return C0589Fq2.a;
            default:
                AbstractC4716i03.b((GU0) this.P, (GU0) this.Q, to, LU2.h(this.R | 1));
                return C0589Fq2.a;
        }
    }
}
