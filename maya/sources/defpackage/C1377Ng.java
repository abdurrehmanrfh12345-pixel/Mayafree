package defpackage;

import android.content.Context;
import com.getmaya.android.R;

/* renamed from: Ng, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1377Ng extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ String T;
    public final /* synthetic */ InterfaceC0259Cm0 U;
    public final /* synthetic */ Context V;
    public final /* synthetic */ InterfaceC7329sT W;
    public final /* synthetic */ InterfaceC0543Ff0 X;
    public final /* synthetic */ InterfaceC1367Nd1 Y;
    public final /* synthetic */ InterfaceC1367Nd1 Z;
    public final /* synthetic */ C2663Zp1 a0;
    public final /* synthetic */ InterfaceC1367Nd1 b0;
    public final /* synthetic */ InterfaceC1367Nd1 c0;
    public final /* synthetic */ C2918aq1 d0;
    public final /* synthetic */ InterfaceC1367Nd1 e0;
    public final /* synthetic */ InterfaceC1367Nd1 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1377Ng(Context context, String str, InterfaceC0259Cm0 interfaceC0259Cm0, Context context2, AS as, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, C2663Zp1 c2663Zp1, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, C2918aq1 c2918aq1, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, CS cs) {
        super(2, cs);
        this.S = context;
        this.T = str;
        this.U = interfaceC0259Cm0;
        this.V = context2;
        this.W = as;
        this.X = interfaceC0543Ff0;
        this.Y = interfaceC1367Nd1;
        this.Z = interfaceC1367Nd12;
        this.a0 = c2663Zp1;
        this.b0 = interfaceC1367Nd13;
        this.c0 = interfaceC1367Nd14;
        this.d0 = c2918aq1;
        this.e0 = interfaceC1367Nd15;
        this.f0 = interfaceC1367Nd16;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1377Ng) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C2918aq1 c2918aq1 = this.d0;
        return new C1377Ng(this.S, this.T, this.U, this.V, (AS) this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, c2918aq1, this.e0, this.f0, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        String h;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        Context context = this.S;
        if (i == 0) {
            LX2.c(obj);
            C4625he1 c4625he1 = C6444ov1.a;
            this.R = 1;
            obj = KX2.h(AbstractC7349sY.a, new C5694lv1(null, context, this.T), this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        InterfaceC5444kv1 interfaceC5444kv1 = (InterfaceC5444kv1) obj;
        boolean b = TX2.b(interfaceC5444kv1, C4693hv1.a);
        InterfaceC7329sT interfaceC7329sT = this.W;
        if (b) {
            FT2.h(this.U, (AS) interfaceC7329sT, this.X, this.Y, this.S, this.Z, "pin");
        } else {
            boolean z = interfaceC5444kv1 instanceof C5193jv1;
            C2918aq1 c2918aq1 = this.d0;
            InterfaceC1367Nd1 interfaceC1367Nd1 = this.b0;
            if (z) {
                ((C7447sw1) this.U).a(0);
                C2663Zp1 c2663Zp1 = this.a0;
                c2663Zp1.i(c2663Zp1.h() + 1);
                interfaceC1367Nd1.setValue("");
                C5193jv1 c5193jv1 = (C5193jv1) interfaceC5444kv1;
                if (c5193jv1.b > 0) {
                    h = null;
                } else {
                    h = AbstractC8320wQ2.h(this.V, R.string.settings_safety_applock_wrong_left, String.valueOf(c5193jv1.a));
                }
                this.c0.setValue(h);
                c2918aq1.i(c5193jv1.b);
                if (c2663Zp1.h() >= 3) {
                    InterfaceC1367Nd1 interfaceC1367Nd12 = this.Y;
                    if (((Long) interfaceC1367Nd12.getValue()) == null && C7996v80.b.F(context).a.getBoolean("intruder_photos", true) && RQ2.b(context, "android.permission.CAMERA") == 0) {
                        KX2.d(interfaceC7329sT, null, 0, new C1273Mg(null, interfaceC1367Nd12, context), 3);
                    }
                }
            } else if (interfaceC5444kv1 instanceof C4191fv1) {
                interfaceC1367Nd1.setValue("");
                c2918aq1.i(((C4191fv1) interfaceC5444kv1).a);
            } else {
                boolean z2 = interfaceC5444kv1 instanceof C4942iv1;
                InterfaceC1367Nd1 interfaceC1367Nd13 = this.e0;
                if (z2) {
                    interfaceC1367Nd1.setValue("");
                    interfaceC1367Nd13.setValue(Boolean.TRUE);
                } else if (TX2.b(interfaceC5444kv1, C4442gv1.a)) {
                    interfaceC1367Nd1.setValue("");
                    interfaceC1367Nd13.setValue(Boolean.TRUE);
                }
            }
        }
        this.f0.setValue(Boolean.FALSE);
        return C0589Fq2.a;
    }
}
