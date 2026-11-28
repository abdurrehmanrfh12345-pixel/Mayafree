package defpackage;

import android.graphics.Paint;
import android.os.Build;
import android.os.Bundle;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.PasswordTransformationMethod;
import android.widget.TextView;
import java.util.Arrays;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public abstract class WO2 {
    public static final C0555Fi0 a = new Object();
    public static final C0779Hm0 b = new Object();
    public static final C2366Wt0 c = new C2366Wt0(12);
    public static volatile long d;

    public static final boolean a(C1882Sc0 c1882Sc0, A1 a1) {
        int ordinal = c1882Sc0.R0().ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                C1882Sc0 c2 = PQ2.c(c1882Sc0);
                if (c2 == null) {
                    throw new IllegalStateException("ActiveParent must have a focusedChild".toString());
                }
                int ordinal2 = c2.R0().ordinal();
                if (ordinal2 != 0) {
                    if (ordinal2 != 1) {
                        if (ordinal2 != 2) {
                            if (ordinal2 != 3) {
                                throw new RuntimeException();
                            }
                            throw new IllegalStateException("ActiveParent must have a focusedChild".toString());
                        }
                    } else if (!a(c2, a1) && !e(c1882Sc0, c2, 2, a1) && (!c2.Q0().a || !((Boolean) a1.l(c2)).booleanValue())) {
                        return false;
                    }
                }
                return e(c1882Sc0, c2, 2, a1);
            }
            if (ordinal != 2) {
                if (ordinal != 3) {
                    throw new RuntimeException();
                }
                if (!h(c1882Sc0, a1)) {
                    if (!(c1882Sc0.Q0().a ? ((Boolean) a1.l(c1882Sc0)).booleanValue() : false)) {
                        return false;
                    }
                }
            }
            return true;
        }
        return h(c1882Sc0, a1);
    }

    public static final C5308kN1 b(C5872md1 c5872md1) {
        C0555Fi0 c0555Fi0 = a;
        LinkedHashMap linkedHashMap = (LinkedHashMap) c5872md1.N;
        InterfaceC7057rN1 interfaceC7057rN1 = (InterfaceC7057rN1) linkedHashMap.get(c0555Fi0);
        if (interfaceC7057rN1 == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        }
        InterfaceC0713Gv2 interfaceC0713Gv2 = (InterfaceC0713Gv2) linkedHashMap.get(b);
        if (interfaceC0713Gv2 == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
        }
        Bundle bundle = (Bundle) linkedHashMap.get(c);
        String str = (String) linkedHashMap.get(C0767Hj0.k0);
        if (str == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_KEY`");
        }
        InterfaceC6808qN1 c2 = interfaceC7057rN1.b().c();
        C6058nN1 c6058nN1 = c2 instanceof C6058nN1 ? (C6058nN1) c2 : null;
        if (c6058nN1 == null) {
            throw new IllegalStateException("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
        }
        LinkedHashMap linkedHashMap2 = f(interfaceC0713Gv2).b;
        C5308kN1 c5308kN1 = (C5308kN1) linkedHashMap2.get(str);
        if (c5308kN1 != null) {
            return c5308kN1;
        }
        Class[] clsArr = C5308kN1.f;
        c6058nN1.b();
        Bundle bundle2 = c6058nN1.c;
        Bundle bundle3 = bundle2 != null ? bundle2.getBundle(str) : null;
        Bundle bundle4 = c6058nN1.c;
        if (bundle4 != null) {
            bundle4.remove(str);
        }
        Bundle bundle5 = c6058nN1.c;
        if (bundle5 != null && bundle5.isEmpty()) {
            c6058nN1.c = null;
        }
        C5308kN1 a2 = AbstractC4853iY2.a(bundle3, bundle);
        linkedHashMap2.put(str, a2);
        return a2;
    }

    public static final void c(InterfaceC7057rN1 interfaceC7057rN1) {
        EnumC6037nI0 enumC6037nI0 = interfaceC7057rN1.f().d;
        if (enumC6037nI0 != EnumC6037nI0.O && enumC6037nI0 != EnumC6037nI0.P) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (interfaceC7057rN1.b().c() == null) {
            C6058nN1 c6058nN1 = new C6058nN1(interfaceC7057rN1.b(), (InterfaceC0713Gv2) interfaceC7057rN1);
            interfaceC7057rN1.b().e("androidx.lifecycle.internal.SavedStateHandlesProvider", c6058nN1);
            interfaceC7057rN1.f().a(new VF1(c6058nN1, 3));
        }
    }

    public static final boolean d(C1882Sc0 c1882Sc0, A1 a1) {
        int ordinal = c1882Sc0.R0().ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                C1882Sc0 c2 = PQ2.c(c1882Sc0);
                if (c2 != null) {
                    return d(c2, a1) || e(c1882Sc0, c2, 1, a1);
                }
                throw new IllegalStateException("ActiveParent must have a focusedChild".toString());
            }
            if (ordinal != 2) {
                if (ordinal == 3) {
                    return c1882Sc0.Q0().a ? ((Boolean) a1.l(c1882Sc0)).booleanValue() : i(c1882Sc0, a1);
                }
                throw new RuntimeException();
            }
        }
        return i(c1882Sc0, a1);
    }

    public static final boolean e(C1882Sc0 c1882Sc0, C1882Sc0 c1882Sc02, int i, A1 a1) {
        if (j(c1882Sc0, c1882Sc02, i, a1)) {
            return true;
        }
        Boolean bool = (Boolean) YV2.c(c1882Sc0, i, new ZW(c1882Sc0, c1882Sc02, i, a1, 2));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final C6308oN1 f(InterfaceC0713Gv2 interfaceC0713Gv2) {
        return (C6308oN1) new C0556Fi1(interfaceC0713Gv2.e(), new Object(), interfaceC0713Gv2 instanceof InterfaceC0467Em0 ? ((InterfaceC0467Em0) interfaceC0713Gv2).d() : NT.O, 18).n(AbstractC5784mH1.a(C6308oN1.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }

    public static C5510lB1 g(TextView textView) {
        TextDirectionHeuristic textDirectionHeuristic;
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            return new C5510lB1(AbstractC8404wl2.c(textView));
        }
        TextPaint textPaint = new TextPaint(textView.getPaint());
        TextDirectionHeuristic textDirectionHeuristic2 = TextDirectionHeuristics.FIRSTSTRONG_LTR;
        int a2 = AbstractC7904ul2.a(textView);
        int d2 = AbstractC7904ul2.d(textView);
        if (textView.getTransformationMethod() instanceof PasswordTransformationMethod) {
            textDirectionHeuristic = TextDirectionHeuristics.LTR;
        } else {
            if (i < 28 || (textView.getInputType() & 15) != 3) {
                boolean z = textView.getLayoutDirection() == 1;
                switch (textView.getTextDirection()) {
                    case 2:
                        textDirectionHeuristic = TextDirectionHeuristics.ANYRTL_LTR;
                        break;
                    case 3:
                        textDirectionHeuristic = TextDirectionHeuristics.LTR;
                        break;
                    case 4:
                        textDirectionHeuristic = TextDirectionHeuristics.RTL;
                        break;
                    case 5:
                        textDirectionHeuristic = TextDirectionHeuristics.LOCALE;
                        break;
                    case 6:
                        textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR;
                        break;
                    case 7:
                        textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                        break;
                    default:
                        if (!z) {
                            textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR;
                            break;
                        } else {
                            textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                            break;
                        }
                }
            } else {
                byte directionality = Character.getDirectionality(AbstractC8404wl2.b(AbstractC8154vl2.a(textView.getTextLocale()))[0].codePointAt(0));
                textDirectionHeuristic = (directionality == 1 || directionality == 2) ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
            }
        }
        return new C5510lB1(textPaint, textDirectionHeuristic, a2, d2);
    }

    public static final boolean h(C1882Sc0 c1882Sc0, A1 a1) {
        Object[] objArr = new C1882Sc0[16];
        AbstractC0112Bb1 abstractC0112Bb1 = c1882Sc0.N;
        if (!abstractC0112Bb1.Z) {
            throw new IllegalStateException("visitChildren called on an unattached node".toString());
        }
        C2199Vd1 c2199Vd1 = new C2199Vd1(new AbstractC0112Bb1[16]);
        AbstractC0112Bb1 abstractC0112Bb12 = abstractC0112Bb1.S;
        if (abstractC0112Bb12 == null) {
            AbstractC4793iJ2.a(c2199Vd1, abstractC0112Bb1);
        } else {
            c2199Vd1.c(abstractC0112Bb12);
        }
        int i = 0;
        while (c2199Vd1.m()) {
            AbstractC0112Bb1 abstractC0112Bb13 = (AbstractC0112Bb1) c2199Vd1.o(c2199Vd1.P - 1);
            if ((abstractC0112Bb13.Q & 1024) == 0) {
                AbstractC4793iJ2.a(c2199Vd1, abstractC0112Bb13);
            } else {
                while (true) {
                    if (abstractC0112Bb13 == null) {
                        break;
                    }
                    if ((abstractC0112Bb13.P & 1024) != 0) {
                        C2199Vd1 c2199Vd12 = null;
                        while (abstractC0112Bb13 != null) {
                            if (abstractC0112Bb13 instanceof C1882Sc0) {
                                C1882Sc0 c1882Sc02 = (C1882Sc0) abstractC0112Bb13;
                                int i2 = i + 1;
                                if (objArr.length < i2) {
                                    objArr = Arrays.copyOf(objArr, Math.max(i2, objArr.length * 2));
                                }
                                objArr[i] = c1882Sc02;
                                i = i2;
                            } else if ((abstractC0112Bb13.P & 1024) != 0 && (abstractC0112Bb13 instanceof AbstractC9091zW)) {
                                int i3 = 0;
                                for (AbstractC0112Bb1 abstractC0112Bb14 = ((AbstractC9091zW) abstractC0112Bb13).b0; abstractC0112Bb14 != null; abstractC0112Bb14 = abstractC0112Bb14.S) {
                                    if ((abstractC0112Bb14.P & 1024) != 0) {
                                        i3++;
                                        if (i3 == 1) {
                                            abstractC0112Bb13 = abstractC0112Bb14;
                                        } else {
                                            if (c2199Vd12 == null) {
                                                c2199Vd12 = new C2199Vd1(new AbstractC0112Bb1[16]);
                                            }
                                            if (abstractC0112Bb13 != null) {
                                                c2199Vd12.c(abstractC0112Bb13);
                                                abstractC0112Bb13 = null;
                                            }
                                            c2199Vd12.c(abstractC0112Bb14);
                                        }
                                    }
                                }
                                if (i3 == 1) {
                                }
                            }
                            abstractC0112Bb13 = AbstractC4793iJ2.b(c2199Vd12);
                        }
                    } else {
                        abstractC0112Bb13 = abstractC0112Bb13.S;
                    }
                }
            }
        }
        Arrays.sort(objArr, 0, i, C6108na.e);
        if (i > 0) {
            int i4 = i - 1;
            do {
                C1882Sc0 c1882Sc03 = (C1882Sc0) objArr[i4];
                if (PQ2.d(c1882Sc03) && a(c1882Sc03, a1)) {
                    return true;
                }
                i4--;
            } while (i4 >= 0);
        }
        return false;
    }

    public static final boolean i(C1882Sc0 c1882Sc0, A1 a1) {
        Object[] objArr = new C1882Sc0[16];
        AbstractC0112Bb1 abstractC0112Bb1 = c1882Sc0.N;
        if (!abstractC0112Bb1.Z) {
            throw new IllegalStateException("visitChildren called on an unattached node".toString());
        }
        C2199Vd1 c2199Vd1 = new C2199Vd1(new AbstractC0112Bb1[16]);
        AbstractC0112Bb1 abstractC0112Bb12 = abstractC0112Bb1.S;
        if (abstractC0112Bb12 == null) {
            AbstractC4793iJ2.a(c2199Vd1, abstractC0112Bb1);
        } else {
            c2199Vd1.c(abstractC0112Bb12);
        }
        int i = 0;
        while (c2199Vd1.m()) {
            AbstractC0112Bb1 abstractC0112Bb13 = (AbstractC0112Bb1) c2199Vd1.o(c2199Vd1.P - 1);
            if ((abstractC0112Bb13.Q & 1024) == 0) {
                AbstractC4793iJ2.a(c2199Vd1, abstractC0112Bb13);
            } else {
                while (true) {
                    if (abstractC0112Bb13 == null) {
                        break;
                    }
                    if ((abstractC0112Bb13.P & 1024) != 0) {
                        C2199Vd1 c2199Vd12 = null;
                        while (abstractC0112Bb13 != null) {
                            if (abstractC0112Bb13 instanceof C1882Sc0) {
                                C1882Sc0 c1882Sc02 = (C1882Sc0) abstractC0112Bb13;
                                int i2 = i + 1;
                                if (objArr.length < i2) {
                                    objArr = Arrays.copyOf(objArr, Math.max(i2, objArr.length * 2));
                                }
                                objArr[i] = c1882Sc02;
                                i = i2;
                            } else if ((abstractC0112Bb13.P & 1024) != 0 && (abstractC0112Bb13 instanceof AbstractC9091zW)) {
                                int i3 = 0;
                                for (AbstractC0112Bb1 abstractC0112Bb14 = ((AbstractC9091zW) abstractC0112Bb13).b0; abstractC0112Bb14 != null; abstractC0112Bb14 = abstractC0112Bb14.S) {
                                    if ((abstractC0112Bb14.P & 1024) != 0) {
                                        i3++;
                                        if (i3 == 1) {
                                            abstractC0112Bb13 = abstractC0112Bb14;
                                        } else {
                                            if (c2199Vd12 == null) {
                                                c2199Vd12 = new C2199Vd1(new AbstractC0112Bb1[16]);
                                            }
                                            if (abstractC0112Bb13 != null) {
                                                c2199Vd12.c(abstractC0112Bb13);
                                                abstractC0112Bb13 = null;
                                            }
                                            c2199Vd12.c(abstractC0112Bb14);
                                        }
                                    }
                                }
                                if (i3 == 1) {
                                }
                            }
                            abstractC0112Bb13 = AbstractC4793iJ2.b(c2199Vd12);
                        }
                    } else {
                        abstractC0112Bb13 = abstractC0112Bb13.S;
                    }
                }
            }
        }
        Arrays.sort(objArr, 0, i, C6108na.e);
        if (i <= 0) {
            return false;
        }
        int i4 = 0;
        do {
            C1882Sc0 c1882Sc03 = (C1882Sc0) objArr[i4];
            if (PQ2.d(c1882Sc03) && d(c1882Sc03, a1)) {
                return true;
            }
            i4++;
        } while (i4 < i);
        return false;
    }

    public static final boolean j(C1882Sc0 c1882Sc0, C1882Sc0 c1882Sc02, int i, A1 a1) {
        AbstractC0112Bb1 abstractC0112Bb1;
        XO xo;
        if (c1882Sc0.R0() != EnumC1778Rc0.O) {
            throw new IllegalStateException("This function should only be used within a parent that has focus.".toString());
        }
        Object[] objArr = new C1882Sc0[16];
        AbstractC0112Bb1 abstractC0112Bb12 = c1882Sc0.N;
        if (!abstractC0112Bb12.Z) {
            throw new IllegalStateException("visitChildren called on an unattached node".toString());
        }
        C2199Vd1 c2199Vd1 = new C2199Vd1(new AbstractC0112Bb1[16]);
        AbstractC0112Bb1 abstractC0112Bb13 = abstractC0112Bb12.S;
        if (abstractC0112Bb13 == null) {
            AbstractC4793iJ2.a(c2199Vd1, abstractC0112Bb12);
        } else {
            c2199Vd1.c(abstractC0112Bb13);
        }
        int i2 = 0;
        while (c2199Vd1.m()) {
            AbstractC0112Bb1 abstractC0112Bb14 = (AbstractC0112Bb1) c2199Vd1.o(c2199Vd1.P - 1);
            if ((abstractC0112Bb14.Q & 1024) == 0) {
                AbstractC4793iJ2.a(c2199Vd1, abstractC0112Bb14);
            } else {
                while (true) {
                    if (abstractC0112Bb14 == null) {
                        break;
                    }
                    if ((abstractC0112Bb14.P & 1024) != 0) {
                        C2199Vd1 c2199Vd12 = null;
                        while (abstractC0112Bb14 != null) {
                            if (abstractC0112Bb14 instanceof C1882Sc0) {
                                C1882Sc0 c1882Sc03 = (C1882Sc0) abstractC0112Bb14;
                                int i3 = i2 + 1;
                                if (objArr.length < i3) {
                                    objArr = Arrays.copyOf(objArr, Math.max(i3, objArr.length * 2));
                                }
                                objArr[i2] = c1882Sc03;
                                i2 = i3;
                            } else if ((abstractC0112Bb14.P & 1024) != 0 && (abstractC0112Bb14 instanceof AbstractC9091zW)) {
                                int i4 = 0;
                                for (AbstractC0112Bb1 abstractC0112Bb15 = ((AbstractC9091zW) abstractC0112Bb14).b0; abstractC0112Bb15 != null; abstractC0112Bb15 = abstractC0112Bb15.S) {
                                    if ((abstractC0112Bb15.P & 1024) != 0) {
                                        i4++;
                                        if (i4 == 1) {
                                            abstractC0112Bb14 = abstractC0112Bb15;
                                        } else {
                                            if (c2199Vd12 == null) {
                                                c2199Vd12 = new C2199Vd1(new AbstractC0112Bb1[16]);
                                            }
                                            if (abstractC0112Bb14 != null) {
                                                c2199Vd12.c(abstractC0112Bb14);
                                                abstractC0112Bb14 = null;
                                            }
                                            c2199Vd12.c(abstractC0112Bb15);
                                        }
                                    }
                                }
                                if (i4 == 1) {
                                }
                            }
                            abstractC0112Bb14 = AbstractC4793iJ2.b(c2199Vd12);
                        }
                    } else {
                        abstractC0112Bb14 = abstractC0112Bb14.S;
                    }
                }
            }
        }
        Arrays.sort(objArr, 0, i2, C6108na.e);
        if (C8866yc0.a(i, 1)) {
            int i5 = new C8704xy0(0, i2 - 1, 1).O;
            if (i5 >= 0) {
                boolean z = false;
                int i6 = 0;
                while (true) {
                    if (z) {
                        C1882Sc0 c1882Sc04 = (C1882Sc0) objArr[i6];
                        if (PQ2.d(c1882Sc04) && d(c1882Sc04, a1)) {
                            return true;
                        }
                    }
                    if (TX2.b(objArr[i6], c1882Sc02)) {
                        z = true;
                    }
                    if (i6 == i5) {
                        break;
                    }
                    i6++;
                }
            }
        } else {
            if (!C8866yc0.a(i, 2)) {
                throw new IllegalStateException("This function should only be used for 1-D focus search".toString());
            }
            int i7 = new C8704xy0(0, i2 - 1, 1).O;
            if (i7 >= 0) {
                boolean z2 = false;
                while (true) {
                    if (z2) {
                        C1882Sc0 c1882Sc05 = (C1882Sc0) objArr[i7];
                        if (PQ2.d(c1882Sc05) && a(c1882Sc05, a1)) {
                            return true;
                        }
                    }
                    if (TX2.b(objArr[i7], c1882Sc02)) {
                        z2 = true;
                    }
                    if (i7 == 0) {
                        break;
                    }
                    i7--;
                }
            }
        }
        if (!C8866yc0.a(i, 1) && c1882Sc0.Q0().a) {
            AbstractC0112Bb1 abstractC0112Bb16 = c1882Sc0.N;
            if (!abstractC0112Bb16.Z) {
                throw new IllegalStateException("visitAncestors called on an unattached node".toString());
            }
            AbstractC0112Bb1 abstractC0112Bb17 = abstractC0112Bb16.R;
            UD0 g = AbstractC4793iJ2.g(c1882Sc0);
            loop5: while (true) {
                if (g == null) {
                    abstractC0112Bb1 = null;
                    break;
                }
                if ((((AbstractC0112Bb1) g.j0.f).Q & 1024) != 0) {
                    while (abstractC0112Bb17 != null) {
                        if ((abstractC0112Bb17.P & 1024) != 0) {
                            AbstractC0112Bb1 abstractC0112Bb18 = abstractC0112Bb17;
                            C2199Vd1 c2199Vd13 = null;
                            while (abstractC0112Bb18 != null) {
                                if (abstractC0112Bb18 instanceof C1882Sc0) {
                                    abstractC0112Bb1 = abstractC0112Bb18;
                                    break loop5;
                                }
                                if ((abstractC0112Bb18.P & 1024) != 0 && (abstractC0112Bb18 instanceof AbstractC9091zW)) {
                                    int i8 = 0;
                                    for (AbstractC0112Bb1 abstractC0112Bb19 = ((AbstractC9091zW) abstractC0112Bb18).b0; abstractC0112Bb19 != null; abstractC0112Bb19 = abstractC0112Bb19.S) {
                                        if ((abstractC0112Bb19.P & 1024) != 0) {
                                            i8++;
                                            if (i8 == 1) {
                                                abstractC0112Bb18 = abstractC0112Bb19;
                                            } else {
                                                if (c2199Vd13 == null) {
                                                    c2199Vd13 = new C2199Vd1(new AbstractC0112Bb1[16]);
                                                }
                                                if (abstractC0112Bb18 != null) {
                                                    c2199Vd13.c(abstractC0112Bb18);
                                                    abstractC0112Bb18 = null;
                                                }
                                                c2199Vd13.c(abstractC0112Bb19);
                                            }
                                        }
                                    }
                                    if (i8 == 1) {
                                    }
                                }
                                abstractC0112Bb18 = AbstractC4793iJ2.b(c2199Vd13);
                            }
                        }
                        abstractC0112Bb17 = abstractC0112Bb17.R;
                    }
                }
                g = g.s();
                abstractC0112Bb17 = (g == null || (xo = g.j0) == null) ? null : (C8630xf2) xo.e;
            }
            if (abstractC0112Bb1 != null) {
                return ((Boolean) a1.l(c1882Sc0)).booleanValue();
            }
        }
        return false;
    }

    public static void k(TextView textView, int i) {
        if (i < 0) {
            throw new IllegalArgumentException();
        }
        if (Build.VERSION.SDK_INT >= 28) {
            AbstractC8404wl2.d(textView, i);
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i2 = textView.getIncludeFontPadding() ? fontMetricsInt.top : fontMetricsInt.ascent;
        if (i > Math.abs(i2)) {
            textView.setPadding(textView.getPaddingLeft(), i + i2, textView.getPaddingRight(), textView.getPaddingBottom());
        }
    }

    public static void l(TextView textView, int i) {
        if (i < 0) {
            throw new IllegalArgumentException();
        }
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i2 = textView.getIncludeFontPadding() ? fontMetricsInt.bottom : fontMetricsInt.descent;
        if (i > Math.abs(i2)) {
            textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), i - i2);
        }
    }
}
