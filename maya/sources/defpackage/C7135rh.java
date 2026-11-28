package defpackage;

import android.os.Build;
import com.getmaya.android.R;

/* renamed from: rh, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7135rh extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C2313Wg P;
    public final /* synthetic */ C2663Zp1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7135rh(C2313Wg c2313Wg, C2663Zp1 c2663Zp1, int i) {
        super(3);
        this.O = i;
        this.P = c2313Wg;
        this.Q = c2663Zp1;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        switch (this.O) {
            case 0:
                TO to = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
                    to.V();
                } else {
                    C2313Wg c2313Wg = this.P;
                    EnumC7496t80 a = c2313Wg.a();
                    C2663Zp1 c2663Zp1 = this.Q;
                    if (c2663Zp1.h() < 0) {
                        a = null;
                    }
                    if (a == null) {
                        a = c2313Wg.a();
                    }
                    JT2.d(a, new C5636lh(c2313Wg, c2663Zp1, 3), to, 0);
                }
                return C0589Fq2.a;
            case 1:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                } else {
                    C2313Wg c2313Wg2 = this.P;
                    EnumC6882qg b = c2313Wg2.b();
                    C2663Zp1 c2663Zp12 = this.Q;
                    if (c2663Zp12.h() < 0) {
                        b = null;
                    }
                    if (b == null) {
                        b = c2313Wg2.b();
                    }
                    JT2.h(b, new C5636lh(c2313Wg2, c2663Zp12, 4), to2, 0);
                }
                return C0589Fq2.a;
            default:
                TO to3 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to3.F()) {
                    to3.V();
                } else {
                    String g = p13.g(R.string.settings_safety_applock_shots, to3);
                    String g2 = p13.g(R.string.settings_safety_applock_shots_sub, to3);
                    C2663Zp1 c2663Zp13 = this.Q;
                    int h = c2663Zp13.h();
                    C2313Wg c2313Wg3 = this.P;
                    AbstractC5106jZ2.l(g, h >= 0 && c2313Wg3.a.getBoolean("shots_blocked", true), new C5636lh(c2313Wg3, c2663Zp13, 5), g2, null, false, "app_lock.shots", to3, 1572864, 48);
                    AbstractC5106jZ2.g(null, to3, 0);
                    AbstractC5106jZ2.l(p13.g(R.string.settings_safety_applock_hide, to3), c2663Zp13.h() >= 0 && c2313Wg3.a.getBoolean("hide_content", true), new C5636lh(c2313Wg3, c2663Zp13, 6), p13.g(R.string.settings_safety_applock_hide_sub, to3), null, false, "app_lock.hide_content", to3, 1572864, 48);
                    if (Build.VERSION.SDK_INT < 33) {
                        AbstractC5106jZ2.a(AT0.g(C9113zb1.b, 10, to3, R.string.settings_safety_applock_old_android_shots, to3), null, EnumC2685Zv.N, to3, 384, 2);
                    }
                }
                return C0589Fq2.a;
        }
    }
}
