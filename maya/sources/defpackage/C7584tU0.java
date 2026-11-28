package defpackage;

/* renamed from: tU0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7584tU0 implements InterfaceC1151Lb0 {
    public final /* synthetic */ InterfaceC1151Lb0 N;
    public final /* synthetic */ boolean O;
    public final /* synthetic */ boolean P;

    public C7584tU0(InterfaceC1151Lb0 interfaceC1151Lb0, boolean z, boolean z2) {
        this.N = interfaceC1151Lb0;
        this.O = z;
        this.P = z2;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // defpackage.InterfaceC1151Lb0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object n(Object obj, CS cs) {
        C7334sU0 c7334sU0;
        int i;
        if (cs instanceof C7334sU0) {
            c7334sU0 = (C7334sU0) cs;
            int i2 = c7334sU0.R;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c7334sU0.R = i2 - Integer.MIN_VALUE;
                Object obj2 = c7334sU0.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c7334sU0.R;
                if (i != 0) {
                    LX2.c(obj2);
                    V41 v41 = (V41) obj;
                    C7420sp2 c7420sp2 = new C7420sp2(v41.M, v41.N, Boolean.valueOf(v41.U || (this.O && !v41.Y) || this.P));
                    c7334sU0.R = 1;
                    if (this.N.n(c7420sp2, c7334sU0) == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj2);
                }
                return C0589Fq2.a;
            }
        }
        c7334sU0 = new C7334sU0(this, cs);
        Object obj22 = c7334sU0.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c7334sU0.R;
        if (i != 0) {
        }
        return C0589Fq2.a;
    }
}
