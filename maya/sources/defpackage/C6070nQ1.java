package defpackage;

/* renamed from: nQ1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6070nQ1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C7819uQ1 S;
    public final /* synthetic */ long T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6070nQ1(C7819uQ1 c7819uQ1, long j, CS cs) {
        super(2, cs);
        this.S = c7819uQ1;
        this.T = j;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6070nQ1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C6070nQ1(this.S, this.T, cs);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0051, code lost:
    
        if (r9 == r0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0054, code lost:
    
        r9 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0065, code lost:
    
        if (r9 != r0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0067, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0063, code lost:
    
        if (r9 == r0) goto L24;
     */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        Object u;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (i == 0) {
            LX2.c(obj);
            FQ1 fq1 = this.S.p0;
            this.R = 1;
            EnumC2135Un1 enumC2135Un1 = fq1.d;
            EnumC2135Un1 enumC2135Un12 = EnumC2135Un1.O;
            long j = this.T;
            long a = enumC2135Un1 == enumC2135Un12 ? C1224Lt2.a(0.0f, 0.0f, 1, j) : C1224Lt2.a(0.0f, 0.0f, 2, j);
            DQ1 dq1 = new DQ1(fq1, null);
            InterfaceC1307Mo1 interfaceC1307Mo1 = fq1.b;
            if (interfaceC1307Mo1 == null || !(fq1.a.c() || fq1.a.a())) {
                DQ1 dq12 = new DQ1(dq1.U, this);
                dq12.T = a;
                u = dq12.u(c0589Fq2);
            } else {
                u = interfaceC1307Mo1.g(a, dq1, this);
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        return c0589Fq2;
    }
}
