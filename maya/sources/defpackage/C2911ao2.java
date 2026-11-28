package defpackage;

/* renamed from: ao2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2911ao2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public BT1 R;
    public C5166jo2 S;
    public Object T;
    public String U;
    public String V;
    public int W;
    public final /* synthetic */ BT1 X;
    public final /* synthetic */ C5166jo2 Y;
    public final /* synthetic */ C2448Xn2 Z;
    public final /* synthetic */ String a0;
    public final /* synthetic */ String b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2911ao2(ET1 et1, C5166jo2 c5166jo2, C2448Xn2 c2448Xn2, String str, String str2, CS cs) {
        super(2, cs);
        this.X = et1;
        this.Y = c5166jo2;
        this.Z = c2448Xn2;
        this.a0 = str;
        this.b0 = str2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2911ao2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2911ao2((ET1) this.X, this.Y, this.Z, this.a0, this.b0, cs);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x007e A[Catch: all -> 0x0019, TRY_LEAVE, TryCatch #0 {all -> 0x0019, blocks: (B:7:0x0015, B:8:0x007a, B:10:0x007e), top: B:6:0x0015 }] */
    /* JADX WARN: Type inference failed for: r7v2, types: [BT1] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        C2448Xn2 c2448Xn2;
        ET1 et1;
        String str;
        C5166jo2 c5166jo2;
        String str2;
        BT1 bt1;
        Throwable th;
        String str3;
        C5166jo2 c5166jo22;
        C2744a9 c2744a9;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.W;
        C2744a9 c2744a92 = null;
        try {
            if (i == 0) {
                LX2.c(obj);
                BT1 bt12 = this.X;
                this.R = bt12;
                C5166jo2 c5166jo23 = this.Y;
                this.S = c5166jo23;
                c2448Xn2 = this.Z;
                this.T = c2448Xn2;
                String str4 = this.a0;
                this.U = str4;
                String str5 = this.b0;
                this.V = str5;
                this.W = 1;
                et1 = (ET1) bt12;
                if (et1.a(this) == enumC7579tT) {
                    return enumC7579tT;
                }
                str = str4;
                c5166jo2 = c5166jo23;
                str2 = str5;
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str3 = (String) this.T;
                    c5166jo22 = this.S;
                    bt1 = this.R;
                    try {
                        LX2.c(obj);
                        c2744a9 = (C2744a9) obj;
                        if (c2744a9 != null) {
                            c5166jo22.d.b(str3, c2744a9);
                            c2744a92 = c2744a9;
                        }
                        ((ET1) bt1).c();
                        return c2744a92;
                    } catch (Throwable th2) {
                        th = th2;
                        ((ET1) bt1).c();
                        throw th;
                    }
                }
                str2 = this.V;
                str = this.U;
                c2448Xn2 = (C2448Xn2) this.T;
                c5166jo2 = this.S;
                ?? r7 = this.R;
                LX2.c(obj);
                et1 = r7;
            }
            C2656Zn2 c2656Zn2 = new C2656Zn2(c5166jo2, c2448Xn2, str, null);
            this.R = et1;
            this.S = c5166jo2;
            this.T = str2;
            this.U = null;
            this.V = null;
            this.W = 2;
            Object e = AbstractC6067nP2.e(150000L, c2656Zn2, this);
            if (e == enumC7579tT) {
                return enumC7579tT;
            }
            str3 = str2;
            c5166jo22 = c5166jo2;
            bt1 = et1;
            obj = e;
            c2744a9 = (C2744a9) obj;
            if (c2744a9 != null) {
            }
            ((ET1) bt1).c();
            return c2744a92;
        } catch (Throwable th3) {
            bt1 = et1;
            th = th3;
            ((ET1) bt1).c();
            throw th;
        }
    }
}
