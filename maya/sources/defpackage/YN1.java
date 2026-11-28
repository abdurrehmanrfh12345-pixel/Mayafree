package defpackage;

/* loaded from: classes.dex */
public final class YN1 extends QK1 implements InterfaceC0959Jf0 {
    public Object[] P;
    public long[] Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public long V;
    public int W;
    public /* synthetic */ Object X;
    public final /* synthetic */ ZN1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YN1(ZN1 zn1, CS cs) {
        super(cs);
        this.Y = zn1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((YN1) r((CS) obj2, (WT1) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        YN1 yn1 = new YN1(this.Y, cs);
        yn1.X = obj;
        return yn1;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0064  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x004f -> B:14:0x0091). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0051 -> B:6:0x0062). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:8:0x006b -> B:5:0x0088). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        WT1 wt1;
        Object[] objArr;
        long[] jArr;
        int length;
        int i;
        long j;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i2 = this.W;
        if (i2 == 0) {
            LX2.c(obj);
            wt1 = (WT1) this.X;
            C1056Kd1 c1056Kd1 = this.Y.N;
            objArr = c1056Kd1.b;
            jArr = c1056Kd1.a;
            length = jArr.length - 2;
            if (length >= 0) {
                i = 0;
                j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                }
                if (i != length) {
                }
            }
            return C0589Fq2.a;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        int i3 = this.U;
        int i4 = this.T;
        long j2 = this.V;
        i = this.S;
        int i5 = this.R;
        long[] jArr2 = this.Q;
        Object[] objArr2 = this.P;
        WT1 wt12 = (WT1) this.X;
        LX2.c(obj);
        j2 >>= 8;
        i3++;
        if (i3 < i4) {
            if (i4 == 8) {
                length = i5;
                jArr = jArr2;
                objArr = objArr2;
                wt1 = wt12;
                if (i != length) {
                    i++;
                    j = jArr[i];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        wt12 = wt1;
                        i3 = 0;
                        jArr2 = jArr;
                        i5 = length;
                        i4 = 8 - ((~(i - length)) >>> 31);
                        objArr2 = objArr;
                        j2 = j;
                        if (i3 < i4) {
                            if ((255 & j2) < 128) {
                                Object obj2 = objArr2[(i << 3) + i3];
                                this.X = wt12;
                                this.P = objArr2;
                                this.Q = jArr2;
                                this.R = i5;
                                this.S = i;
                                this.V = j2;
                                this.T = i4;
                                this.U = i3;
                                this.W = 1;
                                wt12.b(this, obj2);
                                return enumC7579tT;
                            }
                            j2 >>= 8;
                            i3++;
                            if (i3 < i4) {
                            }
                        }
                    }
                    if (i != length) {
                    }
                }
            }
            return C0589Fq2.a;
        }
    }
}
