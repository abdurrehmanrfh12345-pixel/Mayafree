package defpackage;

import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;

/* renamed from: vh, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8135vh extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ boolean P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8135vh(boolean z, int i) {
        super(3);
        this.O = i;
        this.P = z;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        boolean z = this.P;
        switch (this.O) {
            case 0:
                TO to = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
                    to.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(z ? R.string.settings_safety_applock_ear_fetching : R.string.settings_safety_applock_ear_fetch, to), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to, 0, 0, 131070);
                }
                return c0589Fq2;
            case 1:
                long j = ((JQ) obj3).a;
                float i = JQ.i(j);
                float f = AbstractC0443Eg0.a;
                AbstractC8693xv1 b = ((F61) obj2).b(JQ.b(j, 0, AbstractC4078fT0.e(i * 0.76f), 0, 0, 12));
                return ((K61) obj).o(JQ.i(j), b.O, I30.N, new C4866ic(b, z, j));
            case 2:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                } else if (z) {
                    to2.b0(-849168002);
                    long j2 = ZK.d;
                    C9113zb1 c9113zb1 = C9113zb1.b;
                    AbstractC7517tD1.a(d.l(c9113zb1, 18), j2, 2, 0L, 0, to2, 438, 24);
                    AbstractC8216w03.a(to2, d.p(c9113zb1, 10));
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_common_searching, to2), null, j2, 0L, null, C3370ce0.T, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to2, 196992, 0, 131034);
                    to2.r(false);
                } else {
                    to2.b0(-848821763);
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_home_scan, to2), null, ZK.d, 0L, null, C3370ce0.T, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to2, 196992, 0, 131034);
                    to2.r(false);
                }
                return c0589Fq2;
            case 3:
                TO to3 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to3.F()) {
                    to3.V();
                } else if (z) {
                    to3.b0(1353862600);
                    AbstractC0699Gs0.a(AbstractC7106rZ2.m(), null, null, 0L, to3, 48, 12);
                    AbstractC2020Tk2.b(AbstractC5894mj.s("  ", p13.g(R.string.settings_core_saved, to3)), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to3, 0, 0, 131070);
                    to3.r(false);
                } else {
                    to3.b0(-1064701608);
                    AbstractC2020Tk2.b(p13.g(R.string.settings_core_save, to3), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to3, 0, 0, 131070);
                    to3.r(false);
                }
                return c0589Fq2;
            case 4:
                TO to4 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to4.F()) {
                    to4.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(z ? R.string.settings_voice_common_testing : R.string.settings_voice_common_test, to4), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to4, 0, 0, 131070);
                }
                return c0589Fq2;
            case 5:
                TO to5 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to5.F()) {
                    to5.V();
                } else {
                    AbstractC2020Tk2.b(z ? AT0.f(to5, 1187659716, R.string.shell_common_checking, to5, false) : AT0.f(to5, 1187662021, R.string.shell_lic_update_check, to5, false), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to5, 0, 0, 65534);
                }
                return c0589Fq2;
            default:
                TO to6 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to6.F()) {
                    to6.V();
                } else {
                    String g = p13.g(z ? R.string.shell_yaad_delete_everything : R.string.shell_common_continue, to6);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g, null, C1589Ph.c().o, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to6, 0, 0, 131066);
                }
                return c0589Fq2;
        }
    }
}
