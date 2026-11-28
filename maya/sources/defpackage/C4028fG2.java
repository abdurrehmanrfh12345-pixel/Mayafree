package defpackage;

import android.content.Context;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* renamed from: fG2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4028fG2 extends AbstractC5016jD0 implements InterfaceC1167Lf0 {
    public final /* synthetic */ int O = 1;
    public final /* synthetic */ List P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ SimpleDateFormat R;
    public final /* synthetic */ InterfaceC1367Nd1 S;
    public final /* synthetic */ InterfaceC7329sT T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ Object V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4028fG2(ArrayList arrayList, long j, SimpleDateFormat simpleDateFormat, InterfaceC1367Nd1 interfaceC1367Nd1, AS as, Context context, InterfaceC1367Nd1 interfaceC1367Nd12) {
        super(4);
        this.P = arrayList;
        this.Q = j;
        this.R = simpleDateFormat;
        this.S = interfaceC1367Nd1;
        this.T = as;
        this.U = context;
        this.V = interfaceC1367Nd12;
    }

    @Override // defpackage.InterfaceC1167Lf0
    public final Object q(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        int i2;
        switch (this.O) {
            case 0:
                TE0 te0 = (TE0) obj;
                int intValue = ((Number) obj2).intValue();
                TO to = (TO) obj3;
                int intValue2 = ((Number) obj4).intValue();
                if ((intValue2 & 6) == 0) {
                    i = (to.g(te0) ? 4 : 2) | intValue2;
                } else {
                    i = intValue2;
                }
                if ((intValue2 & 48) == 0) {
                    i |= to.e(intValue) ? 32 : 16;
                }
                if ((i & 147) == 146 && to.F()) {
                    to.V();
                } else {
                    O71 o71 = (O71) this.P.get(intValue);
                    to.b0(-1089012420);
                    AbstractC2127Ul1.b(o71, this.Q, this.R.format(new Date(o71.d)), new C1461Ob((AS) this.T, (C6986r52) this.V, o71, this.U, this.S, 26), to, 0);
                    to.r(false);
                }
                return C0589Fq2.a;
            default:
                TE0 te02 = (TE0) obj;
                int intValue3 = ((Number) obj2).intValue();
                TO to2 = (TO) obj3;
                int intValue4 = ((Number) obj4).intValue();
                if ((intValue4 & 6) == 0) {
                    i2 = (to2.g(te02) ? 4 : 2) | intValue4;
                } else {
                    i2 = intValue4;
                }
                if ((intValue4 & 48) == 0) {
                    i2 |= to2.e(intValue3) ? 32 : 16;
                }
                if ((i2 & 147) == 146 && to2.F()) {
                    to2.V();
                } else {
                    VC1 vc1 = (VC1) this.P.get(intValue3);
                    to2.b0(-1093065484);
                    AbstractC2127Ul1.e(vc1, this.Q, this.R.format(new Date(vc1.e)), new VZ1(21, vc1, this.S), new C6614pb1((AS) this.T, vc1, this.U, (InterfaceC1367Nd1) this.V, 20), to2, 8);
                    to2.r(false);
                }
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4028fG2(List list, long j, SimpleDateFormat simpleDateFormat, AS as, C6986r52 c6986r52, Context context, InterfaceC1367Nd1 interfaceC1367Nd1) {
        super(4);
        this.P = list;
        this.Q = j;
        this.R = simpleDateFormat;
        this.T = as;
        this.V = c6986r52;
        this.U = context;
        this.S = interfaceC1367Nd1;
    }
}
