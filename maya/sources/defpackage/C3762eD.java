package defpackage;

/* renamed from: eD, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3762eD extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3762eD(PE pe, C3299cM1 c3299cM1, C0204By1 c0204By1, String str, boolean z, boolean z2, int i) {
        super(2);
        this.O = 1;
        this.S = pe;
        this.T = c3299cM1;
        this.U = c0204By1;
        this.V = str;
        this.P = z;
        this.Q = z2;
        this.R = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                ((Number) obj2).intValue();
                int h = LU2.h(this.R | 1);
                InterfaceC0216Cb1 interfaceC0216Cb1 = (InterfaceC0216Cb1) this.T;
                boolean z = this.Q;
                AbstractC4013fD.a(this.P, (InterfaceC0543Ff0) this.S, interfaceC0216Cb1, z, (C3261cD) this.U, (C7121rd1) this.V, (TO) obj, h);
                return C0589Fq2.a;
            case 1:
                ((Number) obj2).intValue();
                int h2 = LU2.h(this.R | 1);
                boolean z2 = this.P;
                boolean z3 = this.Q;
                VS2.k((PE) this.S, (C3299cM1) this.T, (C0204By1) this.U, (String) this.V, z2, z3, (TO) obj, h2);
                return C0589Fq2.a;
            default:
                ((Number) obj2).intValue();
                int h3 = LU2.h(this.R | 1);
                boolean z4 = this.Q;
                C0217Cb2 c0217Cb2 = (C0217Cb2) ((InterfaceC0439Ef0) this.S);
                AE1.a(this.P, c0217Cb2, (InterfaceC0216Cb1) this.T, z4, (C9021zE1) this.U, (C7121rd1) this.V, (TO) obj, h3);
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3762eD(boolean z, InterfaceC0751Hf0 interfaceC0751Hf0, InterfaceC0216Cb1 interfaceC0216Cb1, boolean z2, Object obj, C7121rd1 c7121rd1, int i, int i2) {
        super(2);
        this.O = i2;
        this.P = z;
        this.S = interfaceC0751Hf0;
        this.T = interfaceC0216Cb1;
        this.Q = z2;
        this.U = obj;
        this.V = c7121rd1;
        this.R = i;
    }
}
