package defpackage;

/* loaded from: classes.dex */
public final class DQ1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public long R;
    public int S;
    public /* synthetic */ long T;
    public final /* synthetic */ FQ1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DQ1(FQ1 fq1, CS cs) {
        super(2, cs);
        this.U = fq1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        long j = ((C1224Lt2) obj).a;
        DQ1 dq1 = new DQ1(this.U, (CS) obj2);
        dq1.T = j;
        return dq1.u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        DQ1 dq1 = new DQ1(this.U, cs);
        dq1.T = ((C1224Lt2) obj).a;
        return dq1;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0074 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0075  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        long j;
        Object b;
        Object b2;
        long j2;
        long j3;
        Object a;
        long j4;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        FQ1 fq1 = this.U;
        if (i == 0) {
            LX2.c(obj);
            j = this.T;
            C1583Pf1 c1583Pf1 = fq1.f;
            this.T = j;
            this.S = 1;
            b = c1583Pf1.b(j, this);
            if (b == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    long j5 = this.R;
                    j4 = this.T;
                    LX2.c(obj);
                    j3 = j5;
                    a = obj;
                    return new C1224Lt2(C1224Lt2.d(j4, C1224Lt2.d(j3, ((C1224Lt2) a).a)));
                }
                j2 = this.R;
                j = this.T;
                LX2.c(obj);
                b2 = obj;
                j3 = ((C1224Lt2) b2).a;
                C1583Pf1 c1583Pf12 = fq1.f;
                long d = C1224Lt2.d(j2, j3);
                this.T = j;
                this.R = j3;
                this.S = 3;
                a = c1583Pf12.a(d, j3, this);
                if (a != enumC7579tT) {
                    return enumC7579tT;
                }
                j4 = j;
                return new C1224Lt2(C1224Lt2.d(j4, C1224Lt2.d(j3, ((C1224Lt2) a).a)));
            }
            j = this.T;
            LX2.c(obj);
            b = obj;
        }
        long d2 = C1224Lt2.d(j, ((C1224Lt2) b).a);
        this.T = j;
        this.R = d2;
        this.S = 2;
        b2 = fq1.b(d2, this);
        if (b2 == enumC7579tT) {
            return enumC7579tT;
        }
        j2 = d2;
        j3 = ((C1224Lt2) b2).a;
        C1583Pf1 c1583Pf122 = fq1.f;
        long d3 = C1224Lt2.d(j2, j3);
        this.T = j;
        this.R = j3;
        this.S = 3;
        a = c1583Pf122.a(d3, j3, this);
        if (a != enumC7579tT) {
        }
    }
}
