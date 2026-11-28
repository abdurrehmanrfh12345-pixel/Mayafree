package defpackage;

/* renamed from: Gn1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0680Gn1 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC0543Ff0 Q;
    public final /* synthetic */ int R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C0680Gn1(int i, AbstractC5016jD0 abstractC5016jD0, int i2, int i3) {
        super(2);
        this.O = i3;
        this.P = i;
        this.Q = (InterfaceC0543Ff0) abstractC5016jD0;
        this.R = i2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        int i = this.O;
        TO to = (TO) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                int h = LU2.h(this.R | 1);
                AbstractC1303Mn1.a(this.P, (F3) this.Q, to, h);
                return C0589Fq2.a;
            default:
                int h2 = LU2.h(this.R | 1);
                AbstractC1303Mn1.d(this.P, (F3) this.Q, to, h2);
                return C0589Fq2.a;
        }
    }
}
