package defpackage;

/* renamed from: Ok0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1498Ok0 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ float Q;
    public final /* synthetic */ int R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1498Ok0(Object obj, float f, int i, int i2) {
        super(2);
        this.O = i2;
        this.P = obj;
        this.Q = f;
        this.R = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        int i = this.O;
        TO to = (TO) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                AbstractC4833iT2.a((InterfaceC0216Cb1) this.P, this.Q, to, LU2.h(this.R | 1));
                return C0589Fq2.a;
            case 1:
                AbstractC4833iT2.b((InterfaceC0216Cb1) this.P, this.Q, to, LU2.h(this.R | 1));
                return C0589Fq2.a;
            case 2:
                AbstractC4833iT2.e((InterfaceC0216Cb1) this.P, this.Q, to, LU2.h(this.R | 1));
                return C0589Fq2.a;
            case 3:
                AbstractC4833iT2.f((InterfaceC0216Cb1) this.P, this.Q, to, LU2.h(this.R | 1));
                return C0589Fq2.a;
            default:
                XS1.b((C5582lT1) this.P, this.Q, to, LU2.h(this.R | 1));
                return C0589Fq2.a;
        }
    }
}
