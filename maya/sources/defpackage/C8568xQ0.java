package defpackage;

import java.util.Locale;

/* renamed from: xQ0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8568xQ0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public String R;
    public int S;
    public final /* synthetic */ QP0 T;
    public final /* synthetic */ String U;
    public final /* synthetic */ IQ0 V;
    public final /* synthetic */ double W;
    public final /* synthetic */ double X;
    public final /* synthetic */ InterfaceC1367Nd1 Y;
    public final /* synthetic */ J92 Z;
    public final /* synthetic */ J92 a0;
    public final /* synthetic */ InterfaceC1367Nd1 b0;
    public final /* synthetic */ InterfaceC1367Nd1 c0;
    public final /* synthetic */ InterfaceC1367Nd1 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8568xQ0(QP0 qp0, String str, IQ0 iq0, double d, double d2, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, CS cs) {
        super(2, cs);
        this.T = qp0;
        this.U = str;
        this.V = iq0;
        this.W = d;
        this.X = d2;
        this.Y = interfaceC1367Nd1;
        this.Z = interfaceC1367Nd12;
        this.a0 = interfaceC1367Nd13;
        this.b0 = interfaceC1367Nd14;
        this.c0 = interfaceC1367Nd15;
        this.d0 = interfaceC1367Nd16;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8568xQ0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8568xQ0(this.T, this.U, this.V, this.W, this.X, this.Y, (InterfaceC1367Nd1) this.Z, (InterfaceC1367Nd1) this.a0, this.b0, this.c0, this.d0, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0082 A[RETURN] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        String str;
        String str2;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        String str3 = this.U;
        QP0 qp0 = this.T;
        if (i == 0) {
            LX2.c(obj);
            this.S = 1;
            obj = qp0.h(str3, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                    return C0589Fq2.a;
                }
                str = this.R;
                LX2.c(obj);
                String str4 = str;
                U42 u42 = (U42) obj;
                this.V.b(str4, (u42 != null || (str2 = u42.b) == null) ? str4 : str2, this.W, this.X);
                this.R = null;
                this.S = 3;
                if (C8499x9.i(this.T, this.Y, (InterfaceC1367Nd1) this.Z, (InterfaceC1367Nd1) this.a0, this.b0, this.c0, this.d0, this) == enumC7579tT) {
                    return enumC7579tT;
                }
                return C0589Fq2.a;
            }
            LX2.c(obj);
        }
        String str5 = (String) obj;
        if (str5 == null) {
            str5 = str3.toUpperCase(Locale.ROOT);
        }
        str = str5;
        this.R = str;
        this.S = 2;
        obj = qp0.g(str, this);
        if (obj == enumC7579tT) {
            return enumC7579tT;
        }
        String str42 = str;
        U42 u422 = (U42) obj;
        this.V.b(str42, (u422 != null || (str2 = u422.b) == null) ? str42 : str2, this.W, this.X);
        this.R = null;
        this.S = 3;
        if (C8499x9.i(this.T, this.Y, (InterfaceC1367Nd1) this.Z, (InterfaceC1367Nd1) this.a0, this.b0, this.c0, this.d0, this) == enumC7579tT) {
        }
        return C0589Fq2.a;
    }
}
