package defpackage;

/* loaded from: classes.dex */
public final class RH0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public int S;
    public C4536hI0 T;
    public int U;
    public final /* synthetic */ C4536hI0 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RH0(C4536hI0 c4536hI0, CS cs) {
        super(2, cs);
        this.V = c4536hI0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((RH0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new RH0(this.V, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0065  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x005a -> B:6:0x005d). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        int i;
        C4536hI0 c4536hI0;
        int i2;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i3 = this.U;
        if (i3 == 0) {
            LX2.c(obj);
            C4536hI0 c4536hI02 = this.V;
            if (c4536hI02.v()) {
                return Boolean.TRUE;
            }
            i = 0;
            c4536hI0 = c4536hI02;
            i2 = 2;
            if (i >= i2) {
            }
        } else if (i3 == 1) {
            i = this.S;
            i2 = this.R;
            c4536hI0 = this.T;
            LX2.c(obj);
            this.T = c4536hI0;
            this.R = i2;
            this.S = i;
            this.U = 2;
            obj = C4536hI0.c(c4536hI0, this);
            if (obj == enumC7579tT) {
            }
            if (((Boolean) obj).booleanValue()) {
            }
        } else {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = this.S;
            i2 = this.R;
            c4536hI0 = this.T;
            LX2.c(obj);
            if (((Boolean) obj).booleanValue()) {
                return Boolean.TRUE;
            }
            i++;
            if (i >= i2) {
                C6909qm2 c6909qm2 = C6909qm2.a;
                return Boolean.valueOf(C6909qm2.a());
            }
            if (i > 0) {
                this.T = c4536hI0;
                this.R = i2;
                this.S = i;
                this.U = 1;
                if (AbstractC4040fJ2.d(1500L, this) == enumC7579tT) {
                    return enumC7579tT;
                }
            }
            this.T = c4536hI0;
            this.R = i2;
            this.S = i;
            this.U = 2;
            obj = C4536hI0.c(c4536hI0, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
            if (((Boolean) obj).booleanValue()) {
            }
        }
    }
}
