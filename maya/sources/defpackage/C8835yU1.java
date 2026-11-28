package defpackage;

/* renamed from: yU1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8835yU1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public boolean R;
    public int S;
    public int T;
    public int U;
    public /* synthetic */ Object V;
    public final /* synthetic */ boolean W;
    public final /* synthetic */ BU1 X;
    public final /* synthetic */ C2461Xr Y;
    public final /* synthetic */ float Z;
    public final /* synthetic */ int[] a0;
    public final /* synthetic */ C1569Pc b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8835yU1(boolean z, BU1 bu1, C2461Xr c2461Xr, float f, int[] iArr, C1569Pc c1569Pc, CS cs) {
        super(2, cs);
        this.W = z;
        this.X = bu1;
        this.Y = c2461Xr;
        this.Z = f;
        this.a0 = iArr;
        this.b0 = c1569Pc;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8835yU1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C8835yU1 c8835yU1 = new C8835yU1(this.W, this.X, this.Y, this.Z, this.a0, this.b0, cs);
        c8835yU1.V = obj;
        return c8835yU1;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00f8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0101  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x00f9 -> B:9:0x00fe). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        C1569Pc c1569Pc;
        int i;
        int i2;
        int i3;
        int i4;
        C1569Pc c1569Pc2;
        Float f;
        C0793Hp2 q;
        boolean z;
        boolean z2;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i5 = this.U;
        if (i5 == 0) {
            LX2.c(obj);
            InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.V;
            if (!this.W) {
                return C0589Fq2.a;
            }
            CU1 cu1 = CU1.a;
            long j = this.X.c;
            synchronized (cu1) {
                if (CU1.d == j) {
                    z = false;
                } else {
                    CU1.d = j;
                    z = true;
                }
            }
            this.V = interfaceC7329sT;
            this.R = z;
            this.U = 1;
            if (AbstractC4040fJ2.d(280L, this) == enumC7579tT) {
                return enumC7579tT;
            }
            z2 = z;
        } else if (i5 == 1) {
            z2 = this.R;
            LX2.c(obj);
        } else if (i5 == 2) {
            LX2.c(obj);
            c1569Pc = this.b0;
            i = 2;
            i2 = 0;
            if (i2 >= i) {
            }
        } else if (i5 == 3) {
            int i6 = this.T;
            int i7 = this.S;
            C1569Pc c1569Pc3 = (C1569Pc) this.V;
            LX2.c(obj);
            i3 = i6;
            i4 = i7;
            c1569Pc2 = c1569Pc3;
            f = new Float(0.0f);
            q = AbstractC4833iT2.q(420, 0, null, 6);
            this.V = c1569Pc2;
            this.S = i4;
            this.T = i3;
            this.U = 4;
            C1569Pc c1569Pc4 = c1569Pc2;
            int i8 = i4;
            if (C1569Pc.c(c1569Pc2, f, q, null, this, 12) != enumC7579tT) {
            }
        } else {
            if (i5 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i9 = this.T;
            int i10 = this.S;
            C1569Pc c1569Pc5 = (C1569Pc) this.V;
            LX2.c(obj);
            i = i10;
            c1569Pc = c1569Pc5;
            i2 = i9 + 1;
            if (i2 >= i) {
                Float f2 = new Float(1.0f);
                C0793Hp2 q2 = AbstractC4833iT2.q(240, 0, null, 6);
                this.V = c1569Pc;
                this.S = i;
                this.T = i2;
                this.U = 3;
                int i11 = i2;
                int i12 = i;
                if (C1569Pc.c(c1569Pc, f2, q2, null, this, 12) == enumC7579tT) {
                    return enumC7579tT;
                }
                c1569Pc2 = c1569Pc;
                i3 = i11;
                i4 = i12;
                f = new Float(0.0f);
                q = AbstractC4833iT2.q(420, 0, null, 6);
                this.V = c1569Pc2;
                this.S = i4;
                this.T = i3;
                this.U = 4;
                C1569Pc c1569Pc42 = c1569Pc2;
                int i82 = i4;
                if (C1569Pc.c(c1569Pc2, f, q, null, this, 12) != enumC7579tT) {
                    return enumC7579tT;
                }
                i9 = i3;
                c1569Pc = c1569Pc42;
                i = i82;
                i2 = i9 + 1;
                if (i2 >= i) {
                    return C0589Fq2.a;
                }
            }
        }
        if (z2) {
            C2461Xr c2461Xr = this.Y;
            float f3 = this.Z;
            int[] iArr = this.a0;
            WF1 wf1 = new WF1(0.0f, -f3, iArr[0], iArr[1] + f3);
            this.V = null;
            this.U = 2;
            if (c2461Xr.a(wf1, this) == enumC7579tT) {
                return enumC7579tT;
            }
        }
        c1569Pc = this.b0;
        i = 2;
        i2 = 0;
        if (i2 >= i) {
        }
    }
}
