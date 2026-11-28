package defpackage;

/* loaded from: classes.dex */
public final class ZU extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public Object R;
    public int S;
    public /* synthetic */ boolean T;
    public final /* synthetic */ C4838iV U;
    public final /* synthetic */ int V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZU(C4838iV c4838iV, int i, CS cs) {
        super(2, cs);
        this.U = c4838iV;
        this.V = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((ZU) r((CS) obj2, bool)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        ZU zu = new ZU(this.U, this.V, cs);
        zu.T = ((Boolean) obj).booleanValue();
        return zu;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0055  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        boolean z;
        Object obj2;
        int i;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i2 = this.S;
        C4838iV c4838iV = this.U;
        if (i2 == 0) {
            LX2.c(obj);
            z = this.T;
            this.T = z;
            this.S = 1;
            obj = c4838iV.h(this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj2 = this.R;
                LX2.c(obj);
                i = ((Number) obj).intValue();
                return new AU(obj2, obj2 != null ? obj2.hashCode() : 0, i);
            }
            z = this.T;
            LX2.c(obj);
        }
        if (!z) {
            obj2 = obj;
            i = this.V;
            return new AU(obj2, obj2 != null ? obj2.hashCode() : 0, i);
        }
        C4103fZ1 f = c4838iV.f();
        this.R = obj;
        this.S = 2;
        Integer a = f.a();
        if (a == enumC7579tT) {
            return enumC7579tT;
        }
        obj2 = obj;
        obj = a;
        i = ((Number) obj).intValue();
        return new AU(obj2, obj2 != null ? obj2.hashCode() : 0, i);
    }
}
