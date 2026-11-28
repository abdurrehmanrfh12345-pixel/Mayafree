package defpackage;

/* renamed from: lQ1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5570lQ1 implements InterfaceC1271Mf1 {
    public final FQ1 N;
    public boolean O;

    public C5570lQ1(FQ1 fq1, boolean z) {
        this.N = fq1;
        this.O = z;
    }

    @Override // defpackage.InterfaceC1271Mf1
    public final long Q(int i, long j, long j2) {
        if (!this.O) {
            return 0L;
        }
        FQ1 fq1 = this.N;
        if (fq1.a.b()) {
            return 0L;
        }
        return fq1.g(fq1.c(fq1.a.d(fq1.c(fq1.f(j2)))));
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // defpackage.InterfaceC1271Mf1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l0(long j, long j2, CS cs) {
        C5320kQ1 c5320kQ1;
        int i;
        long j3;
        if (cs instanceof C5320kQ1) {
            c5320kQ1 = (C5320kQ1) cs;
            int i2 = c5320kQ1.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c5320kQ1.T = i2 - Integer.MIN_VALUE;
                Object obj = c5320kQ1.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c5320kQ1.T;
                if (i != 0) {
                    LX2.c(obj);
                    if (!this.O) {
                        j3 = 0;
                        return new C1224Lt2(j3);
                    }
                    c5320kQ1.Q = j2;
                    c5320kQ1.T = 1;
                    obj = this.N.b(j2, c5320kQ1);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    j2 = c5320kQ1.Q;
                    LX2.c(obj);
                }
                j3 = C1224Lt2.d(j2, ((C1224Lt2) obj).a);
                return new C1224Lt2(j3);
            }
        }
        c5320kQ1 = new C5320kQ1(this, cs);
        Object obj2 = c5320kQ1.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c5320kQ1.T;
        if (i != 0) {
        }
        j3 = C1224Lt2.d(j2, ((C1224Lt2) obj2).a);
        return new C1224Lt2(j3);
    }
}
