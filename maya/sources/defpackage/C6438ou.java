package defpackage;

import android.content.Context;
import android.media.AudioManager;
import android.os.Build;
import android.telecom.TelecomManager;
import android.telephony.TelephonyManager;
import com.getmaya.android.automation.MayaAccessibilityService;
import com.getmaya.android.core.MayaForegroundService;
import java.util.Iterator;
import java.util.List;

/* renamed from: ou, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6438ou {
    public static final C6438ou a = new Object();
    public static final List b = TK.m("End call", "End", "Hang up", "कॉल समाप्त", "काटें");
    public static final List c = TK.m("Decline", "Reject", "Dismiss", "अस्वीकार", "काटें");

    public static int b(Context context) {
        Object rk1;
        Object systemService = context.getSystemService("audio");
        AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
        if (audioManager == null) {
            return -1;
        }
        try {
            rk1 = Integer.valueOf(audioManager.getMode());
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = -1;
        }
        return ((Number) rk1).intValue();
    }

    public static boolean c(Context context) {
        Object rk1;
        Object rk12;
        Object systemService = context.getSystemService("audio");
        AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
        if (audioManager == null) {
            return true;
        }
        try {
            rk1 = Integer.valueOf(audioManager.getMode());
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = -1;
        }
        int intValue = ((Number) rk1).intValue();
        try {
            rk12 = Boolean.valueOf(MayaForegroundService.E5.N.getValue() != EnumC5732m41.N);
        } catch (Throwable th2) {
            rk12 = new RK1(th2);
        }
        Object obj = Boolean.FALSE;
        if (rk12 instanceof RK1) {
            rk12 = obj;
        }
        boolean booleanValue = ((Boolean) rk12).booleanValue();
        Integer f = f(context);
        if (f != null) {
            if (f.intValue() != 0) {
                return true;
            }
        } else if (intValue != 0 && (intValue == 1 || intValue == 2 || intValue != 3 || !booleanValue)) {
            return true;
        }
        return false;
    }

    public static C5688lu d(Context context, boolean z) {
        boolean endCall;
        C5688lu c5688lu;
        if (RQ2.b(context, "android.permission.ANSWER_PHONE_CALLS") != 0) {
            return new C5688lu("Phone call permission (Answer phone calls) is OFF — enable it from the app's Permissions screen first.", "needs_permission", false);
        }
        Object systemService = context.getSystemService("telecom");
        TelecomManager telecomManager = systemService instanceof TelecomManager ? (TelecomManager) systemService : null;
        if (telecomManager == null) {
            return new C5688lu("Telecom service unavailable on this device.", "blocked_by_os", false);
        }
        if (Build.VERSION.SDK_INT < 28) {
            return new C5688lu("Ending calls programmatically needs Android 9 or newer.", "blocked_by_os", false);
        }
        if (!c(context)) {
            return new C5688lu(z ? "Koi call aa hi nahi rahi thi." : "Abhi koi call chal hi nahi rahi.", "nothing_to_do", false);
        }
        try {
            endCall = telecomManager.endCall();
            if (endCall) {
                c5688lu = new C5688lu(z ? "Call rejected." : "Call ended.", null, true);
            } else {
                c5688lu = new C5688lu("Phone ne call kaatne nahi di — is ROM pe Maya ko ye permission nahi hai.", "blocked_by_os", false);
            }
            return c5688lu;
        } catch (Exception e) {
            return new C5688lu(AbstractC5894mj.s("Could not end the call: ", e.getMessage()), "error", false);
        }
    }

    public static Integer f(Context context) {
        Object rk1;
        if (RQ2.b(context, "android.permission.READ_PHONE_STATE") != 0) {
            return null;
        }
        Object systemService = context.getSystemService("phone");
        TelephonyManager telephonyManager = systemService instanceof TelephonyManager ? (TelephonyManager) systemService : null;
        if (telephonyManager == null) {
            return null;
        }
        try {
            rk1 = Integer.valueOf(telephonyManager.getCallState());
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        return (Integer) (rk1 instanceof RK1 ? null : rk1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x0075, code lost:
    
        if (r2.intValue() == 1) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Context context, EnumC0710Gv enumC0710Gv, CS cs) {
        C5938mu c5938mu;
        int i;
        EnumC6442ov enumC6442ov;
        C6438ou c6438ou;
        Integer f;
        Boolean bool;
        if (cs instanceof C5938mu) {
            c5938mu = (C5938mu) cs;
            int i2 = c5938mu.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c5938mu.W = i2 - Integer.MIN_VALUE;
                Object obj = c5938mu.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c5938mu.W;
                EnumC6442ov enumC6442ov2 = EnumC6442ov.N;
                if (i != 0) {
                    LX2.c(obj);
                    if (RQ2.b(context, "android.permission.ANSWER_PHONE_CALLS") != 0) {
                        return new C5688lu("Phone call permission (Answer phone calls) is OFF — enable it from the app's Permissions screen first.", "needs_permission", false);
                    }
                    Object systemService = context.getSystemService("telecom");
                    TelecomManager telecomManager = systemService instanceof TelecomManager ? (TelecomManager) systemService : null;
                    if (telecomManager == null) {
                        return new C5688lu("Telecom service unavailable on this device.", "blocked_by_os", false);
                    }
                    Integer f2 = f(context);
                    int b2 = b(context);
                    EnumC6442ov enumC6442ov3 = EnumC6442ov.O;
                    if (f2 == null) {
                        if (b2 != 0) {
                            if (b2 != 1) {
                                enumC6442ov = EnumC6442ov.P;
                            }
                            enumC6442ov = enumC6442ov2;
                        }
                        enumC6442ov = enumC6442ov3;
                    }
                    if (enumC6442ov == enumC6442ov3) {
                        return new C5688lu("Abhi koi call ring nahi ho rahi — kuch uthaya nahi. Chup mat ho jao, normal baat jaari rakho. (Agar user ne call ke baare me kuch nahi bola tha to ye tool galti se chala — us par kuch mat bolo.)", "nothing_to_do", false);
                    }
                    try {
                        telecomManager.acceptRingingCall();
                        c5938mu.Q = this;
                        c5938mu.R = context;
                        c5938mu.S = enumC0710Gv;
                        c5938mu.T = enumC6442ov;
                        c5938mu.W = 1;
                        if (AbstractC4040fJ2.d(900L, c5938mu) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c6438ou = this;
                    } catch (Exception e) {
                        return new C5688lu(AbstractC5894mj.s("Could not answer the call: ", e.getMessage()), "error", false);
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    EnumC6442ov enumC6442ov4 = c5938mu.T;
                    enumC0710Gv = c5938mu.S;
                    Context context2 = c5938mu.R;
                    c6438ou = c5938mu.Q;
                    LX2.c(obj);
                    enumC6442ov = enumC6442ov4;
                    context = context2;
                }
                c6438ou.getClass();
                f = f(context);
                int b3 = b(context);
                if (f == null) {
                    bool = Boolean.valueOf(f.intValue() == 2);
                } else {
                    bool = (b3 == 0 || b3 == 1) ? Boolean.FALSE : b3 != 2 ? null : Boolean.TRUE;
                }
                if (!TX2.b(bool, Boolean.TRUE)) {
                    C0398Dv c0398Dv = C0398Dv.a;
                    C0398Dv.a(context, enumC0710Gv);
                    return new C5688lu("Call answered. IMPORTANT: ab tum BILKUL CHUP raho — koi confirmation line mat bolo, kuch bhi mat bolo jab tak call khatam na ho jaye. Boss ab caller se baat kar rahe hain.", null, true);
                }
                if (TX2.b(bool, Boolean.FALSE)) {
                    return new C5688lu(enumC6442ov == enumC6442ov2 ? "Call uthane ki koshish ki par phone ne nahi uthayi — ho sakta hai call kat gayi ho ya ye ROM Maya ko uthane nahi deta. User se bolo khud utha le." : "Koi call connect nahi hui — shayad koi call aa hi nahi rahi thi. Normal baat jaari rakho.", enumC6442ov == enumC6442ov2 ? "blocked_by_os" : "nothing_to_do", false);
                }
                if (bool != null) {
                    throw new RuntimeException();
                }
                if (enumC6442ov == enumC6442ov2) {
                    C0398Dv c0398Dv2 = C0398Dv.a;
                    C0398Dv.a(context, enumC0710Gv);
                }
                return new C5688lu("Call uthane ka command bhej diya, par phone ye nahi bata raha ki call connect hui ya nahi. Agar user caller se baat kar raha hai to beech me mat bolo; agar koi call thi hi nahi to normal baat jaari rakho.", null, enumC6442ov == enumC6442ov2);
            }
        }
        c5938mu = new C5938mu(this, cs);
        Object obj2 = c5938mu.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c5938mu.W;
        EnumC6442ov enumC6442ov22 = EnumC6442ov.N;
        if (i != 0) {
        }
        c6438ou.getClass();
        f = f(context);
        int b32 = b(context);
        if (f == null) {
        }
        if (!TX2.b(bool, Boolean.TRUE)) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00e5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(CS cs, Context context, boolean z) {
        C6188nu c6188nu;
        int i;
        C4831iT0 c4831iT0;
        Object rk1;
        boolean booleanValue;
        Object rk12;
        Object rk13;
        C6438ou c6438ou;
        if (cs instanceof C6188nu) {
            c6188nu = (C6188nu) cs;
            int i2 = c6188nu.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c6188nu.V = i2 - Integer.MIN_VALUE;
                Object obj = c6188nu.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c6188nu.V;
                if (i != 0) {
                    LX2.c(obj);
                    C5688lu d = d(context, z);
                    if (d.a || !TX2.b(d.c, "blocked_by_os") || !c(context)) {
                        return d;
                    }
                    C3707e c3707e = C3707e.a;
                    MayaAccessibilityService mayaAccessibilityService = MayaAccessibilityService.U;
                    MayaAccessibilityService mayaAccessibilityService2 = MayaAccessibilityService.U;
                    if (mayaAccessibilityService2 != null) {
                        if (!z && Build.VERSION.SDK_INT >= 31) {
                            try {
                                rk13 = Boolean.valueOf(mayaAccessibilityService2.performGlobalAction(10));
                            } catch (Throwable th) {
                                rk13 = new RK1(th);
                            }
                            Object obj2 = Boolean.FALSE;
                            if (rk13 instanceof RK1) {
                                rk13 = obj2;
                            }
                            if (((Boolean) rk13).booleanValue()) {
                                booleanValue = true;
                                if (!booleanValue) {
                                    return d;
                                }
                                c6188nu.Q = this;
                                c6188nu.R = context;
                                c6188nu.S = z;
                                c6188nu.V = 1;
                                if (AbstractC4040fJ2.d(1500L, c6188nu) == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                c6438ou = this;
                            }
                        }
                        Iterator it = (z ? c : b).iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                c4831iT0 = null;
                                break;
                            }
                            try {
                                rk12 = (C4831iT0) SK.M(mayaAccessibilityService2.z((String) it.next()));
                            } catch (Throwable th2) {
                                rk12 = new RK1(th2);
                            }
                            if (rk12 instanceof RK1) {
                                rk12 = null;
                            }
                            c4831iT0 = (C4831iT0) rk12;
                            if (c4831iT0 != null) {
                                break;
                            }
                        }
                        if (c4831iT0 != null) {
                            try {
                                rk1 = Boolean.valueOf(mayaAccessibilityService2.g(c4831iT0.a));
                            } catch (Throwable th3) {
                                rk1 = new RK1(th3);
                            }
                            Object obj3 = Boolean.FALSE;
                            if (rk1 instanceof RK1) {
                                rk1 = obj3;
                            }
                            booleanValue = ((Boolean) rk1).booleanValue();
                            if (!booleanValue) {
                            }
                        }
                    }
                    booleanValue = false;
                    if (!booleanValue) {
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    z = c6188nu.S;
                    context = c6188nu.R;
                    c6438ou = c6188nu.Q;
                    LX2.c(obj);
                }
                c6438ou.getClass();
                if (c(context)) {
                    return new C5688lu(z ? "Call reject kar di (screen se)." : "Call kaat di (screen se).", null, true);
                }
                return new C5688lu("Phone ne call kaatne nahi di — screen pe bhi button nahi mila. Khud kaat do.", "blocked_by_os", false);
            }
        }
        c6188nu = new C6188nu(this, cs);
        Object obj4 = c6188nu.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c6188nu.V;
        if (i != 0) {
        }
        c6438ou.getClass();
        if (c(context)) {
        }
    }
}
