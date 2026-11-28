package defpackage;

import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.List;

/* renamed from: pu2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC6691pu2 {
    public static final List a = TK.m(new C6191nu2(R.string.shell_vibes_favourite_title, R.string.shell_vibes_favourite_sub, "🎧", "Mera favourite gaana bajao"), new C6191nu2(R.string.shell_vibes_chill_title, R.string.shell_vibes_chill_sub, "🌙", "Koi chill lo-fi gaana bajao, relax karna hai"), new C6191nu2(R.string.shell_vibes_study_title, R.string.shell_vibes_study_sub, "📚", "Padhai ke liye focus music bajao"), new C6191nu2(R.string.shell_vibes_sad_title, R.string.shell_vibes_sad_sub, "🥺", "Koi sad song bajao, mood thoda off hai"), new C6191nu2(R.string.shell_vibes_gym_title, R.string.shell_vibes_gym_sub, "🔥", "Gym ke liye high-energy gaana bajao"), new C6191nu2(R.string.shell_vibes_romantic_title, R.string.shell_vibes_romantic_sub, "💕", "Koi romantic gaana bajao"), new C6191nu2(R.string.shell_vibes_party_title, R.string.shell_vibes_party_sub, "🎉", "Koi party wala dance gaana bajao"), new C6191nu2(R.string.shell_vibes_music_app_title, R.string.shell_vibes_music_app_sub, "▶️", "Mera music app kholo"));

    public static final void a(long j, Q7 q7, TO to, int i) {
        int i2;
        to.d0(-1843684575);
        if ((i & 14) == 0) {
            i2 = i | (to.f(j) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.i(q7) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && to.F()) {
            to.V();
        } else {
            C2326Wj0 c2326Wj0 = new C2326Wj0(2);
            FillElement fillElement = d.c;
            float f = 16;
            C9169zp1 c9169zp1 = new C9169zp1(f, f, f, f);
            float f2 = 12;
            C2525Yh g = AbstractC3385ci.g(f2);
            C2525Yh g2 = AbstractC3385ci.g(f2);
            to.b0(-2099731671);
            boolean z = ((i2 & 112) == 32) | ((i2 & 14) == 4);
            Object Q = to.Q();
            if (z || Q == OO.a) {
                Q = new C1537Ou(q7, j, 8);
                to.l0(Q);
            }
            to.r(false);
            UY2.a(c2326Wj0, fillElement, null, c9169zp1, false, g2, g, null, false, (InterfaceC0543Ff0) Q, to, 1772592);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C7152rl0(j, q7, i, 3);
        }
    }
}
