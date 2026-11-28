package defpackage;

import com.getmaya.android.R;

/* loaded from: classes.dex */
public final class M70 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ int P;
    public final /* synthetic */ C7996v80 Q;
    public final /* synthetic */ InterfaceC0543Ff0 R;
    public final /* synthetic */ C2663Zp1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ M70(int i, C7996v80 c7996v80, InterfaceC0543Ff0 interfaceC0543Ff0, C2663Zp1 c2663Zp1, int i2) {
        super(3);
        this.O = i2;
        this.P = i;
        this.Q = c7996v80;
        this.R = interfaceC0543Ff0;
        this.S = c2663Zp1;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        switch (this.O) {
            case 0:
                TO to = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
                    to.V();
                } else {
                    String g = p13.g(R.string.settings_safety_ffeat_tg_face, to);
                    boolean z = false;
                    int i = this.P;
                    C7996v80 c7996v80 = this.Q;
                    if (i >= 0 && c7996v80.a.getBoolean("touch_guard_face", false)) {
                        z = true;
                    }
                    AbstractC5106jZ2.l(g, z, new L70(this.R, c7996v80, this.S, 0), p13.g(R.string.settings_safety_ffeat_tg_face_sub, to), null, false, "face_lock.touch_guard_face", to, 1572864, 48);
                }
                return C0589Fq2.a;
            default:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                } else {
                    String g2 = p13.g(R.string.settings_safety_ffeat_vg_face, to2);
                    int i2 = this.P;
                    C7996v80 c7996v802 = this.Q;
                    boolean z2 = i2 >= 0 && c7996v802.a.getBoolean("guardian_face", false);
                    String g3 = p13.g(R.string.settings_safety_ffeat_vg_face_sub, to2);
                    InterfaceC0543Ff0 interfaceC0543Ff0 = this.R;
                    C2663Zp1 c2663Zp1 = this.S;
                    AbstractC5106jZ2.l(g2, z2, new L70(interfaceC0543Ff0, c7996v802, c2663Zp1, 1), g3, null, false, "face_lock.guard_face", to2, 1572864, 48);
                    AbstractC5106jZ2.g(null, to2, 0);
                    AbstractC5106jZ2.l(p13.g(R.string.settings_safety_ffeat_vg_photo, to2), i2 >= 0 && c7996v802.a.getBoolean("guardian_photo", true), new N70(c7996v802, c2663Zp1, 0), p13.g(R.string.settings_safety_ffeat_vg_photo_sub, to2), null, false, "face_lock.guard_photo", to2, 1572864, 48);
                }
                return C0589Fq2.a;
        }
    }
}
