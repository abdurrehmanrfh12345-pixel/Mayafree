package defpackage;

import com.getmaya.android.R;

/* loaded from: classes.dex */
public final class WQ extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C6986r52 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ WQ(C6986r52 c6986r52, int i) {
        super(3);
        this.O = i;
        this.P = c6986r52;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        switch (this.O) {
            case 0:
                TO to = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
                    to.V();
                } else {
                    String h = p13.h(R.string.settings_safety_contacts_add_n, new Object[]{String.valueOf(this.P.size())}, to);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(h, null, C1589Ph.c().k, 0L, null, C3370ce0.U, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to, 196608, 0, 131034);
                }
                return C0589Fq2.a;
            default:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                } else {
                    String g = p13.g(this.P.isEmpty() ? R.string.settings_voice_guardian_record_owner : R.string.settings_voice_guardian_add_voice, to2);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g, null, C1589Ph.c().k, 0L, null, C3370ce0.U, null, 0L, null, null, 0L, 0, false, 1, 0, null, null, to2, 196608, 3072, 122842);
                }
                return C0589Fq2.a;
        }
    }
}
