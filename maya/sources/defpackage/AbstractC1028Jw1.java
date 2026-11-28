package defpackage;

/* renamed from: Jw1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1028Jw1 {
    public static final C3356ca2 a = new PD1(C6864qb1.l0);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(C5783mH0 c5783mH0, C6862qb c6862qb, CS cs) {
        C0820Hw1 c0820Hw1;
        int i;
        if (cs instanceof C0820Hw1) {
            C0820Hw1 c0820Hw12 = (C0820Hw1) cs;
            int i2 = c0820Hw12.R;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0820Hw12.R = i2 - Integer.MIN_VALUE;
                c0820Hw1 = c0820Hw12;
                Object obj = c0820Hw1.Q;
                i = c0820Hw1.R;
                if (i == 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                    throw new RuntimeException();
                }
                LX2.c(obj);
                if (!c5783mH0.N.Z) {
                    throw new IllegalArgumentException("establishTextInputSession called from an unattached node".toString());
                }
                InterfaceC1723Qo1 h = AbstractC4793iJ2.h(c5783mH0);
                C3181bt1 c3181bt1 = (C3181bt1) AbstractC4793iJ2.g(c5783mH0).h0;
                c3181bt1.getClass();
                AbstractC8232w42.l(AbstractC8716y03.b(c3181bt1, a));
                c0820Hw1.R = 1;
                b(h, c6862qb, c0820Hw1);
                return;
            }
        }
        c0820Hw1 = new DS(cs);
        Object obj2 = c0820Hw1.Q;
        i = c0820Hw1.R;
        if (i == 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(InterfaceC1723Qo1 interfaceC1723Qo1, C6862qb c6862qb, CS cs) {
        C0924Iw1 c0924Iw1;
        int i;
        if (cs instanceof C0924Iw1) {
            C0924Iw1 c0924Iw12 = (C0924Iw1) cs;
            int i2 = c0924Iw12.R;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0924Iw12.R = i2 - Integer.MIN_VALUE;
                c0924Iw1 = c0924Iw12;
                Object obj = c0924Iw1.Q;
                i = c0924Iw1.R;
                if (i != 0) {
                    LX2.c(obj);
                    c0924Iw1.R = 1;
                    ((C4105fa) interfaceC1723Qo1).F(c6862qb, c0924Iw1);
                    return;
                } else {
                    if (i == 1) {
                        LX2.c(obj);
                        throw new RuntimeException();
                    }
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                    throw new RuntimeException();
                }
            }
        }
        c0924Iw1 = new DS(cs);
        Object obj2 = c0924Iw1.Q;
        i = c0924Iw1.R;
        if (i != 0) {
        }
    }
}
