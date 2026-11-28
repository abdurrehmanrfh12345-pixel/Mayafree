package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.focus.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.getmaya.android.R;
import org.tensorflow.lite.nnapi.NnApiDelegate;

/* loaded from: classes.dex */
public abstract class KQ2 {
    public static final void a(YT0 yt0, InterfaceC0216Cb1 interfaceC0216Cb1, TO to, int i) {
        int i2;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        to.d0(-1918190895);
        if ((i & 14) == 0) {
            i2 = (to.i(yt0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | 48;
        if ((i3 & 91) == 18 && to.F()) {
            to.V();
            interfaceC0216Cb12 = interfaceC0216Cb1;
        } else {
            interfaceC0216Cb12 = C9113zb1.b;
            InterfaceC0216Cb1 d = d.d(interfaceC0216Cb12, 1.0f);
            float f = X51.d;
            float f2 = X51.c;
            HR2.b(d, yt0, null, 0L, null, 0.0f, new C9169zp1(f, f2, f, f2), AbstractC6302oM.a, to, ((i3 << 3) & 112) | 14155776, 60);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C3713e1(yt0, interfaceC0216Cb12, i, 0);
        }
    }

    public static final void b(int i, TO to) {
        int i2 = 0;
        to.d0(-417142827);
        if (i == 0 && to.F()) {
            to.V();
        } else {
            Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            InterfaceC9036zI0 interfaceC9036zI0 = (InterfaceC9036zI0) to.l(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
            Object Q = to.Q();
            C0767Hj0 c0767Hj0 = OO.a;
            if (Q == c0767Hj0) {
                Q = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to);
            }
            InterfaceC7329sT interfaceC7329sT = ((C3810eP) Q).N;
            TG tg = (TG) to.l(AbstractC3560dP.d);
            to.b0(854547010);
            Object Q2 = to.Q();
            if (Q2 == c0767Hj0) {
                Q2 = AbstractC5717m03.i(0);
                to.l0(Q2);
            }
            C2663Zp1 c2663Zp1 = (C2663Zp1) Q2;
            Object k = AbstractC2628Zg2.k(854548657, to, false);
            C7562tO2 c7562tO2 = C7562tO2.d0;
            if (k == c0767Hj0) {
                C3707e c3707e = C3707e.a;
                k = AbstractC6217o03.g(C3707e.l(context), c7562tO2);
                to.l0(k);
            }
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) k;
            Object k2 = AbstractC2628Zg2.k(854550766, to, false);
            if (k2 == c0767Hj0) {
                k2 = AbstractC6217o03.g(null, c7562tO2);
                to.l0(k2);
            }
            InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) k2;
            Object k3 = AbstractC2628Zg2.k(854552900, to, false);
            if (k3 == c0767Hj0) {
                k3 = AbstractC6454oy.c(context.checkSelfPermission("android.permission.WRITE_SECURE_SETTINGS") == 0, c7562tO2, to);
            }
            InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) k3;
            Object k4 = AbstractC2628Zg2.k(854555555, to, false);
            if (k4 == c0767Hj0) {
                k4 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(k4);
            }
            InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) k4;
            Object k5 = AbstractC2628Zg2.k(854560392, to, false);
            if (k5 == c0767Hj0) {
                k5 = AbstractC6217o03.g(null, c7562tO2);
                to.l0(k5);
            }
            InterfaceC1367Nd1 interfaceC1367Nd15 = (InterfaceC1367Nd1) k5;
            to.r(false);
            AbstractC6793qJ2.b(interfaceC9036zI0, new C4466h1(interfaceC9036zI0, c2663Zp1, i2), to);
            AbstractC6793qJ2.e(to, new C4966j1(null, interfaceC1367Nd1, interfaceC1367Nd13, interfaceC1367Nd12, context), Integer.valueOf(c2663Zp1.h()));
            C0589Fq2 c0589Fq2 = C0589Fq2.a;
            AbstractC6793qJ2.e(to, new C5217k1(context, interfaceC1367Nd1, c2663Zp1, null), c0589Fq2);
            AbstractC6793qJ2.e(to, new C5468l1(null, interfaceC1367Nd14, interfaceC1367Nd15, c2663Zp1, context), c0589Fq2);
            R03.b(null, false, 0.0f, 0.0f, null, AbstractC1416Np2.o(-1775115361, to, new C7467t1(interfaceC1367Nd1, interfaceC1367Nd12, interfaceC1367Nd14, context, interfaceC1367Nd15, (AS) interfaceC7329sT, c2663Zp1, interfaceC1367Nd13, tg)), to, 196608, 31);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C7211s(i, 3);
        }
    }

    public static final boolean c(InterfaceC1367Nd1 interfaceC1367Nd1) {
        return ((Boolean) interfaceC1367Nd1.getValue()).booleanValue();
    }

    public static final void d(AS as, InterfaceC1367Nd1 interfaceC1367Nd1, C2663Zp1 c2663Zp1, InterfaceC0543Ff0 interfaceC0543Ff0) {
        if (c(interfaceC1367Nd1)) {
            return;
        }
        KX2.d(as, null, 0, new C7717u1(interfaceC0543Ff0, interfaceC1367Nd1, c2663Zp1, null), 3);
    }

    public static final void e(EnumC6462p enumC6462p, EnumC3958f enumC3958f, TO to, int i) {
        int i2;
        long j;
        int i3;
        int i4;
        to.d0(-676081717);
        if ((i & 14) == 0) {
            i2 = (to.g(enumC6462p) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.g(enumC3958f) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && to.F()) {
            to.V();
        } else {
            int ordinal = enumC6462p.ordinal();
            if (ordinal == 0) {
                C1589Ph.a.a();
                j = C1589Ph.c().n;
            } else if (ordinal == 1) {
                C1589Ph.a.a();
                j = C1589Ph.c().l;
            } else if (ordinal == 2) {
                C1589Ph.a.a();
                j = C1589Ph.c().o;
            } else {
                if (ordinal != 3) {
                    throw new RuntimeException();
                }
                C1589Ph.a.a();
                j = C1589Ph.c().m;
            }
            long j2 = j;
            int ordinal2 = enumC6462p.ordinal();
            if (ordinal2 == 0) {
                i3 = R.string.a11y_status_ready_title;
            } else if (ordinal2 == 1) {
                i3 = R.string.a11y_status_connecting_title;
            } else if (ordinal2 == 2) {
                i3 = R.string.a11y_status_stopped_title;
            } else {
                if (ordinal2 != 3) {
                    throw new RuntimeException();
                }
                i3 = R.string.a11y_status_off_title;
            }
            String g = p13.g(i3, to);
            int ordinal3 = enumC6462p.ordinal();
            if (ordinal3 == 0) {
                i4 = R.string.a11y_status_ready_body;
            } else if (ordinal3 == 1) {
                i4 = R.string.a11y_status_connecting_body;
            } else if (ordinal3 == 2) {
                switch (enumC3958f == null ? -1 : AbstractC8467x1.a[enumC3958f.ordinal()]) {
                    case NnApiDelegate.Options.EXECUTION_PREFERENCE_UNDEFINED /* -1 */:
                    case 5:
                    case 6:
                        i4 = R.string.a11y_cause_unknown;
                        break;
                    case 0:
                    default:
                        throw new RuntimeException();
                    case 1:
                        i4 = R.string.a11y_cause_user_stop;
                        break;
                    case 2:
                        i4 = R.string.a11y_cause_user_closed;
                        break;
                    case 3:
                        i4 = R.string.a11y_cause_crash;
                        break;
                    case 4:
                        i4 = R.string.a11y_cause_phone_killed;
                        break;
                }
            } else {
                if (ordinal3 != 3) {
                    throw new RuntimeException();
                }
                i4 = R.string.a11y_status_off_body;
            }
            HR2.b(d.d(C9113zb1.b, 1.0f), null, null, 0L, null, 0.0f, null, AbstractC1416Np2.o(286158715, to, new C7967v1(0, j2, p13.g(i4, to), g)), to, 12582918, 126);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C8217w1(enumC6462p, enumC3958f, i, 0);
        }
    }

    public static final Rect f(TextPaint textPaint, CharSequence charSequence, int i, int i2) {
        int i3 = i;
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            if (spanned.nextSpanTransition(i3 - 1, i2, MetricAffectingSpan.class) != i2) {
                Rect rect = new Rect();
                Rect rect2 = new Rect();
                TextPaint textPaint2 = new TextPaint();
                while (i3 < i2) {
                    int nextSpanTransition = spanned.nextSpanTransition(i3, i2, MetricAffectingSpan.class);
                    MetricAffectingSpan[] metricAffectingSpanArr = (MetricAffectingSpan[]) spanned.getSpans(i3, nextSpanTransition, MetricAffectingSpan.class);
                    textPaint2.set(textPaint);
                    for (MetricAffectingSpan metricAffectingSpan : metricAffectingSpanArr) {
                        if (spanned.getSpanStart(metricAffectingSpan) != spanned.getSpanEnd(metricAffectingSpan)) {
                            metricAffectingSpan.updateMeasureState(textPaint2);
                        }
                    }
                    if (Build.VERSION.SDK_INT >= 29) {
                        AbstractC1208Lp1.a(textPaint2, charSequence, i3, nextSpanTransition, rect2);
                    } else {
                        textPaint2.getTextBounds(charSequence.toString(), i3, nextSpanTransition, rect2);
                    }
                    rect.right = rect2.width() + rect.right;
                    rect.top = Math.min(rect.top, rect2.top);
                    rect.bottom = Math.max(rect.bottom, rect2.bottom);
                    i3 = nextSpanTransition;
                }
                return rect;
            }
        }
        Rect rect3 = new Rect();
        if (Build.VERSION.SDK_INT >= 29) {
            AbstractC1208Lp1.a(textPaint, charSequence, i3, i2, rect3);
        } else {
            textPaint.getTextBounds(charSequence.toString(), i3, i2, rect3);
        }
        return rect3;
    }

    public static final void g(C1882Sc0 c1882Sc0) {
        C0531Fc0 c0531Fc0 = ((b) ((C4105fa) AbstractC4793iJ2.h(c1882Sc0)).getFocusOwner()).g;
        c0531Fc0.b(c0531Fc0.c, c1882Sc0);
    }

    public static final C4862ib h(C1882Sc0 c1882Sc0) {
        return ((b) ((C4105fa) AbstractC4793iJ2.h(c1882Sc0)).getFocusOwner()).h;
    }

    public static String i(EnumC2668Zq2 enumC2668Zq2, boolean z, boolean z2) {
        String c;
        if (enumC2668Zq2.a()) {
            return null;
        }
        if (enumC2668Zq2 != EnumC2668Zq2.APP_LOCK_GUARDIAN_OFF) {
            if (!z) {
                return enumC2668Zq2.b() ? "Phone nahi khula: fingerprint wali screen pe confirm nahi hua. Saved PIN/pattern main sirf owner ki awaaz pe daalti hoon - Settings → Voice Guardian me apni awaaz register kar lo." : enumC2668Zq2 == EnumC2668Zq2.NO_RECOGNITION ? "Phone nahi khula. Awaaz-pehchan abhi chal nahi rahi, isliye PIN khud nahi daala - fingerprint se khol lo." : enumC2668Zq2 == EnumC2668Zq2.NOT_OWNER ? "Sirf itna bolo: 'Ye phone sirf owner khol sakta hai.'" : "Phone nahi khula. Awaaz pakki nahi hui, isliye PIN khud nahi daala - fingerprint se khol lo, ya poora bolo: 'phone unlock karo'.";
            }
            if (enumC2668Zq2.b() && z2) {
                return "Ek line me batao: 'Saved PIN/pattern main sirf aapki awaaz pe daalti hoon. Settings → Voice Guardian me apni awaaz register kar lo, phir main khud khol dungi.'";
            }
            return null;
        }
        if (!z) {
            C6909qm2 c6909qm2 = C6909qm2.a;
            c = C6909qm2.c("appLockUnlockNoGuardian", new C1727Qp1[0]);
            if (c == null) {
                c = "Phone nahi khula. App Lock on hai: saved PIN sirf owner ki pehchani awaaz pe. Fingerprint se khol lo.";
            }
        } else {
            if (!z2) {
                return null;
            }
            C6909qm2 c6909qm22 = C6909qm2.a;
            c = C6909qm2.c("appLockUnlockNoGuardianRemind", new C1727Qp1[0]);
            if (c == null) {
                c = "Ek line me batao: App Lock on hai, saved PIN sirf owner ki pehchani awaaz pe daalti hoon.";
            }
        }
        return c;
    }
}
