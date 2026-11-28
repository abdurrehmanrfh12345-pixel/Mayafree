package defpackage;

/* renamed from: wL, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C8297wL implements InterfaceC1151Lb0 {
    public final /* synthetic */ InterfaceC5262kC N;
    public final /* synthetic */ int O;

    public C8297wL(C4181ft c4181ft, int i) {
        this.N = c4181ft;
        this.O = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0053 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // defpackage.InterfaceC1151Lb0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object n(Object obj, CS cs) {
        C8047vL c8047vL;
        EnumC7579tT enumC7579tT;
        int i;
        if (cs instanceof C8047vL) {
            c8047vL = (C8047vL) cs;
            int i2 = c8047vL.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c8047vL.S = i2 - Integer.MIN_VALUE;
                Object obj2 = c8047vL.Q;
                enumC7579tT = EnumC7579tT.N;
                i = c8047vL.S;
                if (i != 0) {
                    LX2.c(obj2);
                    C8946yw0 c8946yw0 = new C8946yw0(this.O, obj);
                    c8047vL.S = 1;
                    if (this.N.a(c8047vL, c8946yw0) == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        LX2.c(obj2);
                        return C0589Fq2.a;
                    }
                    LX2.c(obj2);
                }
                c8047vL.S = 2;
                if (HU2.d(c8047vL) == enumC7579tT) {
                    return enumC7579tT;
                }
                return C0589Fq2.a;
            }
        }
        c8047vL = new C8047vL(this, cs);
        Object obj22 = c8047vL.Q;
        enumC7579tT = EnumC7579tT.N;
        i = c8047vL.S;
        if (i != 0) {
        }
        c8047vL.S = 2;
        if (HU2.d(c8047vL) == enumC7579tT) {
        }
        return C0589Fq2.a;
    }
}
