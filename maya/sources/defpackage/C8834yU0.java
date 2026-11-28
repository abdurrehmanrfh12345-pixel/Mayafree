package defpackage;

/* renamed from: yU0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8834yU0 extends AbstractC5016jD0 implements InterfaceC1167Lf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C5129jf1 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8834yU0(C5129jf1 c5129jf1, int i) {
        super(4);
        this.O = i;
        this.P = c5129jf1;
    }

    @Override // defpackage.InterfaceC1167Lf0
    public final Object q(Object obj, Object obj2, Object obj3, Object obj4) {
        switch (this.O) {
            case 0:
                ((Number) obj4).intValue();
                AbstractC4084fU2.a(new C8584xU0(this.P, 0), (TO) obj3, 0);
                return C0589Fq2.a;
            case 1:
                ((Number) obj4).intValue();
                AbstractC8992z70.c(new C8584xU0(this.P, 4), (TO) obj3, 0);
                return C0589Fq2.a;
            default:
                ((Number) obj4).intValue();
                XS1.e(new C8584xU0(this.P, 5), (TO) obj3, 0);
                return C0589Fq2.a;
        }
    }
}
