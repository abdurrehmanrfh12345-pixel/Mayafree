package defpackage;

/* renamed from: Wm, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2337Wm implements InterfaceC0008Ab1 {
    public boolean b;
    public SM1 c;

    /* JADX WARN: Removed duplicated region for block: B:11:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(CS cs) {
        C2233Vm c2233Vm;
        int i;
        CS cs2;
        if (cs instanceof C2233Vm) {
            c2233Vm = (C2233Vm) cs;
            int i2 = c2233Vm.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c2233Vm.T = i2 - Integer.MIN_VALUE;
                Object obj = c2233Vm.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c2233Vm.T;
                C0589Fq2 c0589Fq2 = C0589Fq2.a;
                if (i != 0) {
                    LX2.c(obj);
                    if (!this.b) {
                        SM1 sm1 = this.c;
                        c2233Vm.getClass();
                        c2233Vm.Q = sm1;
                        c2233Vm.T = 1;
                        SM1 sm12 = new SM1(UX2.b(c2233Vm));
                        this.c = sm12;
                        if (sm12.a() == enumC7579tT) {
                            return enumC7579tT;
                        }
                        cs2 = sm1;
                    }
                    return c0589Fq2;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                cs2 = c2233Vm.Q;
                LX2.c(obj);
                if (cs2 != null) {
                    cs2.k(c0589Fq2);
                }
                return c0589Fq2;
            }
        }
        c2233Vm = new C2233Vm(this, cs);
        Object obj2 = c2233Vm.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c2233Vm.T;
        C0589Fq2 c0589Fq22 = C0589Fq2.a;
        if (i != 0) {
        }
        if (cs2 != null) {
        }
        return c0589Fq22;
    }
}
