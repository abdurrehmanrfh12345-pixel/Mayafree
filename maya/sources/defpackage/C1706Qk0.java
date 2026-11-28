package defpackage;

/* renamed from: Qk0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1706Qk0 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ String P;
    public final /* synthetic */ InterfaceC0216Cb1 Q;
    public final /* synthetic */ int R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1706Qk0(String str, InterfaceC0216Cb1 interfaceC0216Cb1, int i, int i2) {
        super(2);
        this.O = i2;
        this.P = str;
        this.Q = interfaceC0216Cb1;
        this.R = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        int i = this.O;
        TO to = (TO) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                AbstractC4833iT2.d(this.P, this.Q, to, LU2.h(this.R | 1));
                return C0589Fq2.a;
            case 1:
                C6035nH2.g(this.P, this.Q, to, LU2.h(this.R | 1));
                return C0589Fq2.a;
            case 2:
                AbstractC0151Bl0.g(this.P, this.Q, to, LU2.h(this.R | 1));
                return C0589Fq2.a;
            case 3:
                TS0.d(this.P, this.Q, to, LU2.h(this.R | 1));
                return C0589Fq2.a;
            case 4:
                TS0.d(this.P, this.Q, to, LU2.h(this.R | 1));
                return C0589Fq2.a;
            case 5:
                AbstractC2127Ul1.f(this.P, this.Q, to, LU2.h(this.R | 1));
                return C0589Fq2.a;
            default:
                AbstractC4817iP2.b(this.P, this.Q, to, LU2.h(this.R | 1));
                return C0589Fq2.a;
        }
    }
}
