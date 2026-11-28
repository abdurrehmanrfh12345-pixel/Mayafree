package defpackage;

/* loaded from: classes.dex */
public final class VP0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public BT1 R;
    public String S;
    public int T;
    public final /* synthetic */ BT1 U;
    public final /* synthetic */ String V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VP0(ET1 et1, String str, CS cs) {
        super(2, cs);
        this.U = et1;
        this.V = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((VP0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new VP0((ET1) this.U, this.V, cs);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0059 A[Catch: all -> 0x0014, TryCatch #0 {all -> 0x0014, blocks: (B:7:0x0010, B:8:0x0055, B:10:0x0059, B:11:0x005f), top: B:6:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005e  */
    /* JADX WARN: Type inference failed for: r3v3, types: [BT1] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        String str;
        ET1 et1;
        BT1 bt1;
        Throwable th;
        String str2;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.T;
        try {
            if (i == 0) {
                LX2.c(obj);
                BT1 bt12 = this.U;
                this.R = bt12;
                str = this.V;
                this.S = str;
                this.T = 1;
                et1 = (ET1) bt12;
                if (et1.a(this) == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str2 = this.S;
                    bt1 = this.R;
                    try {
                        LX2.c(obj);
                        Integer num = (Integer) obj;
                        YI0 yi0 = new YI0(str2, num == null ? num.intValue() : 0);
                        ((ET1) bt1).c();
                        return yi0;
                    } catch (Throwable th2) {
                        th = th2;
                        ((ET1) bt1).c();
                        throw th;
                    }
                }
                str = this.S;
                ?? r3 = this.R;
                LX2.c(obj);
                et1 = r3;
            }
            UP0 up0 = new UP0(str, null);
            this.R = et1;
            this.S = str;
            this.T = 2;
            Object e = AbstractC6067nP2.e(12000L, up0, this);
            if (e == enumC7579tT) {
                return enumC7579tT;
            }
            str2 = str;
            bt1 = et1;
            obj = e;
            Integer num2 = (Integer) obj;
            YI0 yi02 = new YI0(str2, num2 == null ? num2.intValue() : 0);
            ((ET1) bt1).c();
            return yi02;
        } catch (Throwable th3) {
            bt1 = et1;
            th = th3;
            ((ET1) bt1).c();
            throw th;
        }
    }
}
