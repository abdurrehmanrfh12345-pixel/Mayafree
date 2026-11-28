package defpackage;

import com.getmaya.android.R;

/* renamed from: Ln, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1198Ln extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC1367Nd1 P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1198Ln(InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, int i) {
        super(3);
        this.O = i;
        this.P = interfaceC1367Nd1;
        this.Q = interfaceC1367Nd12;
        this.R = interfaceC1367Nd13;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        switch (this.O) {
            case 0:
                TO to = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
                    to.V();
                } else {
                    VU2.c(p13.g(R.string.settings_safety_backup_count_memories, to), ((Number) this.P.getValue()).intValue(), p13.g(R.string.settings_safety_backup_count_memories_hint, to), to, 0);
                    AbstractC5106jZ2.g(null, to, 0);
                    VU2.c(p13.g(R.string.settings_safety_backup_count_conversations, to), ((Number) this.Q.getValue()).intValue(), p13.g(R.string.settings_safety_backup_count_conversations_hint, to), to, 0);
                    AbstractC5106jZ2.g(null, to, 0);
                    VU2.c(p13.g(R.string.settings_safety_backup_count_favorites, to), ((Number) this.R.getValue()).intValue(), p13.g(R.string.settings_safety_backup_count_favorites_hint, to), to, 0);
                    AbstractC5106jZ2.a(AT0.g(C9113zb1.b, 14, to, R.string.settings_safety_backup_not_included, to), null, EnumC2685Zv.N, to, 384, 2);
                }
                return C0589Fq2.a;
            default:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                } else {
                    String g = p13.g(R.string.settings_safety_sos_chip_call, to2);
                    InterfaceC1367Nd1 interfaceC1367Nd1 = this.P;
                    boolean booleanValue = ((Boolean) interfaceC1367Nd1.getValue()).booleanValue();
                    to2.b0(1026040273);
                    Object Q = to2.Q();
                    C0767Hj0 c0767Hj0 = OO.a;
                    if (Q == c0767Hj0) {
                        Q = new C5733m42(interfaceC1367Nd1, 7);
                        to2.l0(Q);
                    }
                    to2.r(false);
                    AbstractC7966v03.e(g, booleanValue, (InterfaceC0543Ff0) Q, to2, 384);
                    String g2 = p13.g(R.string.settings_safety_sos_chip_sms, to2);
                    InterfaceC1367Nd1 interfaceC1367Nd12 = this.Q;
                    boolean booleanValue2 = ((Boolean) interfaceC1367Nd12.getValue()).booleanValue();
                    to2.b0(1026043664);
                    Object Q2 = to2.Q();
                    if (Q2 == c0767Hj0) {
                        Q2 = new C5733m42(interfaceC1367Nd12, 8);
                        to2.l0(Q2);
                    }
                    to2.r(false);
                    AbstractC7966v03.e(g2, booleanValue2, (InterfaceC0543Ff0) Q2, to2, 384);
                    InterfaceC1367Nd1 interfaceC1367Nd13 = this.R;
                    boolean booleanValue3 = ((Boolean) interfaceC1367Nd13.getValue()).booleanValue();
                    to2.b0(1026047829);
                    Object Q3 = to2.Q();
                    if (Q3 == c0767Hj0) {
                        Q3 = new C5733m42(interfaceC1367Nd13, 9);
                        to2.l0(Q3);
                    }
                    to2.r(false);
                    AbstractC7966v03.e("WhatsApp", booleanValue3, (InterfaceC0543Ff0) Q3, to2, 390);
                }
                return C0589Fq2.a;
        }
    }
}
