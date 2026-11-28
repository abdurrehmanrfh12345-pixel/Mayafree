package defpackage;

/* renamed from: Hl0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0775Hl0 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ String O;
    public final /* synthetic */ InterfaceC0543Ff0 P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ InterfaceC0216Cb1 R;
    public final /* synthetic */ String S;
    public final /* synthetic */ int T;
    public final /* synthetic */ InterfaceC0439Ef0 U;
    public final /* synthetic */ int V;
    public final /* synthetic */ int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0775Hl0(String str, InterfaceC0543Ff0 interfaceC0543Ff0, String str2, InterfaceC0216Cb1 interfaceC0216Cb1, String str3, int i, InterfaceC0439Ef0 interfaceC0439Ef0, int i2, int i3) {
        super(2);
        this.O = str;
        this.P = interfaceC0543Ff0;
        this.Q = str2;
        this.R = interfaceC0216Cb1;
        this.S = str3;
        this.T = i;
        this.U = interfaceC0439Ef0;
        this.V = i2;
        this.W = i3;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int h = LU2.h(this.V | 1);
        int i = this.T;
        InterfaceC0439Ef0 interfaceC0439Ef0 = this.U;
        AbstractC8082vT2.c(this.O, this.P, this.Q, this.R, this.S, i, interfaceC0439Ef0, (TO) obj, h, this.W);
        return C0589Fq2.a;
    }
}
