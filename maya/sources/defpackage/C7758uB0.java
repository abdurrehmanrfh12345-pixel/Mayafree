package defpackage;

import android.content.Context;

/* renamed from: uB0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7758uB0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public C3004bB0 S;
    public C6675pq2 T;
    public int U;
    public final /* synthetic */ Context V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ InterfaceC1367Nd1 X;
    public final /* synthetic */ InterfaceC1367Nd1 Y;
    public final /* synthetic */ InterfaceC1367Nd1 Z;
    public final /* synthetic */ InterfaceC1367Nd1 a0;
    public final /* synthetic */ InterfaceC1367Nd1 b0;
    public final /* synthetic */ InterfaceC1367Nd1 c0;
    public final /* synthetic */ InterfaceC1367Nd1 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7758uB0(Context context, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, InterfaceC1367Nd1 interfaceC1367Nd17, InterfaceC1367Nd1 interfaceC1367Nd18, CS cs) {
        super(2, cs);
        this.V = context;
        this.W = interfaceC1367Nd1;
        this.X = interfaceC1367Nd12;
        this.Y = interfaceC1367Nd13;
        this.Z = interfaceC1367Nd14;
        this.a0 = interfaceC1367Nd15;
        this.b0 = interfaceC1367Nd16;
        this.c0 = interfaceC1367Nd17;
        this.d0 = interfaceC1367Nd18;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7758uB0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C7758uB0(this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x014f  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        int i;
        String str;
        String str2;
        C3004bB0 c3004bB0;
        C6675pq2 c6675pq2;
        C2753aB0 a;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i2 = this.U;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (i2 == 0) {
            LX2.c(obj);
            i = ((String) this.W.getValue()).length() == 0 ? 1 : 0;
            if (i != 0) {
                InterfaceC1367Nd1 interfaceC1367Nd1 = this.W;
                AS as = AbstractC3759eC0.a;
                String str3 = AbstractC3759eC0.d;
                if (str3 == null) {
                    str3 = "settings";
                }
                AbstractC3759eC0.d = null;
                interfaceC1367Nd1.setValue(str3);
            }
            LV lv = AbstractC7349sY.b;
            C7508tB0 c7508tB0 = new C7508tB0(this.V, null);
            this.R = i;
            this.U = 1;
            obj = KX2.h(lv, c7508tB0, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c6675pq2 = this.T;
                    c3004bB0 = this.S;
                    LX2.c(obj);
                    c3004bB0.getClass();
                    a = C3004bB0.a(c6675pq2, (InterfaceC8873ye) obj);
                    this.b0.setValue(Boolean.FALSE);
                    this.c0.setValue(a);
                    AS as2 = AbstractC2102Uf0.a;
                    AbstractC2102Uf0.b(this.V, "KEYGUIDE saved-key check outcome=" + AbstractC3637di0.g(a.a) + " from=" + ((String) this.W.getValue()));
                    if (a.a == 1) {
                        AS as3 = AbstractC3759eC0.a;
                        if (AbstractC3759eC0.f >= 2) {
                            this.d0.setValue(Boolean.TRUE);
                        } else {
                            AbstractC3759eC0.e = null;
                            this.a0.setValue(Boolean.TRUE);
                        }
                    }
                    return c0589Fq2;
                }
                LX2.c(obj);
                str2 = (String) obj;
                if (!AbstractC2396Xa2.p(str2)) {
                    this.b0.setValue(Boolean.TRUE);
                    c3004bB0 = C3004bB0.a;
                    C6675pq2 c6675pq22 = new C6675pq2(this.V);
                    this.S = c3004bB0;
                    this.T = c6675pq22;
                    this.U = 3;
                    obj = KX2.h(AbstractC7349sY.b, new C9123ze(str2, null), this);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c6675pq2 = c6675pq22;
                    c3004bB0.getClass();
                    a = C3004bB0.a(c6675pq2, (InterfaceC8873ye) obj);
                    this.b0.setValue(Boolean.FALSE);
                    this.c0.setValue(a);
                    AS as22 = AbstractC2102Uf0.a;
                    AbstractC2102Uf0.b(this.V, "KEYGUIDE saved-key check outcome=" + AbstractC3637di0.g(a.a) + " from=" + ((String) this.W.getValue()));
                    if (a.a == 1) {
                    }
                }
                return c0589Fq2;
            }
            i = this.R;
            LX2.c(obj);
        }
        EnumC4759iB0 enumC4759iB0 = (EnumC4759iB0) obj;
        this.X.setValue(enumC4759iB0);
        this.Y.setValue(Boolean.TRUE);
        if (i != 0) {
            AS as4 = AbstractC2102Uf0.a;
            Context context = this.V;
            String str4 = (String) this.W.getValue();
            if (enumC4759iB0 == null || (str = enumC4759iB0.N) == null) {
                str = "none";
            }
            AbstractC2102Uf0.b(context, "KEYGUIDE opened from=" + str4 + " reason=" + str);
        }
        if (!((Boolean) this.Z.getValue()).booleanValue() && !((Boolean) this.a0.getValue()).booleanValue() && (enumC4759iB0 == EnumC4759iB0.REJECTED || enumC4759iB0 == EnumC4759iB0.DENIED)) {
            LV lv2 = AbstractC7349sY.b;
            C7258sB0 c7258sB0 = new C7258sB0(this.V, null);
            this.U = 2;
            obj = KX2.h(lv2, c7258sB0, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
            str2 = (String) obj;
            if (!AbstractC2396Xa2.p(str2)) {
            }
        }
        return c0589Fq2;
    }
}
