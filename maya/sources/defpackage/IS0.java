package defpackage;

import android.content.Context;
import android.os.SystemClock;
import com.getmaya.android.R;
import java.io.File;
import java.util.List;

/* loaded from: classes.dex */
public final class IS0 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O = 2;
    public final /* synthetic */ Object P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ Object V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IS0(InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC7329sT interfaceC7329sT, InterfaceC1367Nd1 interfaceC1367Nd12, C0204By1 c0204By1, String str, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14) {
        super(1);
        this.Q = interfaceC1367Nd1;
        this.S = interfaceC7329sT;
        this.R = interfaceC1367Nd12;
        this.T = c0204By1;
        this.V = str;
        this.U = interfaceC1367Nd13;
        this.P = interfaceC1367Nd14;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0116  */
    @Override // defpackage.InterfaceC0543Ff0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(Object obj) {
        boolean z;
        C3138bi2 c3138bi2;
        switch (this.O) {
            case 0:
                int intValue = ((Number) obj).intValue() == 1 ? ((Number) SK.S((List) this.R)).intValue() : 2;
                C4061fP c4061fP = TS0.a;
                C2663Zp1 c2663Zp1 = (C2663Zp1) this.U;
                if (intValue != c2663Zp1.h()) {
                    c2663Zp1.i(intValue);
                    LV lv = AbstractC7349sY.b;
                    Context context = (Context) this.P;
                    String str = (String) this.V;
                    NS0 ns0 = new NS0(intValue, null, context, str);
                    InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.S;
                    KX2.d(interfaceC7329sT, lv, 0, ns0, 2);
                    C0204By1 c0204By1 = (C0204By1) this.T;
                    AbstractC2825aT0 abstractC2825aT0 = (AbstractC2825aT0) c0204By1.o.N.getValue();
                    boolean a = abstractC2825aT0.a();
                    InterfaceC1367Nd1 interfaceC1367Nd1 = this.Q;
                    if (a || (abstractC2825aT0 instanceof ZS0) || (abstractC2825aT0 instanceof US0) || ((abstractC2825aT0 instanceof VS0) && ((Boolean) interfaceC1367Nd1.getValue()).booleanValue())) {
                        interfaceC1367Nd1.setValue(Boolean.TRUE);
                        KX2.d(interfaceC7329sT, null, 0, new OS0(c0204By1, str, intValue, null), 3);
                    }
                }
                return C0589Fq2.a;
            case 1:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                Context context2 = (Context) this.P;
                boolean z2 = booleanValue || context2.checkSelfPermission("com.termux.permission.RUN_COMMAND") == 0;
                long elapsedRealtime = SystemClock.elapsedRealtime() - ((Number) this.Q.getValue()).longValue();
                boolean booleanValue2 = ((Boolean) ((InterfaceC1367Nd1) this.T).getValue()).booleanValue();
                if (!z2) {
                    C2112Uh2 c2112Uh2 = C2112Uh2.a;
                    if (C2112Uh2.e(context2)) {
                        z = true;
                        InterfaceC1367Nd1 interfaceC1367Nd12 = this.U;
                        int intValue2 = ((Number) interfaceC1367Nd12.getValue()).intValue();
                        C2320Wh2 c2320Wh2 = new C2320Wh2(z2, elapsedRealtime, booleanValue2, z, intValue2);
                        C3138bi2 c3138bi22 = C3138bi2.e;
                        if (z2) {
                            c3138bi2 = C3138bi2.d;
                            if (!z) {
                                C3138bi2 c3138bi23 = C3138bi2.b;
                                if (elapsedRealtime < 900 || booleanValue2 || intValue2 > 0) {
                                    c3138bi2 = c3138bi23;
                                }
                            }
                        } else {
                            c3138bi2 = c3138bi22;
                        }
                        interfaceC1367Nd12.setValue(Integer.valueOf(c3138bi2.equals(c3138bi22) ? 0 : ((Number) interfaceC1367Nd12.getValue()).intValue() + 1));
                        File file = W5.a;
                        W5.c(UG.d0("tap", c3138bi2, elapsedRealtime, (C2887ai2) this.R, c2320Wh2));
                        ((InterfaceC1367Nd1) this.V).setValue(UG.p(c3138bi2));
                        ((InterfaceC0439Ef0) this.S).a();
                        return C0589Fq2.a;
                    }
                }
                z = false;
                InterfaceC1367Nd1 interfaceC1367Nd122 = this.U;
                int intValue22 = ((Number) interfaceC1367Nd122.getValue()).intValue();
                C2320Wh2 c2320Wh22 = new C2320Wh2(z2, elapsedRealtime, booleanValue2, z, intValue22);
                C3138bi2 c3138bi222 = C3138bi2.e;
                if (z2) {
                }
                interfaceC1367Nd122.setValue(Integer.valueOf(c3138bi2.equals(c3138bi222) ? 0 : ((Number) interfaceC1367Nd122.getValue()).intValue() + 1));
                File file2 = W5.a;
                W5.c(UG.d0("tap", c3138bi2, elapsedRealtime, (C2887ai2) this.R, c2320Wh22));
                ((InterfaceC1367Nd1) this.V).setValue(UG.p(c3138bi2));
                ((InterfaceC0439Ef0) this.S).a();
                return C0589Fq2.a;
            case 2:
                this.Q.setValue(Boolean.FALSE);
                HS2.g((InterfaceC7329sT) this.S, (InterfaceC1367Nd1) this.R, (C0204By1) this.T, (String) this.V, this.U, (InterfaceC1367Nd1) this.P, (String) obj, false);
                return C0589Fq2.a;
            default:
                Boolean bool = (Boolean) obj;
                boolean booleanValue3 = bool.booleanValue();
                if (booleanValue3) {
                    C2172Uw2 c2172Uw2 = C2172Uw2.a;
                    if (!C2172Uw2.t()) {
                        if (((Boolean) this.Q.getValue()).booleanValue()) {
                            ((InterfaceC1367Nd1) this.T).setValue(((C6675pq2) this.R).a(new Object[0], R.string.settings_voice_guardian_unavailable));
                        } else {
                            InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) this.S;
                            Boolean bool2 = Boolean.TRUE;
                            interfaceC1367Nd13.setValue(bool2);
                            ((InterfaceC1367Nd1) this.T).setValue(((C6675pq2) this.R).a(new Object[0], R.string.settings_voice_guardian_record_first));
                            this.U.setValue(bool2);
                        }
                        return C0589Fq2.a;
                    }
                }
                C2172Uw2 c2172Uw22 = C2172Uw2.a;
                C2172Uw2.U(booleanValue3);
                if (!booleanValue3) {
                    C2172Uw2.l();
                }
                ((InterfaceC1367Nd1) this.P).setValue(bool);
                ((InterfaceC1367Nd1) this.V).setValue(Boolean.valueOf(C2172Uw2.o));
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IS0(C6675pq2 c6675pq2, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16) {
        super(1);
        this.R = c6675pq2;
        this.Q = interfaceC1367Nd1;
        this.S = interfaceC1367Nd12;
        this.T = interfaceC1367Nd13;
        this.U = interfaceC1367Nd14;
        this.P = interfaceC1367Nd15;
        this.V = interfaceC1367Nd16;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IS0(Context context, C2887ai2 c2887ai2, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14) {
        super(1);
        this.P = context;
        this.R = c2887ai2;
        this.S = interfaceC0439Ef0;
        this.Q = interfaceC1367Nd1;
        this.T = interfaceC1367Nd12;
        this.U = interfaceC1367Nd13;
        this.V = interfaceC1367Nd14;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IS0(List list, AS as, C0204By1 c0204By1, C2663Zp1 c2663Zp1, Context context, String str, InterfaceC1367Nd1 interfaceC1367Nd1) {
        super(1);
        this.R = list;
        this.S = as;
        this.T = c0204By1;
        this.U = c2663Zp1;
        this.P = context;
        this.V = str;
        this.Q = interfaceC1367Nd1;
    }
}
