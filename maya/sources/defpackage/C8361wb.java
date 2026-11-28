package defpackage;

/* renamed from: wb, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8361wb extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O = 1;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ InterfaceC0439Ef0 Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ int S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8361wb(C5802mM c5802mM, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC0959Jf0 interfaceC0959Jf0, InterfaceC0959Jf0 interfaceC0959Jf02, boolean z, R81 r81, InterfaceC8669xp1 interfaceC8669xp1, C7121rd1 c7121rd1, int i, int i2) {
        super(2);
        this.T = c5802mM;
        this.Q = interfaceC0439Ef0;
        this.W = interfaceC0216Cb1;
        this.U = interfaceC0959Jf0;
        this.V = interfaceC0959Jf02;
        this.P = z;
        this.X = r81;
        this.Y = interfaceC8669xp1;
        this.Z = c7121rd1;
        this.R = i;
        this.S = i2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                ((Number) obj2).intValue();
                AbstractC8611xb.b((C5802mM) ((InterfaceC0959Jf0) this.T), this.Q, (InterfaceC0216Cb1) this.W, (InterfaceC0959Jf0) this.U, (InterfaceC0959Jf0) this.V, this.P, (R81) this.X, (InterfaceC8669xp1) this.Y, (C7121rd1) this.Z, (TO) obj, LU2.h(this.R | 1), this.S);
                return C0589Fq2.a;
            default:
                ((Number) obj2).intValue();
                int h = LU2.h(this.R | 1);
                InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) this.Z;
                AbstractC7074rR2.h((String) this.T, (String) this.U, this.P, (String) this.V, this.Q, (String) this.W, (String) this.X, (String) this.Y, interfaceC0439Ef0, (TO) obj, h, this.S);
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8361wb(String str, String str2, boolean z, String str3, InterfaceC0439Ef0 interfaceC0439Ef0, String str4, String str5, String str6, InterfaceC0439Ef0 interfaceC0439Ef02, int i, int i2) {
        super(2);
        this.T = str;
        this.U = str2;
        this.P = z;
        this.V = str3;
        this.Q = interfaceC0439Ef0;
        this.W = str4;
        this.X = str5;
        this.Y = str6;
        this.Z = interfaceC0439Ef02;
        this.R = i;
        this.S = i2;
    }
}
