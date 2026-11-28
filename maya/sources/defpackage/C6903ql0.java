package defpackage;

/* renamed from: ql0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6903ql0 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O = 1;
    public final /* synthetic */ long P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ int S;
    public final /* synthetic */ Object T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6903ql0(C2022Tl0 c2022Tl0, long j, boolean z, InterfaceC0216Cb1 interfaceC0216Cb1, int i) {
        super(2);
        this.T = c2022Tl0;
        this.P = j;
        this.Q = z;
        this.R = interfaceC0216Cb1;
        this.S = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                ((Number) obj2).intValue();
                int h = LU2.h(this.S | 1);
                long j = this.P;
                C5802mM c5802mM = (C5802mM) ((InterfaceC1063Kf0) this.T);
                AbstractC5833mT2.m(this.Q, j, (InterfaceC0216Cb1) this.R, c5802mM, (TO) obj, h);
                return C0589Fq2.a;
            case 1:
                ((Number) obj2).intValue();
                int h2 = LU2.h(this.S | 1);
                boolean z = this.Q;
                InterfaceC0216Cb1 interfaceC0216Cb1 = (InterfaceC0216Cb1) this.R;
                AbstractC9082zT2.c((C2022Tl0) this.T, this.P, z, interfaceC0216Cb1, (TO) obj, h2);
                return C0589Fq2.a;
            default:
                ((Number) obj2).intValue();
                int h3 = LU2.h(this.S | 1);
                InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) this.T;
                long j2 = this.P;
                AbstractC8629xf1.e(this.Q, (InterfaceC0439Ef0) this.R, interfaceC0439Ef0, j2, (TO) obj, h3);
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6903ql0(boolean z, long j, InterfaceC0216Cb1 interfaceC0216Cb1, C5802mM c5802mM, int i) {
        super(2);
        this.Q = z;
        this.P = j;
        this.R = interfaceC0216Cb1;
        this.T = c5802mM;
        this.S = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6903ql0(boolean z, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0439Ef0 interfaceC0439Ef02, long j, int i) {
        super(2);
        this.Q = z;
        this.R = interfaceC0439Ef0;
        this.T = interfaceC0439Ef02;
        this.P = j;
        this.S = i;
    }
}
