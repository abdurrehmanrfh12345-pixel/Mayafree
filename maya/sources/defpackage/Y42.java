package defpackage;

/* loaded from: classes.dex */
public final class Y42 extends QK1 implements InterfaceC0959Jf0 {
    public int[] P;
    public int Q;
    public int R;
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ Z42 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y42(Z42 z42, CS cs) {
        super(cs);
        this.U = z42;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((Y42) r((CS) obj2, (WT1) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        Y42 y42 = new Y42(this.U, cs);
        y42.T = obj;
        return y42;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00a7  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x00c8 -> B:7:0x00c9). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0097 -> B:20:0x0098). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        WT1 wt1;
        int[] iArr;
        int length;
        int i;
        WT1 wt12;
        int i2;
        WT1 wt13;
        int i3;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i4 = this.S;
        Z42 z42 = this.U;
        if (i4 == 0) {
            LX2.c(obj);
            wt1 = (WT1) this.T;
            iArr = z42.Q;
            if (iArr != null) {
                length = iArr.length;
                i = 0;
            }
            if (z42.O != 0) {
                wt12 = wt1;
                i2 = 0;
                if (i2 >= 64) {
                }
            }
            if (z42.N != 0) {
            }
            return C0589Fq2.a;
        }
        if (i4 == 1) {
            length = this.R;
            int i5 = this.Q;
            iArr = this.P;
            wt1 = (WT1) this.T;
            LX2.c(obj);
            i = i5 + 1;
        } else {
            if (i4 != 2) {
                if (i4 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i6 = this.Q;
                wt13 = (WT1) this.T;
                LX2.c(obj);
                i3 = i6;
                i3++;
                if (i3 < 64) {
                    if ((z42.N & (1 << i3)) != 0) {
                        Integer num = new Integer(i3 + 64 + z42.P);
                        this.T = wt13;
                        this.P = null;
                        this.Q = i3;
                        this.S = 3;
                        wt13.b(this, num);
                        return enumC7579tT;
                    }
                    i3++;
                    if (i3 < 64) {
                    }
                }
                return C0589Fq2.a;
            }
            i2 = this.Q;
            wt12 = (WT1) this.T;
            LX2.c(obj);
            char c = 2;
            i2++;
            if (i2 >= 64) {
                wt1 = wt12;
                if (z42.N != 0) {
                    wt13 = wt1;
                    i3 = 0;
                    if (i3 < 64) {
                    }
                }
                return C0589Fq2.a;
            }
            if ((z42.O & (1 << i2)) != 0) {
                Integer num2 = new Integer(z42.P + i2);
                this.T = wt12;
                this.P = null;
                this.Q = i2;
                this.S = 2;
                wt12.b(this, num2);
                return enumC7579tT;
            }
            c = 2;
            i2++;
            if (i2 >= 64) {
            }
        }
        if (i < length) {
            Integer num3 = new Integer(iArr[i]);
            this.T = wt1;
            this.P = iArr;
            this.Q = i;
            this.R = length;
            this.S = 1;
            wt1.b(this, num3);
            return enumC7579tT;
        }
        if (z42.O != 0) {
        }
        if (z42.N != 0) {
        }
        return C0589Fq2.a;
    }
}
