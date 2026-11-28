package defpackage;

/* renamed from: Do, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0370Do extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ String O;
    public final /* synthetic */ InterfaceC0216Cb1 P;
    public final /* synthetic */ C6655pl2 Q;
    public final /* synthetic */ InterfaceC0543Ff0 R;
    public final /* synthetic */ int S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ int U;
    public final /* synthetic */ int V;
    public final /* synthetic */ InterfaceC4296gL W;
    public final /* synthetic */ int X;
    public final /* synthetic */ int Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0370Do(String str, InterfaceC0216Cb1 interfaceC0216Cb1, C6655pl2 c6655pl2, InterfaceC0543Ff0 interfaceC0543Ff0, int i, boolean z, int i2, int i3, InterfaceC4296gL interfaceC4296gL, int i4, int i5) {
        super(2);
        this.O = str;
        this.P = interfaceC0216Cb1;
        this.Q = c6655pl2;
        this.R = interfaceC0543Ff0;
        this.S = i;
        this.T = z;
        this.U = i2;
        this.V = i3;
        this.W = interfaceC4296gL;
        this.X = i4;
        this.Y = i5;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int h = LU2.h(this.X | 1);
        int i = this.V;
        InterfaceC4296gL interfaceC4296gL = this.W;
        ZU2.b(this.O, this.P, this.Q, this.R, this.S, this.T, this.U, i, interfaceC4296gL, (TO) obj, h, this.Y);
        return C0589Fq2.a;
    }
}
