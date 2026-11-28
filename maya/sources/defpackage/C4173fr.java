package defpackage;

/* renamed from: fr, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4173fr extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O = 1;
    public final /* synthetic */ InterfaceC0751Hf0 P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4173fr(InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0216Cb1 interfaceC0216Cb1, boolean z, EnumC6528pG enumC6528pG, InterfaceC1063Kf0 interfaceC1063Kf0, int i) {
        super(2);
        this.P = interfaceC0439Ef0;
        this.S = interfaceC0216Cb1;
        this.Q = z;
        this.T = enumC6528pG;
        this.U = interfaceC1063Kf0;
        this.R = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                ((Number) obj2).intValue();
                int h = LU2.h(this.R | 1);
                String str = (String) this.T;
                C4021fF c4021fF = (C4021fF) ((InterfaceC0959Jf0) this.U);
                AbstractC4925ir.c((C8970z12) this.S, this.Q, str, (InterfaceC0439Ef0) this.P, c4021fF, (TO) obj, h);
                return C0589Fq2.a;
            case 1:
                ((Number) obj2).intValue();
                int h2 = LU2.h(this.R | 1);
                EnumC6528pG enumC6528pG = (EnumC6528pG) this.T;
                InterfaceC1063Kf0 interfaceC1063Kf0 = (InterfaceC1063Kf0) this.U;
                AbstractC6028nG.b((InterfaceC0439Ef0) this.P, (InterfaceC0216Cb1) this.S, this.Q, enumC6528pG, interfaceC1063Kf0, (TO) obj, h2);
                return C0589Fq2.a;
            case 2:
                ((Number) obj2).intValue();
                int h3 = LU2.h(this.R | 1);
                boolean z = this.Q;
                InterfaceC0216Cb1 interfaceC0216Cb1 = (InterfaceC0216Cb1) this.S;
                AbstractC8082vT2.a((String) this.T, z, interfaceC0216Cb1, (String) this.U, (InterfaceC0439Ef0) this.P, (TO) obj, h3);
                return C0589Fq2.a;
            case 3:
                ((Number) obj2).intValue();
                int h4 = LU2.h(this.R | 1);
                PS1 ps1 = (PS1) ((InterfaceC0543Ff0) this.T);
                C6916qo1 c6916qo1 = (C6916qo1) ((InterfaceC0543Ff0) this.P);
                PS1 ps12 = (PS1) ((InterfaceC0543Ff0) this.U);
                XS1.a(this.Q, (InterfaceC9036zI0) this.S, ps1, c6916qo1, ps12, (TO) obj, h4);
                return C0589Fq2.a;
            default:
                ((Number) obj2).intValue();
                int h5 = LU2.h(this.R | 1);
                boolean z2 = this.Q;
                InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) this.P;
                AbstractC6357oZ2.g((String) this.T, (InterfaceC0543Ff0) this.S, (String) this.U, z2, interfaceC0439Ef0, (TO) obj, h5);
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4173fr(C8970z12 c8970z12, boolean z, String str, InterfaceC0439Ef0 interfaceC0439Ef0, C4021fF c4021fF, int i) {
        super(2);
        this.S = c8970z12;
        this.Q = z;
        this.T = str;
        this.P = interfaceC0439Ef0;
        this.U = c4021fF;
        this.R = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4173fr(String str, InterfaceC0543Ff0 interfaceC0543Ff0, String str2, boolean z, InterfaceC0439Ef0 interfaceC0439Ef0, int i) {
        super(2);
        this.T = str;
        this.S = interfaceC0543Ff0;
        this.U = str2;
        this.Q = z;
        this.P = interfaceC0439Ef0;
        this.R = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4173fr(String str, boolean z, InterfaceC0216Cb1 interfaceC0216Cb1, String str2, InterfaceC0439Ef0 interfaceC0439Ef0, int i) {
        super(2);
        this.T = str;
        this.Q = z;
        this.S = interfaceC0216Cb1;
        this.U = str2;
        this.P = interfaceC0439Ef0;
        this.R = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4173fr(boolean z, InterfaceC9036zI0 interfaceC9036zI0, PS1 ps1, C6916qo1 c6916qo1, PS1 ps12, int i) {
        super(2);
        this.Q = z;
        this.S = interfaceC9036zI0;
        this.T = ps1;
        this.P = c6916qo1;
        this.U = ps12;
        this.R = i;
    }
}
