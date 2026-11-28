package defpackage;

import android.R;
import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.InputMethod;
import android.os.Build;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import java.io.Serializable;

/* renamed from: hw0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4696hw0 {
    public final AccessibilityService a;

    public C4696hw0(AccessibilityService accessibilityService) {
        this.a = accessibilityService;
    }

    public final boolean a() {
        InterfaceC3192bw0 h = h();
        if (h instanceof C2686Zv0) {
            return true;
        }
        if (h instanceof C2941aw0) {
            return ((C2941aw0) h).a == 3;
        }
        throw new RuntimeException();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:1|(2:3|(9:5|6|(1:(1:(1:(5:11|12|(1:14)|15|16)(2:18|19))(7:20|21|(1:23)|12|(0)|15|16))(1:24))(2:37|(2:39|40)(2:41|(2:49|50)(2:45|(1:47)(1:48))))|25|(1:27)(1:36)|28|29|30|(1:32)(7:33|21|(0)|12|(0)|15|16)))|51|6|(0)(0)|25|(0)(0)|28|29|30|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x006f, code lost:
    
        r2 = r11.getCurrentInputConnection();
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00b5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable b(int i, CS cs) {
        C3442cw0 c3442cw0;
        EnumC7579tT enumC7579tT;
        int i2;
        InputMethod.AccessibilityInputConnection currentInputConnection;
        InputMethod.AccessibilityInputConnection accessibilityInputConnection;
        C4696hw0 c4696hw0;
        Integer num;
        if (cs instanceof C3442cw0) {
            c3442cw0 = (C3442cw0) cs;
            int i3 = c3442cw0.V;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c3442cw0.V = i3 - Integer.MIN_VALUE;
                Object obj = c3442cw0.T;
                enumC7579tT = EnumC7579tT.N;
                i2 = c3442cw0.V;
                if (i2 != 0) {
                    LX2.c(obj);
                    if (Build.VERSION.SDK_INT < 33) {
                        return new C1727Qp1(null, null);
                    }
                    InputMethod g = g();
                    if (g == null || currentInputConnection == null) {
                        return new C1727Qp1(null, null);
                    }
                    c3442cw0.Q = this;
                    c3442cw0.R = currentInputConnection;
                    c3442cw0.S = i;
                    c3442cw0.V = 1;
                    obj = f(c3442cw0);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    accessibilityInputConnection = currentInputConnection;
                    c4696hw0 = this;
                } else {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            num = (Integer) c3442cw0.Q;
                            LX2.c(obj);
                            CharSequence charSequence = (CharSequence) obj;
                            return new C1727Qp1(num, charSequence != null ? new Integer(charSequence.length()) : null);
                        }
                        num = (Integer) c3442cw0.R;
                        c4696hw0 = (C4696hw0) c3442cw0.Q;
                        LX2.c(obj);
                        c3442cw0.Q = num;
                        c3442cw0.R = null;
                        c3442cw0.V = 3;
                        obj = c4696hw0.f(c3442cw0);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        CharSequence charSequence2 = (CharSequence) obj;
                        return new C1727Qp1(num, charSequence2 != null ? new Integer(charSequence2.length()) : null);
                    }
                    i = c3442cw0.S;
                    InputMethod.AccessibilityInputConnection d = U0.d(c3442cw0.R);
                    C4696hw0 c4696hw02 = (C4696hw0) c3442cw0.Q;
                    LX2.c(obj);
                    accessibilityInputConnection = d;
                    c4696hw0 = c4696hw02;
                }
                CharSequence charSequence3 = (CharSequence) obj;
                Integer num2 = charSequence3 == null ? new Integer(charSequence3.length()) : null;
                accessibilityInputConnection.deleteSurroundingText(i, 0);
                c3442cw0.Q = c4696hw0;
                c3442cw0.R = num2;
                c3442cw0.V = 2;
                if (AbstractC4040fJ2.d(200L, c3442cw0) != enumC7579tT) {
                    return enumC7579tT;
                }
                num = num2;
                c3442cw0.Q = num;
                c3442cw0.R = null;
                c3442cw0.V = 3;
                obj = c4696hw0.f(c3442cw0);
                if (obj == enumC7579tT) {
                }
                CharSequence charSequence22 = (CharSequence) obj;
                return new C1727Qp1(num, charSequence22 != null ? new Integer(charSequence22.length()) : null);
            }
        }
        c3442cw0 = new C3442cw0(this, cs);
        Object obj2 = c3442cw0.T;
        enumC7579tT = EnumC7579tT.N;
        i2 = c3442cw0.V;
        if (i2 != 0) {
        }
        CharSequence charSequence32 = (CharSequence) obj2;
        if (charSequence32 == null) {
        }
        accessibilityInputConnection.deleteSurroundingText(i, 0);
        c3442cw0.Q = c4696hw0;
        c3442cw0.R = num2;
        c3442cw0.V = 2;
        if (AbstractC4040fJ2.d(200L, c3442cw0) != enumC7579tT) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x004b, code lost:
    
        r9 = r9.getCurrentInputConnection();
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0075 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0070 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(CS cs) {
        C3692dw0 c3692dw0;
        Object obj;
        EnumC7579tT enumC7579tT;
        int i;
        InputMethod.AccessibilityInputConnection currentInputConnection;
        C4696hw0 c4696hw0;
        CharSequence charSequence;
        if (cs instanceof C3692dw0) {
            c3692dw0 = (C3692dw0) cs;
            int i2 = c3692dw0.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c3692dw0.T = i2 - Integer.MIN_VALUE;
                obj = c3692dw0.R;
                enumC7579tT = EnumC7579tT.N;
                i = c3692dw0.T;
                if (i != 0) {
                    LX2.c(obj);
                    if (Build.VERSION.SDK_INT < 33) {
                        return Boolean.FALSE;
                    }
                    InputMethod g = g();
                    if (g == null || currentInputConnection == null) {
                        return Boolean.FALSE;
                    }
                    try {
                        currentInputConnection.performContextMenuAction(R.id.selectAll);
                    } catch (Throwable unused) {
                    }
                    try {
                        currentInputConnection.commitText("", 1, null);
                    } catch (Throwable unused2) {
                    }
                    c3692dw0.Q = this;
                    c3692dw0.T = 1;
                    if (AbstractC4040fJ2.d(200L, c3692dw0) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c4696hw0 = this;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        LX2.c(obj);
                        charSequence = (CharSequence) obj;
                        if (charSequence == null) {
                            return null;
                        }
                        return Boolean.valueOf(charSequence.length() == 0);
                    }
                    c4696hw0 = c3692dw0.Q;
                    LX2.c(obj);
                }
                c3692dw0.Q = null;
                c3692dw0.T = 2;
                obj = c4696hw0.f(c3692dw0);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
                charSequence = (CharSequence) obj;
                if (charSequence == null) {
                }
            }
        }
        c3692dw0 = new C3692dw0(this, cs);
        obj = c3692dw0.R;
        enumC7579tT = EnumC7579tT.N;
        i = c3692dw0.T;
        if (i != 0) {
        }
        c3692dw0.Q = null;
        c3692dw0.T = 2;
        obj = c4696hw0.f(c3692dw0);
        if (obj == enumC7579tT) {
        }
        charSequence = (CharSequence) obj;
        if (charSequence == null) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x000e, code lost:
    
        r0 = r0.getCurrentInputConnection();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(int i) {
        InputMethod.AccessibilityInputConnection currentInputConnection;
        Object rk1;
        if (Build.VERSION.SDK_INT < 33 || (r0 = g()) == null || currentInputConnection == null) {
            return false;
        }
        try {
            currentInputConnection.performContextMenuAction(i);
            rk1 = C0589Fq2.a;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        return !(rk1 instanceof RK1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x0083, code lost:
    
        r4 = r0.getCurrentInputConnection();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0146 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00ed -> B:14:0x0126). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x0111 -> B:11:0x0115). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(Integer num, CS cs) {
        C3943ew0 c3943ew0;
        C4696hw0 c4696hw0;
        int i;
        InputMethod g;
        InputMethod.AccessibilityInputConnection currentInputConnection;
        EditorInfo currentInputEditorInfo;
        int i2;
        C4696hw0 c4696hw02;
        int i3;
        InputMethod inputMethod;
        EditorInfo editorInfo;
        UG1 ug1;
        int i4;
        int i5;
        C4696hw0 c4696hw03;
        boolean currentInputStarted;
        int i6;
        C3841eW2 c3841eW2;
        EditorInfo currentInputEditorInfo2;
        UG1 ug12;
        if (cs instanceof C3943ew0) {
            c3943ew0 = (C3943ew0) cs;
            int i7 = c3943ew0.b0;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                c3943ew0.b0 = i7 - Integer.MIN_VALUE;
                c4696hw0 = this;
                Object obj = c3943ew0.Z;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c3943ew0.b0;
                if (i != 0) {
                    LX2.c(obj);
                    if (Build.VERSION.SDK_INT < 33 || (g = g()) == null || currentInputConnection == null) {
                        return null;
                    }
                    currentInputEditorInfo = g.getCurrentInputEditorInfo();
                    try {
                        if (num != null) {
                            currentInputConnection.performEditorAction(num.intValue());
                        } else {
                            KeyEvent keyEvent = new KeyEvent(0, 66);
                            KeyEvent keyEvent2 = new KeyEvent(1, 66);
                            currentInputConnection.sendKeyEvent(keyEvent);
                            currentInputConnection.sendKeyEvent(keyEvent2);
                        }
                    } catch (Throwable unused) {
                    }
                    i2 = 10;
                    c4696hw02 = c4696hw0;
                    i3 = 0;
                    ug12 = new Object();
                    if (i3 < i2) {
                    }
                } else if (i == 1) {
                    int i8 = c3943ew0.X;
                    int i9 = c3943ew0.W;
                    UG1 ug13 = c3943ew0.T;
                    EditorInfo editorInfo2 = c3943ew0.S;
                    InputMethod f = U0.f(c3943ew0.R);
                    C4696hw0 c4696hw04 = c3943ew0.Q;
                    LX2.c(obj);
                    editorInfo = editorInfo2;
                    inputMethod = f;
                    i4 = i9;
                    ug1 = ug13;
                    c4696hw03 = c4696hw04;
                    i5 = i8;
                    currentInputStarted = inputMethod.getCurrentInputStarted();
                    if (currentInputStarted) {
                    }
                    i6 = 1;
                    c3841eW2 = C3841eW2.P;
                    if (i6 != 0) {
                    }
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i6 = c3943ew0.Y;
                    i5 = c3943ew0.X;
                    i4 = c3943ew0.W;
                    ug1 = c3943ew0.V;
                    c3841eW2 = c3943ew0.U;
                    UG1 ug14 = c3943ew0.T;
                    EditorInfo editorInfo3 = c3943ew0.S;
                    InputMethod f2 = U0.f(c3943ew0.R);
                    c4696hw03 = c3943ew0.Q;
                    LX2.c(obj);
                    InputMethod inputMethod2 = f2;
                    EditorInfo editorInfo4 = editorInfo3;
                    UG1 ug15 = ug14;
                    Object f3 = obj;
                    i6 = i6 == 0 ? 1 : 0;
                    C3841eW2 c3841eW22 = c3841eW2;
                    C4696hw0 c4696hw05 = c4696hw03;
                    currentInputEditorInfo = editorInfo4;
                    inputMethod = inputMethod2;
                    CharSequence charSequence = (CharSequence) f3;
                    C3841eW2 c3841eW23 = c3841eW22;
                    c3841eW23.getClass();
                    ug1.N = i6 == 0 ? charSequence == null ? null : Boolean.valueOf(AbstractC2396Xa2.p(charSequence)) : Boolean.TRUE;
                    Object obj2 = ug15.N;
                    Boolean bool = Boolean.TRUE;
                    if (TX2.b(obj2, bool)) {
                        return bool;
                    }
                    int i10 = i5 + 1;
                    i2 = i4;
                    c4696hw02 = c4696hw05;
                    g = inputMethod;
                    i3 = i10;
                    ug12 = ug15;
                    if (i3 < i2) {
                        return ug12.N;
                    }
                    c3943ew0.Q = c4696hw02;
                    c3943ew0.R = g;
                    c3943ew0.S = currentInputEditorInfo;
                    c3943ew0.T = ug12;
                    c3943ew0.U = null;
                    c3943ew0.V = null;
                    c3943ew0.W = i2;
                    c3943ew0.X = i3;
                    c3943ew0.b0 = 1;
                    if (AbstractC4040fJ2.d(200L, c3943ew0) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    inputMethod = g;
                    editorInfo = currentInputEditorInfo;
                    c4696hw03 = c4696hw02;
                    ug1 = ug12;
                    int i11 = i3;
                    i4 = i2;
                    i5 = i11;
                    currentInputStarted = inputMethod.getCurrentInputStarted();
                    if (currentInputStarted) {
                        currentInputEditorInfo2 = inputMethod.getCurrentInputEditorInfo();
                        if (currentInputEditorInfo2 == editorInfo) {
                            i6 = 0;
                            c3841eW2 = C3841eW2.P;
                            if (i6 != 0) {
                                charSequence = null;
                                c3841eW23 = c3841eW2;
                                c4696hw05 = c4696hw03;
                                currentInputEditorInfo = editorInfo;
                                ug15 = ug1;
                                c3841eW23.getClass();
                                ug1.N = i6 == 0 ? charSequence == null ? null : Boolean.valueOf(AbstractC2396Xa2.p(charSequence)) : Boolean.TRUE;
                                Object obj22 = ug15.N;
                                Boolean bool2 = Boolean.TRUE;
                                if (TX2.b(obj22, bool2)) {
                                }
                            } else {
                                c3943ew0.Q = c4696hw03;
                                c3943ew0.R = inputMethod;
                                c3943ew0.S = editorInfo;
                                c3943ew0.T = ug1;
                                c3943ew0.U = c3841eW2;
                                c3943ew0.V = ug1;
                                c3943ew0.W = i4;
                                c3943ew0.X = i5;
                                c3943ew0.Y = i6;
                                c3943ew0.b0 = 2;
                                f3 = c4696hw03.f(c3943ew0);
                                if (f3 == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                inputMethod2 = inputMethod;
                                editorInfo4 = editorInfo;
                                ug15 = ug1;
                                if (i6 == 0) {
                                }
                                C3841eW2 c3841eW222 = c3841eW2;
                                C4696hw0 c4696hw052 = c4696hw03;
                                currentInputEditorInfo = editorInfo4;
                                inputMethod = inputMethod2;
                                CharSequence charSequence2 = (CharSequence) f3;
                                C3841eW2 c3841eW232 = c3841eW222;
                                c3841eW232.getClass();
                                ug1.N = i6 == 0 ? charSequence2 == null ? null : Boolean.valueOf(AbstractC2396Xa2.p(charSequence2)) : Boolean.TRUE;
                                Object obj222 = ug15.N;
                                Boolean bool22 = Boolean.TRUE;
                                if (TX2.b(obj222, bool22)) {
                                }
                            }
                        }
                    }
                    i6 = 1;
                    c3841eW2 = C3841eW2.P;
                    if (i6 != 0) {
                    }
                }
            }
        }
        c4696hw0 = this;
        c3943ew0 = new C3943ew0(c4696hw0, cs);
        Object obj3 = c3943ew0.Z;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c3943ew0.b0;
        if (i != 0) {
        }
    }

    public final Object f(DS ds) {
        if (Build.VERSION.SDK_INT < 33) {
            return null;
        }
        return KX2.h(AbstractC7349sY.b, new C4194fw0(this, null), ds);
    }

    public final InputMethod g() {
        Object rk1;
        try {
            rk1 = this.a.getInputMethod();
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        return U0.f(rk1);
    }

    public final InterfaceC3192bw0 h() {
        Object rk1;
        Object rk12;
        Object rk13;
        boolean currentInputStarted;
        if (Build.VERSION.SDK_INT < 33) {
            return new C2941aw0(1);
        }
        InputMethod g = g();
        if (g == null) {
            return new C2941aw0(2);
        }
        try {
            rk1 = g.getCurrentInputEditorInfo();
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        EditorInfo editorInfo = (EditorInfo) rk1;
        try {
            currentInputStarted = g.getCurrentInputStarted();
            rk12 = Boolean.valueOf(currentInputStarted);
        } catch (Throwable th2) {
            rk12 = new RK1(th2);
        }
        Object obj = Boolean.FALSE;
        if (rk12 instanceof RK1) {
            rk12 = obj;
        }
        if (((Boolean) rk12).booleanValue() && editorInfo != null) {
            try {
                rk13 = g.getCurrentInputConnection();
            } catch (Throwable th3) {
                rk13 = new RK1(th3);
            }
            if (rk13 instanceof RK1) {
                rk13 = null;
            }
            if (rk13 != null) {
                int i = editorInfo.inputType;
                int i2 = editorInfo.imeOptions;
                CharSequence charSequence = editorInfo.hintText;
                String obj2 = charSequence != null ? charSequence.toString() : null;
                CharSequence charSequence2 = editorInfo.label;
                return new C2686Zv0(new C2037Tp(i, i2, obj2, charSequence2 != null ? charSequence2.toString() : null, editorInfo.fieldName, editorInfo.packageName));
            }
        }
        return new C2941aw0(3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x0075, code lost:
    
        r0 = r0.getCurrentInputConnection();
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00c7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, UG1] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00c8 -> B:11:0x00d1). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(String str, CS cs) {
        C4445gw0 c4445gw0;
        C4696hw0 c4696hw0;
        int i;
        InputMethod.AccessibilityInputConnection currentInputConnection;
        String str2;
        int i2;
        C4696hw0 c4696hw02;
        int i3;
        C4696hw0 c4696hw03;
        String str3;
        UG1 ug1;
        int i4;
        Object f;
        UG1 ug12;
        EnumC2349Wp enumC2349Wp;
        if (cs instanceof C4445gw0) {
            c4445gw0 = (C4445gw0) cs;
            int i5 = c4445gw0.Z;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c4445gw0.Z = i5 - Integer.MIN_VALUE;
                c4696hw0 = this;
                Object obj = c4445gw0.X;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c4445gw0.Z;
                EnumC2349Wp enumC2349Wp2 = EnumC2349Wp.Q;
                if (i != 0) {
                    LX2.c(obj);
                    if (Build.VERSION.SDK_INT < 33 || (r0 = g()) == null || currentInputConnection == null) {
                        return enumC2349Wp2;
                    }
                    try {
                        currentInputConnection.performContextMenuAction(R.id.selectAll);
                    } catch (Throwable unused) {
                    }
                    str2 = str;
                    try {
                        currentInputConnection.commitText(str2, 1, null);
                    } catch (Throwable unused2) {
                    }
                    ?? obj2 = new Object();
                    obj2.N = enumC2349Wp2;
                    i2 = 4;
                    c4696hw02 = c4696hw0;
                    i3 = 0;
                    ug12 = obj2;
                    if (i3 < i2) {
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        int i6 = c4445gw0.W;
                        int i7 = c4445gw0.V;
                        UG1 ug13 = c4445gw0.U;
                        C3841eW2 c3841eW2 = c4445gw0.T;
                        UG1 ug14 = c4445gw0.S;
                        String str4 = c4445gw0.R;
                        c4696hw03 = c4445gw0.Q;
                        LX2.c(obj);
                        int i8 = i6;
                        str2 = str4;
                        C3841eW2 c3841eW22 = c3841eW2;
                        int i9 = i7;
                        UG1 ug15 = ug13;
                        ug1 = ug14;
                        CharSequence charSequence = (CharSequence) obj;
                        c3841eW22.getClass();
                        EnumC2349Wp enumC2349Wp3 = EnumC2349Wp.N;
                        EnumC2349Wp enumC2349Wp4 = EnumC2349Wp.O;
                        if (charSequence != null) {
                            enumC2349Wp = enumC2349Wp2;
                        } else {
                            String obj3 = charSequence.toString();
                            enumC2349Wp = AbstractC4797iK2.b(obj3, str2, false) ? AbstractC4797iK2.a(obj3).length() - AbstractC4797iK2.a(str2).length() > 2 ? enumC2349Wp4 : enumC2349Wp3 : EnumC2349Wp.P;
                        }
                        ug15.N = enumC2349Wp;
                        Object obj4 = ug1.N;
                        if (obj4 != enumC2349Wp3 || obj4 == enumC2349Wp4) {
                            return obj4;
                        }
                        int i10 = i8 + 1;
                        i2 = i9;
                        c4696hw02 = c4696hw03;
                        UG1 ug16 = ug1;
                        i3 = i10;
                        ug12 = ug16;
                        if (i3 < i2) {
                            return ug12.N;
                        }
                        c4445gw0.Q = c4696hw02;
                        c4445gw0.R = str2;
                        c4445gw0.S = ug12;
                        c4445gw0.T = null;
                        c4445gw0.U = null;
                        c4445gw0.V = i2;
                        c4445gw0.W = i3;
                        c4445gw0.Z = 1;
                        if (AbstractC4040fJ2.d(200L, c4445gw0) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c4696hw03 = c4696hw02;
                        str3 = str2;
                        i4 = i3;
                        ug1 = ug12;
                        C3841eW2 c3841eW23 = C3841eW2.P;
                        c4445gw0.Q = c4696hw03;
                        c4445gw0.R = str3;
                        c4445gw0.S = ug1;
                        c4445gw0.T = c3841eW23;
                        c4445gw0.U = ug1;
                        c4445gw0.V = i2;
                        c4445gw0.W = i4;
                        c4445gw0.Z = 2;
                        f = c4696hw03.f(c4445gw0);
                        if (f != enumC7579tT) {
                            return enumC7579tT;
                        }
                        c3841eW22 = c3841eW23;
                        obj = f;
                        ug15 = ug1;
                        int i11 = i2;
                        i8 = i4;
                        str2 = str3;
                        i9 = i11;
                        CharSequence charSequence2 = (CharSequence) obj;
                        c3841eW22.getClass();
                        EnumC2349Wp enumC2349Wp32 = EnumC2349Wp.N;
                        EnumC2349Wp enumC2349Wp42 = EnumC2349Wp.O;
                        if (charSequence2 != null) {
                        }
                        ug15.N = enumC2349Wp;
                        Object obj42 = ug1.N;
                        if (obj42 != enumC2349Wp32) {
                        }
                        return obj42;
                    }
                    i4 = c4445gw0.W;
                    i2 = c4445gw0.V;
                    ug1 = c4445gw0.S;
                    str3 = c4445gw0.R;
                    C4696hw0 c4696hw04 = c4445gw0.Q;
                    LX2.c(obj);
                    c4696hw03 = c4696hw04;
                    C3841eW2 c3841eW232 = C3841eW2.P;
                    c4445gw0.Q = c4696hw03;
                    c4445gw0.R = str3;
                    c4445gw0.S = ug1;
                    c4445gw0.T = c3841eW232;
                    c4445gw0.U = ug1;
                    c4445gw0.V = i2;
                    c4445gw0.W = i4;
                    c4445gw0.Z = 2;
                    f = c4696hw03.f(c4445gw0);
                    if (f != enumC7579tT) {
                    }
                }
            }
        }
        c4696hw0 = this;
        c4445gw0 = new C4445gw0(c4696hw0, cs);
        Object obj5 = c4445gw0.X;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c4445gw0.Z;
        EnumC2349Wp enumC2349Wp22 = EnumC2349Wp.Q;
        if (i != 0) {
        }
    }
}
