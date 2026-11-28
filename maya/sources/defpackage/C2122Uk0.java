package defpackage;

/* renamed from: Uk0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2122Uk0 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ String O;
    public final /* synthetic */ String P;
    public final /* synthetic */ NB1 Q;
    public final /* synthetic */ String R;
    public final /* synthetic */ InterfaceC0439Ef0 S;
    public final /* synthetic */ InterfaceC0439Ef0 T;
    public final /* synthetic */ InterfaceC0216Cb1 U;
    public final /* synthetic */ InterfaceC0439Ef0 V;
    public final /* synthetic */ long W;
    public final /* synthetic */ int X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2122Uk0(String str, String str2, NB1 nb1, String str3, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0439Ef0 interfaceC0439Ef02, InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC0439Ef0 interfaceC0439Ef03, long j, int i) {
        super(2);
        this.O = str;
        this.P = str2;
        this.Q = nb1;
        this.R = str3;
        this.S = interfaceC0439Ef0;
        this.T = interfaceC0439Ef02;
        this.U = interfaceC0216Cb1;
        this.V = interfaceC0439Ef03;
        this.W = j;
        this.X = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int h = LU2.h(this.X | 1);
        InterfaceC0439Ef0 interfaceC0439Ef0 = this.T;
        InterfaceC0216Cb1 interfaceC0216Cb1 = this.U;
        AbstractC5333kT2.c(this.O, this.P, this.Q, this.R, this.S, interfaceC0439Ef0, interfaceC0216Cb1, this.V, this.W, (TO) obj, h);
        return C0589Fq2.a;
    }
}
