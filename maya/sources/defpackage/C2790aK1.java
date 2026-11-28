package defpackage;

/* renamed from: aK1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2790aK1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public BT1 R;
    public C4796iK1 S;
    public String T;
    public String U;
    public int V;
    public final /* synthetic */ BT1 W;
    public final /* synthetic */ C4796iK1 X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ String Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2790aK1(ET1 et1, C4796iK1 c4796iK1, String str, String str2, CS cs) {
        super(2, cs);
        this.W = et1;
        this.X = c4796iK1;
        this.Y = str;
        this.Z = str2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2790aK1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2790aK1((ET1) this.W, this.X, this.Y, this.Z, cs);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0072 A[Catch: all -> 0x0017, TRY_LEAVE, TryCatch #0 {all -> 0x0017, blocks: (B:7:0x0013, B:8:0x006e, B:10:0x0072), top: B:6:0x0013 }] */
    /* JADX WARN: Type inference failed for: r6v2, types: [BT1] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        ET1 et1;
        String str;
        C4796iK1 c4796iK1;
        String str2;
        BT1 bt1;
        Throwable th;
        String str3;
        C4796iK1 c4796iK12;
        C3609db0 c3609db0;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.V;
        C3609db0 c3609db02 = null;
        try {
            if (i == 0) {
                LX2.c(obj);
                BT1 bt12 = this.W;
                this.R = bt12;
                C4796iK1 c4796iK13 = this.X;
                this.S = c4796iK13;
                String str4 = this.Y;
                this.T = str4;
                String str5 = this.Z;
                this.U = str5;
                this.V = 1;
                et1 = (ET1) bt12;
                if (et1.a(this) == enumC7579tT) {
                    return enumC7579tT;
                }
                str = str4;
                c4796iK1 = c4796iK13;
                str2 = str5;
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str3 = this.T;
                    c4796iK12 = this.S;
                    bt1 = this.R;
                    try {
                        LX2.c(obj);
                        c3609db0 = (C3609db0) obj;
                        if (c3609db0 != null) {
                            c4796iK12.d.a(str3, c3609db0);
                            c3609db02 = c3609db0;
                        }
                        ((ET1) bt1).c();
                        return c3609db02;
                    } catch (Throwable th2) {
                        th = th2;
                        ((ET1) bt1).c();
                        throw th;
                    }
                }
                str2 = this.U;
                str = this.T;
                c4796iK1 = this.S;
                ?? r6 = this.R;
                LX2.c(obj);
                et1 = r6;
            }
            ZJ1 zj1 = new ZJ1(c4796iK1, str, null);
            this.R = et1;
            this.S = c4796iK1;
            this.T = str2;
            this.U = null;
            this.V = 2;
            Object e = AbstractC6067nP2.e(150000L, zj1, this);
            if (e == enumC7579tT) {
                return enumC7579tT;
            }
            str3 = str2;
            c4796iK12 = c4796iK1;
            bt1 = et1;
            obj = e;
            c3609db0 = (C3609db0) obj;
            if (c3609db0 != null) {
            }
            ((ET1) bt1).c();
            return c3609db02;
        } catch (Throwable th3) {
            bt1 = et1;
            th = th3;
            ((ET1) bt1).c();
            throw th;
        }
    }
}
