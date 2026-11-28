package defpackage;

/* loaded from: classes.dex */
public final class Q00 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ R00 T;
    public final /* synthetic */ long U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q00(R00 r00, long j, CS cs) {
        super(2, cs);
        this.T = r00;
        this.U = j;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((Q00) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        Q00 q00 = new Q00(this.T, this.U, cs);
        q00.S = obj;
        return q00;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.S;
            R00 r00 = this.T;
            InterfaceC1063Kf0 interfaceC1063Kf0 = r00.o0;
            boolean z = r00.p0;
            long f = C1224Lt2.f(z ? -1.0f : 1.0f, this.U);
            EnumC2135Un1 enumC2135Un1 = r00.l0;
            M00 m00 = N00.a;
            Float f2 = new Float(enumC2135Un1 == EnumC2135Un1.N ? C1224Lt2.c(f) : C1224Lt2.b(f));
            this.R = 1;
            if (interfaceC1063Kf0.i(interfaceC7329sT, f2, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        return C0589Fq2.a;
    }
}
