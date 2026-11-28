package defpackage;

/* renamed from: Fa1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0524Fa1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public C4625he1 R;
    public C0628Ga1 S;
    public String T;
    public long U;
    public int V;
    public final /* synthetic */ C0628Ga1 W;
    public final /* synthetic */ long X;
    public final /* synthetic */ String Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0524Fa1(C0628Ga1 c0628Ga1, long j, String str, CS cs) {
        super(2, cs);
        this.W = c0628Ga1;
        this.X = j;
        this.Y = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C0524Fa1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C0524Fa1(this.W, this.X, this.Y, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        C0628Ga1 c0628Ga1;
        C4625he1 c4625he1;
        String str;
        long j;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.V;
        if (i == 0) {
            LX2.c(obj);
            c0628Ga1 = this.W;
            c4625he1 = c0628Ga1.g;
            long j2 = this.X;
            String str2 = this.Y;
            this.R = c4625he1;
            this.S = c0628Ga1;
            this.T = str2;
            this.U = j2;
            this.V = 1;
            if (c4625he1.d(this, null) == enumC7579tT) {
                return enumC7579tT;
            }
            str = str2;
            j = j2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = this.U;
            str = this.T;
            c0628Ga1 = this.S;
            c4625he1 = this.R;
            LX2.c(obj);
        }
        try {
            if (j == c0628Ga1.h) {
                AbstractC4084fU2.j(c0628Ga1.b, str);
            }
            c4625he1.f(null);
            return C0589Fq2.a;
        } catch (Throwable th) {
            c4625he1.f(null);
            throw th;
        }
    }
}
