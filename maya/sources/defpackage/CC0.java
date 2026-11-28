package defpackage;

import android.app.KeyguardManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.PowerManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityWindowInfo;
import com.getmaya.android.automation.MayaAccessibilityService;
import com.getmaya.android.ui.UnlockActivity;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public final class CC0 {
    public static volatile EnumC7262sC0 c;
    public static final CC0 a = new Object();
    public static final C4625he1 b = SN2.a();
    public static final List d = TK.m("systemui", "keyguard");
    public static final List e = TK.m("notification_panel", "keyguard_root", "keyguard_bottom", "lock_screen", "lockscreen");
    public static final List f = TK.m("lock_icon", "lockicon", "unlock_indicator");
    public static final List g = TK.m("unlock", "swipe up", "upar swipe");
    public static final int h = AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP.getId();

    /* JADX WARN: Removed duplicated region for block: B:17:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0094 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0168 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, UG1] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:62:0x013a -> B:13:0x013b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:63:0x013e -> B:15:0x0144). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Context context, MayaAccessibilityService mayaAccessibilityService, CS cs) {
        C7762uC0 c7762uC0;
        int i;
        UG1 ug1;
        int i2;
        int i3;
        Context context2;
        C7762uC0 c7762uC02;
        MayaAccessibilityService mayaAccessibilityService2;
        Context context3;
        MayaAccessibilityService mayaAccessibilityService3;
        UG1 ug12;
        int i4;
        int i5;
        EnumC7262sC0 enumC7262sC0;
        UG1 ug13;
        Context context4;
        MayaAccessibilityService mayaAccessibilityService4;
        int ordinal;
        if (cs instanceof C7762uC0) {
            c7762uC0 = (C7762uC0) cs;
            int i6 = c7762uC0.Y;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                c7762uC0.Y = i6 - Integer.MIN_VALUE;
                Object obj = c7762uC0.W;
                Object obj2 = EnumC7579tT.N;
                i = c7762uC0.Y;
                C0900Iq1 c0900Iq1 = C0900Iq1.a;
                if (i != 0) {
                    LX2.c(obj);
                    ?? obj3 = new Object();
                    obj3.N = EnumC7262sC0.O;
                    ug1 = obj3;
                    i2 = 0;
                    i3 = 2;
                    context2 = context;
                    c7762uC02 = c7762uC0;
                    mayaAccessibilityService2 = mayaAccessibilityService;
                    if (i2 < i3) {
                    }
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            i5 = c7762uC0.V;
                            i4 = c7762uC0.U;
                            ug12 = c7762uC0.T;
                            ug13 = c7762uC0.S;
                            mayaAccessibilityService3 = c7762uC0.R;
                            context3 = c7762uC0.Q;
                            LX2.c(obj);
                            enumC7262sC0 = (EnumC7262sC0) obj;
                        } else if (i == 3) {
                            i5 = c7762uC0.V;
                            i4 = c7762uC0.U;
                            ug12 = c7762uC0.T;
                            ug13 = c7762uC0.S;
                            mayaAccessibilityService3 = c7762uC0.R;
                            context3 = c7762uC0.Q;
                            LX2.c(obj);
                            enumC7262sC0 = (EnumC7262sC0) obj;
                        } else {
                            if (i != 4) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            i5 = c7762uC0.V;
                            i4 = c7762uC0.U;
                            ug12 = c7762uC0.T;
                            ug13 = c7762uC0.S;
                            mayaAccessibilityService3 = c7762uC0.R;
                            context3 = c7762uC0.Q;
                            LX2.c(obj);
                            enumC7262sC0 = (EnumC7262sC0) obj;
                        }
                        int i7 = i4;
                        C7762uC0 c7762uC03 = c7762uC0;
                        mayaAccessibilityService2 = mayaAccessibilityService3;
                        UG1 ug14 = ug13;
                        int i8 = i7;
                        ug12.N = enumC7262sC0;
                        ordinal = ((EnumC7262sC0) ug14.N).ordinal();
                        if (ordinal != 0 && ordinal == 6 && !c0900Iq1.j(context3)) {
                            int i9 = i5 + 1;
                            c7762uC02 = c7762uC03;
                            i3 = i8;
                            ug1 = ug14;
                            i2 = i9;
                            context2 = context3;
                            if (i2 < i3) {
                                try {
                                    Object systemService = context2.getSystemService("keyguard");
                                    KeyguardManager keyguardManager = systemService instanceof KeyguardManager ? (KeyguardManager) systemService : null;
                                    if (keyguardManager != null && keyguardManager.isKeyguardLocked()) {
                                        if (i2 > 0) {
                                            c7762uC02.Q = context2;
                                            c7762uC02.R = mayaAccessibilityService2;
                                            c7762uC02.S = ug1;
                                            c7762uC02.T = null;
                                            c7762uC02.U = i3;
                                            c7762uC02.V = i2;
                                            c7762uC02.Y = 1;
                                            if (AbstractC4040fJ2.d(1200L, c7762uC02) == obj2) {
                                                return obj2;
                                            }
                                            context4 = context2;
                                            UG1 ug15 = ug1;
                                            mayaAccessibilityService4 = mayaAccessibilityService2;
                                            c7762uC0 = c7762uC02;
                                            i5 = i2;
                                            i4 = i3;
                                            ug12 = ug15;
                                            context3 = context4;
                                            mayaAccessibilityService3 = mayaAccessibilityService4;
                                            C7443sv1 c7443sv1 = C7443sv1.a;
                                            if (C7443sv1.a(mayaAccessibilityService3, 1) != null) {
                                                c7762uC0.Q = context3;
                                                c7762uC0.R = mayaAccessibilityService3;
                                                c7762uC0.S = ug12;
                                                c7762uC0.T = ug12;
                                                c7762uC0.U = i4;
                                                c7762uC0.V = i5;
                                                c7762uC0.Y = 2;
                                                Object c2 = c7443sv1.c(context3, c7762uC0);
                                                if (c2 == obj2) {
                                                    return obj2;
                                                }
                                                ug13 = ug12;
                                                enumC7262sC0 = (EnumC7262sC0) c2;
                                            } else {
                                                C1315Mq1 c1315Mq1 = C1315Mq1.a;
                                                if (C1315Mq1.a(mayaAccessibilityService3) != null) {
                                                    c7762uC0.Q = context3;
                                                    c7762uC0.R = mayaAccessibilityService3;
                                                    c7762uC0.S = ug12;
                                                    c7762uC0.T = ug12;
                                                    c7762uC0.U = i4;
                                                    c7762uC0.V = i5;
                                                    c7762uC0.Y = 3;
                                                    Object c3 = c1315Mq1.c(context3, c7762uC0);
                                                    if (c3 == obj2) {
                                                        return obj2;
                                                    }
                                                    ug13 = ug12;
                                                    enumC7262sC0 = (EnumC7262sC0) c3;
                                                } else if (c0900Iq1.f(context3)) {
                                                    c7762uC0.Q = context3;
                                                    c7762uC0.R = mayaAccessibilityService3;
                                                    c7762uC0.S = ug12;
                                                    c7762uC0.T = ug12;
                                                    c7762uC0.U = i4;
                                                    c7762uC0.V = i5;
                                                    c7762uC0.Y = 4;
                                                    obj = c1315Mq1.c(context3, c7762uC0);
                                                    if (obj == obj2) {
                                                        return obj2;
                                                    }
                                                    ug13 = ug12;
                                                    enumC7262sC0 = (EnumC7262sC0) obj;
                                                } else {
                                                    enumC7262sC0 = EnumC7262sC0.R;
                                                    i8 = i4;
                                                    c7762uC03 = c7762uC0;
                                                    mayaAccessibilityService2 = mayaAccessibilityService3;
                                                    ug14 = ug12;
                                                    ug12.N = enumC7262sC0;
                                                    ordinal = ((EnumC7262sC0) ug14.N).ordinal();
                                                    if (ordinal != 0) {
                                                        return ug14.N;
                                                    }
                                                    int i92 = i5 + 1;
                                                    c7762uC02 = c7762uC03;
                                                    i3 = i8;
                                                    ug1 = ug14;
                                                    i2 = i92;
                                                    context2 = context3;
                                                    if (i2 < i3) {
                                                        return ug1.N;
                                                    }
                                                }
                                            }
                                            int i72 = i4;
                                            C7762uC0 c7762uC032 = c7762uC0;
                                            mayaAccessibilityService2 = mayaAccessibilityService3;
                                            UG1 ug142 = ug13;
                                            int i82 = i72;
                                            ug12.N = enumC7262sC0;
                                            ordinal = ((EnumC7262sC0) ug142.N).ordinal();
                                            if (ordinal != 0) {
                                            }
                                        } else {
                                            context3 = context2;
                                            mayaAccessibilityService3 = mayaAccessibilityService2;
                                            c7762uC0 = c7762uC02;
                                            i5 = i2;
                                            i4 = i3;
                                            ug12 = ug1;
                                            C7443sv1 c7443sv12 = C7443sv1.a;
                                            if (C7443sv1.a(mayaAccessibilityService3, 1) != null) {
                                            }
                                            int i722 = i4;
                                            C7762uC0 c7762uC0322 = c7762uC0;
                                            mayaAccessibilityService2 = mayaAccessibilityService3;
                                            UG1 ug1422 = ug13;
                                            int i822 = i722;
                                            ug12.N = enumC7262sC0;
                                            ordinal = ((EnumC7262sC0) ug1422.N).ordinal();
                                            if (ordinal != 0) {
                                            }
                                        }
                                    }
                                } catch (Exception unused) {
                                }
                                return EnumC7262sC0.N;
                            }
                        }
                        return ug1422.N;
                    }
                    i5 = c7762uC0.V;
                    i4 = c7762uC0.U;
                    ug12 = c7762uC0.S;
                    mayaAccessibilityService4 = c7762uC0.R;
                    context4 = c7762uC0.Q;
                    LX2.c(obj);
                    context3 = context4;
                    mayaAccessibilityService3 = mayaAccessibilityService4;
                    C7443sv1 c7443sv122 = C7443sv1.a;
                    if (C7443sv1.a(mayaAccessibilityService3, 1) != null) {
                    }
                    int i7222 = i4;
                    C7762uC0 c7762uC03222 = c7762uC0;
                    mayaAccessibilityService2 = mayaAccessibilityService3;
                    UG1 ug14222 = ug13;
                    int i8222 = i7222;
                    ug12.N = enumC7262sC0;
                    ordinal = ((EnumC7262sC0) ug14222.N).ordinal();
                    if (ordinal != 0) {
                    }
                }
            }
        }
        c7762uC0 = new C7762uC0(this, cs);
        Object obj4 = c7762uC0.W;
        Object obj22 = EnumC7579tT.N;
        i = c7762uC0.Y;
        C0900Iq1 c0900Iq12 = C0900Iq1.a;
        if (i != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0055 -> B:10:0x0058). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(MayaAccessibilityService mayaAccessibilityService, long j, CS cs) {
        C8012vC0 c8012vC0;
        int i;
        CC0 cc0;
        MayaAccessibilityService mayaAccessibilityService2;
        long j2;
        long j3;
        if (cs instanceof C8012vC0) {
            c8012vC0 = (C8012vC0) cs;
            int i2 = c8012vC0.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c8012vC0.W = i2 - Integer.MIN_VALUE;
                Object obj = c8012vC0.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c8012vC0.W;
                if (i == 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    j2 = c8012vC0.T;
                    j3 = c8012vC0.S;
                    mayaAccessibilityService2 = c8012vC0.R;
                    cc0 = c8012vC0.Q;
                    LX2.c(obj);
                    j2 += 200;
                    cc0.getClass();
                    if (C1315Mq1.a(mayaAccessibilityService2) == null || C7443sv1.a(mayaAccessibilityService2, 1) != null) {
                        return Boolean.TRUE;
                    }
                    if (j2 < j3) {
                        return Boolean.FALSE;
                    }
                    c8012vC0.Q = cc0;
                    c8012vC0.R = mayaAccessibilityService2;
                    c8012vC0.S = j3;
                    c8012vC0.T = j2;
                    c8012vC0.W = 1;
                    if (AbstractC4040fJ2.d(200L, c8012vC0) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    j2 += 200;
                    cc0.getClass();
                    if (C1315Mq1.a(mayaAccessibilityService2) == null) {
                    }
                    return Boolean.TRUE;
                }
                LX2.c(obj);
                cc0 = this;
                mayaAccessibilityService2 = mayaAccessibilityService;
                j2 = 0;
                j3 = j;
                if (j2 < j3) {
                }
            }
        }
        c8012vC0 = new C8012vC0(this, cs);
        Object obj2 = c8012vC0.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c8012vC0.W;
        if (i == 0) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:1|(2:3|(10:5|6|(1:(1:(1:(1:(8:12|13|14|15|(3:21|22|(1:24))|17|18|19)(2:43|44))(8:45|46|47|48|49|50|51|(1:53)(6:54|15|(0)|17|18|19)))(6:61|62|63|64|65|(4:67|68|18|19)(10:69|70|71|(1:73)|74|75|76|(2:81|(2:83|(1:85)(6:86|48|49|50|51|(0)(0)))(5:88|49|50|51|(0)(0)))|89|(0)(0))))(1:96))(2:120|(1:122))|97|98|(1:100)(1:116)|(2:102|(4:104|(1:106)(2:107|(1:109)(2:110|(1:112)(3:113|65|(0)(0))))|18|19))|115|18|19))|123|6|(0)(0)|97|98|(0)(0)|(0)|115|18|19|(2:(0)|(1:38))) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0098 A[Catch: all -> 0x00b0, Exception -> 0x016f, TryCatch #0 {all -> 0x00b0, blocks: (B:98:0x008e, B:100:0x0098, B:102:0x009e, B:104:0x00a4, B:106:0x00ac, B:107:0x00b6, B:109:0x00bc, B:110:0x00c0, B:115:0x016f), top: B:97:0x008e }] */
    /* JADX WARN: Removed duplicated region for block: B:102:0x009e A[Catch: all -> 0x00b0, Exception -> 0x016f, TRY_LEAVE, TryCatch #0 {all -> 0x00b0, blocks: (B:98:0x008e, B:100:0x0098, B:102:0x009e, B:104:0x00a4, B:106:0x00ac, B:107:0x00b6, B:109:0x00bc, B:110:0x00c0, B:115:0x016f), top: B:97:0x008e }] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0151 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0162 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0146 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d6 A[Catch: all -> 0x006b, TRY_LEAVE, TryCatch #6 {all -> 0x006b, blocks: (B:63:0x0065, B:65:0x00d2, B:67:0x00d6, B:71:0x00fb, B:74:0x0101, B:94:0x00f5, B:70:0x00dd), top: B:62:0x0065, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00dd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0115 A[Catch: all -> 0x0130, TRY_LEAVE, TryCatch #1 {all -> 0x0130, blocks: (B:76:0x0103, B:78:0x0109, B:83:0x0115), top: B:75:0x0103 }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /* JADX WARN: Type inference failed for: r0v10, types: [ee1] */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v19 */
    /* JADX WARN: Type inference failed for: r13v25, types: [ee1] */
    /* JADX WARN: Type inference failed for: r13v28, types: [ee1] */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v34 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v21, types: [android.os.PowerManager$WakeLock] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Enum c(Context context, CS cs) {
        C8262wC0 c8262wC0;
        int i;
        C4625he1 c4625he1;
        Throwable th;
        ?? r13;
        EnumC7262sC0 enumC7262sC0;
        KeyguardManager keyguardManager;
        Object a2;
        Context context2;
        MayaAccessibilityService mayaAccessibilityService;
        RK1 rk1;
        PowerManager.WakeLock wakeLock;
        ?? r0;
        PowerManager.WakeLock wakeLock2;
        boolean z;
        InterfaceC3872ee1 interfaceC3872ee1;
        MayaAccessibilityService mayaAccessibilityService2;
        try {
            if (cs instanceof C8262wC0) {
                c8262wC0 = (C8262wC0) cs;
                int i2 = c8262wC0.W;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    c8262wC0.W = i2 - Integer.MIN_VALUE;
                    Object obj = c8262wC0.U;
                    EnumC7579tT enumC7579tT = EnumC7579tT.N;
                    i = c8262wC0.W;
                    CC0 cc0 = a;
                    if (i != 0) {
                        LX2.c(obj);
                        c4625he1 = b;
                        c8262wC0.Q = context;
                        c8262wC0.R = c4625he1;
                        c8262wC0.W = 1;
                        if (c4625he1.d(c8262wC0, null) == enumC7579tT) {
                            return enumC7579tT;
                        }
                    } else if (i == 1) {
                        ?? r132 = (InterfaceC3872ee1) c8262wC0.R;
                        Context context3 = (Context) c8262wC0.Q;
                        LX2.c(obj);
                        c4625he1 = r132;
                        context = context3;
                    } else {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                wakeLock2 = (PowerManager.WakeLock) c8262wC0.R;
                                r0 = (InterfaceC3872ee1) c8262wC0.Q;
                                try {
                                    LX2.c(obj);
                                    r0 = r0;
                                    c = (EnumC7262sC0) obj;
                                    EnumC7262sC0 enumC7262sC02 = (EnumC7262sC0) obj;
                                    if (wakeLock2 != null) {
                                        try {
                                            if (wakeLock2.isHeld()) {
                                                wakeLock2.release();
                                            }
                                        } catch (Throwable unused) {
                                        }
                                    }
                                    enumC7262sC0 = enumC7262sC02;
                                    c4625he1 = r0;
                                    c4625he1.f(null);
                                    return enumC7262sC0;
                                } catch (Throwable th2) {
                                    th = th2;
                                    if (wakeLock2 != null) {
                                    }
                                    try {
                                        throw th;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        r13 = r0;
                                        ((C4625he1) r13).f(null);
                                        throw th;
                                    }
                                }
                            }
                            mayaAccessibilityService2 = c8262wC0.T;
                            wakeLock = c8262wC0.S;
                            interfaceC3872ee1 = (InterfaceC3872ee1) c8262wC0.R;
                            context2 = (Context) c8262wC0.Q;
                            try {
                                LX2.c(obj);
                                mayaAccessibilityService = mayaAccessibilityService2;
                                wakeLock2 = wakeLock;
                            } catch (Throwable th4) {
                                th = th4;
                                wakeLock2 = wakeLock;
                                r0 = interfaceC3872ee1;
                                if (wakeLock2 != null) {
                                }
                                throw th;
                            }
                            try {
                                c8262wC0.Q = interfaceC3872ee1;
                                c8262wC0.R = wakeLock2;
                                c8262wC0.S = null;
                                c8262wC0.T = null;
                                c8262wC0.W = 4;
                                obj = cc0.a(context2, mayaAccessibilityService, c8262wC0);
                                if (obj == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                r0 = interfaceC3872ee1;
                                c = (EnumC7262sC0) obj;
                                EnumC7262sC0 enumC7262sC022 = (EnumC7262sC0) obj;
                                if (wakeLock2 != null) {
                                }
                                enumC7262sC0 = enumC7262sC022;
                                c4625he1 = r0;
                                c4625he1.f(null);
                                return enumC7262sC0;
                            } catch (Throwable th5) {
                                th = th5;
                                r0 = interfaceC3872ee1;
                                if (wakeLock2 != null) {
                                }
                                throw th;
                            }
                        }
                        r13 = (InterfaceC3872ee1) c8262wC0.R;
                        Context context4 = (Context) c8262wC0.Q;
                        try {
                            LX2.c(obj);
                            context2 = context4;
                            r13 = r13;
                            mayaAccessibilityService = (MayaAccessibilityService) obj;
                            if (mayaAccessibilityService != null) {
                                c4625he1 = r13;
                                enumC7262sC0 = EnumC7262sC0.Q;
                                c4625he1.f(null);
                                return enumC7262sC0;
                            }
                            try {
                                ?? newWakeLock = ((PowerManager) context2.getSystemService("power")).newWakeLock(268435466, "maya:keyguard");
                                newWakeLock.acquire(32000L);
                                rk1 = newWakeLock;
                            } catch (Throwable th6) {
                                rk1 = new RK1(th6);
                            }
                            boolean z2 = rk1 instanceof RK1;
                            Object obj2 = rk1;
                            if (z2) {
                                obj2 = null;
                            }
                            wakeLock = (PowerManager.WakeLock) obj2;
                            try {
                                if (C1315Mq1.a(mayaAccessibilityService) == null && C7443sv1.a(mayaAccessibilityService, 1) == null) {
                                    z = false;
                                    if (z) {
                                        W5.c("KEYGUARD prompt not up — swiping to reveal it");
                                        c8262wC0.Q = context2;
                                        c8262wC0.R = r13;
                                        c8262wC0.S = wakeLock;
                                        c8262wC0.T = mayaAccessibilityService;
                                        c8262wC0.W = 3;
                                        if (cc0.d(context2, mayaAccessibilityService, c8262wC0) == enumC7579tT) {
                                            return enumC7579tT;
                                        }
                                        interfaceC3872ee1 = r13;
                                        mayaAccessibilityService2 = mayaAccessibilityService;
                                        mayaAccessibilityService = mayaAccessibilityService2;
                                        wakeLock2 = wakeLock;
                                        c8262wC0.Q = interfaceC3872ee1;
                                        c8262wC0.R = wakeLock2;
                                        c8262wC0.S = null;
                                        c8262wC0.T = null;
                                        c8262wC0.W = 4;
                                        obj = cc0.a(context2, mayaAccessibilityService, c8262wC0);
                                        if (obj == enumC7579tT) {
                                        }
                                    } else {
                                        interfaceC3872ee1 = r13;
                                        wakeLock2 = wakeLock;
                                        c8262wC0.Q = interfaceC3872ee1;
                                        c8262wC0.R = wakeLock2;
                                        c8262wC0.S = null;
                                        c8262wC0.T = null;
                                        c8262wC0.W = 4;
                                        obj = cc0.a(context2, mayaAccessibilityService, c8262wC0);
                                        if (obj == enumC7579tT) {
                                        }
                                    }
                                }
                                z = true;
                                if (z) {
                                }
                            } catch (Throwable th7) {
                                th = th7;
                                r0 = r13;
                                wakeLock2 = wakeLock;
                                if (wakeLock2 != null) {
                                    try {
                                        if (wakeLock2.isHeld()) {
                                            wakeLock2.release();
                                        }
                                    } catch (Throwable unused2) {
                                    }
                                }
                                throw th;
                            }
                        } catch (Throwable th8) {
                            th = th8;
                            ((C4625he1) r13).f(null);
                            throw th;
                        }
                    }
                    Object systemService = context.getSystemService("keyguard");
                    keyguardManager = !(systemService instanceof KeyguardManager) ? (KeyguardManager) systemService : null;
                    if (keyguardManager != null) {
                        if (keyguardManager.isKeyguardLocked()) {
                            C0900Iq1 c0900Iq1 = C0900Iq1.a;
                            if (!C0900Iq1.i(context)) {
                                enumC7262sC0 = EnumC7262sC0.O;
                            } else if (c0900Iq1.j(context)) {
                                enumC7262sC0 = EnumC7262sC0.P;
                            } else {
                                C3707e c3707e = C3707e.a;
                                c8262wC0.Q = context;
                                c8262wC0.R = c4625he1;
                                c8262wC0.W = 2;
                                a2 = C3707e.a.a(2500L, c8262wC0);
                                if (a2 == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                context2 = context;
                                r13 = c4625he1;
                                obj = a2;
                                mayaAccessibilityService = (MayaAccessibilityService) obj;
                                if (mayaAccessibilityService != null) {
                                }
                            }
                            c4625he1.f(null);
                            return enumC7262sC0;
                        }
                    }
                    enumC7262sC0 = EnumC7262sC0.N;
                    c4625he1.f(null);
                    return enumC7262sC0;
                }
            }
            Object systemService2 = context.getSystemService("keyguard");
            if (!(systemService2 instanceof KeyguardManager)) {
            }
            if (keyguardManager != null) {
            }
            enumC7262sC0 = EnumC7262sC0.N;
            c4625he1.f(null);
            return enumC7262sC0;
        } catch (Throwable th9) {
            C4625he1 c4625he12 = c4625he1;
            th = th9;
            r13 = c4625he12;
            ((C4625he1) r13).f(null);
            throw th;
        }
        c8262wC0 = new C8262wC0(this, cs);
        Object obj3 = c8262wC0.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c8262wC0.W;
        CC0 cc02 = a;
        if (i != 0) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(23:105|(13:106|107|108|109|110|(2:113|111)|114|115|(1:117)(1:221)|118|(1:120)|121|(1:123))|(4:125|126|127|(20:129|130|131|(1:133)|134|135|136|137|(1:139)(17:161|(2:197|(2:198|(2:200|(3:203|204|(1:206)(0))(1:202))(1:207)))(1:165)|166|(3:188|(3:191|(2:194|195)(1:193)|189)|196)(1:170)|171|(3:177|(3:180|(3:182|183|(11:185|141|142|(1:144)|145|(1:147)|148|149|(3:151|(2:153|154)(1:156)|155)|157|158))(1:186)|178)|187)(1:175)|176|141|142|(0)|145|(0)|148|149|(0)|157|158)|140|141|142|(0)|145|(0)|148|149|(0)|157|158))(1:220)|215|216|(0)|134|135|136|137|(0)(0)|140|141|142|(0)|145|(0)|148|149|(0)|157|158|99) */
    /* JADX WARN: Can't wrap try/catch for region: R(35:105|106|107|108|109|110|(2:113|111)|114|115|(1:117)(1:221)|118|(1:120)|121|(1:123)|(4:125|126|127|(20:129|130|131|(1:133)|134|135|136|137|(1:139)(17:161|(2:197|(2:198|(2:200|(3:203|204|(1:206)(0))(1:202))(1:207)))(1:165)|166|(3:188|(3:191|(2:194|195)(1:193)|189)|196)(1:170)|171|(3:177|(3:180|(3:182|183|(11:185|141|142|(1:144)|145|(1:147)|148|149|(3:151|(2:153|154)(1:156)|155)|157|158))(1:186)|178)|187)(1:175)|176|141|142|(0)|145|(0)|148|149|(0)|157|158)|140|141|142|(0)|145|(0)|148|149|(0)|157|158))(1:220)|215|216|(0)|134|135|136|137|(0)(0)|140|141|142|(0)|145|(0)|148|149|(0)|157|158|99) */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x02d5, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02ce A[Catch: all -> 0x02d5, TryCatch #2 {all -> 0x02d5, blocks: (B:137:0x02c4, B:139:0x02ce, B:141:0x0372, B:161:0x02d8, B:163:0x02de, B:166:0x0312, B:168:0x0318, B:171:0x033c, B:173:0x0342, B:177:0x0349, B:178:0x034d, B:180:0x0353, B:183:0x0360, B:185:0x036c, B:188:0x031f, B:189:0x0323, B:191:0x0329, B:197:0x02e5, B:198:0x02e9, B:200:0x02ef, B:204:0x02fe, B:206:0x030a), top: B:136:0x02c4 }] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x039c A[Catch: all -> 0x03a8, TryCatch #6 {all -> 0x03a8, blocks: (B:149:0x0395, B:151:0x039c, B:153:0x03a2), top: B:148:0x0395 }] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x02d8 A[Catch: all -> 0x02d5, TryCatch #2 {all -> 0x02d5, blocks: (B:137:0x02c4, B:139:0x02ce, B:141:0x0372, B:161:0x02d8, B:163:0x02de, B:166:0x0312, B:168:0x0318, B:171:0x033c, B:173:0x0342, B:177:0x0349, B:178:0x034d, B:180:0x0353, B:183:0x0360, B:185:0x036c, B:188:0x031f, B:189:0x0323, B:191:0x0329, B:197:0x02e5, B:198:0x02e9, B:200:0x02ef, B:204:0x02fe, B:206:0x030a), top: B:136:0x02c4 }] */
    /* JADX WARN: Removed duplicated region for block: B:240:0x03ee A[LOOP:0: B:40:0x0143->B:240:0x03ee, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:241:0x03fe A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0559  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x058a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:250:0x058b  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x055e  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0531  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x054b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x059e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:313:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002e  */
    /* JADX WARN: Type inference failed for: r0v35 */
    /* JADX WARN: Type inference failed for: r0v75 */
    /* JADX WARN: Type inference failed for: r0v80, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v51, types: [java.util.ArrayList] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:226:0x058b -> B:11:0x0596). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:266:0x053f -> B:39:0x0143). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(Context context, MayaAccessibilityService mayaAccessibilityService, CS cs) {
        C8512xC0 c8512xC0;
        CC0 cc0;
        int i;
        Object obj;
        List list;
        Iterator it;
        String str;
        long j;
        int i2;
        C1937Sq c1937Sq;
        EnumC0537Fd2 enumC0537Fd2;
        CC0 cc02;
        UK1 uk1;
        MayaAccessibilityService mayaAccessibilityService2;
        Context context2;
        C8512xC0 c8512xC02;
        int i3;
        Context context3;
        C0900Iq1 c0900Iq1;
        int i4;
        Iterator it2;
        UK1 uk12;
        int i5;
        C1937Sq c1937Sq2;
        MayaAccessibilityService mayaAccessibilityService3;
        Object obj2;
        EnumC7579tT enumC7579tT;
        int i6;
        int i7;
        CC0 cc03;
        List list2;
        EnumC0537Fd2 enumC0537Fd22;
        Context context4;
        UK1 uk13;
        int i8;
        int i9;
        C0641Gd2 c0641Gd2;
        C0641Gd2 c0641Gd22;
        ?? r0;
        Iterator it3;
        int i10;
        List list3;
        int i11;
        long j2;
        Iterator it4;
        String obj3;
        List list4;
        int i12;
        Iterator it5;
        Object rk1;
        int childCount;
        int i13;
        ArrayList arrayList;
        String lowerCase;
        CharSequence contentDescription;
        String str2;
        String str3;
        int i14;
        boolean performAction;
        boolean performAction2;
        String obj4;
        H30 h30;
        Object rk12;
        String str4;
        SharedPreferences r;
        SharedPreferences.Editor edit;
        if (cs instanceof C8512xC0) {
            c8512xC0 = (C8512xC0) cs;
            int i15 = c8512xC0.f0;
            if ((i15 & Integer.MIN_VALUE) != 0) {
                c8512xC0.f0 = i15 - Integer.MIN_VALUE;
                cc0 = this;
                Object obj5 = c8512xC0.d0;
                EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
                i = c8512xC0.f0;
                C0900Iq1 c0900Iq12 = C0900Iq1.a;
                if (i != 0) {
                    LX2.c(obj5);
                    C1937Sq K = mayaAccessibilityService.K();
                    if (K.i()) {
                        return Boolean.FALSE;
                    }
                    EnumC0537Fd2 v = c0900Iq12.v(context);
                    C2566Yr0 c2566Yr0 = UK1.O;
                    SharedPreferences r2 = c0900Iq12.r(context);
                    String string = r2 != null ? r2.getString("reveal_move", null) : null;
                    c2566Yr0.getClass();
                    Iterator it6 = UK1.W.iterator();
                    while (true) {
                        if (!it6.hasNext()) {
                            obj = null;
                            break;
                        }
                        obj = it6.next();
                        if (TX2.b(((UK1) obj).N, string)) {
                            break;
                        }
                    }
                    UK1 uk14 = (UK1) obj;
                    List list5 = VK1.a;
                    if (uk14 != null) {
                        List singletonList = Collections.singletonList(uk14);
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj6 : list5) {
                            if (((UK1) obj6) != uk14) {
                                arrayList2.add(obj6);
                            }
                        }
                        list5 = SK.d0(arrayList2, singletonList);
                    }
                    long currentTimeMillis = System.currentTimeMillis();
                    list = list5;
                    it = list5.iterator();
                    str = "reveal_move";
                    j = currentTimeMillis;
                    i2 = 0;
                    c1937Sq = K;
                    enumC0537Fd2 = v;
                    cc02 = cc0;
                    uk1 = uk14;
                    mayaAccessibilityService2 = mayaAccessibilityService;
                    context2 = context;
                    c8512xC02 = c8512xC0;
                    i3 = 0;
                    while (it.hasNext()) {
                    }
                    File file = W5.a;
                    AbstractC8195vw.u("KEYGUARD no prompt after ", list.size(), " moves");
                    return Boolean.FALSE;
                }
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i16 = c8512xC0.c0;
                    int i17 = c8512xC0.b0;
                    i2 = c8512xC0.a0;
                    j = c8512xC0.Z;
                    UK1 uk15 = c8512xC0.Y;
                    Iterator it7 = c8512xC0.X;
                    List list6 = c8512xC0.W;
                    UK1 uk16 = c8512xC0.V;
                    EnumC0537Fd2 enumC0537Fd23 = c8512xC0.U;
                    C1937Sq c1937Sq3 = c8512xC0.T;
                    MayaAccessibilityService mayaAccessibilityService4 = c8512xC0.S;
                    Context context5 = c8512xC0.R;
                    CC0 cc04 = c8512xC0.Q;
                    LX2.c(obj5);
                    Iterator it8 = it7;
                    MayaAccessibilityService mayaAccessibilityService5 = mayaAccessibilityService4;
                    c8512xC02 = c8512xC0;
                    str = "reveal_move";
                    enumC0537Fd2 = enumC0537Fd23;
                    Context context6 = context5;
                    c0900Iq1 = c0900Iq12;
                    list = list6;
                    UK1 uk17 = uk15;
                    cc02 = cc04;
                    i4 = i17;
                    int i18 = i16;
                    UK1 uk18 = uk16;
                    Object b2 = obj5;
                    enumC7579tT = enumC7579tT2;
                    c1937Sq2 = c1937Sq3;
                    if (!((Boolean) b2).booleanValue()) {
                        try {
                            Object systemService = context6.getSystemService("keyguard");
                            EnumC7579tT enumC7579tT3 = enumC7579tT;
                            KeyguardManager keyguardManager = systemService instanceof KeyguardManager ? (KeyguardManager) systemService : null;
                            if (keyguardManager != null && keyguardManager.isKeyguardLocked()) {
                                context2 = context6;
                                mayaAccessibilityService2 = mayaAccessibilityService5;
                                uk1 = uk18;
                                i3 = i4;
                                c0900Iq12 = c0900Iq1;
                                it = it8;
                                c1937Sq = c1937Sq2;
                                enumC7579tT2 = enumC7579tT3;
                                while (it.hasNext()) {
                                    c0900Iq1 = c0900Iq12;
                                    int i19 = i3 + 1;
                                    EnumC7579tT enumC7579tT4 = enumC7579tT2;
                                    UK1 uk19 = (UK1) it.next();
                                    int i20 = i3;
                                    if (uk19 == UK1.Q) {
                                        cc02.getClass();
                                        H30 h302 = H30.N;
                                        try {
                                        } catch (Throwable th) {
                                            th = th;
                                            i9 = i19;
                                        }
                                        List<AccessibilityWindowInfo> windows = mayaAccessibilityService2.getWindows();
                                        if (windows != null) {
                                            ?? arrayList3 = new ArrayList();
                                            Iterator it9 = windows.iterator();
                                            while (it9.hasNext()) {
                                                try {
                                                    rk12 = ((AccessibilityWindowInfo) it9.next()).getRoot();
                                                    i9 = i19;
                                                } catch (Throwable th2) {
                                                    i9 = i19;
                                                    rk12 = new RK1(th2);
                                                }
                                                if (rk12 instanceof RK1) {
                                                    rk12 = null;
                                                }
                                                try {
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    r0 = new RK1(th);
                                                    if (!(r0 instanceof RK1)) {
                                                    }
                                                    it3 = h302.iterator();
                                                    i10 = 0;
                                                    int i21 = 0;
                                                    while (it3.hasNext()) {
                                                    }
                                                    List list7 = list;
                                                    int i22 = i2;
                                                    long j3 = j;
                                                    Iterator it10 = it;
                                                    File file2 = W5.a;
                                                    W5.c("KEYGUARD action tried n=" + i10);
                                                    if (i10 != 0) {
                                                    }
                                                }
                                                AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) rk12;
                                                if (accessibilityNodeInfo != null) {
                                                    arrayList3.add(accessibilityNodeInfo);
                                                }
                                                i19 = i9;
                                            }
                                            i9 = i19;
                                            h30 = arrayList3;
                                        } else {
                                            i9 = i19;
                                            h30 = null;
                                        }
                                        if (h30 == null) {
                                            h30 = h302;
                                        }
                                        r0 = SK.E(SK.d0(TK.n(mayaAccessibilityService2.getRootInActiveWindow()), h30));
                                        if (!(r0 instanceof RK1)) {
                                            h302 = r0;
                                        }
                                        it3 = h302.iterator();
                                        i10 = 0;
                                        int i212 = 0;
                                        while (it3.hasNext()) {
                                            Iterator it11 = it3;
                                            AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) it3.next();
                                            CharSequence packageName = accessibilityNodeInfo2.getPackageName();
                                            int i23 = i212;
                                            if (packageName == null || (obj3 = packageName.toString()) == null) {
                                                list3 = list;
                                                i11 = i2;
                                                j2 = j;
                                            } else {
                                                i11 = i2;
                                                String lowerCase2 = obj3.toLowerCase(Locale.ROOT);
                                                List list8 = d;
                                                j2 = j;
                                                if (!(list8 instanceof Collection) || !list8.isEmpty()) {
                                                    Iterator it12 = list8.iterator();
                                                    while (it12.hasNext()) {
                                                        if (AbstractC1564Pa2.x(lowerCase2, (String) it12.next(), false)) {
                                                            C3886ei c3886ei = new C3886ei();
                                                            c3886ei.h(accessibilityNodeInfo2);
                                                            int i24 = i10;
                                                            int i25 = i23;
                                                            while ((!c3886ei.isEmpty()) && i25 < 400 && i24 < 3) {
                                                                AccessibilityNodeInfo accessibilityNodeInfo3 = (AccessibilityNodeInfo) c3886ei.o();
                                                                int i26 = i25 + 1;
                                                                try {
                                                                    List<AccessibilityNodeInfo.AccessibilityAction> actionList = accessibilityNodeInfo3.getActionList();
                                                                    i12 = i26;
                                                                    try {
                                                                        arrayList = new ArrayList(UK.t(actionList, 10));
                                                                        Iterator it13 = actionList.iterator();
                                                                        while (it13.hasNext()) {
                                                                            arrayList.add(Integer.valueOf(((AccessibilityNodeInfo.AccessibilityAction) it13.next()).getId()));
                                                                        }
                                                                        String viewIdResourceName = accessibilityNodeInfo3.getViewIdResourceName();
                                                                        lowerCase = viewIdResourceName != null ? viewIdResourceName.toLowerCase(Locale.ROOT) : null;
                                                                        if (lowerCase == null) {
                                                                            lowerCase = "";
                                                                        }
                                                                        contentDescription = accessibilityNodeInfo3.getContentDescription();
                                                                        if (contentDescription == null) {
                                                                            contentDescription = accessibilityNodeInfo3.getText();
                                                                        }
                                                                    } catch (Throwable th4) {
                                                                        th = th4;
                                                                        list4 = list;
                                                                        it5 = it;
                                                                        rk1 = new RK1(th);
                                                                        Object obj7 = Boolean.FALSE;
                                                                        if (rk1 instanceof RK1) {
                                                                        }
                                                                        if (((Boolean) rk1).booleanValue()) {
                                                                        }
                                                                        childCount = accessibilityNodeInfo3.getChildCount();
                                                                        while (i13 < childCount) {
                                                                        }
                                                                        i25 = i12;
                                                                        it = it5;
                                                                        list = list4;
                                                                    }
                                                                } catch (Throwable th5) {
                                                                    th = th5;
                                                                    list4 = list;
                                                                    i12 = i26;
                                                                }
                                                                if (contentDescription != null) {
                                                                    str2 = "";
                                                                    try {
                                                                        obj4 = contentDescription.toString();
                                                                    } catch (Throwable th6) {
                                                                        th = th6;
                                                                        it5 = it;
                                                                    }
                                                                    if (obj4 != null) {
                                                                        it5 = it;
                                                                        try {
                                                                            str3 = obj4.toLowerCase(Locale.ROOT);
                                                                            if (str3 == null) {
                                                                                str3 = str2;
                                                                            }
                                                                            i14 = h;
                                                                            list4 = list;
                                                                        } catch (Throwable th7) {
                                                                            th = th7;
                                                                            list4 = list;
                                                                            rk1 = new RK1(th);
                                                                            Object obj72 = Boolean.FALSE;
                                                                            if (rk1 instanceof RK1) {
                                                                            }
                                                                            if (((Boolean) rk1).booleanValue()) {
                                                                            }
                                                                            childCount = accessibilityNodeInfo3.getChildCount();
                                                                            while (i13 < childCount) {
                                                                            }
                                                                            i25 = i12;
                                                                            it = it5;
                                                                            list = list4;
                                                                        }
                                                                        if (arrayList.contains(Integer.valueOf(i14))) {
                                                                            List list9 = e;
                                                                            if (!(list9 instanceof Collection) || !list9.isEmpty()) {
                                                                                Iterator it14 = list9.iterator();
                                                                                while (true) {
                                                                                    if (!it14.hasNext()) {
                                                                                        break;
                                                                                    }
                                                                                    Iterator it15 = it14;
                                                                                    if (!AbstractC1564Pa2.x(lowerCase, (String) it14.next(), false)) {
                                                                                        it14 = it15;
                                                                                    } else if (arrayList.contains(4096)) {
                                                                                        performAction = accessibilityNodeInfo3.performAction(4096);
                                                                                    }
                                                                                }
                                                                            }
                                                                            List list10 = f;
                                                                            if (!(list10 instanceof Collection) || !list10.isEmpty()) {
                                                                                Iterator it16 = list10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    Iterator it17 = it16;
                                                                                    if (AbstractC1564Pa2.x(lowerCase, (String) it16.next(), false)) {
                                                                                        break;
                                                                                    }
                                                                                    it16 = it17;
                                                                                }
                                                                            }
                                                                            List list11 = g;
                                                                            if (!(list11 instanceof Collection) || !list11.isEmpty()) {
                                                                                Iterator it18 = list11.iterator();
                                                                                while (it18.hasNext()) {
                                                                                    if (AbstractC1564Pa2.x(str3, (String) it18.next(), false)) {
                                                                                        if (arrayList.contains(16)) {
                                                                                            performAction2 = accessibilityNodeInfo3.performAction(16);
                                                                                            rk1 = Boolean.valueOf(performAction2);
                                                                                            Object obj722 = Boolean.FALSE;
                                                                                            if (rk1 instanceof RK1) {
                                                                                                rk1 = obj722;
                                                                                            }
                                                                                            if (((Boolean) rk1).booleanValue()) {
                                                                                                i24++;
                                                                                            }
                                                                                            childCount = accessibilityNodeInfo3.getChildCount();
                                                                                            for (i13 = 0; i13 < childCount; i13++) {
                                                                                                AccessibilityNodeInfo child = accessibilityNodeInfo3.getChild(i13);
                                                                                                if (child != null) {
                                                                                                    c3886ei.h(child);
                                                                                                }
                                                                                            }
                                                                                            i25 = i12;
                                                                                            it = it5;
                                                                                            list = list4;
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            performAction2 = false;
                                                                            rk1 = Boolean.valueOf(performAction2);
                                                                            Object obj7222 = Boolean.FALSE;
                                                                            if (rk1 instanceof RK1) {
                                                                            }
                                                                            if (((Boolean) rk1).booleanValue()) {
                                                                            }
                                                                            childCount = accessibilityNodeInfo3.getChildCount();
                                                                            while (i13 < childCount) {
                                                                            }
                                                                            i25 = i12;
                                                                            it = it5;
                                                                            list = list4;
                                                                        } else {
                                                                            performAction = accessibilityNodeInfo3.performAction(i14);
                                                                        }
                                                                        performAction2 = performAction;
                                                                        rk1 = Boolean.valueOf(performAction2);
                                                                        Object obj72222 = Boolean.FALSE;
                                                                        if (rk1 instanceof RK1) {
                                                                        }
                                                                        if (((Boolean) rk1).booleanValue()) {
                                                                        }
                                                                        childCount = accessibilityNodeInfo3.getChildCount();
                                                                        while (i13 < childCount) {
                                                                        }
                                                                        i25 = i12;
                                                                        it = it5;
                                                                        list = list4;
                                                                    }
                                                                } else {
                                                                    str2 = "";
                                                                }
                                                                it5 = it;
                                                                str3 = null;
                                                                if (str3 == null) {
                                                                }
                                                                i14 = h;
                                                                list4 = list;
                                                                if (arrayList.contains(Integer.valueOf(i14))) {
                                                                }
                                                                performAction2 = performAction;
                                                                rk1 = Boolean.valueOf(performAction2);
                                                                Object obj722222 = Boolean.FALSE;
                                                                if (rk1 instanceof RK1) {
                                                                }
                                                                if (((Boolean) rk1).booleanValue()) {
                                                                }
                                                                childCount = accessibilityNodeInfo3.getChildCount();
                                                                while (i13 < childCount) {
                                                                }
                                                                i25 = i12;
                                                                it = it5;
                                                                list = list4;
                                                            }
                                                            list3 = list;
                                                            it4 = it;
                                                            i212 = i25;
                                                            i10 = i24;
                                                            i2 = i11;
                                                            it3 = it11;
                                                            j = j2;
                                                            it = it4;
                                                            list = list3;
                                                        }
                                                    }
                                                }
                                                list3 = list;
                                            }
                                            it4 = it;
                                            i2 = i11;
                                            it3 = it11;
                                            i212 = i23;
                                            j = j2;
                                            it = it4;
                                            list = list3;
                                        }
                                        List list72 = list;
                                        int i222 = i2;
                                        long j32 = j;
                                        Iterator it102 = it;
                                        File file22 = W5.a;
                                        W5.c("KEYGUARD action tried n=" + i10);
                                        if (i10 != 0) {
                                            c0900Iq12 = c0900Iq1;
                                            enumC7579tT2 = enumC7579tT4;
                                            i2 = i222;
                                            i3 = i9;
                                            j = j32;
                                            it = it102;
                                            list = list72;
                                        } else {
                                            context4 = context2;
                                            cc03 = cc02;
                                            enumC0537Fd22 = enumC0537Fd2;
                                            enumC7579tT = enumC7579tT4;
                                            i8 = i222;
                                            i4 = i9;
                                            j = j32;
                                            it2 = it102;
                                            list2 = list72;
                                            uk13 = uk19;
                                            c1937Sq2 = c1937Sq;
                                            uk18 = uk1;
                                            mayaAccessibilityService5 = mayaAccessibilityService2;
                                            i7 = i20;
                                            List list12 = VK1.a;
                                            long j4 = i7 != 0 ? 2000L : 1100L;
                                            c8512xC02.Q = cc03;
                                            c8512xC02.R = context4;
                                            c8512xC02.S = mayaAccessibilityService5;
                                            c8512xC02.T = c1937Sq2;
                                            c8512xC02.U = enumC0537Fd22;
                                            c8512xC02.V = uk18;
                                            c8512xC02.W = list2;
                                            c8512xC02.X = it2;
                                            c8512xC02.Y = uk13;
                                            c8512xC02.Z = j;
                                            c8512xC02.a0 = i8;
                                            c8512xC02.b0 = i4;
                                            c8512xC02.c0 = i7;
                                            int i27 = i7;
                                            c8512xC02.f0 = 2;
                                            Context context7 = context4;
                                            b2 = cc03.b(mayaAccessibilityService5, j4, c8512xC02);
                                            if (b2 != enumC7579tT) {
                                                return enumC7579tT;
                                            }
                                            context6 = context7;
                                            it8 = it2;
                                            i2 = i8;
                                            uk17 = uk13;
                                            enumC0537Fd2 = enumC0537Fd22;
                                            list = list2;
                                            cc02 = cc03;
                                            i18 = i27;
                                            if (!((Boolean) b2).booleanValue()) {
                                            }
                                        }
                                    } else {
                                        i9 = i19;
                                        List list13 = list;
                                        int i28 = i2;
                                        long j5 = j;
                                        Iterator it19 = it;
                                        List list14 = VK1.a;
                                        int g2 = c1937Sq.g();
                                        int f2 = c1937Sq.f();
                                        if (g2 <= 0 || f2 <= 0) {
                                            c0641Gd2 = null;
                                        } else {
                                            int ordinal = uk19.ordinal();
                                            if (ordinal == 0) {
                                                c0641Gd2 = AbstractC3523dF2.d(enumC0537Fd2, 0, g2, f2);
                                            } else if (ordinal == 1) {
                                                c0641Gd2 = null;
                                            } else {
                                                if (ordinal == 2) {
                                                    float f3 = g2 * 0.22f;
                                                    float f4 = f2;
                                                    c0641Gd22 = new C0641Gd2(f3, f4 * 0.8f, f3, f4 * 0.2f, 230L);
                                                } else if (ordinal == 3) {
                                                    float f5 = g2 * 0.5f;
                                                    float f6 = f2;
                                                    c0641Gd22 = new C0641Gd2(f5, f6 * 0.62f, f5, f6 * 0.12f, 300L);
                                                } else if (ordinal == 4) {
                                                    float f7 = g2 * 0.78f;
                                                    float f8 = f2;
                                                    c0641Gd22 = new C0641Gd2(f7, f8 * 0.86f, f7, f8 * 0.18f, 750L);
                                                } else {
                                                    if (ordinal != 5) {
                                                        throw new RuntimeException();
                                                    }
                                                    c0641Gd2 = AbstractC3523dF2.d(enumC0537Fd2, 2, g2, f2);
                                                }
                                                c0641Gd2 = c0641Gd22;
                                            }
                                        }
                                        if (c0641Gd2 == null) {
                                            return Boolean.FALSE;
                                        }
                                        File file3 = W5.a;
                                        int f9 = (int) (((c0641Gd2.b - c0641Gd2.d) * 100) / c1937Sq.f());
                                        StringBuilder sb = new StringBuilder("KEYGUARD swipe ");
                                        AbstractC6454oy.h(f9, uk19.N, " (", "% of the screen, ", sb);
                                        sb.append(c0641Gd2.e);
                                        sb.append("ms)");
                                        W5.c(sb.toString());
                                        c8512xC02.Q = cc02;
                                        c8512xC02.R = context2;
                                        c8512xC02.S = mayaAccessibilityService2;
                                        c8512xC02.T = c1937Sq;
                                        c8512xC02.U = enumC0537Fd2;
                                        c8512xC02.V = uk1;
                                        c8512xC02.W = list13;
                                        c8512xC02.X = it19;
                                        c8512xC02.Y = uk19;
                                        c8512xC02.Z = j5;
                                        c8512xC02.a0 = i28;
                                        i4 = i9;
                                        c8512xC02.b0 = i4;
                                        c8512xC02.c0 = i20;
                                        context3 = context2;
                                        c8512xC02.f0 = 1;
                                        Object f10 = cc02.f(c8512xC02, c0641Gd2, mayaAccessibilityService2);
                                        enumC7579tT = enumC7579tT4;
                                        if (f10 == enumC7579tT) {
                                            return enumC7579tT;
                                        }
                                        MayaAccessibilityService mayaAccessibilityService6 = mayaAccessibilityService2;
                                        obj2 = f10;
                                        i6 = i20;
                                        uk12 = uk19;
                                        c1937Sq2 = c1937Sq;
                                        i5 = i28;
                                        j = j5;
                                        it2 = it19;
                                        list = list13;
                                        mayaAccessibilityService3 = mayaAccessibilityService6;
                                        if (((Boolean) obj2).booleanValue()) {
                                            W5.c("KEYGUARD swipe not delivered");
                                            int i29 = i5 + 1;
                                            if (i29 >= 2) {
                                                return Boolean.FALSE;
                                            }
                                            mayaAccessibilityService2 = mayaAccessibilityService3;
                                            c1937Sq = c1937Sq2;
                                            i3 = i4;
                                            c0900Iq12 = c0900Iq1;
                                            enumC7579tT2 = enumC7579tT;
                                            it = it2;
                                            context2 = context3;
                                            i2 = i29;
                                            while (it.hasNext()) {
                                            }
                                        } else {
                                            i7 = i6;
                                            uk18 = uk1;
                                            cc03 = cc02;
                                            list2 = list;
                                            mayaAccessibilityService5 = mayaAccessibilityService3;
                                            enumC0537Fd22 = enumC0537Fd2;
                                            context4 = context3;
                                            uk13 = uk12;
                                            i8 = 0;
                                            List list122 = VK1.a;
                                            long j42 = i7 != 0 ? 2000L : 1100L;
                                            c8512xC02.Q = cc03;
                                            c8512xC02.R = context4;
                                            c8512xC02.S = mayaAccessibilityService5;
                                            c8512xC02.T = c1937Sq2;
                                            c8512xC02.U = enumC0537Fd22;
                                            c8512xC02.V = uk18;
                                            c8512xC02.W = list2;
                                            c8512xC02.X = it2;
                                            c8512xC02.Y = uk13;
                                            c8512xC02.Z = j;
                                            c8512xC02.a0 = i8;
                                            c8512xC02.b0 = i4;
                                            c8512xC02.c0 = i7;
                                            int i272 = i7;
                                            c8512xC02.f0 = 2;
                                            Context context72 = context4;
                                            b2 = cc03.b(mayaAccessibilityService5, j42, c8512xC02);
                                            if (b2 != enumC7579tT) {
                                            }
                                        }
                                    }
                                }
                                File file4 = W5.a;
                                AbstractC8195vw.u("KEYGUARD no prompt after ", list.size(), " moves");
                                return Boolean.FALSE;
                            }
                        } catch (Exception unused) {
                        }
                    }
                    File file5 = W5.a;
                    String str5 = uk17.N;
                    int i30 = i18 + 1;
                    long currentTimeMillis2 = System.currentTimeMillis() - j;
                    if (uk18 == null || (str4 = uk18.N) == null) {
                        str4 = "-";
                    }
                    StringBuilder q = AbstractC5894mj.q("KEYGUARD prompt up via=", i30, str5, " move=", " after_ms=");
                    q.append(currentTimeMillis2);
                    q.append(" remembered=");
                    q.append(str4);
                    W5.c(q.toString());
                    if (uk17 != uk18 && (r = c0900Iq1.r(context6)) != null && (edit = r.edit()) != null) {
                        SharedPreferences.Editor putString = edit.putString(str, uk17.N);
                        if (putString != null) {
                            putString.apply();
                        }
                    }
                    return Boolean.TRUE;
                }
                int i31 = c8512xC0.c0;
                int i32 = c8512xC0.b0;
                i5 = c8512xC0.a0;
                long j6 = c8512xC0.Z;
                UK1 uk110 = c8512xC0.Y;
                it2 = c8512xC0.X;
                List list15 = c8512xC0.W;
                UK1 uk111 = c8512xC0.V;
                EnumC0537Fd2 enumC0537Fd24 = c8512xC0.U;
                C1937Sq c1937Sq4 = c8512xC0.T;
                MayaAccessibilityService mayaAccessibilityService7 = c8512xC0.S;
                Context context8 = c8512xC0.R;
                CC0 cc05 = c8512xC0.Q;
                LX2.c(obj5);
                context3 = context8;
                uk1 = uk111;
                C8512xC0 c8512xC03 = c8512xC0;
                mayaAccessibilityService3 = mayaAccessibilityService7;
                cc02 = cc05;
                i6 = i31;
                str = "reveal_move";
                enumC0537Fd2 = enumC0537Fd24;
                i4 = i32;
                obj2 = obj5;
                enumC7579tT = enumC7579tT2;
                c1937Sq2 = c1937Sq4;
                c0900Iq1 = c0900Iq12;
                uk12 = uk110;
                c8512xC02 = c8512xC03;
                list = list15;
                j = j6;
                if (((Boolean) obj2).booleanValue()) {
                }
            }
        }
        cc0 = this;
        c8512xC0 = new C8512xC0(cc0, cs);
        Object obj52 = c8512xC0.d0;
        EnumC7579tT enumC7579tT22 = EnumC7579tT.N;
        i = c8512xC0.f0;
        C0900Iq1 c0900Iq122 = C0900Iq1.a;
        if (i != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0126 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(Context context, CS cs) {
        C8762yC0 c8762yC0;
        int i;
        boolean g2;
        CC0 cc0;
        MayaAccessibilityService mayaAccessibilityService;
        Object rk1;
        CC0 cc02;
        Context context2;
        boolean z;
        Context context3;
        CC0 cc03;
        if (cs instanceof C8762yC0) {
            c8762yC0 = (C8762yC0) cs;
            int i2 = c8762yC0.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c8762yC0.V = i2 - Integer.MIN_VALUE;
                Object obj = c8762yC0.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c8762yC0.V;
                C0900Iq1 c0900Iq1 = C0900Iq1.a;
                if (i != 0) {
                    LX2.c(obj);
                    if (!c0900Iq1.a(context)) {
                        return new C7512tC0(false, "This phone can't store the credential securely (its keystore isn't working), so the feature is off. Keeping a pattern or PIN unencrypted is not a trade worth making.");
                    }
                    c0900Iq1.s(context);
                    boolean f2 = c0900Iq1.f(context);
                    g2 = c0900Iq1.g(context);
                    if (!f2 && !g2) {
                        return new C7512tC0(false, "Save a pattern or a PIN first.");
                    }
                    if (!c0900Iq1.k(context)) {
                        return new C7512tC0(false, "Turn the feature on first.");
                    }
                    try {
                        Object systemService = context.getSystemService("keyguard");
                        KeyguardManager keyguardManager = systemService instanceof KeyguardManager ? (KeyguardManager) systemService : null;
                        if (keyguardManager != null) {
                            if (keyguardManager.isDeviceSecure()) {
                                C3707e c3707e = C3707e.a;
                                c8762yC0.Q = this;
                                c8762yC0.R = context;
                                c8762yC0.S = g2;
                                c8762yC0.V = 1;
                                obj = C3707e.a.a(2500L, c8762yC0);
                                if (obj == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                cc0 = this;
                            }
                        }
                    } catch (Exception unused) {
                    }
                    return new C7512tC0(false, "This phone has no screen lock, so there is nothing to test.");
                }
                if (i == 1) {
                    boolean z2 = c8762yC0.S;
                    Context context4 = c8762yC0.R;
                    cc0 = c8762yC0.Q;
                    LX2.c(obj);
                    g2 = z2;
                    context = context4;
                } else {
                    if (i != 2) {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        z = c8762yC0.S;
                        context3 = c8762yC0.R;
                        cc03 = c8762yC0.Q;
                        LX2.c(obj);
                        if (!((Boolean) obj).booleanValue()) {
                            return new C7512tC0(true, "Worked — Maya unlocked the phone on her own.");
                        }
                        String p = c0900Iq1.p(context3);
                        if (p == null) {
                            EnumC7262sC0 enumC7262sC0 = c;
                            cc03.getClass();
                            p = enumC7262sC0 == EnumC7262sC0.R ? "The unlock prompt never came up, so nothing was drawn or typed — your pattern or PIN is not the problem. Set the swipe under Fine-tuning to a longer one and test again." : enumC7262sC0 == EnumC7262sC0.S ? "Android refused the gesture, so nothing reached the lock screen. Turn Maya's accessibility service off and on again, then test." : z ? "The phone didn't open. Check the PIN matches the one set on this phone. If it does, this ROM's keypad isn't visible to Maya — worth reporting." : "The phone didn't open. Slow the drawing speed, or move the grid to where the real dots appear, then test again. Also check the pattern matches the one set on this phone.";
                        }
                        return new C7512tC0(false, p);
                    }
                    z = c8762yC0.S;
                    context2 = c8762yC0.R;
                    cc02 = c8762yC0.Q;
                    LX2.c(obj);
                    c = null;
                    C5435kt0 c5435kt0 = UnlockActivity.O;
                    c8762yC0.Q = cc02;
                    c8762yC0.R = context2;
                    c8762yC0.S = z;
                    c8762yC0.V = 3;
                    obj = UnlockActivity.O.t(context2, true, null, c8762yC0);
                    if (obj != enumC7579tT) {
                        return enumC7579tT;
                    }
                    context3 = context2;
                    cc03 = cc02;
                    if (!((Boolean) obj).booleanValue()) {
                    }
                }
                mayaAccessibilityService = (MayaAccessibilityService) obj;
                if (mayaAccessibilityService != null) {
                    C3707e c3707e2 = C3707e.a;
                    return new C7512tC0(false, C3707e.e(context));
                }
                if (Build.VERSION.SDK_INT < 28) {
                    return new C7512tC0(false, "This Android version won't let Maya lock the screen herself. Lock it with the power button, then say “Maya, phone unlock karo”.");
                }
                try {
                    rk1 = Boolean.valueOf(mayaAccessibilityService.performGlobalAction(8));
                } catch (Throwable th) {
                    rk1 = new RK1(th);
                }
                Object obj2 = Boolean.FALSE;
                if (rk1 instanceof RK1) {
                    rk1 = obj2;
                }
                if (!((Boolean) rk1).booleanValue()) {
                    return new C7512tC0(false, "The screen wouldn't lock, so the test couldn't run.");
                }
                c8762yC0.Q = cc0;
                c8762yC0.R = context;
                c8762yC0.S = g2;
                c8762yC0.V = 2;
                if (AbstractC4040fJ2.d(1600L, c8762yC0) == enumC7579tT) {
                    return enumC7579tT;
                }
                cc02 = cc0;
                boolean z3 = g2;
                context2 = context;
                z = z3;
                c = null;
                C5435kt0 c5435kt02 = UnlockActivity.O;
                c8762yC0.Q = cc02;
                c8762yC0.R = context2;
                c8762yC0.S = z;
                c8762yC0.V = 3;
                obj = UnlockActivity.O.t(context2, true, null, c8762yC0);
                if (obj != enumC7579tT) {
                }
            }
        }
        c8762yC0 = new C8762yC0(this, cs);
        Object obj3 = c8762yC0.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c8762yC0.V;
        C0900Iq1 c0900Iq12 = C0900Iq1.a;
        if (i != 0) {
        }
        mayaAccessibilityService = (MayaAccessibilityService) obj3;
        if (mayaAccessibilityService != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(CS cs, C0641Gd2 c0641Gd2, MayaAccessibilityService mayaAccessibilityService) {
        C9012zC0 c9012zC0;
        int i;
        Boolean bool;
        boolean z;
        if (cs instanceof C9012zC0) {
            c9012zC0 = (C9012zC0) cs;
            int i2 = c9012zC0.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c9012zC0.T = i2 - Integer.MIN_VALUE;
                Object obj = c9012zC0.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c9012zC0.T;
                if (i != 0) {
                    LX2.c(obj);
                    long j = c0641Gd2.e + 3000;
                    BC0 bc0 = new BC0(null, c0641Gd2, mayaAccessibilityService);
                    c9012zC0.getClass();
                    c9012zC0.Q = c0641Gd2;
                    c9012zC0.T = 1;
                    obj = AbstractC6067nP2.e(j, bc0, c9012zC0);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c0641Gd2 = c9012zC0.Q;
                    LX2.c(obj);
                }
                bool = (Boolean) obj;
                if (bool == null) {
                    z = bool.booleanValue();
                } else {
                    File file = W5.a;
                    W5.c("KEYGUARD swipe callback never came (" + c0641Gd2.e + "ms stroke)");
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        }
        c9012zC0 = new C9012zC0(this, cs);
        Object obj2 = c9012zC0.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c9012zC0.T;
        if (i != 0) {
        }
        bool = (Boolean) obj2;
        if (bool == null) {
        }
        return Boolean.valueOf(z);
    }
}
