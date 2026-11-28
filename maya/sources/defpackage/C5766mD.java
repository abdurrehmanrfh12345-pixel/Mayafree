package defpackage;

import android.os.Build;
import android.view.View;

/* renamed from: mD, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5766mD extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public EnumC3097bY1 R;
    public int S;
    public final /* synthetic */ C0428Ec1 T;
    public final /* synthetic */ View U;
    public final /* synthetic */ C1569Pc V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ C2663Zp1 X;
    public final /* synthetic */ J92 Y;
    public final /* synthetic */ C2663Zp1 Z;
    public final /* synthetic */ InterfaceC1367Nd1 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5766mD(C0428Ec1 c0428Ec1, View view, C1569Pc c1569Pc, InterfaceC1367Nd1 interfaceC1367Nd1, C2663Zp1 c2663Zp1, InterfaceC1367Nd1 interfaceC1367Nd12, C2663Zp1 c2663Zp12, InterfaceC1367Nd1 interfaceC1367Nd13, CS cs) {
        super(2, cs);
        this.T = c0428Ec1;
        this.U = view;
        this.V = c1569Pc;
        this.W = interfaceC1367Nd1;
        this.X = c2663Zp1;
        this.Y = interfaceC1367Nd12;
        this.Z = c2663Zp12;
        this.a0 = interfaceC1367Nd13;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5766mD) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C5766mD(this.T, this.U, this.V, this.W, this.X, (InterfaceC1367Nd1) this.Y, this.Z, this.a0, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0144 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0105 A[RETURN] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        EnumC3097bY1 enumC3097bY1;
        Float f;
        C0793Hp2 q;
        EnumC3097bY1 enumC3097bY12;
        C1569Pc c1569Pc;
        Float f2;
        C0793Hp2 q2;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.a0;
        if (i == 0) {
            LX2.c(obj);
            C0428Ec1 c0428Ec1 = this.T;
            if (c0428Ec1 == null) {
                return c0589Fq2;
            }
            int i2 = AbstractC7515tD.c;
            InterfaceC1367Nd1 interfaceC1367Nd12 = this.W;
            Long l = (Long) interfaceC1367Nd12.getValue();
            long j = c0428Ec1.a;
            if (l != null && j == l.longValue()) {
                return c0589Fq2;
            }
            interfaceC1367Nd12.setValue(new Long(j));
            AbstractC7515tD.b(-1, this.X);
            int i3 = c0428Ec1.c;
            boolean z = i3 != 0;
            int i4 = c0428Ec1.b;
            EnumC3097bY1 enumC3097bY13 = ((Number) this.Y.getValue()).intValue() >= 0 ? EnumC3097bY1.S : z ? EnumC3097bY1.Q : ((i4 >> 15) & 3) == 3 ? EnumC3097bY1.R : EnumC3097bY1.P;
            this.U.performHapticFeedback(z ? Build.VERSION.SDK_INT >= 30 ? 16 : 0 : 4);
            C2663Zp1 c2663Zp1 = this.Z;
            int h = c2663Zp1.h();
            C1569Pc c1569Pc2 = this.V;
            if (i4 == h) {
                c2663Zp1.i(0);
                C7882ug0.b(C7882ug0.a, enumC3097bY13, 0.0f, 6);
                if (z) {
                    int i5 = (i4 >> 6) & 63;
                    interfaceC1367Nd1.setValue(new C0428Ec1(j, i5 | (i5 << 6), i3));
                    Float f3 = new Float(0.55f);
                    this.S = 1;
                    if (c1569Pc2.e(this, f3) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    f = new Float(1.0f);
                    q = AbstractC4833iT2.q(200, 0, null, 6);
                    this.S = 2;
                    if (C1569Pc.c(this.V, f, q, null, this, 12) == enumC7579tT) {
                    }
                    int i6 = AbstractC7515tD.c;
                    interfaceC1367Nd1.setValue(null);
                }
            } else {
                interfaceC1367Nd1.setValue(c0428Ec1);
                Float f4 = new Float(0.0f);
                this.R = enumC3097bY13;
                this.S = 3;
                if (c1569Pc2.e(this, f4) == enumC7579tT) {
                    return enumC7579tT;
                }
                enumC3097bY1 = enumC3097bY13;
                c1569Pc = this.V;
                f2 = new Float(1.0f);
                q2 = AbstractC4833iT2.q(300, 0, AbstractC5473l20.a, 2);
                this.R = enumC3097bY1;
                this.S = 4;
                if (C1569Pc.c(c1569Pc, f2, q2, null, this, 12) != enumC7579tT) {
                }
            }
        } else if (i == 1) {
            LX2.c(obj);
            f = new Float(1.0f);
            q = AbstractC4833iT2.q(200, 0, null, 6);
            this.S = 2;
            if (C1569Pc.c(this.V, f, q, null, this, 12) == enumC7579tT) {
                return enumC7579tT;
            }
            int i62 = AbstractC7515tD.c;
            interfaceC1367Nd1.setValue(null);
        } else {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    enumC3097bY12 = this.R;
                    try {
                        LX2.c(obj);
                        C7882ug0.b(C7882ug0.a, enumC3097bY12, 0.0f, 6);
                        int i7 = AbstractC7515tD.c;
                        interfaceC1367Nd1.setValue(null);
                        return c0589Fq2;
                    } catch (Throwable th) {
                        th = th;
                        C7882ug0.b(C7882ug0.a, enumC3097bY12, 0.0f, 6);
                        throw th;
                    }
                }
                EnumC3097bY1 enumC3097bY14 = this.R;
                LX2.c(obj);
                enumC3097bY1 = enumC3097bY14;
                try {
                    c1569Pc = this.V;
                    f2 = new Float(1.0f);
                    q2 = AbstractC4833iT2.q(300, 0, AbstractC5473l20.a, 2);
                    this.R = enumC3097bY1;
                    this.S = 4;
                    if (C1569Pc.c(c1569Pc, f2, q2, null, this, 12) != enumC7579tT) {
                        return enumC7579tT;
                    }
                    enumC3097bY12 = enumC3097bY1;
                    C7882ug0.b(C7882ug0.a, enumC3097bY12, 0.0f, 6);
                    int i72 = AbstractC7515tD.c;
                    interfaceC1367Nd1.setValue(null);
                    return c0589Fq2;
                } catch (Throwable th2) {
                    th = th2;
                    enumC3097bY12 = enumC3097bY1;
                    C7882ug0.b(C7882ug0.a, enumC3097bY12, 0.0f, 6);
                    throw th;
                }
            }
            LX2.c(obj);
            int i622 = AbstractC7515tD.c;
            interfaceC1367Nd1.setValue(null);
        }
        return c0589Fq2;
    }
}
