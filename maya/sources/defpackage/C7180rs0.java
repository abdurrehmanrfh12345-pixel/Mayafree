package defpackage;

/* renamed from: rs0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7180rs0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public C4625he1 R;
    public C7680ts0 S;
    public String T;
    public T71 U;
    public long V;
    public long W;
    public int X;
    public final /* synthetic */ C7680ts0 Y;
    public final /* synthetic */ long Z;
    public final /* synthetic */ String a0;
    public final /* synthetic */ T71 b0;
    public final /* synthetic */ long c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7180rs0(C7680ts0 c7680ts0, long j, String str, T71 t71, long j2, CS cs) {
        super(2, cs);
        this.Y = c7680ts0;
        this.Z = j;
        this.a0 = str;
        this.b0 = t71;
        this.c0 = j2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7180rs0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C7180rs0(this.Y, this.Z, this.a0, this.b0, this.c0, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        C7680ts0 c7680ts0;
        C4625he1 c4625he1;
        T71 t71;
        long j;
        String str;
        long j2;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.X;
        if (i == 0) {
            LX2.c(obj);
            c7680ts0 = this.Y;
            c4625he1 = c7680ts0.j;
            this.R = c4625he1;
            this.S = c7680ts0;
            String str2 = this.a0;
            this.T = str2;
            T71 t712 = this.b0;
            this.U = t712;
            long j3 = this.Z;
            this.V = j3;
            long j4 = this.c0;
            this.W = j4;
            this.X = 1;
            if (c4625he1.d(this, null) == enumC7579tT) {
                return enumC7579tT;
            }
            t71 = t712;
            j = j3;
            str = str2;
            j2 = j4;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j5 = this.W;
            long j6 = this.V;
            T71 t713 = this.U;
            String str3 = this.T;
            c7680ts0 = this.S;
            c4625he1 = this.R;
            LX2.c(obj);
            t71 = t713;
            j2 = j5;
            j = j6;
            str = str3;
        }
        try {
            C7680ts0.b(c7680ts0);
            boolean q = c7680ts0.q(j, str, t71, j2);
            c7680ts0.f();
            return Boolean.valueOf(q);
        } finally {
            c4625he1.f(null);
        }
    }
}
