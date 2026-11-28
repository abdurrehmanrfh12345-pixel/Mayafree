package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class RH extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public InterfaceC1367Nd1 S;
    public int T;
    public final /* synthetic */ OH U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ InterfaceC1367Nd1 X;
    public final /* synthetic */ InterfaceC1367Nd1 Y;
    public final /* synthetic */ InterfaceC1367Nd1 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RH(OH oh, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, CS cs) {
        super(2, cs);
        this.U = oh;
        this.V = interfaceC1367Nd1;
        this.W = interfaceC1367Nd12;
        this.X = interfaceC1367Nd13;
        this.Y = interfaceC1367Nd14;
        this.Z = interfaceC1367Nd15;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((RH) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
        return EnumC7579tT.N;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new RH(this.U, this.V, this.W, this.X, this.Y, this.Z, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00ad A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00ab -> B:6:0x0012). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        int i;
        int i2;
        InterfaceC1367Nd1 interfaceC1367Nd1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i3 = this.T;
        if (i3 == 0) {
            LX2.c(obj);
            i = Integer.MIN_VALUE;
            C3841eW2 c3841eW2 = OH.d;
            i2 = OH.f;
            if (i2 != i) {
            }
        } else if (i3 == 1) {
            i2 = this.R;
            interfaceC1367Nd1 = this.S;
            LX2.c(obj);
            interfaceC1367Nd1.setValue((List) obj);
            C3841eW2 c3841eW22 = OH.d;
            String str = OH.e;
            this.X.setValue(Boolean.valueOf(TX2.b(str, ((FI) this.V.getValue()).a)));
            this.Y.setValue(Boolean.valueOf(str != null));
            this.Z.setValue((C7539tJ.d() || !TX2.b(C7539tJ.c, ((FI) this.V.getValue()).a)) ? "" : C7539tJ.a.i());
            this.S = null;
            this.R = i2;
            this.T = 2;
            if (AbstractC4040fJ2.d(400L, this) == enumC7579tT) {
            }
            i = i2;
            C3841eW2 c3841eW23 = OH.d;
            i2 = OH.f;
            if (i2 != i) {
            }
        } else {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i2 = this.R;
            LX2.c(obj);
            i = i2;
            C3841eW2 c3841eW232 = OH.d;
            i2 = OH.f;
            if (i2 != i) {
                interfaceC1367Nd1 = this.W;
                LV lv = AbstractC7349sY.b;
                QH qh = new QH(this.U, this.V, null);
                this.S = interfaceC1367Nd1;
                this.R = i2;
                this.T = 1;
                obj = KX2.h(lv, qh, this);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
                interfaceC1367Nd1.setValue((List) obj);
                C3841eW2 c3841eW222 = OH.d;
                String str2 = OH.e;
                this.X.setValue(Boolean.valueOf(TX2.b(str2, ((FI) this.V.getValue()).a)));
                this.Y.setValue(Boolean.valueOf(str2 != null));
                this.Z.setValue((C7539tJ.d() || !TX2.b(C7539tJ.c, ((FI) this.V.getValue()).a)) ? "" : C7539tJ.a.i());
                this.S = null;
                this.R = i2;
                this.T = 2;
                if (AbstractC4040fJ2.d(400L, this) == enumC7579tT) {
                    return enumC7579tT;
                }
                i = i2;
                C3841eW2 c3841eW2322 = OH.d;
                i2 = OH.f;
                if (i2 != i) {
                    i2 = i;
                    C3841eW2 c3841eW2222 = OH.d;
                    String str22 = OH.e;
                    this.X.setValue(Boolean.valueOf(TX2.b(str22, ((FI) this.V.getValue()).a)));
                    this.Y.setValue(Boolean.valueOf(str22 != null));
                    this.Z.setValue((C7539tJ.d() || !TX2.b(C7539tJ.c, ((FI) this.V.getValue()).a)) ? "" : C7539tJ.a.i());
                    this.S = null;
                    this.R = i2;
                    this.T = 2;
                    if (AbstractC4040fJ2.d(400L, this) == enumC7579tT) {
                    }
                    i = i2;
                    C3841eW2 c3841eW23222 = OH.d;
                    i2 = OH.f;
                    if (i2 != i) {
                    }
                }
            }
        }
    }
}
