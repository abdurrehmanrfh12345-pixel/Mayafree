package defpackage;

/* renamed from: qZ, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6854qZ extends AbstractC8122vd2 implements InterfaceC0543Ff0 {
    public int R;
    public final /* synthetic */ C8103vZ S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;
    public final /* synthetic */ String V;
    public final /* synthetic */ String W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6854qZ(C8103vZ c8103vZ, String str, String str2, String str3, String str4, CS cs) {
        super(1, cs);
        this.S = c8103vZ;
        this.T = str;
        this.U = str2;
        this.V = str3;
        this.W = str4;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        String str = this.V;
        String str2 = this.W;
        return new C6854qZ(this.S, this.T, this.U, str, str2, (CS) obj).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            this.R = 1;
            obj = C8103vZ.d(this.S, this.T, this.U, this.V, this.W, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        return obj;
    }
}
