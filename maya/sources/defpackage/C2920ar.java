package defpackage;

/* renamed from: ar, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2920ar extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2920ar(C0795Hq0 c0795Hq0, boolean z, F3 f3, F3 f32, F3 f33, F3 f34, int i) {
        super(2);
        this.O = 3;
        this.S = c0795Hq0;
        this.Q = z;
        this.V = f3;
        this.T = f32;
        this.U = f33;
        this.P = f34;
        this.R = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                ((Number) obj2).intValue();
                int h = LU2.h(this.R | 1);
                InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) this.P;
                InterfaceC0543Ff0 interfaceC0543Ff0 = (InterfaceC0543Ff0) this.V;
                AbstractC4925ir.b((String) this.S, (String) this.T, this.Q, (String) this.U, interfaceC0439Ef0, interfaceC0543Ff0, (TO) obj, h);
                return C0589Fq2.a;
            case 1:
                ((Number) obj2).intValue();
                int h2 = LU2.h(this.R | 1);
                InterfaceC0216Cb1 interfaceC0216Cb1 = (InterfaceC0216Cb1) this.T;
                boolean z = this.Q;
                AbstractC4013fD.c((EnumC6409om2) this.S, (InterfaceC0439Ef0) this.P, interfaceC0216Cb1, z, (C3261cD) this.U, (C7121rd1) this.V, (TO) obj, h2);
                return C0589Fq2.a;
            case 2:
                ((Number) obj2).intValue();
                int h3 = LU2.h(this.R | 1);
                C5826mS c5826mS = (C5826mS) this.T;
                InterfaceC0216Cb1 interfaceC0216Cb12 = (InterfaceC0216Cb1) this.U;
                AbstractC8825yS.b((String) this.S, this.Q, c5826mS, interfaceC0216Cb12, (InterfaceC1063Kf0) this.V, (InterfaceC0439Ef0) this.P, (TO) obj, h3);
                return C0589Fq2.a;
            case 3:
                ((Number) obj2).intValue();
                int h4 = LU2.h(this.R | 1);
                F3 f3 = (F3) ((InterfaceC0543Ff0) this.V);
                F3 f32 = (F3) ((InterfaceC0543Ff0) this.T);
                F3 f33 = (F3) ((InterfaceC0543Ff0) this.U);
                F3 f34 = (F3) ((InterfaceC0543Ff0) this.P);
                AbstractC1303Mn1.b((C0795Hq0) this.S, this.Q, f3, f32, f33, f34, (TO) obj, h4);
                return C0589Fq2.a;
            case 4:
                ((Number) obj2).intValue();
                int h5 = LU2.h(this.R | 1);
                boolean z2 = this.Q;
                C5802mM c5802mM = (C5802mM) ((InterfaceC0959Jf0) this.V);
                AbstractC7106rZ2.l((C1854Rv0) this.U, (String) this.S, (String) this.T, z2, (InterfaceC0439Ef0) this.P, c5802mM, (TO) obj, h5);
                return C0589Fq2.a;
            case 5:
                ((Number) obj2).intValue();
                int h6 = LU2.h(this.R | 1);
                InterfaceC1063Kf0 interfaceC1063Kf0 = (InterfaceC1063Kf0) this.P;
                InterfaceC1063Kf0 interfaceC1063Kf02 = (InterfaceC1063Kf0) this.V;
                AbstractC3466d12.d((InterfaceC0216Cb1) this.S, (C3967f12) this.T, this.Q, (C7121rd1) this.U, interfaceC1063Kf0, interfaceC1063Kf02, (TO) obj, h6);
                return C0589Fq2.a;
            default:
                ((Number) obj2).intValue();
                int h7 = LU2.h(this.R | 1);
                String str = (String) this.P;
                C2089Uc c2089Uc = (C2089Uc) ((InterfaceC0959Jf0) this.V);
                HS2.e((String) this.S, (String) this.T, (String) this.U, str, this.Q, c2089Uc, (TO) obj, h7);
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2920ar(C1854Rv0 c1854Rv0, String str, String str2, boolean z, InterfaceC0439Ef0 interfaceC0439Ef0, C5802mM c5802mM, int i) {
        super(2);
        this.O = 4;
        this.U = c1854Rv0;
        this.S = str;
        this.T = str2;
        this.Q = z;
        this.P = interfaceC0439Ef0;
        this.V = c5802mM;
        this.R = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2920ar(EnumC6409om2 enumC6409om2, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0216Cb1 interfaceC0216Cb1, boolean z, C3261cD c3261cD, C7121rd1 c7121rd1, int i) {
        super(2);
        this.O = 1;
        this.S = enumC6409om2;
        this.P = interfaceC0439Ef0;
        this.T = interfaceC0216Cb1;
        this.Q = z;
        this.U = c3261cD;
        this.V = c7121rd1;
        this.R = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2920ar(Object obj, Object obj2, boolean z, Object obj3, InterfaceC0751Hf0 interfaceC0751Hf0, InterfaceC0751Hf0 interfaceC0751Hf02, int i, int i2) {
        super(2);
        this.O = i2;
        this.S = obj;
        this.T = obj2;
        this.Q = z;
        this.U = obj3;
        this.P = interfaceC0751Hf0;
        this.V = interfaceC0751Hf02;
        this.R = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2920ar(String str, String str2, String str3, String str4, boolean z, C2089Uc c2089Uc, int i) {
        super(2);
        this.O = 6;
        this.S = str;
        this.T = str2;
        this.U = str3;
        this.P = str4;
        this.Q = z;
        this.V = c2089Uc;
        this.R = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2920ar(String str, boolean z, C5826mS c5826mS, InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC1063Kf0 interfaceC1063Kf0, InterfaceC0439Ef0 interfaceC0439Ef0, int i) {
        super(2);
        this.O = 2;
        this.S = str;
        this.Q = z;
        this.T = c5826mS;
        this.U = interfaceC0216Cb1;
        this.V = interfaceC1063Kf0;
        this.P = interfaceC0439Ef0;
        this.R = i;
    }
}
