package defpackage;

import android.content.Context;
import java.util.ListIterator;

/* loaded from: classes.dex */
public final class SF2 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O = 1;
    public final /* synthetic */ InterfaceC7329sT P;
    public final /* synthetic */ C6986r52 Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ O71 T;
    public final /* synthetic */ InterfaceC1367Nd1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SF2(AS as, C6986r52 c6986r52, InterfaceC1367Nd1 interfaceC1367Nd1, Context context, O71 o71, InterfaceC1367Nd1 interfaceC1367Nd12) {
        super(0);
        this.P = as;
        this.Q = c6986r52;
        this.R = interfaceC1367Nd1;
        this.S = context;
        this.T = o71;
        this.U = interfaceC1367Nd12;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                Context context = this.S;
                O71 o71 = this.T;
                KX2.d(this.P, null, 0, new RF2(context, o71, null), 3);
                YK.y(this.Q, new C0121Bd2(o71, 11));
                InterfaceC1367Nd1 interfaceC1367Nd1 = this.R;
                if (FU2.m(interfaceC1367Nd1) > 0) {
                    interfaceC1367Nd1.setValue(Integer.valueOf(((Number) interfaceC1367Nd1.getValue()).intValue() - 1));
                }
                this.U.setValue(null);
                return C0589Fq2.a;
            default:
                String obj = AbstractC1564Pa2.s0((String) this.R.getValue()).toString();
                if (obj.length() > 0) {
                    Context context2 = this.S;
                    O71 o712 = this.T;
                    int i = 0;
                    KX2.d(this.P, null, 0, new C5030jG2(context2, o712, obj, null), 3);
                    C6986r52 c6986r52 = this.Q;
                    ListIterator listIterator = c6986r52.listIterator();
                    while (true) {
                        C7910un0 c7910un0 = (C7910un0) listIterator;
                        if (!c7910un0.hasNext()) {
                            i = -1;
                        } else if (((O71) c7910un0.next()).a != o712.a) {
                            i++;
                        }
                    }
                    int i2 = i;
                    if (i2 >= 0) {
                        c6986r52.set(i2, O71.a((O71) c6986r52.get(i2), 0L, obj, null, 0L, null, 0, null, 0L, 0L, 0, null, 0L, 0L, null, 0L, null, false, 262141));
                    }
                }
                this.U.setValue(null);
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SF2(AS as, C6986r52 c6986r52, Context context, O71 o71, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12) {
        super(0);
        this.P = as;
        this.Q = c6986r52;
        this.S = context;
        this.T = o71;
        this.R = interfaceC1367Nd1;
        this.U = interfaceC1367Nd12;
    }
}
