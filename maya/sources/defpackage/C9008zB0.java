package defpackage;

/* renamed from: zB0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9008zB0 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ IW1 P;
    public final /* synthetic */ InterfaceC0439Ef0 Q;
    public final /* synthetic */ InterfaceC0439Ef0 R;
    public final /* synthetic */ int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C9008zB0(IW1 iw1, AbstractC5016jD0 abstractC5016jD0, AbstractC5016jD0 abstractC5016jD02, int i, int i2) {
        super(2);
        this.O = i2;
        this.P = iw1;
        this.Q = (InterfaceC0439Ef0) abstractC5016jD0;
        this.R = (InterfaceC0439Ef0) abstractC5016jD02;
        this.S = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        int i = this.O;
        TO to = (TO) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                int h = LU2.h(this.S | 1);
                AbstractC6603pY2.b(this.P, (C9084zU0) this.Q, (C1461Ob) this.R, to, h);
                return C0589Fq2.a;
            default:
                int h2 = LU2.h(this.S | 1);
                AbstractC7106rZ2.b(this.P, (C6614pb1) this.Q, (C6614pb1) this.R, to, h2);
                return C0589Fq2.a;
        }
    }
}
