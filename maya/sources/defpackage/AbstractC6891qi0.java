package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.getmaya.android.R;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;

/* renamed from: qi0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC6891qi0 {
    public static final DateTimeFormatter a = DateTimeFormatter.ofPattern("EEE d MMM, h:mm a", Locale.ENGLISH);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v15, types: [int] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    public static final void a(C4195fw1 c4195fw1, boolean z, TO to, int i) {
        int i2;
        int i3;
        boolean z2;
        float f;
        boolean z3;
        TO to2;
        ?? r3;
        int i4 = 1;
        to.d0(1986904894);
        if ((i & 14) == 0) {
            i2 = (to.g(c4195fw1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.h(z) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && to.F()) {
            to.V();
            r3 = 0;
        } else {
            Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            to.b0(422790272);
            Object Q = to.Q();
            C0767Hj0 c0767Hj0 = OO.a;
            if (Q == c0767Hj0) {
                Q = ZoneId.systemDefault();
                to.l0(Q);
            }
            ZoneId zoneId = (ZoneId) Q;
            to.r(false);
            DateTimeFormatter dateTimeFormatter = AbstractC7890ui0.a;
            C7640ti0 c = AbstractC7890ui0.c(c4195fw1, System.currentTimeMillis(), zoneId);
            if (c == null) {
                C5276kF1 v = to.v();
                if (v != null) {
                    v.d = new C6641pi0(c4195fw1, z, i, i4);
                    return;
                }
                return;
            }
            to.b0(422794876);
            boolean z4 = (i2 & 14) == 4;
            Object Q2 = to.Q();
            if (z4 || Q2 == c0767Hj0) {
                Q2 = AbstractC6217o03.g(null, C7562tO2.d0);
                to.l0(Q2);
            }
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q2;
            to.r(false);
            AbstractC6793qJ2.e(to, new C6391oi0(context, c4195fw1, zoneId, interfaceC1367Nd1, null), c4195fw1);
            int C = AbstractC8195vw.C(c.a);
            if (C == 0) {
                i3 = R.string.settings_voice_gift_title_two;
            } else if (C == 1) {
                i3 = R.string.settings_voice_gift_title_tomorrow;
            } else {
                if (C != 2) {
                    throw new RuntimeException();
                }
                i3 = R.string.settings_voice_gift_title_today;
            }
            String g = p13.g(i3, to);
            String h = p13.h(R.string.settings_voice_gift_ends, new Object[]{a.format(Instant.ofEpochMilli(c.b).atZone(zoneId))}, to);
            ArrayList arrayList = new ArrayList();
            C7390si0 c7390si0 = (C7390si0) interfaceC1367Nd1.getValue();
            to.b0(422823955);
            if (c7390si0 != null) {
                int i5 = c7390si0.c;
                if (i5 == 0) {
                    to.b0(222663411);
                    arrayList.add(p13.g(R.string.settings_voice_gift_none, to));
                    to.r(false);
                } else {
                    to.b0(222761619);
                    DateTimeFormatter dateTimeFormatter2 = AbstractC7140ri0.a;
                    arrayList.add(p13.h(R.string.settings_voice_gift_since, new Object[]{AbstractC7140ri0.a.format(LocalDate.ofEpochDay(c7390si0.a))}, to));
                    arrayList.add(p13.h(R.string.settings_voice_gift_turns, new Object[]{String.valueOf(i5)}, to));
                    to.b0(422834269);
                    int i6 = c7390si0.b;
                    if (i6 > 0) {
                        arrayList.add(p13.h(R.string.settings_voice_gift_tasks, new Object[]{String.valueOf(i6)}, to));
                    }
                    to.r(false);
                    long j = c7390si0.d;
                    if (j >= 1) {
                        arrayList.add(p13.h(R.string.settings_voice_gift_minutes, new Object[]{String.valueOf(j)}, to));
                    }
                    to.r(false);
                }
            }
            to.r(false);
            to.b0(422842198);
            String g2 = (c7390si0 == null || c7390si0.c == 0) ? null : p13.g(R.string.settings_voice_gift_counted, to);
            to.r(false);
            String g3 = p13.g(R.string.settings_voice_gift_after, to);
            InterfaceC0216Cb1 o = a.o(d.d(C9113zb1.b, 1.0f), z ? 2 : 0, 0.0f, 2);
            C7562tO2 c7562tO2 = AbstractC3385ci.a;
            C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.g(z ? 6 : 4), C7363sb1.a0, to, 0);
            int i7 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, o);
            KO.f.getClass();
            C0995Jo0 c0995Jo0 = JO.b;
            if (!(to.a instanceof InterfaceC1693Qh)) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo0);
            } else {
                to.o0();
            }
            YQ2.c(to, JO.f, a2);
            YQ2.c(to, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i7))) {
                AbstractC4244g8.n(i7, to, i7, c6060nO);
            }
            YQ2.c(to, JO.d, h2);
            if (z) {
                to.b0(-1615787124);
                AbstractC2020Tk2.b(g, null, AbstractC2772aG.a(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C7562tO2.M(17.0f, C3370ce0.W, 0.0f), to, 0, 0, 65530);
                float f2 = 0.0f;
                AbstractC2020Tk2.b(h, null, AbstractC2772aG.e(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C7562tO2.M(13.0f, C3370ce0.U, 0.0f), to, 0, 0, 65530);
                TO to3 = to;
                to3.b0(-744854055);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    AbstractC2020Tk2.b((String) it.next(), null, AbstractC2772aG.d(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C7562tO2.M(14.0f, C3370ce0.V, f2), to, 0, 0, 65530);
                    to3 = to3;
                    f2 = 0.0f;
                }
                TO to4 = to3;
                to4.r(false);
                to4.b0(-744851401);
                if (g2 != null) {
                    AbstractC2020Tk2.b(g2, null, AbstractC2772aG.e(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C7562tO2.M(13.0f, C3370ce0.U, 0.0f), to, 0, 0, 65530);
                }
                to4.r(false);
                AbstractC2020Tk2.b(g3, null, AbstractC2772aG.e(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C7562tO2.M(13.0f, C3370ce0.U, 0.0f), to, 0, 0, 65530);
                to4.r(false);
                z3 = false;
                to2 = to4;
            } else {
                TO to5 = to;
                to5.b0(-1615404150);
                C6655pl2 I = C1779Rc1.I(16.0f, 24.0f, C3370ce0.R, 0.0f);
                C1589Ph c1589Ph = C1589Ph.a;
                c1589Ph.a();
                AbstractC2020Tk2.b(g, null, C1589Ph.c().m, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, 0, 0, 65530);
                C6655pl2 I2 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                c1589Ph.a();
                AbstractC2020Tk2.b(h, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I2, to, 0, 0, 65530);
                to5.b0(-744841177);
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    String str = (String) it2.next();
                    C6655pl2 I3 = C1779Rc1.I(16.0f, 24.0f, C3370ce0.R, 0.0f);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(str, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I3, to, 0, 0, 65530);
                }
                to5.r(false);
                to5.b0(-744838072);
                if (g2 == null) {
                    z2 = false;
                    f = 18.0f;
                } else {
                    C6655pl2 I4 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                    C1589Ph.a.a();
                    String str2 = g2;
                    z2 = false;
                    f = 18.0f;
                    AbstractC2020Tk2.b(str2, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I4, to, 0, 0, 65530);
                }
                to5.r(z2);
                C6655pl2 I5 = C1779Rc1.I(13.0f, f, C3370ce0.S, 0.0f);
                C1589Ph.a.a();
                AbstractC2020Tk2.b(g3, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I5, to, 0, 0, 65530);
                to5.r(z2);
                to2 = to5;
                z3 = z2;
            }
            to2.r(true);
            r3 = z3;
        }
        C5276kF1 v2 = to.v();
        if (v2 != null) {
            v2.d = new C6641pi0(c4195fw1, z, i, r3);
        }
    }

    public static final boolean b(C4195fw1 c4195fw1) {
        DateTimeFormatter dateTimeFormatter = AbstractC7890ui0.a;
        return AbstractC7890ui0.c(c4195fw1, System.currentTimeMillis(), ZoneId.systemDefault()) != null;
    }
}
