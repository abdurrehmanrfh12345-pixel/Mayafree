package defpackage;

import android.content.Context;
import com.getmaya.android.R;

/* renamed from: j4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4979j4 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O = 1;
    public final /* synthetic */ InterfaceC1367Nd1 P;
    public final /* synthetic */ InterfaceC7329sT Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;
    public final /* synthetic */ Context S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4979j4(InterfaceC1367Nd1 interfaceC1367Nd1, AS as, InterfaceC1367Nd1 interfaceC1367Nd12, Context context) {
        super(3);
        this.P = interfaceC1367Nd1;
        this.Q = as;
        this.R = interfaceC1367Nd12;
        this.S = context;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        switch (this.O) {
            case 0:
                TO to = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
                    to.V();
                } else {
                    InterfaceC1367Nd1 interfaceC1367Nd1 = this.P;
                    boolean booleanValue = ((Boolean) interfaceC1367Nd1.getValue()).booleanValue();
                    AS as = (AS) this.Q;
                    Context context = this.S;
                    AbstractC7074rR2.r(booleanValue, new H3(2, as, interfaceC1367Nd1, context), false, true, to, 3072, 4);
                    AbstractC5106jZ2.g(null, to, 0);
                    String g = p13.g(R.string.settings_core_adv_edge_glow_label, to);
                    String g2 = p13.g(R.string.settings_core_adv_edge_glow_sub, to);
                    InterfaceC1367Nd1 interfaceC1367Nd12 = this.R;
                    AbstractC5106jZ2.l(g, ((Boolean) interfaceC1367Nd12.getValue()).booleanValue(), new H3(3, as, interfaceC1367Nd12, context), g2, null, false, "behaviour.edge_glow", to, 1572864, 48);
                }
                return C0589Fq2.a;
            default:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                } else {
                    String g3 = p13.g(R.string.settings_core_adv_media_label, to2);
                    String g4 = p13.g(R.string.settings_core_adv_media_sub, to2);
                    InterfaceC1367Nd1 interfaceC1367Nd13 = this.P;
                    AbstractC5106jZ2.l(g3, ((Boolean) interfaceC1367Nd13.getValue()).booleanValue(), new C5480l4((AS) this.Q, interfaceC1367Nd13, this.R, this.S, 0), g4, null, false, "behaviour.media_mode", to2, 1572864, 48);
                }
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4979j4(InterfaceC1367Nd1 interfaceC1367Nd1, AS as, Context context, InterfaceC1367Nd1 interfaceC1367Nd12) {
        super(3);
        this.P = interfaceC1367Nd1;
        this.Q = as;
        this.S = context;
        this.R = interfaceC1367Nd12;
    }
}
