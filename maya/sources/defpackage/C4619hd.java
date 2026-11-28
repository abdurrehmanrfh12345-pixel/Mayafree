package defpackage;

import androidx.compose.animation.a;

/* renamed from: hd, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4619hd extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O = 1;
    public final /* synthetic */ Object P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ InterfaceC0751Hf0 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4619hd(C7797uL c7797uL, boolean z, InterfaceC0216Cb1 interfaceC0216Cb1, W40 w40, C6489p60 c6489p60, String str, C5802mM c5802mM, int i) {
        super(2);
        this.S = c7797uL;
        this.Q = z;
        this.T = interfaceC0216Cb1;
        this.U = w40;
        this.V = c6489p60;
        this.P = str;
        this.W = c5802mM;
        this.R = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                ((Number) obj2).intValue();
                int h = LU2.h(this.R | 1);
                C6489p60 c6489p60 = (C6489p60) this.V;
                C5802mM c5802mM = (C5802mM) ((InterfaceC1063Kf0) this.W);
                a.b((C7797uL) this.S, this.Q, (InterfaceC0216Cb1) this.T, (W40) this.U, c6489p60, (String) this.P, c5802mM, (TO) obj, h);
                return C0589Fq2.a;
            case 1:
                ((Number) obj2).intValue();
                int h2 = LU2.h(this.R | 1);
                P2 p2 = (P2) ((InterfaceC0543Ff0) this.V);
                C4316gQ c4316gQ = (C4316gQ) ((InterfaceC0439Ef0) this.W);
                AbstractC2842aX1.g((AU1) this.S, (String) this.P, (String) this.T, this.Q, (Boolean) this.U, p2, c4316gQ, (TO) obj, h2);
                return C0589Fq2.a;
            default:
                ((Number) obj2).intValue();
                int h3 = LU2.h(this.R | 1);
                R02 r02 = (R02) this.U;
                C7121rd1 c7121rd1 = (C7121rd1) this.V;
                AbstractC3466d12.c((C3967f12) this.S, (InterfaceC0216Cb1) this.T, this.Q, r02, c7121rd1, (InterfaceC1063Kf0) this.W, (InterfaceC1063Kf0) this.P, (TO) obj, h3);
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4619hd(AU1 au1, String str, String str2, boolean z, Boolean bool, P2 p2, C4316gQ c4316gQ, int i) {
        super(2);
        this.S = au1;
        this.P = str;
        this.T = str2;
        this.Q = z;
        this.U = bool;
        this.V = p2;
        this.W = c4316gQ;
        this.R = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4619hd(C3967f12 c3967f12, InterfaceC0216Cb1 interfaceC0216Cb1, boolean z, R02 r02, C7121rd1 c7121rd1, InterfaceC1063Kf0 interfaceC1063Kf0, InterfaceC1063Kf0 interfaceC1063Kf02, int i) {
        super(2);
        this.S = c3967f12;
        this.T = interfaceC0216Cb1;
        this.Q = z;
        this.U = r02;
        this.V = c7121rd1;
        this.W = interfaceC1063Kf0;
        this.P = interfaceC1063Kf02;
        this.R = i;
    }
}
