package defpackage;

import android.content.Context;
import java.util.List;

/* renamed from: Fr0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0591Fr0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public InterfaceC1367Nd1 R;
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ boolean U;
    public final /* synthetic */ EnumC2046Tr0 V;
    public final /* synthetic */ Context W;
    public final /* synthetic */ InterfaceC1367Nd1 X;
    public final /* synthetic */ InterfaceC1367Nd1 Y;
    public final /* synthetic */ InterfaceC1367Nd1 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0591Fr0(boolean z, EnumC2046Tr0 enumC2046Tr0, Context context, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, CS cs) {
        super(2, cs);
        this.U = z;
        this.V = enumC2046Tr0;
        this.W = context;
        this.X = interfaceC1367Nd1;
        this.Y = interfaceC1367Nd12;
        this.Z = interfaceC1367Nd13;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C0591Fr0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C0591Fr0 c0591Fr0 = new C0591Fr0(this.U, this.V, this.W, this.X, this.Y, this.Z, cs);
        c0591Fr0.T = obj;
        return c0591Fr0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0062, code lost:
    
        if (r10.V == defpackage.EnumC2046Tr0.O) goto L19;
     */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        InterfaceC1367Nd1 interfaceC1367Nd1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        InterfaceC1367Nd1 interfaceC1367Nd12 = this.Z;
        Context context = this.W;
        InterfaceC1367Nd1 interfaceC1367Nd13 = this.Y;
        if (i == 0) {
            LX2.c(obj);
            InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.T;
            LV lv = AbstractC7349sY.b;
            C8926yr0 c8926yr0 = new C8926yr0(context, null);
            this.T = interfaceC7329sT;
            InterfaceC1367Nd1 interfaceC1367Nd14 = this.X;
            this.R = interfaceC1367Nd14;
            this.S = 1;
            Object h = KX2.h(lv, c8926yr0, this);
            if (h == enumC7579tT) {
                return enumC7579tT;
            }
            interfaceC1367Nd1 = interfaceC1367Nd14;
            obj = h;
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
                interfaceC1367Nd12.setValue(Boolean.FALSE);
                interfaceC1367Nd13.setValue(Integer.valueOf(FU2.d(interfaceC1367Nd13) + 1));
                return C0589Fq2.a;
            }
            interfaceC1367Nd1 = this.R;
            LX2.c(obj);
        }
        interfaceC1367Nd1.setValue((List) obj);
        interfaceC1367Nd13.setValue(Integer.valueOf(FU2.d(interfaceC1367Nd13) + 1));
        if (!this.U) {
        }
        interfaceC1367Nd12.setValue(Boolean.TRUE);
        LV lv2 = AbstractC7349sY.b;
        C9176zr0 c9176zr0 = new C9176zr0(context, null);
        this.T = null;
        this.R = null;
        this.S = 2;
        obj = KX2.h(lv2, c9176zr0, this);
        if (obj == enumC7579tT) {
            return enumC7579tT;
        }
        interfaceC1367Nd12.setValue(Boolean.FALSE);
        interfaceC1367Nd13.setValue(Integer.valueOf(FU2.d(interfaceC1367Nd13) + 1));
        return C0589Fq2.a;
    }
}
