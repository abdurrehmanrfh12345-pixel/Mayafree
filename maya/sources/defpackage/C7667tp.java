package defpackage;

/* renamed from: tp, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7667tp extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public C4917ip R;
    public int S;
    public final /* synthetic */ C0894Ip T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7667tp(C0894Ip c0894Ip, CS cs) {
        super(2, cs);
        this.T = c0894Ip;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7667tp) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C7667tp(this.T, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0037 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:9:0x002a -> B:5:0x002d). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        C4917ip c4917ip;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        if (i == 0) {
            LX2.c(obj);
            c4917ip = null;
            if (c4917ip == null) {
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c4917ip = this.R;
            LX2.c(obj);
            InterfaceC6168np interfaceC6168np = (InterfaceC6168np) obj;
            if (interfaceC6168np instanceof C4917ip) {
                c4917ip = (C4917ip) interfaceC6168np;
            }
            if (c4917ip == null) {
                C4181ft c4181ft = this.T.c;
                this.R = c4917ip;
                this.S = 1;
                obj = c4181ft.r(this);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
                InterfaceC6168np interfaceC6168np2 = (InterfaceC6168np) obj;
                if (interfaceC6168np2 instanceof C4917ip) {
                }
                if (c4917ip == null) {
                    return c4917ip;
                }
            }
        }
    }
}
