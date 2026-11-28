package defpackage;

import com.getmaya.android.R;

/* loaded from: classes.dex */
public final class JW1 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC0439Ef0 P;
    public final /* synthetic */ InterfaceC0439Ef0 Q;
    public final /* synthetic */ InterfaceC0439Ef0 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ JW1(AbstractC5016jD0 abstractC5016jD0, AbstractC5016jD0 abstractC5016jD02, InterfaceC0439Ef0 interfaceC0439Ef0, int i) {
        super(3);
        this.O = i;
        this.P = (InterfaceC0439Ef0) abstractC5016jD0;
        this.Q = (InterfaceC0439Ef0) abstractC5016jD02;
        this.R = interfaceC0439Ef0;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        switch (this.O) {
            case 0:
                TO to = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
                    to.V();
                } else {
                    AbstractC5106jZ2.j(M03.H(), p13.g(R.string.settings_core_hub_email_title, to), this.P, null, p13.g(R.string.settings_core_hub_email_sub, to), null, 0L, false, "page.email", to, 100663296, 232);
                    AbstractC5106jZ2.j(M03.p(), p13.g(R.string.settings_core_hub_messages_title, to), this.Q, null, p13.g(R.string.settings_core_hub_messages_sub, to), null, 0L, false, "page.messages", to, 100663296, 232);
                    AbstractC5106jZ2.j(M03.p0(), p13.g(R.string.settings_core_hub_social_title, to), this.R, null, p13.g(R.string.settings_core_hub_social_sub, to), null, 0L, false, "page.social", to, 113246208, 104);
                }
                return C0589Fq2.a;
            default:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                } else {
                    AbstractC5106jZ2.j(M03.j(), p13.g(R.string.settings_core_hub_advanced_title, to2), this.P, null, p13.g(R.string.settings_core_hub_advanced_sub, to2), null, 0L, false, "page.advanced", to2, 100663296, 232);
                    AbstractC5106jZ2.j(M03.T(), p13.g(R.string.settings_core_hub_optional_title, to2), this.Q, null, p13.g(R.string.settings_core_hub_optional_sub, to2), null, 0L, false, "page.optional", to2, 100663296, 232);
                    AbstractC5106jZ2.j(M03.h0(), p13.g(R.string.settings_core_hub_battery_title, to2), this.R, null, p13.g(R.string.settings_core_hub_battery_sub, to2), null, 0L, false, "page.battery", to2, 113246208, 104);
                }
                return C0589Fq2.a;
        }
    }
}
