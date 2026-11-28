package defpackage;

/* renamed from: dA1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3502dA1 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C2379Ww1 P;
    public final /* synthetic */ InterfaceC0439Ef0 Q;
    public final /* synthetic */ InterfaceC0439Ef0 R;
    public final /* synthetic */ int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3502dA1(C2379Ww1 c2379Ww1, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0439Ef0 interfaceC0439Ef02, int i, int i2) {
        super(2);
        this.O = i2;
        this.P = c2379Ww1;
        this.Q = interfaceC0439Ef0;
        this.R = interfaceC0439Ef02;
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
                YS2.a(this.P, this.Q, this.R, to, h);
                return C0589Fq2.a;
            default:
                int h2 = LU2.h(this.S | 1);
                YS2.a(this.P, this.Q, this.R, to, h2);
                return C0589Fq2.a;
        }
    }
}
