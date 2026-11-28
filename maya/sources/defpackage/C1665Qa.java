package defpackage;

/* renamed from: Qa, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1665Qa extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC0216Cb1 P;
    public final /* synthetic */ InterfaceC0959Jf0 Q;
    public final /* synthetic */ int R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1665Qa(InterfaceC0216Cb1 interfaceC0216Cb1, C5802mM c5802mM, int i, int i2) {
        super(2);
        this.O = i2;
        this.P = interfaceC0216Cb1;
        this.Q = c5802mM;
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
                DS2.b(this.P, (C5802mM) this.Q, to, h);
                return C0589Fq2.a;
            case 1:
                int h2 = LU2.h(this.R | 1);
                UY2.b(this.P, (C5802mM) this.Q, to, h2);
                return C0589Fq2.a;
            default:
                int h3 = LU2.h(this.R | 1);
                HZ2.b(this.P, (C5802mM) this.Q, to, h3);
                return C0589Fq2.a;
        }
    }
}
