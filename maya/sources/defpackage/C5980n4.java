package defpackage;

import android.content.Context;
import com.getmaya.android.R;

/* renamed from: n4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5980n4 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC1367Nd1 P;
    public final /* synthetic */ InterfaceC7329sT Q;
    public final /* synthetic */ Context R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5980n4(int i, AS as, InterfaceC1367Nd1 interfaceC1367Nd1, Context context) {
        super(3);
        this.O = i;
        this.P = interfaceC1367Nd1;
        this.Q = as;
        this.R = context;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        switch (this.O) {
            case 0:
                TO to = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
                    to.V();
                } else {
                    String g = p13.g(R.string.settings_core_adv_boot_label, to);
                    String g2 = p13.g(R.string.settings_core_adv_boot_sub, to);
                    InterfaceC1367Nd1 interfaceC1367Nd1 = this.P;
                    AbstractC5106jZ2.l(g, ((Boolean) interfaceC1367Nd1.getValue()).booleanValue(), new H3(4, (AS) this.Q, interfaceC1367Nd1, this.R), g2, null, false, "behaviour.start_on_boot", to, 1572864, 48);
                }
                return C0589Fq2.a;
            case 1:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                } else {
                    String g3 = p13.g(R.string.settings_safety_messages_tell_me, to2);
                    InterfaceC1367Nd1 interfaceC1367Nd12 = this.P;
                    AbstractC5106jZ2.l(g3, ((Boolean) interfaceC1367Nd12.getValue()).booleanValue(), new H3(7, (AS) this.Q, interfaceC1367Nd12, this.R), ((Boolean) interfaceC1367Nd12.getValue()).booleanValue() ? AT0.f(to2, -38086772, R.string.settings_safety_messages_tell_me_on, to2, false) : AT0.f(to2, -37981589, R.string.settings_safety_messages_tell_me_off, to2, false), null, false, "messages.alerts", to2, 1572864, 48);
                    AbstractC5106jZ2.a(AT0.g(C9113zb1.b, 12, to2, R.string.settings_safety_messages_mat_batao_note, to2), null, null, to2, 0, 6);
                }
                return C0589Fq2.a;
            case 2:
                TO to3 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to3.F()) {
                    to3.V();
                } else {
                    String g4 = p13.g(R.string.settings_core_maya_reels_toggle, to3);
                    InterfaceC1367Nd1 interfaceC1367Nd13 = this.P;
                    AbstractC5106jZ2.l(g4, ((Boolean) interfaceC1367Nd13.getValue()).booleanValue(), new H3(8, (AS) this.Q, interfaceC1367Nd13, this.R), ((Boolean) interfaceC1367Nd13.getValue()).booleanValue() ? AT0.f(to3, -1757364252, R.string.settings_core_maya_reels_on, to3, false) : AT0.f(to3, -1757267005, R.string.settings_core_maya_reels_off, to3, false), null, false, "maya.reels_auto", to3, 1572864, 48);
                }
                return C0589Fq2.a;
            default:
                TO to4 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to4.F()) {
                    to4.V();
                } else {
                    String g5 = p13.g(R.string.settings_core_maya_updates_toggle, to4);
                    InterfaceC1367Nd1 interfaceC1367Nd14 = this.P;
                    AbstractC5106jZ2.l(g5, ((Boolean) interfaceC1367Nd14.getValue()).booleanValue(), new H3(9, (AS) this.Q, interfaceC1367Nd14, this.R), ((Boolean) interfaceC1367Nd14.getValue()).booleanValue() ? AT0.f(to4, -1755421854, R.string.settings_core_maya_updates_on, to4, false) : AT0.f(to4, -1755322623, R.string.settings_core_maya_updates_off, to4, false), null, false, "maya.auto_update", to4, 1572864, 48);
                }
                return C0589Fq2.a;
        }
    }
}
