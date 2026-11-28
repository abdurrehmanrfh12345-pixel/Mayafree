package defpackage;

import android.R;
import android.os.Build;
import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class ZB0 {
    public final MayaAccessibilityService a;

    public ZB0(MayaAccessibilityService mayaAccessibilityService) {
        this.a = mayaAccessibilityService;
    }

    public static String p(AccessibilityNodeInfo accessibilityNodeInfo, int i, int i2) {
        Object rk1;
        Object rk12;
        String str;
        CharSequence text;
        try {
            CharSequence hintText = accessibilityNodeInfo.getHintText();
            rk1 = hintText != null ? hintText.toString() : null;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        String str2 = (String) rk1;
        try {
            AccessibilityNodeInfo labeledBy = accessibilityNodeInfo.getLabeledBy();
            rk12 = (labeledBy == null || (text = labeledBy.getText()) == null) ? null : text.toString();
        } catch (Throwable th2) {
            rk12 = new RK1(th2);
        }
        if (rk12 instanceof RK1) {
            rk12 = null;
        }
        String str3 = (String) rk12;
        CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
        String obj = contentDescription != null ? contentDescription.toString() : null;
        String viewIdResourceName = accessibilityNodeInfo.getViewIdResourceName();
        Iterator it = TK.m(str2, str3, obj, viewIdResourceName != null ? AbstractC1564Pa2.j0(viewIdResourceName, '/', viewIdResourceName) : null).iterator();
        while (true) {
            if (!it.hasNext()) {
                str = null;
                break;
            }
            String str4 = (String) it.next();
            if (str4 == null || (str = AbstractC1564Pa2.s0(str4.replace('\n', ' ')).toString()) == null || str.length() <= 0) {
                str = null;
            }
            if (str != null) {
                break;
            }
        }
        String p0 = str != null ? AbstractC1564Pa2.p0(40, str) : null;
        return p0 != null ? AbstractC1815Rl1.g("'", p0, "'") : i >= 0 ? AbstractC3637di0.k(i + 1, i2, "field ", "/") : "field";
    }

    public static /* synthetic */ String q(ZB0 zb0, AccessibilityNodeInfo accessibilityNodeInfo) {
        zb0.getClass();
        return p(accessibilityNodeInfo, -1, 0);
    }

    public static JB0 r(String str) {
        return new JB0(AbstractC5894mj.j(str, " ke liye koi field focused nahi hai — pehle field pe tap karo ya 'tab' se field pe jao"), "not_found", false);
    }

    public static boolean w(AccessibilityNodeInfo accessibilityNodeInfo, int i, int i2) {
        Object rk1;
        Bundle bundle = new Bundle();
        bundle.putInt("ACTION_ARGUMENT_SELECTION_START_INT", i);
        bundle.putInt("ACTION_ARGUMENT_SELECTION_END_INT", i2);
        try {
            rk1 = Boolean.valueOf(accessibilityNodeInfo.performAction(131072, bundle));
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Object obj = Boolean.FALSE;
        if (rk1 instanceof RK1) {
            rk1 = obj;
        }
        return ((Boolean) rk1).booleanValue();
    }

    public static String x(AccessibilityNodeInfo accessibilityNodeInfo) {
        try {
            accessibilityNodeInfo.refresh();
        } catch (Throwable unused) {
        }
        if (accessibilityNodeInfo.isShowingHintText()) {
            return "";
        }
        CharSequence text = accessibilityNodeInfo.getText();
        String obj = text != null ? text.toString() : null;
        return obj == null ? "" : obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0119 -> B:10:0x011c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(EnumC3254cB0 enumC3254cB0, int i, CS cs) {
        KB0 kb0;
        int i2;
        int i3;
        ZB0 zb0;
        int i4;
        int i5;
        int i6;
        EnumC3254cB0 enumC3254cB02;
        int i7;
        Object rk1;
        if (cs instanceof KB0) {
            kb0 = (KB0) cs;
            int i8 = kb0.Y;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                kb0.Y = i8 - Integer.MIN_VALUE;
                Object obj = kb0.W;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = kb0.Y;
                if (i2 == 0) {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i7 = kb0.V;
                    int i9 = kb0.U;
                    i4 = kb0.T;
                    int i10 = kb0.S;
                    EnumC3254cB0 enumC3254cB03 = kb0.R;
                    zb0 = kb0.Q;
                    LX2.c(obj);
                    i6 = i10;
                    i5 = i9;
                    enumC3254cB02 = enumC3254cB03;
                    i7++;
                    if (i7 < i6 || !zb0.a.performGlobalAction(i4)) {
                        if (i5 > 0) {
                            return new JB0(IB0.g(i5, enumC3254cB02.N, " key bheji x", " (asar screen pe dekh lo)"), null, true);
                        }
                        return new JB0("field ke bahar arrow key is phone pe nahi chalti — list ke liye scroll_screen (amount=small) use karo", "blocked_by_os", false);
                    }
                    i5++;
                    kb0.Q = zb0;
                    kb0.R = enumC3254cB02;
                    kb0.S = i6;
                    kb0.T = i4;
                    kb0.U = i5;
                    kb0.V = i7;
                    kb0.Y = 1;
                    if (AbstractC4040fJ2.d(80L, kb0) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    i7++;
                    if (i7 < i6) {
                    }
                    if (i5 > 0) {
                    }
                    return new JB0("field ke bahar arrow key is phone pe nahi chalti — list ke liye scroll_screen (amount=small) use karo", "blocked_by_os", false);
                }
                LX2.c(obj);
                AccessibilityNodeInfo m = m();
                if (m == null) {
                    if (Build.VERSION.SDK_INT >= 33) {
                        switch (enumC3254cB0.ordinal()) {
                            case 10:
                                i3 = 16;
                                break;
                            case 11:
                                i3 = 17;
                                break;
                            case 12:
                                i3 = 18;
                                break;
                            default:
                                i3 = 19;
                                break;
                        }
                        zb0 = this;
                        i4 = i3;
                        i5 = 0;
                        i6 = i;
                        enumC3254cB02 = enumC3254cB0;
                        i7 = 0;
                        if (i7 < i6) {
                        }
                        if (i5 > 0) {
                        }
                    }
                    return new JB0("field ke bahar arrow key is phone pe nahi chalti — list ke liye scroll_screen (amount=small) use karo", "blocked_by_os", false);
                }
                EnumC3254cB0 enumC3254cB04 = EnumC3254cB0.LEFT;
                EnumC3254cB0 enumC3254cB05 = EnumC3254cB0.RIGHT;
                int i11 = (enumC3254cB0 == enumC3254cB04 || enumC3254cB0 == enumC3254cB05) ? 1 : 4;
                int i12 = (enumC3254cB0 == enumC3254cB05 || enumC3254cB0 == EnumC3254cB0.DOWN) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 512;
                Bundle bundle = new Bundle();
                bundle.putInt("ACTION_ARGUMENT_MOVEMENT_GRANULARITY_INT", i11);
                bundle.putBoolean("ACTION_ARGUMENT_EXTEND_SELECTION_BOOLEAN", false);
                int i13 = 0;
                for (int i14 = 0; i14 < i; i14++) {
                    try {
                        rk1 = Boolean.valueOf(m.performAction(i12, bundle));
                    } catch (Throwable th) {
                        rk1 = new RK1(th);
                    }
                    Object obj2 = Boolean.FALSE;
                    if (rk1 instanceof RK1) {
                        rk1 = obj2;
                    }
                    if (((Boolean) rk1).booleanValue()) {
                        i13++;
                    }
                }
                if (i13 <= 0) {
                    return new JB0(AbstractC1815Rl1.g("cursor aur ", enumC3254cB0.N, " nahi ja sakta"), "nothing_to_do", false);
                }
                return new JB0(enumC3254cB0.N + " x" + i13 + " (cursor, " + p(m, -1, 0) + ")", null, true);
            }
        }
        kb0 = new KB0(this, cs);
        Object obj3 = kb0.W;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = kb0.Y;
        if (i2 == 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(int i, CS cs) {
        LB0 lb0;
        int i2;
        C1727Qp1 c1727Qp1;
        String obj;
        int i3;
        AccessibilityNodeInfo accessibilityNodeInfo;
        int i4;
        ZB0 zb0;
        if (cs instanceof LB0) {
            lb0 = (LB0) cs;
            int i5 = lb0.X;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                lb0.X = i5 - Integer.MIN_VALUE;
                Object obj2 = lb0.V;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = lb0.X;
                if (i2 == 0) {
                    if (i2 == 1) {
                        LX2.c(obj2);
                    }
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i4 = lb0.U;
                    i3 = lb0.T;
                    obj = lb0.S;
                    accessibilityNodeInfo = lb0.R;
                    zb0 = lb0.Q;
                    LX2.c(obj2);
                    if (((Boolean) obj2).booleanValue() && !zb0.a.I(accessibilityNodeInfo, obj)) {
                        return new JB0(AbstractC5894mj.j(p(accessibilityNodeInfo, -1, 0), " me backspace nahi hua"), "error", false);
                    }
                    if (i3 < obj.length()) {
                        zb0.getClass();
                        w(accessibilityNodeInfo, i3, i3);
                    }
                    return new JB0(AbstractC8195vw.j("backspace (", q(zb0, accessibilityNodeInfo), ", ", i4 - i3, " characters hataye)"), null, true);
                }
                LX2.c(obj2);
                AccessibilityNodeInfo k = k();
                if (k == null) {
                    lb0.X = 1;
                    obj2 = c(i, lb0);
                    return obj2 == enumC7579tT ? enumC7579tT : obj2;
                }
                String x = x(k);
                if (x.length() == 0) {
                    return new JB0("field pehle se khaali hai", "nothing_to_do", false);
                }
                int min = Math.min(k.getTextSelectionStart(), k.getTextSelectionEnd());
                int max = Math.max(k.getTextSelectionStart(), k.getTextSelectionEnd());
                if (min >= 0 && max > min && max <= x.length()) {
                    c1727Qp1 = new C1727Qp1(new Integer(min), new Integer(max));
                } else if (1 > max || max > x.length()) {
                    int length = x.length() - i;
                    if (length < 0) {
                        length = 0;
                    }
                    c1727Qp1 = new C1727Qp1(new Integer(length), new Integer(x.length()));
                } else {
                    int i6 = max - i;
                    if (i6 < 0) {
                        i6 = 0;
                    }
                    c1727Qp1 = new C1727Qp1(new Integer(i6), new Integer(max));
                }
                int intValue = ((Number) c1727Qp1.N).intValue();
                int intValue2 = ((Number) c1727Qp1.O).intValue();
                obj = AbstractC1564Pa2.Y(intValue, x, intValue2).toString();
                lb0.Q = this;
                lb0.R = k;
                lb0.S = obj;
                lb0.T = intValue;
                lb0.U = intValue2;
                lb0.X = 2;
                Object R = this.a.R(k, obj, lb0);
                if (R == enumC7579tT) {
                    return enumC7579tT;
                }
                i3 = intValue;
                accessibilityNodeInfo = k;
                obj2 = R;
                i4 = intValue2;
                zb0 = this;
                if (((Boolean) obj2).booleanValue()) {
                }
                if (i3 < obj.length()) {
                }
                return new JB0(AbstractC8195vw.j("backspace (", q(zb0, accessibilityNodeInfo), ", ", i4 - i3, " characters hataye)"), null, true);
            }
        }
        lb0 = new LB0(this, cs);
        Object obj22 = lb0.V;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = lb0.X;
        if (i2 == 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(int i, CS cs) {
        MB0 mb0;
        int i2;
        if (cs instanceof MB0) {
            mb0 = (MB0) cs;
            int i3 = mb0.T;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                mb0.T = i3 - Integer.MIN_VALUE;
                Object obj = mb0.R;
                Object obj2 = EnumC7579tT.N;
                i2 = mb0.T;
                if (i2 != 0) {
                    LX2.c(obj);
                    if (f() == null) {
                        return r("backspace");
                    }
                    C4696hw0 s = this.a.s();
                    mb0.Q = i;
                    mb0.T = 1;
                    obj = s.b(i, mb0);
                    if (obj == obj2) {
                        return obj2;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i = mb0.Q;
                    LX2.c(obj);
                }
                C1727Qp1 c1727Qp1 = (C1727Qp1) obj;
                Integer num = (Integer) c1727Qp1.N;
                Integer num2 = (Integer) c1727Qp1.O;
                return (num != null && num.intValue() == 0) ? new JB0("field pehle se khaali hai", "nothing_to_do", false) : (num != null || num2 == null || num2.intValue() >= num.intValue()) ? (num != null || num2 == null) ? new JB0(AbstractC5894mj.i("backspace x", i, " bheja (keyboard wala field padha nahi ja saka - screen pe dekh lo)"), null, true) : new JB0("keyboard wale field me backspace nahi hua", "error", false) : new JB0(AbstractC5894mj.i("backspace (keyboard wala field, ", num.intValue() - num2.intValue(), " characters hataye)"), null, true);
            }
        }
        mb0 = new MB0(this, cs);
        Object obj3 = mb0.R;
        Object obj22 = EnumC7579tT.N;
        i2 = mb0.T;
        if (i2 != 0) {
        }
        C1727Qp1 c1727Qp12 = (C1727Qp1) obj3;
        Integer num3 = (Integer) c1727Qp12.N;
        Integer num22 = (Integer) c1727Qp12.O;
        if (num3 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(CS cs) {
        NB0 nb0;
        int i;
        Boolean bool;
        if (cs instanceof NB0) {
            nb0 = (NB0) cs;
            int i2 = nb0.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                nb0.S = i2 - Integer.MIN_VALUE;
                Object obj = nb0.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = nb0.S;
                if (i != 0) {
                    LX2.c(obj);
                    if (f() == null) {
                        return r("clear");
                    }
                    C4696hw0 s = this.a.s();
                    nb0.S = 1;
                    obj = s.c(nb0);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                bool = (Boolean) obj;
                if (!TX2.b(bool, Boolean.TRUE)) {
                    return new JB0("clear (keyboard wala field)", null, true);
                }
                if (TX2.b(bool, Boolean.FALSE)) {
                    return new JB0("keyboard wala field khaali nahi hua", "error", false);
                }
                if (bool == null) {
                    return new JB0("clear bheja (keyboard wala field padha nahi ja saka - screen pe dekh lo)", null, true);
                }
                throw new RuntimeException();
            }
        }
        nb0 = new NB0(this, cs);
        Object obj2 = nb0.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = nb0.S;
        if (i != 0) {
        }
        bool = (Boolean) obj2;
        if (!TX2.b(bool, Boolean.TRUE)) {
        }
    }

    public final JB0 e(int i, String str) {
        return f() == null ? r(str) : this.a.s().d(i) ? new JB0(AbstractC5894mj.j(str, " bheja (keyboard wala field - asar screen pe dekh lo)"), null, true) : new JB0(AbstractC1815Rl1.g("keyboard wale field me ", str, " nahi hua"), "error", false);
    }

    public final C2037Tp f() {
        InterfaceC3192bw0 h = this.a.s().h();
        C2686Zv0 c2686Zv0 = h instanceof C2686Zv0 ? (C2686Zv0) h : null;
        if (c2686Zv0 != null) {
            return c2686Zv0.a;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x005c, code lost:
    
        if (r8 != 4) goto L20;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0066 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(CS cs) {
        OB0 ob0;
        int i;
        Integer valueOf;
        if (cs instanceof OB0) {
            ob0 = (OB0) cs;
            int i2 = ob0.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ob0.S = i2 - Integer.MIN_VALUE;
                Object obj = ob0.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = ob0.S;
                if (i != 0) {
                    LX2.c(obj);
                    C2037Tp f = f();
                    if (f == null) {
                        return r("enter");
                    }
                    C4696hw0 s = this.a.s();
                    int i3 = f.b;
                    if ((1073741824 & i3) == 0) {
                        int i4 = i3 & 255;
                        valueOf = Integer.valueOf(i4);
                        if (i4 != 2) {
                            if (i4 != 3) {
                            }
                        }
                        ob0.S = 1;
                        obj = s.e(valueOf, ob0);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                    }
                    valueOf = null;
                    ob0.S = 1;
                    obj = s.e(valueOf, ob0);
                    if (obj == enumC7579tT) {
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                return !TX2.b((Boolean) obj, Boolean.TRUE) ? new JB0("enter (keyboard wala field; field khaali hua / aage badha)", null, true) : new JB0("enter key bheji (keyboard wala field) - asar screen pe dekh lo", null, true);
            }
        }
        ob0 = new OB0(this, cs);
        Object obj2 = ob0.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = ob0.S;
        if (i != 0) {
        }
        if (!TX2.b((Boolean) obj2, Boolean.TRUE)) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00cf A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(CS cs) {
        PB0 pb0;
        int i;
        ZB0 zb0;
        String obj;
        ZB0 zb02;
        Object f;
        String str;
        if (cs instanceof PB0) {
            pb0 = (PB0) cs;
            int i2 = pb0.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                pb0.U = i2 - Integer.MIN_VALUE;
                Object obj2 = pb0.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = pb0.U;
                if (i != 0) {
                    LX2.c(obj2);
                    C2037Tp f2 = f();
                    if (f2 == null) {
                        return r("paste");
                    }
                    InterfaceC2245Vp s = C3841eW2.s(f2);
                    if (!s.equals(C7562tO2.P)) {
                        return new JB0(C3841eW2.G(s), "blocked_by_policy", false);
                    }
                    C4696hw0 s2 = this.a.s();
                    pb0.Q = this;
                    pb0.U = 1;
                    obj2 = s2.f(pb0);
                    if (obj2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    zb0 = this;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            str = (String) pb0.Q;
                            LX2.c(obj2);
                            CharSequence charSequence = (CharSequence) obj2;
                            String obj3 = charSequence == null ? charSequence.toString() : null;
                            return (str != null || obj3 == null) ? new JB0("paste bheja (keyboard wala field padha nahi ja saka - screen pe dekh lo)", null, true) : !obj3.equals(str) ? new JB0("paste (keyboard wala field)", null, true) : new JB0("paste nahi hua - clipboard khaali ho sakta hai (write_clipboard se pehle text daalo)", "nothing_to_do", false);
                        }
                        String str2 = pb0.R;
                        zb02 = (ZB0) pb0.Q;
                        LX2.c(obj2);
                        obj = str2;
                        C4696hw0 s3 = zb02.a.s();
                        pb0.Q = obj;
                        pb0.R = null;
                        pb0.U = 3;
                        f = s3.f(pb0);
                        if (f != enumC7579tT) {
                            return enumC7579tT;
                        }
                        str = obj;
                        obj2 = f;
                        CharSequence charSequence2 = (CharSequence) obj2;
                        if (charSequence2 == null) {
                        }
                        if (str != null) {
                        }
                    }
                    zb0 = (ZB0) pb0.Q;
                    LX2.c(obj2);
                }
                CharSequence charSequence3 = (CharSequence) obj2;
                obj = charSequence3 == null ? charSequence3.toString() : null;
                if (zb0.a.s().d(R.id.paste)) {
                    return new JB0("keyboard wale field me paste nahi hua", "error", false);
                }
                pb0.Q = zb0;
                pb0.R = obj;
                pb0.U = 2;
                if (AbstractC4040fJ2.d(150L, pb0) == enumC7579tT) {
                    return enumC7579tT;
                }
                zb02 = zb0;
                C4696hw0 s32 = zb02.a.s();
                pb0.Q = obj;
                pb0.R = null;
                pb0.U = 3;
                f = s32.f(pb0);
                if (f != enumC7579tT) {
                }
            }
        }
        pb0 = new PB0(this, cs);
        Object obj22 = pb0.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = pb0.U;
        if (i != 0) {
        }
        CharSequence charSequence32 = (CharSequence) obj22;
        if (charSequence32 == null) {
        }
        if (zb0.a.s().d(R.id.paste)) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0098 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(CS cs) {
        QB0 qb0;
        int i;
        AccessibilityNodeInfo k;
        ZB0 zb0;
        AccessibilityNodeInfo accessibilityNodeInfo;
        ZB0 zb02;
        if (cs instanceof QB0) {
            qb0 = (QB0) cs;
            int i2 = qb0.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                qb0.U = i2 - Integer.MIN_VALUE;
                Object obj = qb0.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = qb0.U;
                if (i != 0) {
                    LX2.c(obj);
                    k = k();
                    if (k == null) {
                        qb0.U = 1;
                        obj = d(qb0);
                        return obj == enumC7579tT ? enumC7579tT : obj;
                    }
                    if (x(k).length() == 0) {
                        return new JB0(AbstractC1815Rl1.g("clear (", p(k, -1, 0), " pehle se khaali tha)"), null, true);
                    }
                    qb0.Q = this;
                    qb0.R = k;
                    qb0.U = 2;
                    if (this.a.R(k, "", qb0) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    zb0 = this;
                    qb0.Q = zb0;
                    qb0.R = k;
                    qb0.U = 3;
                    if (AbstractC4040fJ2.d(150L, qb0) != enumC7579tT) {
                    }
                } else {
                    if (i == 1) {
                        LX2.c(obj);
                    }
                    if (i == 2) {
                        AccessibilityNodeInfo accessibilityNodeInfo2 = qb0.R;
                        zb0 = qb0.Q;
                        LX2.c(obj);
                        k = accessibilityNodeInfo2;
                        qb0.Q = zb0;
                        qb0.R = k;
                        qb0.U = 3;
                        if (AbstractC4040fJ2.d(150L, qb0) != enumC7579tT) {
                            return enumC7579tT;
                        }
                        accessibilityNodeInfo = k;
                        zb02 = zb0;
                    } else {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        accessibilityNodeInfo = qb0.R;
                        zb02 = qb0.Q;
                        LX2.c(obj);
                    }
                }
                zb02.getClass();
                return x(accessibilityNodeInfo).length() != 0 ? new JB0(AbstractC1815Rl1.g("clear (", p(accessibilityNodeInfo, -1, 0), ")"), null, true) : new JB0(AbstractC5894mj.j(p(accessibilityNodeInfo, -1, 0), " khaali nahi hua"), "error", false);
            }
        }
        qb0 = new QB0(this, cs);
        Object obj2 = qb0.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = qb0.U;
        if (i != 0) {
        }
        zb02.getClass();
        if (x(accessibilityNodeInfo).length() != 0) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:1|(2:3|(11:5|6|(1:(1:(3:10|11|(2:13|14)(3:16|17|18))(2:19|20))(1:21))(2:46|(3:(1:49)(1:52)|50|51)(2:53|(2:55|56)(2:57|(1:59)(1:60))))|22|(1:45)(1:27)|28|29|30|(1:32)|33|(2:35|36)(3:(2:38|(1:40)(3:41|11|(0)(0)))|17|18)))|61|6|(0)(0)|22|(0)|45|28|29|30|(0)|33|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00d2, code lost:
    
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00d3, code lost:
    
        r9 = new defpackage.RK1(r9);
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(int i, CS cs, String str) {
        RB0 rb0;
        int i2;
        AccessibilityNodeInfo k;
        ZB0 zb0;
        String str2;
        String str3;
        int min;
        int length;
        Object rk1;
        AccessibilityNodeInfo accessibilityNodeInfo;
        int i3;
        String str4;
        ZB0 zb02;
        if (cs instanceof RB0) {
            rb0 = (RB0) cs;
            int i4 = rb0.X;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                rb0.X = i4 - Integer.MIN_VALUE;
                Object obj = rb0.V;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = rb0.X;
                if (i2 != 0) {
                    LX2.c(obj);
                    k = k();
                    if (k == null) {
                        return e(i == 65536 ? R.id.cut : R.id.copy, str);
                    }
                    String x = x(k);
                    if (x.length() == 0) {
                        return new JB0(AbstractC1815Rl1.g("field khaali hai, ", str, " karne ko kuch nahi"), "nothing_to_do", false);
                    }
                    rb0.Q = this;
                    rb0.R = str;
                    rb0.S = k;
                    rb0.T = x;
                    rb0.U = i;
                    rb0.X = 1;
                    if (l(k, rb0) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    zb0 = this;
                    str2 = str;
                    str3 = x;
                } else {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        i3 = rb0.U;
                        str3 = rb0.T;
                        accessibilityNodeInfo = rb0.S;
                        str4 = rb0.R;
                        zb02 = rb0.Q;
                        LX2.c(obj);
                        zb02.getClass();
                        if (x(accessibilityNodeInfo).length() < str3.length()) {
                            return new JB0("cut nahi hua — text field me waise hi hai", "error", false);
                        }
                        zb0 = zb02;
                        k = accessibilityNodeInfo;
                        str2 = str4;
                        length = i3;
                        return new JB0(str2 + " (" + q(zb0, k) + ", " + length + " characters)", null, true);
                    }
                    i = rb0.U;
                    str3 = rb0.T;
                    AccessibilityNodeInfo accessibilityNodeInfo2 = rb0.S;
                    str2 = rb0.R;
                    zb0 = rb0.Q;
                    LX2.c(obj);
                    k = accessibilityNodeInfo2;
                }
                min = Math.min(k.getTextSelectionStart(), k.getTextSelectionEnd());
                int max = Math.max(k.getTextSelectionStart(), k.getTextSelectionEnd());
                if (min >= 0 || max <= min || max > str3.length()) {
                    int length2 = str3.length();
                    zb0.getClass();
                    w(k, 0, length2);
                    length = str3.length();
                } else {
                    length = max - min;
                }
                rk1 = Boolean.valueOf(k.performAction(i));
                Object obj2 = Boolean.FALSE;
                if (rk1 instanceof RK1) {
                    rk1 = obj2;
                }
                if (((Boolean) rk1).booleanValue()) {
                    return new JB0(AbstractC2628Zg2.l(q(zb0, k), " ne ", str2, " nahi hone diya (password field me copy band hota hai)"), "blocked_by_os", false);
                }
                if (i == 65536) {
                    rb0.Q = zb0;
                    rb0.R = str2;
                    rb0.S = k;
                    rb0.T = str3;
                    rb0.U = length;
                    rb0.X = 2;
                    if (AbstractC4040fJ2.d(150L, rb0) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    accessibilityNodeInfo = k;
                    i3 = length;
                    str4 = str2;
                    zb02 = zb0;
                    zb02.getClass();
                    if (x(accessibilityNodeInfo).length() < str3.length()) {
                    }
                }
                return new JB0(str2 + " (" + q(zb0, k) + ", " + length + " characters)", null, true);
            }
        }
        rb0 = new RB0(this, cs);
        Object obj3 = rb0.V;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = rb0.X;
        if (i2 != 0) {
        }
        min = Math.min(k.getTextSelectionStart(), k.getTextSelectionEnd());
        int max2 = Math.max(k.getTextSelectionStart(), k.getTextSelectionEnd());
        if (min >= 0) {
        }
        int length22 = str3.length();
        zb0.getClass();
        w(k, 0, length22);
        length = str3.length();
        rk1 = Boolean.valueOf(k.performAction(i));
        Object obj22 = Boolean.FALSE;
        if (rk1 instanceof RK1) {
        }
        if (((Boolean) rk1).booleanValue()) {
        }
    }

    public final AccessibilityNodeInfo k() {
        AccessibilityNodeInfo m = m();
        if (m != null) {
            return m;
        }
        C0619Fy0 c0619Fy0 = C0619Fy0.R;
        MayaAccessibilityService mayaAccessibilityService = this.a;
        ArrayList i = mayaAccessibilityService.i(c0619Fy0);
        ArrayList arrayList = new ArrayList();
        Iterator it = i.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (mayaAccessibilityService.y((AccessibilityNodeInfo) next)) {
                arrayList.add(next);
            }
        }
        return (AccessibilityNodeInfo) SK.i0(arrayList);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:1|(2:3|(9:5|6|(1:(1:(1:(3:11|12|13)(2:15|16))(3:17|18|(2:20|21)(5:22|23|24|25|(1:27)(3:28|12|13))))(1:31))(2:39|(2:41|42)(3:43|(4:46|47|48|(1:50))|45))|32|33|34|(1:36)|18|(0)(0)))|53|6|(0)(0)|32|33|34|(0)|18|(0)(0)) */
    /* JADX WARN: Removed duplicated region for block: B:20:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0086 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(AccessibilityNodeInfo accessibilityNodeInfo, CS cs) {
        SB0 sb0;
        EnumC7579tT enumC7579tT;
        int i;
        ZB0 zb0;
        ZB0 zb02;
        if (cs instanceof SB0) {
            sb0 = (SB0) cs;
            int i2 = sb0.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                sb0.U = i2 - Integer.MIN_VALUE;
                Object obj = sb0.S;
                enumC7579tT = EnumC7579tT.N;
                i = sb0.U;
                if (i != 0) {
                    LX2.c(obj);
                    if (n(accessibilityNodeInfo)) {
                        return Boolean.TRUE;
                    }
                    if (!this.a.y(accessibilityNodeInfo)) {
                        try {
                            accessibilityNodeInfo.performAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN.getId());
                        } catch (Throwable unused) {
                        }
                        sb0.Q = this;
                        sb0.R = accessibilityNodeInfo;
                        sb0.U = 1;
                        if (AbstractC4040fJ2.d(150L, sb0) == enumC7579tT) {
                            return enumC7579tT;
                        }
                    }
                    zb0 = this;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            accessibilityNodeInfo = sb0.R;
                            zb02 = sb0.Q;
                            LX2.c(obj);
                            return Boolean.valueOf(zb02.n(accessibilityNodeInfo));
                        }
                        accessibilityNodeInfo = sb0.R;
                        zb0 = sb0.Q;
                        LX2.c(obj);
                        if (zb0.n(accessibilityNodeInfo)) {
                            return Boolean.TRUE;
                        }
                        try {
                            accessibilityNodeInfo.performAction(16);
                        } catch (Throwable unused2) {
                        }
                        sb0.Q = zb0;
                        sb0.R = accessibilityNodeInfo;
                        sb0.U = 3;
                        if (AbstractC4040fJ2.d(150L, sb0) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        zb02 = zb0;
                        return Boolean.valueOf(zb02.n(accessibilityNodeInfo));
                    }
                    accessibilityNodeInfo = sb0.R;
                    zb0 = sb0.Q;
                    LX2.c(obj);
                }
                accessibilityNodeInfo.performAction(1);
                sb0.Q = zb0;
                sb0.R = accessibilityNodeInfo;
                sb0.U = 2;
                if (AbstractC4040fJ2.d(150L, sb0) == enumC7579tT) {
                    return enumC7579tT;
                }
                if (zb0.n(accessibilityNodeInfo)) {
                }
            }
        }
        sb0 = new SB0(this, cs);
        Object obj2 = sb0.S;
        enumC7579tT = EnumC7579tT.N;
        i = sb0.U;
        if (i != 0) {
        }
        accessibilityNodeInfo.performAction(1);
        sb0.Q = zb0;
        sb0.R = accessibilityNodeInfo;
        sb0.U = 2;
        if (AbstractC4040fJ2.d(150L, sb0) == enumC7579tT) {
        }
        if (zb0.n(accessibilityNodeInfo)) {
        }
    }

    public final AccessibilityNodeInfo m() {
        Object rk1;
        try {
            AccessibilityNodeInfo rootInActiveWindow = this.a.getRootInActiveWindow();
            rk1 = rootInActiveWindow != null ? rootInActiveWindow.findFocus(1) : null;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) rk1;
        if (accessibilityNodeInfo == null || !accessibilityNodeInfo.isEditable()) {
            return null;
        }
        return accessibilityNodeInfo;
    }

    public final boolean n(AccessibilityNodeInfo accessibilityNodeInfo) {
        Object rk1;
        try {
            accessibilityNodeInfo.refresh();
            rk1 = Boolean.valueOf(accessibilityNodeInfo.isFocused());
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Object obj = Boolean.FALSE;
        if (rk1 instanceof RK1) {
            rk1 = obj;
        }
        return ((Boolean) rk1).booleanValue() || TX2.b(m(), accessibilityNodeInfo);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object o(int i, int i2, CS cs) {
        TB0 tb0;
        int i3;
        int i4;
        String p;
        String str;
        if (cs instanceof TB0) {
            tb0 = (TB0) cs;
            int i5 = tb0.U;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                tb0.U = i5 - Integer.MIN_VALUE;
                Object obj = tb0.S;
                Object obj2 = EnumC7579tT.N;
                i3 = tb0.U;
                if (i3 != 0) {
                    LX2.c(obj);
                    ArrayList i6 = this.a.i(C0619Fy0.S);
                    ArrayList arrayList = new ArrayList();
                    Iterator it = i6.iterator();
                    while (it.hasNext()) {
                        AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) it.next();
                        C1937Sq e = MayaAccessibilityService.e(accessibilityNodeInfo);
                        C1727Qp1 c1727Qp1 = e != null ? new C1727Qp1(accessibilityNodeInfo, e) : null;
                        if (c1727Qp1 != null) {
                            arrayList.add(c1727Qp1);
                        }
                    }
                    List k0 = SK.k0(arrayList, AbstractC6467p03.a(C0619Fy0.T, C0619Fy0.U));
                    ArrayList arrayList2 = new ArrayList(UK.t(k0, 10));
                    Iterator it2 = k0.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add((AccessibilityNodeInfo) ((C1727Qp1) it2.next()).N);
                    }
                    if (arrayList2.isEmpty()) {
                        return new JB0("screen pe koi text field nahi hai", "not_found", false);
                    }
                    AccessibilityNodeInfo m = m();
                    int i7 = -1;
                    if (m != null) {
                        Iterator it3 = arrayList2.iterator();
                        i4 = 0;
                        while (it3.hasNext()) {
                            if (TX2.b((AccessibilityNodeInfo) it3.next(), m)) {
                                break;
                            }
                            i4++;
                        }
                    }
                    i4 = -1;
                    if (i4 >= 0) {
                        i7 = i4;
                    } else if (i <= 0) {
                        i7 = arrayList2.size();
                    }
                    int i8 = (i2 * i) + i7;
                    if (i8 < 0 || i8 >= arrayList2.size()) {
                        return new JB0(i > 0 ? "aage koi text field nahi (ye aakhri field hai)" : "peeche koi text field nahi (ye pehla field hai)", "nothing_to_do", false);
                    }
                    AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) arrayList2.get(i8);
                    p = p(accessibilityNodeInfo2, i8, arrayList2.size());
                    str = i > 0 ? "tab" : "shift+tab";
                    tb0.Q = p;
                    tb0.R = str;
                    tb0.U = 1;
                    obj = l(accessibilityNodeInfo2, tb0);
                    if (obj == obj2) {
                        return obj2;
                    }
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = tb0.R;
                    p = tb0.Q;
                    LX2.c(obj);
                }
                return !((Boolean) obj).booleanValue() ? new JB0(AbstractC3830eU.j(str, " -> ", p), null, true) : new JB0(AbstractC5894mj.j(p, " pe focus nahi gaya — us field pe seedha tap karo"), "error", false);
            }
        }
        tb0 = new TB0(this, cs);
        Object obj3 = tb0.S;
        Object obj22 = EnumC7579tT.N;
        i3 = tb0.U;
        if (i3 != 0) {
        }
        if (!((Boolean) obj3).booleanValue()) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0060 -> B:10:0x0035). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object s(int i, CS cs, boolean z) {
        UB0 ub0;
        int i2;
        ZB0 zb0;
        int i3;
        UB0 ub02;
        int i4;
        int i5;
        if (cs instanceof UB0) {
            ub0 = (UB0) cs;
            int i6 = ub0.X;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                ub0.X = i6 - Integer.MIN_VALUE;
                Object obj = ub0.V;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = ub0.X;
                if (i2 == 0) {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i4 = ub0.U;
                    int i7 = ub0.T;
                    int i8 = ub0.S;
                    boolean z2 = ub0.R;
                    zb0 = ub0.Q;
                    LX2.c(obj);
                    UB0 ub03 = ub0;
                    i5 = i7;
                    z = z2;
                    UB0 ub04 = ub03;
                    if (((C5331kT0) obj).a == 1) {
                        i5++;
                        i4++;
                        i3 = i8;
                        ub02 = ub04;
                        if (i4 < i3) {
                            MayaAccessibilityService mayaAccessibilityService = zb0.a;
                            ub02.Q = zb0;
                            ub02.R = z;
                            ub02.S = i3;
                            ub02.T = i5;
                            ub02.U = i4;
                            ub02.X = 1;
                            MayaAccessibilityService mayaAccessibilityService2 = MayaAccessibilityService.U;
                            Object O = mayaAccessibilityService.O(z, false, null, ub02);
                            if (O == enumC7579tT) {
                                return enumC7579tT;
                            }
                            ub03 = ub02;
                            i8 = i3;
                            obj = O;
                            UB0 ub042 = ub03;
                            if (((C5331kT0) obj).a == 1) {
                            }
                        }
                    }
                    String str = !z ? "page down" : "page up";
                    if (i5 <= 0) {
                        return new JB0(AbstractC4244g8.k(str, i5, " x"), null, true);
                    }
                    return new JB0(AbstractC2628Zg2.l(str, " nahi hua — list pehle se ", z ? "end" : "upar", " pe hai"), "nothing_to_do", false);
                }
                LX2.c(obj);
                zb0 = this;
                i3 = i;
                ub02 = ub0;
                i4 = 0;
                i5 = 0;
                if (i4 < i3) {
                }
                if (!z) {
                }
                if (i5 <= 0) {
                }
            }
        }
        ub0 = new UB0(this, cs);
        Object obj2 = ub0.V;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = ub0.X;
        if (i2 == 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0122 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object t(CS cs) {
        VB0 vb0;
        int i;
        AccessibilityNodeInfo k;
        Object rk1;
        Object rk12;
        String x;
        ZB0 zb0;
        CharSequence text;
        Object rk13;
        AccessibilityNodeInfo accessibilityNodeInfo;
        boolean z;
        ZB0 zb02;
        if (cs instanceof VB0) {
            vb0 = (VB0) cs;
            int i2 = vb0.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                vb0.W = i2 - Integer.MIN_VALUE;
                Object obj = vb0.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = vb0.W;
                if (i != 0) {
                    LX2.c(obj);
                    k = k();
                    if (k == null) {
                        vb0.W = 1;
                        obj = h(vb0);
                        return obj == enumC7579tT ? enumC7579tT : obj;
                    }
                    List list = C7124re0.a;
                    try {
                        CharSequence hintText = k.getHintText();
                        rk1 = hintText != null ? hintText.toString() : null;
                    } catch (Throwable th) {
                        rk1 = new RK1(th);
                    }
                    if (rk1 instanceof RK1) {
                        rk1 = null;
                    }
                    String str = (String) rk1;
                    try {
                        AccessibilityNodeInfo labeledBy = k.getLabeledBy();
                        rk12 = (labeledBy == null || (text = labeledBy.getText()) == null) ? null : text.toString();
                    } catch (Throwable th2) {
                        rk12 = new RK1(th2);
                    }
                    if (rk12 instanceof RK1) {
                        rk12 = null;
                    }
                    String str2 = (String) rk12;
                    String viewIdResourceName = k.getViewIdResourceName();
                    String j0 = viewIdResourceName != null ? AbstractC1564Pa2.j0(viewIdResourceName, '/', viewIdResourceName) : null;
                    CharSequence contentDescription = k.getContentDescription();
                    EnumC6875qe0 c = C7124re0.c(str, str2, j0, contentDescription != null ? contentDescription.toString() : null);
                    if (c != null) {
                        return new JB0(AbstractC6454oy.g(new StringBuilder("ye "), c.N, " wala field hai — isme main nahi daalti, user khud bhare"), "blocked_by_policy", false);
                    }
                    x = x(k);
                    vb0.Q = this;
                    vb0.R = k;
                    vb0.S = x;
                    vb0.W = 2;
                    if (l(k, vb0) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    zb0 = this;
                    rk13 = Boolean.valueOf(k.performAction(32768));
                    Object obj2 = Boolean.FALSE;
                    if (rk13 instanceof RK1) {
                    }
                    boolean booleanValue = ((Boolean) rk13).booleanValue();
                    vb0.Q = zb0;
                    vb0.R = k;
                    vb0.S = x;
                    vb0.T = booleanValue;
                    vb0.W = 3;
                    if (AbstractC4040fJ2.d(150L, vb0) != enumC7579tT) {
                    }
                } else {
                    if (i == 1) {
                        LX2.c(obj);
                    }
                    if (i == 2) {
                        x = vb0.S;
                        AccessibilityNodeInfo accessibilityNodeInfo2 = vb0.R;
                        zb0 = vb0.Q;
                        LX2.c(obj);
                        k = accessibilityNodeInfo2;
                        try {
                            rk13 = Boolean.valueOf(k.performAction(32768));
                        } catch (Throwable th3) {
                            rk13 = new RK1(th3);
                        }
                        Object obj22 = Boolean.FALSE;
                        if (rk13 instanceof RK1) {
                            rk13 = obj22;
                        }
                        boolean booleanValue2 = ((Boolean) rk13).booleanValue();
                        vb0.Q = zb0;
                        vb0.R = k;
                        vb0.S = x;
                        vb0.T = booleanValue2;
                        vb0.W = 3;
                        if (AbstractC4040fJ2.d(150L, vb0) != enumC7579tT) {
                            return enumC7579tT;
                        }
                        accessibilityNodeInfo = k;
                        z = booleanValue2;
                        zb02 = zb0;
                    } else {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        z = vb0.T;
                        x = vb0.S;
                        accessibilityNodeInfo = vb0.R;
                        zb02 = vb0.Q;
                        LX2.c(obj);
                    }
                }
                if (z) {
                    zb02.getClass();
                    if (!x(accessibilityNodeInfo).equals(x)) {
                        return new JB0(AbstractC1815Rl1.g("paste (", p(accessibilityNodeInfo, -1, 0), ")"), null, true);
                    }
                }
                return new JB0("paste nahi hua — clipboard khaali ho sakta hai (write_clipboard se pehle text daalo)", "nothing_to_do", false);
            }
        }
        vb0 = new VB0(this, cs);
        Object obj3 = vb0.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = vb0.W;
        if (i != 0) {
        }
        if (z) {
        }
        return new JB0("paste nahi hua — clipboard khaali ho sakta hai (write_clipboard se pehle text daalo)", "nothing_to_do", false);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0071 -> B:11:0x0086). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0083 -> B:11:0x0086). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(int i, InterfaceC0543Ff0 interfaceC0543Ff0, CS cs) {
        XB0 xb0;
        int i2;
        JB0 jb0;
        int i3;
        int i4;
        int i5;
        InterfaceC0543Ff0 interfaceC0543Ff02;
        JB0 jb02;
        if (cs instanceof XB0) {
            xb0 = (XB0) cs;
            int i6 = xb0.W;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                xb0.W = i6 - Integer.MIN_VALUE;
                Object obj = xb0.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = xb0.W;
                if (i2 != 0) {
                    LX2.c(obj);
                    i3 = 0;
                    jb0 = new JB0("", null, false);
                    if (i3 < i) {
                    }
                } else if (i2 == 1) {
                    i5 = xb0.R;
                    i4 = xb0.Q;
                    InterfaceC0543Ff0 interfaceC0543Ff03 = xb0.S;
                    LX2.c(obj);
                    interfaceC0543Ff02 = interfaceC0543Ff03;
                    jb02 = (JB0) obj;
                    if (!jb02.a) {
                    }
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i5 = xb0.R;
                    i4 = xb0.Q;
                    jb02 = xb0.T;
                    interfaceC0543Ff02 = xb0.S;
                    LX2.c(obj);
                    jb0 = jb02;
                    i3 = i5 + 1;
                    i = i4;
                    interfaceC0543Ff0 = interfaceC0543Ff02;
                    if (i3 < i) {
                        xb0.S = interfaceC0543Ff0;
                        xb0.T = null;
                        xb0.Q = i;
                        xb0.R = i3;
                        xb0.W = 1;
                        obj = interfaceC0543Ff0.l(xb0);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        interfaceC0543Ff02 = interfaceC0543Ff0;
                        i4 = i;
                        i5 = i3;
                        jb02 = (JB0) obj;
                        if (!jb02.a) {
                            return jb02;
                        }
                        if (i5 < i4 - 1) {
                            xb0.S = interfaceC0543Ff02;
                            xb0.T = jb02;
                            xb0.Q = i4;
                            xb0.R = i5;
                            xb0.W = 2;
                            if (AbstractC4040fJ2.d(80L, xb0) == enumC7579tT) {
                                return enumC7579tT;
                            }
                        }
                        jb0 = jb02;
                        i3 = i5 + 1;
                        i = i4;
                        interfaceC0543Ff0 = interfaceC0543Ff02;
                        if (i3 < i) {
                            if (i <= 1) {
                                return jb0;
                            }
                            return new JB0(AbstractC4244g8.k(jb0.b, i, " x"), jb0.c, jb0.a);
                        }
                    }
                }
            }
        }
        xb0 = new XB0(this, cs);
        Object obj2 = xb0.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = xb0.W;
        if (i2 != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object v(CS cs) {
        YB0 yb0;
        int i;
        AccessibilityNodeInfo k;
        ZB0 zb0;
        int i2;
        if (cs instanceof YB0) {
            yb0 = (YB0) cs;
            int i3 = yb0.V;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                yb0.V = i3 - Integer.MIN_VALUE;
                Object obj = yb0.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = yb0.V;
                if (i != 0) {
                    LX2.c(obj);
                    k = k();
                    if (k == null) {
                        return e(R.id.selectAll, "select all");
                    }
                    int length = x(k).length();
                    if (length == 0) {
                        return new JB0("field khaali hai, select karne ko kuch nahi", "nothing_to_do", false);
                    }
                    yb0.Q = this;
                    yb0.R = k;
                    yb0.S = length;
                    yb0.V = 1;
                    if (l(k, yb0) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    zb0 = this;
                    i2 = length;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i2 = yb0.S;
                    k = yb0.R;
                    zb0 = yb0.Q;
                    LX2.c(obj);
                }
                zb0.getClass();
                return !w(k, 0, i2) ? new JB0(AbstractC8195vw.j("select all (", p(k, -1, 0), ", ", i2, " characters)"), null, true) : new JB0(AbstractC5894mj.j(p(k, -1, 0), " me select nahi hua"), "error", false);
            }
        }
        yb0 = new YB0(this, cs);
        Object obj2 = yb0.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = yb0.V;
        if (i != 0) {
        }
        zb0.getClass();
        if (!w(k, 0, i2)) {
        }
    }
}
