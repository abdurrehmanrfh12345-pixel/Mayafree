package defpackage;

/* renamed from: Id1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0848Id1 extends QK1 implements InterfaceC0959Jf0 {
    public C1486Oh0 P;
    public C1056Kd1 Q;
    public long[] R;
    public int S;
    public int T;
    public int U;
    public int V;
    public long W;
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ C1056Kd1 Z;
    public final /* synthetic */ C1486Oh0 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0848Id1(C1056Kd1 c1056Kd1, C1486Oh0 c1486Oh0, CS cs) {
        super(cs);
        this.Z = c1056Kd1;
        this.a0 = c1486Oh0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C0848Id1) r((CS) obj2, (WT1) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C0848Id1 c0848Id1 = new C0848Id1(this.Z, this.a0, cs);
        c0848Id1.Y = obj;
        return c0848Id1;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0067  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0050 -> B:14:0x009c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0052 -> B:6:0x0065). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:8:0x006e -> B:5:0x0091). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        WT1 wt1;
        C1056Kd1 c1056Kd1;
        long[] jArr;
        int length;
        C1486Oh0 c1486Oh0;
        int i;
        long j;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i2 = this.X;
        if (i2 == 0) {
            LX2.c(obj);
            wt1 = (WT1) this.Y;
            c1056Kd1 = this.Z;
            jArr = c1056Kd1.a;
            length = jArr.length - 2;
            if (length >= 0) {
                c1486Oh0 = this.a0;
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
        int i3 = this.V;
        int i4 = this.U;
        long j2 = this.W;
        int i5 = this.T;
        int i6 = this.S;
        long[] jArr2 = this.R;
        C1056Kd1 c1056Kd12 = this.Q;
        C1486Oh0 c1486Oh02 = this.P;
        WT1 wt12 = (WT1) this.Y;
        LX2.c(obj);
        j2 >>= 8;
        i3++;
        if (i3 < i4) {
            if (i4 == 8) {
                length = i6;
                jArr = jArr2;
                c1056Kd1 = c1056Kd12;
                wt1 = wt12;
                i = i5;
                c1486Oh0 = c1486Oh02;
                if (i != length) {
                    i++;
                    j = jArr[i];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        wt12 = wt1;
                        i3 = 0;
                        c1056Kd12 = c1056Kd1;
                        jArr2 = jArr;
                        i4 = 8 - ((~(i - length)) >>> 31);
                        c1486Oh02 = c1486Oh0;
                        i5 = i;
                        i6 = length;
                        j2 = j;
                        if (i3 < i4) {
                            if ((255 & j2) < 128) {
                                int i7 = (i5 << 3) + i3;
                                c1486Oh02.O = i7;
                                Object obj2 = c1056Kd12.b[i7];
                                this.Y = wt12;
                                this.P = c1486Oh02;
                                this.Q = c1056Kd12;
                                this.R = jArr2;
                                this.S = i6;
                                this.T = i5;
                                this.W = j2;
                                this.U = i4;
                                this.V = i3;
                                this.X = 1;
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
