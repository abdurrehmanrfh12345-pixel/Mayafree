package defpackage;

/* renamed from: Xr, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2461Xr {
    public final C2199Vd1 a = new C2199Vd1(new C2565Yr[16]);

    /* JADX WARN: Code restructure failed: missing block: B:11:0x005e, code lost:
    
        if (r8 < r2) goto L17;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x005a -> B:10:0x005d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(WF1 wf1, CS cs) {
        C2357Wr c2357Wr;
        int i;
        int i2;
        WF1 wf12;
        int i3;
        Object[] objArr;
        if (cs instanceof C2357Wr) {
            c2357Wr = (C2357Wr) cs;
            int i4 = c2357Wr.W;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c2357Wr.W = i4 - Integer.MIN_VALUE;
                Object obj = c2357Wr.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c2357Wr.W;
                if (i != 0) {
                    LX2.c(obj);
                    C2199Vd1 c2199Vd1 = this.a;
                    i2 = c2199Vd1.P;
                    if (i2 > 0) {
                        Object[] objArr2 = c2199Vd1.N;
                        wf12 = wf1;
                        i3 = 0;
                        objArr = objArr2;
                        C2565Yr c2565Yr = (C2565Yr) objArr[i3];
                        c2357Wr.Q = wf12;
                        c2357Wr.R = objArr;
                        c2357Wr.S = i2;
                        c2357Wr.T = i3;
                        c2357Wr.W = 1;
                        if (EY2.b(c2565Yr, wf12, c2357Wr) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        i3++;
                    }
                    return C0589Fq2.a;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i3 = c2357Wr.T;
                i2 = c2357Wr.S;
                objArr = c2357Wr.R;
                WF1 wf13 = c2357Wr.Q;
                LX2.c(obj);
                wf12 = wf13;
                i3++;
            }
        }
        c2357Wr = new C2357Wr(this, cs);
        Object obj2 = c2357Wr.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c2357Wr.W;
        if (i != 0) {
        }
    }
}
