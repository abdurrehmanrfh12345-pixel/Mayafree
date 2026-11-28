package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Resources;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.os.Build;
import android.os.SystemClock;
import android.telecom.TelecomManager;
import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;
import com.getmaya.android.automation.MayaNotificationListener;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: Dv, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0398Dv {
    public static volatile M c;
    public static volatile boolean d;
    public static final C0398Dv a = new Object();
    public static final AS b = AbstractC5815mP0.a(AbstractC6588pV.c(AbstractC5565lP0.a(), AbstractC7349sY.a));
    public static final Set e = AbstractC7835uU1.h(3, 4, 7, 22, 23, 26);

    public static void a(Context context, EnumC0710Gv enumC0710Gv) {
        Context applicationContext = context.getApplicationContext();
        M m = c;
        if (m != null) {
            m.g(null);
        }
        c = KX2.d(b, null, 0, new C8441wv(applicationContext, enumC0710Gv, null), 3);
    }

    public static void d(Context context) {
        M m = c;
        if (m != null) {
            m.g(null);
        }
        c = null;
        if (d) {
            d = false;
            try {
                Object systemService = context.getSystemService("audio");
                AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
                if (audioManager == null) {
                    return;
                }
                if (Build.VERSION.SDK_INT >= 31) {
                    audioManager.clearCommunicationDevice();
                }
                audioManager.setSpeakerphoneOn(false);
            } catch (Exception unused) {
            }
        }
    }

    public static boolean e(MayaAccessibilityService mayaAccessibilityService, C6942qv c6942qv) {
        Object rk1;
        try {
            rk1 = Boolean.valueOf(mayaAccessibilityService.g(c6942qv.a));
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Object obj = Boolean.FALSE;
        if (rk1 instanceof RK1) {
            rk1 = obj;
        }
        return ((Boolean) rk1).booleanValue();
    }

    public static boolean f(Context context) {
        try {
            return context.getApplicationContext().getSharedPreferences("maya_call_speaker", 0).getBoolean("speaker_after_dial", true);
        } catch (Exception unused) {
            return true;
        }
    }

    public static final Set g(Resources resources, String str, String... strArr) {
        Object rk1;
        if (resources == null) {
            return M30.N;
        }
        ArrayList arrayList = new ArrayList();
        for (String str2 : strArr) {
            try {
                int identifier = resources.getIdentifier(str2, "string", str);
                rk1 = identifier == 0 ? null : resources.getString(identifier);
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            String str3 = (String) (rk1 instanceof RK1 ? null : rk1);
            if (str3 != null) {
                arrayList.add(str3);
            }
        }
        return SK.t0(arrayList);
    }

    public static boolean h(Context context) {
        try {
            return context.getApplicationContext().getSharedPreferences("maya_call_speaker", 0).getBoolean("speaker_after_answer", false);
        } catch (Exception unused) {
            return false;
        }
    }

    public static int i(AudioManager audioManager) {
        Object rk1;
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

    public static boolean j(AudioManager audioManager) {
        Object rk1;
        boolean isSpeakerphoneOn;
        AudioDeviceInfo communicationDevice;
        try {
            if (Build.VERSION.SDK_INT >= 31) {
                communicationDevice = audioManager.getCommunicationDevice();
                isSpeakerphoneOn = false;
                if (communicationDevice != null && communicationDevice.getType() == 2) {
                    isSpeakerphoneOn = true;
                }
            } else {
                isSpeakerphoneOn = audioManager.isSpeakerphoneOn();
            }
            rk1 = Boolean.valueOf(isSpeakerphoneOn);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Object obj = Boolean.FALSE;
        if (rk1 instanceof RK1) {
            rk1 = obj;
        }
        return ((Boolean) rk1).booleanValue();
    }

    public static void m(Context context, boolean z) {
        try {
            context.getApplicationContext().getSharedPreferences("maya_call_speaker", 0).edit().putBoolean("speaker_after_answer", z).apply();
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x0122, code lost:
    
        r3 = new defpackage.C6942qv(r4, r5);
     */
    /* JADX WARN: Removed duplicated region for block: B:109:0x011e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0119 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0093 A[Catch: all -> 0x0016, TryCatch #0 {all -> 0x0016, blocks: (B:3:0x0002, B:13:0x000b, B:15:0x0011, B:18:0x001e, B:21:0x002d, B:22:0x0038, B:24:0x003e, B:30:0x0052, B:32:0x0058, B:42:0x006c, B:44:0x0073, B:48:0x007d, B:50:0x0083, B:54:0x008d, B:56:0x0093, B:58:0x009a, B:60:0x00a0, B:61:0x00a6, B:63:0x00ac, B:64:0x00b2, B:65:0x00c9, B:68:0x00d3, B:72:0x00ff, B:73:0x00e2, B:81:0x00f0, B:90:0x0103, B:91:0x0109, B:93:0x010f, B:97:0x011a, B:107:0x0122, B:103:0x012a, B:121:0x005f), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a0 A[Catch: all -> 0x0016, TryCatch #0 {all -> 0x0016, blocks: (B:3:0x0002, B:13:0x000b, B:15:0x0011, B:18:0x001e, B:21:0x002d, B:22:0x0038, B:24:0x003e, B:30:0x0052, B:32:0x0058, B:42:0x006c, B:44:0x0073, B:48:0x007d, B:50:0x0083, B:54:0x008d, B:56:0x0093, B:58:0x009a, B:60:0x00a0, B:61:0x00a6, B:63:0x00ac, B:64:0x00b2, B:65:0x00c9, B:68:0x00d3, B:72:0x00ff, B:73:0x00e2, B:81:0x00f0, B:90:0x0103, B:91:0x0109, B:93:0x010f, B:97:0x011a, B:107:0x0122, B:103:0x012a, B:121:0x005f), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ac A[Catch: all -> 0x0016, TryCatch #0 {all -> 0x0016, blocks: (B:3:0x0002, B:13:0x000b, B:15:0x0011, B:18:0x001e, B:21:0x002d, B:22:0x0038, B:24:0x003e, B:30:0x0052, B:32:0x0058, B:42:0x006c, B:44:0x0073, B:48:0x007d, B:50:0x0083, B:54:0x008d, B:56:0x0093, B:58:0x009a, B:60:0x00a0, B:61:0x00a6, B:63:0x00ac, B:64:0x00b2, B:65:0x00c9, B:68:0x00d3, B:72:0x00ff, B:73:0x00e2, B:81:0x00f0, B:90:0x0103, B:91:0x0109, B:93:0x010f, B:97:0x011a, B:107:0x0122, B:103:0x012a, B:121:0x005f), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d3 A[Catch: all -> 0x0016, TRY_ENTER, TryCatch #0 {all -> 0x0016, blocks: (B:3:0x0002, B:13:0x000b, B:15:0x0011, B:18:0x001e, B:21:0x002d, B:22:0x0038, B:24:0x003e, B:30:0x0052, B:32:0x0058, B:42:0x006c, B:44:0x0073, B:48:0x007d, B:50:0x0083, B:54:0x008d, B:56:0x0093, B:58:0x009a, B:60:0x00a0, B:61:0x00a6, B:63:0x00ac, B:64:0x00b2, B:65:0x00c9, B:68:0x00d3, B:72:0x00ff, B:73:0x00e2, B:81:0x00f0, B:90:0x0103, B:91:0x0109, B:93:0x010f, B:97:0x011a, B:107:0x0122, B:103:0x012a, B:121:0x005f), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0103 A[EDGE_INSN: B:89:0x0103->B:90:0x0103 BREAK  A[LOOP:2: B:65:0x00c9->B:72:0x00ff], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x010f A[Catch: all -> 0x0016, TryCatch #0 {all -> 0x0016, blocks: (B:3:0x0002, B:13:0x000b, B:15:0x0011, B:18:0x001e, B:21:0x002d, B:22:0x0038, B:24:0x003e, B:30:0x0052, B:32:0x0058, B:42:0x006c, B:44:0x0073, B:48:0x007d, B:50:0x0083, B:54:0x008d, B:56:0x0093, B:58:0x009a, B:60:0x00a0, B:61:0x00a6, B:63:0x00ac, B:64:0x00b2, B:65:0x00c9, B:68:0x00d3, B:72:0x00ff, B:73:0x00e2, B:81:0x00f0, B:90:0x0103, B:91:0x0109, B:93:0x010f, B:97:0x011a, B:107:0x0122, B:103:0x012a, B:121:0x005f), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0120 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C6942qv n(MayaAccessibilityService mayaAccessibilityService, InterfaceC0543Ff0 interfaceC0543Ff0, K72 k72) {
        Object rk1;
        AccessibilityNodeInfo rootInActiveWindow;
        boolean z;
        boolean z2;
        ArrayList arrayList;
        Iterator it;
        boolean hasNext;
        M72 m72;
        M72 m722;
        Iterator it2;
        Object obj;
        M72 m723;
        try {
            rootInActiveWindow = mayaAccessibilityService.getRootInActiveWindow();
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rootInActiveWindow != null) {
            CharSequence packageName = rootInActiveWindow.getPackageName();
            String obj2 = packageName != null ? packageName.toString() : null;
            if (obj2 == null) {
                obj2 = "";
            }
            if (((Boolean) interfaceC0543Ff0.l(obj2)).booleanValue()) {
                Iterator it3 = mayaAccessibilityService.i(C2908ao.d0).iterator();
                rk1 = null;
                while (true) {
                    if (!it3.hasNext()) {
                        break;
                    }
                    AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) it3.next();
                    if (mayaAccessibilityService.y(accessibilityNodeInfo)) {
                        AccessibilityNodeInfo accessibilityNodeInfo2 = accessibilityNodeInfo;
                        for (int i = 0; accessibilityNodeInfo2 != null && i <= 3; i++) {
                            if (accessibilityNodeInfo2.isClickable() && accessibilityNodeInfo2.isEnabled()) {
                                break;
                            }
                            accessibilityNodeInfo2 = accessibilityNodeInfo2.getParent();
                        }
                        accessibilityNodeInfo2 = null;
                        if (accessibilityNodeInfo2 != null) {
                            if (!accessibilityNodeInfo.isCheckable() && !accessibilityNodeInfo2.isCheckable()) {
                                z = false;
                                if (!accessibilityNodeInfo.isChecked() && !accessibilityNodeInfo2.isChecked()) {
                                    z2 = false;
                                    boolean z3 = !accessibilityNodeInfo.isSelected() || accessibilityNodeInfo2.isSelected();
                                    CharSequence text = accessibilityNodeInfo.getText();
                                    String obj3 = text == null ? text.toString() : null;
                                    CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
                                    List m = TK.m(obj3, contentDescription == null ? contentDescription.toString() : null);
                                    arrayList = new ArrayList(UK.t(m, 10));
                                    it = m.iterator();
                                    while (true) {
                                        hasNext = it.hasNext();
                                        m72 = M72.P;
                                        m722 = M72.Q;
                                        if (hasNext) {
                                            break;
                                        }
                                        int c2 = N72.c((String) it.next(), k72);
                                        if (c2 != 1) {
                                            m722 = M72.O;
                                            M72 m724 = M72.N;
                                            if (!z) {
                                                if (!z3) {
                                                    int C = AbstractC8195vw.C(c2);
                                                    if (C == 2) {
                                                        m72 = m724;
                                                    } else if (C == 3) {
                                                        m72 = m722;
                                                    }
                                                    m722 = m72;
                                                }
                                                m722 = m724;
                                            } else if (z2) {
                                                m722 = m724;
                                            }
                                        }
                                        arrayList.add(m722);
                                    }
                                    it2 = arrayList.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            obj = null;
                                            break;
                                        }
                                        obj = it2.next();
                                        if (((M72) obj) != m722) {
                                            break;
                                        }
                                    }
                                    m723 = (M72) obj;
                                    if (m723 != null) {
                                        if (m723 != m72) {
                                            break;
                                        }
                                        if (rk1 == null) {
                                            rk1 = new C6942qv(accessibilityNodeInfo, m723);
                                        }
                                    }
                                }
                                z2 = true;
                                if (accessibilityNodeInfo.isSelected()) {
                                }
                                CharSequence text2 = accessibilityNodeInfo.getText();
                                if (text2 == null) {
                                }
                                CharSequence contentDescription2 = accessibilityNodeInfo.getContentDescription();
                                List m2 = TK.m(obj3, contentDescription2 == null ? contentDescription2.toString() : null);
                                arrayList = new ArrayList(UK.t(m2, 10));
                                it = m2.iterator();
                                while (true) {
                                    hasNext = it.hasNext();
                                    m72 = M72.P;
                                    m722 = M72.Q;
                                    if (hasNext) {
                                    }
                                    arrayList.add(m722);
                                }
                                it2 = arrayList.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                    }
                                }
                                m723 = (M72) obj;
                                if (m723 != null) {
                                }
                            }
                            z = true;
                            if (!accessibilityNodeInfo.isChecked()) {
                                z2 = false;
                                if (accessibilityNodeInfo.isSelected()) {
                                }
                                CharSequence text22 = accessibilityNodeInfo.getText();
                                if (text22 == null) {
                                }
                                CharSequence contentDescription22 = accessibilityNodeInfo.getContentDescription();
                                List m22 = TK.m(obj3, contentDescription22 == null ? contentDescription22.toString() : null);
                                arrayList = new ArrayList(UK.t(m22, 10));
                                it = m22.iterator();
                                while (true) {
                                    hasNext = it.hasNext();
                                    m72 = M72.P;
                                    m722 = M72.Q;
                                    if (hasNext) {
                                    }
                                    arrayList.add(m722);
                                }
                                it2 = arrayList.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                    }
                                }
                                m723 = (M72) obj;
                                if (m723 != null) {
                                }
                            }
                            z2 = true;
                            if (accessibilityNodeInfo.isSelected()) {
                            }
                            CharSequence text222 = accessibilityNodeInfo.getText();
                            if (text222 == null) {
                            }
                            CharSequence contentDescription222 = accessibilityNodeInfo.getContentDescription();
                            List m222 = TK.m(obj3, contentDescription222 == null ? contentDescription222.toString() : null);
                            arrayList = new ArrayList(UK.t(m222, 10));
                            it = m222.iterator();
                            while (true) {
                                hasNext = it.hasNext();
                                m72 = M72.P;
                                m722 = M72.Q;
                                if (hasNext) {
                                }
                                arrayList.add(m722);
                            }
                            it2 = arrayList.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                }
                            }
                            m723 = (M72) obj;
                            if (m723 != null) {
                            }
                        }
                    }
                }
                return (C6942qv) (!(rk1 instanceof RK1) ? null : rk1);
            }
        }
        rk1 = null;
        return (C6942qv) (!(rk1 instanceof RK1) ? null : rk1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00a3 -> B:10:0x00a6). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Context context, AudioManager audioManager, CS cs) {
        C8941yv c8941yv;
        int i;
        int i2;
        SG1 obj;
        AudioManager audioManager2;
        Context context2;
        int i3;
        Boolean bool;
        if (cs instanceof C8941yv) {
            c8941yv = (C8941yv) cs;
            int i4 = c8941yv.X;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c8941yv.X = i4 - Integer.MIN_VALUE;
                Object obj2 = c8941yv.V;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c8941yv.X;
                if (i != 0) {
                    LX2.c(obj2);
                    i2 = 34;
                    obj = new Object();
                    audioManager2 = audioManager;
                    context2 = context;
                    i3 = 0;
                    if (i3 < i2) {
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i3 = c8941yv.U;
                    int i5 = c8941yv.T;
                    SG1 sg1 = c8941yv.S;
                    AudioManager audioManager3 = c8941yv.R;
                    Context context3 = c8941yv.Q;
                    LX2.c(obj2);
                    audioManager2 = audioManager3;
                    SG1 sg12 = sg1;
                    i2 = i5;
                    context2 = context3;
                    i3++;
                    obj = sg12;
                    if (i3 < i2) {
                        C6438ou c6438ou = C6438ou.a;
                        Integer f = C6438ou.f(context2);
                        int i6 = i(audioManager2);
                        if (f == null) {
                            bool = (i6 == 0 || i6 == 1) ? Boolean.FALSE : i6 != 2 ? null : Boolean.TRUE;
                        } else {
                            bool = Boolean.valueOf(f.intValue() == 2);
                        }
                        Boolean bool2 = Boolean.TRUE;
                        if (TX2.b(bool, bool2)) {
                            return bool2;
                        }
                        if (bool == null) {
                            int i7 = obj.N + 1;
                            obj.N = i7;
                            if (i7 >= 10) {
                                return bool2;
                            }
                        } else {
                            bool.equals(Boolean.FALSE);
                        }
                        c8941yv.Q = context2;
                        c8941yv.R = audioManager2;
                        c8941yv.S = obj;
                        c8941yv.T = i2;
                        c8941yv.U = i3;
                        c8941yv.X = 1;
                        sg12 = obj;
                        if (AbstractC4040fJ2.d(150L, c8941yv) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        i3++;
                        obj = sg12;
                        if (i3 < i2) {
                            return Boolean.FALSE;
                        }
                    }
                }
            }
        }
        c8941yv = new C8941yv(this, cs);
        Object obj22 = c8941yv.V;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c8941yv.X;
        if (i != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0049 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(AudioManager audioManager, long j, CS cs) {
        C9191zv c9191zv;
        EnumC7579tT enumC7579tT;
        int i;
        long elapsedRealtime;
        C0398Dv c0398Dv;
        if (cs instanceof C9191zv) {
            c9191zv = (C9191zv) cs;
            int i2 = c9191zv.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c9191zv.V = i2 - Integer.MIN_VALUE;
                Object obj = c9191zv.T;
                enumC7579tT = EnumC7579tT.N;
                i = c9191zv.V;
                if (i != 0) {
                    LX2.c(obj);
                    elapsedRealtime = SystemClock.elapsedRealtime() + j;
                    c0398Dv = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    long j2 = c9191zv.S;
                    AudioManager audioManager2 = c9191zv.R;
                    c0398Dv = c9191zv.Q;
                    LX2.c(obj);
                    elapsedRealtime = j2;
                    audioManager = audioManager2;
                }
                do {
                    c0398Dv.getClass();
                    if (!j(audioManager)) {
                        return Boolean.TRUE;
                    }
                    if (SystemClock.elapsedRealtime() >= elapsedRealtime) {
                        return Boolean.FALSE;
                    }
                    c9191zv.Q = c0398Dv;
                    c9191zv.R = audioManager;
                    c9191zv.S = elapsedRealtime;
                    c9191zv.V = 1;
                } while (AbstractC4040fJ2.d(100L, c9191zv) != enumC7579tT);
                return enumC7579tT;
            }
        }
        c9191zv = new C9191zv(this, cs);
        Object obj2 = c9191zv.T;
        enumC7579tT = EnumC7579tT.N;
        i = c9191zv.V;
        if (i != 0) {
        }
        do {
            c0398Dv.getClass();
            if (!j(audioManager)) {
            }
        } while (AbstractC4040fJ2.d(100L, c9191zv) != enumC7579tT);
        return enumC7579tT;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [UG1] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r6v8, types: [Ff0] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x00d9 -> B:11:0x00fc). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x00f0 -> B:10:0x00f6). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(J8 j8, K72 k72, CS cs) {
        C0086Av c0086Av;
        int i;
        ?? obj;
        int i2;
        J8 j82;
        int i3;
        C0086Av c0086Av2;
        K72 k722;
        Object obj2;
        if (cs instanceof C0086Av) {
            c0086Av = (C0086Av) cs;
            int i4 = c0086Av.X;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c0086Av.X = i4 - Integer.MIN_VALUE;
                Object obj3 = c0086Av.V;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c0086Av.X;
                if (i != 0) {
                    LX2.c(obj3);
                    obj = new Object();
                    i2 = 10;
                    j82 = j8;
                    i3 = 0;
                    c0086Av2 = c0086Av;
                    k722 = k72;
                    C7441sv c7441sv = C7441sv.a;
                    if (i3 < i2) {
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i3 = c0086Av.U;
                    int i5 = c0086Av.T;
                    UG1 ug1 = c0086Av.S;
                    K72 k723 = c0086Av.R;
                    ?? r6 = c0086Av.Q;
                    LX2.c(obj3);
                    J8 j83 = r6;
                    i2 = i5;
                    j82 = j83;
                    UG1 ug12 = ug1;
                    c0086Av2 = c0086Av;
                    k722 = k723;
                    UG1 ug13 = ug12;
                    i3++;
                    obj = ug13;
                    C7441sv c7441sv2 = C7441sv.a;
                    if (i3 < i2) {
                        InterfaceC0543Ff0 interfaceC0543Ff0 = MayaNotificationListener.N;
                        J31 j = C1310Mp0.j(j82);
                        if (j == null) {
                            return c7441sv2;
                        }
                        obj.N = j;
                        List<I31> list = j.b;
                        ArrayList arrayList = new ArrayList(UK.t(list, 10));
                        for (I31 i31 : list) {
                            List list2 = N72.a;
                            arrayList.add(new C1727Qp1(i31, N72.a(i31.a, k722)));
                        }
                        if (!arrayList.isEmpty()) {
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                if (((C1727Qp1) it.next()).O == L72.O) {
                                    return C7441sv.d;
                                }
                            }
                        }
                        Iterator it2 = arrayList.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                obj2 = null;
                                break;
                            }
                            obj2 = it2.next();
                            if (((C1727Qp1) obj2).O == L72.N) {
                                break;
                            }
                        }
                        C1727Qp1 c1727Qp1 = (C1727Qp1) obj2;
                        if (c1727Qp1 != null) {
                            PendingIntent pendingIntent = ((I31) c1727Qp1.N).b;
                            if (pendingIntent != null) {
                                try {
                                    pendingIntent.send();
                                } catch (Throwable unused) {
                                }
                            }
                            if (pendingIntent != null) {
                                return C7441sv.b;
                            }
                            return C7441sv.c;
                        }
                        ug13 = obj;
                        if (i3 < 9) {
                            c0086Av2.Q = j82;
                            c0086Av2.R = k722;
                            c0086Av2.S = obj;
                            c0086Av2.T = i2;
                            c0086Av2.U = i3;
                            c0086Av2.X = 1;
                            if (AbstractC4040fJ2.d(250L, c0086Av2) == enumC7579tT) {
                                return enumC7579tT;
                            }
                            j83 = j82;
                            i5 = i2;
                            UG1 ug14 = obj;
                            k723 = k722;
                            c0086Av = c0086Av2;
                            ug1 = ug14;
                            i2 = i5;
                            j82 = j83;
                            UG1 ug122 = ug1;
                            c0086Av2 = c0086Av;
                            k722 = k723;
                            UG1 ug132 = ug122;
                        }
                        i3++;
                        obj = ug132;
                        C7441sv c7441sv22 = C7441sv.a;
                        if (i3 < i2) {
                            J31 j31 = (J31) obj.N;
                            if (j31 == null) {
                                return c7441sv22;
                            }
                            if (j31.a == 0) {
                                return new C7941uv(SK.R(SK.l0(j31.c, 3), "|", null, null, null, 62));
                            }
                            String R = SK.R(SK.l0(j31.b, 4), "|", null, null, C2908ao.c0, 30);
                            if (R.length() == 0) {
                                R = "no buttons";
                            }
                            return new C7691tv(R);
                        }
                    }
                }
            }
        }
        c0086Av = new C0086Av(this, cs);
        Object obj32 = c0086Av.V;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c0086Av.X;
        if (i != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x024f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(Context context, EnumC0710Gv enumC0710Gv, boolean z, long j, InterfaceC0439Ef0 interfaceC0439Ef0, String str, CS cs) {
        C0190Bv c0190Bv;
        Object obj;
        int i;
        Object rk1;
        int i2;
        C0502Ev c0502Ev;
        InterfaceC0439Ef0 interfaceC0439Ef02;
        long j2;
        EnumC0710Gv enumC0710Gv2;
        EnumC0710Gv enumC0710Gv3;
        String str2;
        String str3;
        long j3;
        C0398Dv c0398Dv;
        AudioManager audioManager;
        int i3;
        boolean z2;
        AudioManager audioManager2;
        Context context2;
        long j4;
        C0398Dv c0398Dv2;
        String str4;
        EnumC0710Gv enumC0710Gv4;
        InterfaceC0439Ef0 interfaceC0439Ef03;
        AudioManager audioManager3;
        ArrayList arrayList;
        Boolean bool;
        Object o;
        AudioManager audioManager4;
        Context context3;
        C0398Dv c0398Dv3;
        String str5;
        EnumC0710Gv enumC0710Gv5;
        String str6;
        Boolean bool2;
        Context context4 = context;
        if (cs instanceof C0190Bv) {
            c0190Bv = (C0190Bv) cs;
            int i4 = c0190Bv.b0;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c0190Bv.b0 = i4 - Integer.MIN_VALUE;
                obj = c0190Bv.Z;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c0190Bv.b0;
                EnumC0710Gv enumC0710Gv6 = EnumC0710Gv.O;
                EnumC0710Gv enumC0710Gv7 = EnumC0710Gv.N;
                if (i != 0) {
                    LX2.c(obj);
                    Object systemService = context4.getSystemService("audio");
                    AudioManager audioManager5 = systemService instanceof AudioManager ? (AudioManager) systemService : null;
                    if (audioManager5 == null) {
                        return RX.a;
                    }
                    try {
                        AudioDeviceInfo[] devices = audioManager5.getDevices(2);
                        int length = devices.length;
                        int i5 = 0;
                        while (true) {
                            if (i5 >= length) {
                                z2 = false;
                                break;
                            }
                            if (e.contains(Integer.valueOf(devices[i5].getType()))) {
                                z2 = true;
                                break;
                            }
                            i5++;
                        }
                        rk1 = Boolean.valueOf(z2);
                    } catch (Throwable th) {
                        rk1 = new RK1(th);
                    }
                    Object obj2 = Boolean.FALSE;
                    if (rk1 instanceof RK1) {
                        rk1 = obj2;
                    }
                    boolean booleanValue = ((Boolean) rk1).booleanValue();
                    if (enumC0710Gv == enumC0710Gv6) {
                        i2 = 0;
                        c0502Ev = new C0502Ev(false, "he said no speaker");
                    } else {
                        i2 = 0;
                        c0502Ev = enumC0710Gv == enumC0710Gv7 ? new C0502Ev(true, "he said speaker") : !z ? new C0502Ev(false, "the setting is off") : booleanValue ? new C0502Ev(false, "a headset is connected") : new C0502Ev(true, "the setting is on");
                    }
                    String g = AbstractC6454oy.g(new StringBuilder(), c0502Ev.b, str);
                    if (!c0502Ev.a) {
                        File file = W5.a;
                        W5.c("CALL speaker left alone — " + g);
                        if (enumC0710Gv == enumC0710Gv6) {
                            i3 = 1;
                        } else {
                            if (enumC0710Gv != enumC0710Gv7) {
                                if (!z) {
                                    i3 = 2;
                                } else if (booleanValue) {
                                    i3 = 3;
                                }
                            }
                            i3 = i2;
                        }
                        return new SX(i3 == 0 ? 1 : i3);
                    }
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    c0190Bv.Q = this;
                    c0190Bv.R = context4;
                    c0190Bv.S = enumC0710Gv;
                    interfaceC0439Ef02 = interfaceC0439Ef0;
                    c0190Bv.T = interfaceC0439Ef02;
                    c0190Bv.U = str;
                    c0190Bv.V = audioManager5;
                    c0190Bv.W = g;
                    j2 = j;
                    c0190Bv.X = j2;
                    c0190Bv.Y = elapsedRealtime;
                    c0190Bv.b0 = 1;
                    obj = b(context4, audioManager5, c0190Bv);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    enumC0710Gv2 = enumC0710Gv;
                    enumC0710Gv3 = enumC0710Gv7;
                    str2 = str;
                    str3 = g;
                    j3 = elapsedRealtime;
                    AudioManager audioManager6 = audioManager5;
                    c0398Dv = this;
                    audioManager = audioManager6;
                } else if (i == 1) {
                    long j5 = c0190Bv.Y;
                    long j6 = c0190Bv.X;
                    String str7 = c0190Bv.W;
                    AudioManager audioManager7 = c0190Bv.V;
                    str2 = (String) c0190Bv.U;
                    InterfaceC0439Ef0 interfaceC0439Ef04 = (InterfaceC0439Ef0) c0190Bv.T;
                    enumC0710Gv2 = (EnumC0710Gv) c0190Bv.S;
                    context4 = c0190Bv.R;
                    C0398Dv c0398Dv4 = c0190Bv.Q;
                    LX2.c(obj);
                    audioManager = audioManager7;
                    c0398Dv = c0398Dv4;
                    j2 = j6;
                    str3 = str7;
                    interfaceC0439Ef02 = interfaceC0439Ef04;
                    enumC0710Gv3 = enumC0710Gv7;
                    j3 = j5;
                } else {
                    if (i != 2) {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        j4 = c0190Bv.X;
                        arrayList = (ArrayList) c0190Bv.U;
                        str5 = (String) c0190Bv.T;
                        audioManager4 = (AudioManager) c0190Bv.S;
                        context3 = c0190Bv.R;
                        c0398Dv3 = c0190Bv.Q;
                        LX2.c(obj);
                        bool = null;
                        str6 = (String) obj;
                        long elapsedRealtime2 = SystemClock.elapsedRealtime() - j4;
                        if (str6 == null) {
                            File file2 = W5.a;
                            StringBuilder n = AbstractC8195vw.n("CALL speaker on — via=", str6, " after=", elapsedRealtime2);
                            n.append("ms (");
                            n.append(str5);
                            n.append(")");
                            W5.c(n.toString());
                            return new UX(str6);
                        }
                        C6438ou c6438ou = C6438ou.a;
                        Integer f = C6438ou.f(context3);
                        c0398Dv3.getClass();
                        int i6 = i(audioManager4);
                        if (f != null) {
                            bool2 = Boolean.valueOf(f.intValue() == 2);
                        } else {
                            bool2 = (i6 == 0 || i6 == 1) ? Boolean.FALSE : i6 != 2 ? bool : Boolean.TRUE;
                        }
                        if (TX2.b(bool2, Boolean.FALSE)) {
                            File file3 = W5.a;
                            StringBuilder m = AbstractC8195vw.m("CALL speaker left alone — the call ended first, after=", elapsedRealtime2, "ms (", str5);
                            m.append(")");
                            W5.c(m.toString());
                            return new SX(5);
                        }
                        File file4 = W5.a;
                        StringBuilder n2 = AbstractC8195vw.n("CALL speaker NOT on — ", SK.R(arrayList, " ", null, null, null, 62), " after=", elapsedRealtime2);
                        n2.append("ms (");
                        n2.append(str5);
                        n2.append(")");
                        W5.c(n2.toString());
                        return new TX(arrayList.contains("notification=no-access"), arrayList.contains("screen=no-accessibility"));
                    }
                    j4 = c0190Bv.X;
                    str4 = c0190Bv.W;
                    audioManager3 = c0190Bv.V;
                    str2 = (String) c0190Bv.U;
                    interfaceC0439Ef03 = (InterfaceC0439Ef0) c0190Bv.T;
                    enumC0710Gv4 = (EnumC0710Gv) c0190Bv.S;
                    context2 = c0190Bv.R;
                    c0398Dv2 = c0190Bv.Q;
                    LX2.c(obj);
                    enumC0710Gv3 = enumC0710Gv7;
                    audioManager2 = audioManager3;
                    interfaceC0439Ef02 = interfaceC0439Ef03;
                    enumC0710Gv2 = enumC0710Gv4;
                    str3 = str4;
                    if (interfaceC0439Ef02 != null) {
                        EnumC0710Gv enumC0710Gv8 = (EnumC0710Gv) interfaceC0439Ef02.a();
                        if (enumC0710Gv2 == enumC0710Gv6 || enumC0710Gv8 == enumC0710Gv6) {
                            enumC0710Gv5 = enumC0710Gv6;
                        } else {
                            EnumC0710Gv enumC0710Gv9 = enumC0710Gv3;
                            enumC0710Gv5 = (enumC0710Gv2 == enumC0710Gv9 || enumC0710Gv8 == enumC0710Gv9) ? enumC0710Gv9 : EnumC0710Gv.P;
                        }
                        if (enumC0710Gv5 == enumC0710Gv6) {
                            File file5 = W5.a;
                            W5.c("CALL speaker left alone — he said no speaker (heard once the call was up" + str2 + ")");
                            return new SX(1);
                        }
                    }
                    arrayList = new ArrayList();
                    c0190Bv.Q = c0398Dv2;
                    c0190Bv.R = context2;
                    c0190Bv.S = audioManager2;
                    c0190Bv.T = str3;
                    c0190Bv.U = arrayList;
                    bool = null;
                    c0190Bv.V = null;
                    c0190Bv.W = null;
                    c0190Bv.X = j4;
                    c0190Bv.b0 = 3;
                    o = c0398Dv2.o(context2, audioManager2, arrayList, c0190Bv);
                    if (o == enumC7579tT) {
                        return enumC7579tT;
                    }
                    audioManager4 = audioManager2;
                    context3 = context2;
                    obj = o;
                    c0398Dv3 = c0398Dv2;
                    str5 = str3;
                    str6 = (String) obj;
                    long elapsedRealtime22 = SystemClock.elapsedRealtime() - j4;
                    if (str6 == null) {
                    }
                }
                if (((Boolean) obj).booleanValue()) {
                    File file6 = W5.a;
                    W5.c("CALL speaker left alone — the call did not connect (" + str3 + ")");
                    return new SX(4);
                }
                if (j2 > 0) {
                    c0190Bv.Q = c0398Dv;
                    c0190Bv.R = context4;
                    c0190Bv.S = enumC0710Gv2;
                    c0190Bv.T = interfaceC0439Ef02;
                    c0190Bv.U = str2;
                    c0190Bv.V = audioManager;
                    c0190Bv.W = str3;
                    c0190Bv.X = j3;
                    AudioManager audioManager8 = audioManager;
                    c0190Bv.b0 = 2;
                    if (AbstractC4040fJ2.d(j2, c0190Bv) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    str4 = str3;
                    enumC0710Gv4 = enumC0710Gv2;
                    interfaceC0439Ef03 = interfaceC0439Ef02;
                    audioManager3 = audioManager8;
                    C0398Dv c0398Dv5 = c0398Dv;
                    context2 = context4;
                    j4 = j3;
                    c0398Dv2 = c0398Dv5;
                    audioManager2 = audioManager3;
                    interfaceC0439Ef02 = interfaceC0439Ef03;
                    enumC0710Gv2 = enumC0710Gv4;
                    str3 = str4;
                    if (interfaceC0439Ef02 != null) {
                    }
                    arrayList = new ArrayList();
                    c0190Bv.Q = c0398Dv2;
                    c0190Bv.R = context2;
                    c0190Bv.S = audioManager2;
                    c0190Bv.T = str3;
                    c0190Bv.U = arrayList;
                    bool = null;
                    c0190Bv.V = null;
                    c0190Bv.W = null;
                    c0190Bv.X = j4;
                    c0190Bv.b0 = 3;
                    o = c0398Dv2.o(context2, audioManager2, arrayList, c0190Bv);
                    if (o == enumC7579tT) {
                    }
                } else {
                    audioManager2 = audioManager;
                    C0398Dv c0398Dv6 = c0398Dv;
                    context2 = context4;
                    j4 = j3;
                    c0398Dv2 = c0398Dv6;
                    if (interfaceC0439Ef02 != null) {
                    }
                    arrayList = new ArrayList();
                    c0190Bv.Q = c0398Dv2;
                    c0190Bv.R = context2;
                    c0190Bv.S = audioManager2;
                    c0190Bv.T = str3;
                    c0190Bv.U = arrayList;
                    bool = null;
                    c0190Bv.V = null;
                    c0190Bv.W = null;
                    c0190Bv.X = j4;
                    c0190Bv.b0 = 3;
                    o = c0398Dv2.o(context2, audioManager2, arrayList, c0190Bv);
                    if (o == enumC7579tT) {
                    }
                }
            }
        }
        c0190Bv = new C0190Bv(this, cs);
        obj = c0190Bv.Z;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c0190Bv.b0;
        EnumC0710Gv enumC0710Gv62 = EnumC0710Gv.O;
        EnumC0710Gv enumC0710Gv72 = EnumC0710Gv.N;
        if (i != 0) {
        }
        if (((Boolean) obj).booleanValue()) {
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x002c. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0300 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0163 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0419 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x041a  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x03d0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x03d1  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x035b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object o(Context context, AudioManager audioManager, ArrayList arrayList, CS cs) {
        C0294Cv c0294Cv;
        int i;
        Context context2;
        C0398Dv c0398Dv;
        AudioManager audioManager2;
        Object obj;
        Collection collection;
        List availableCommunicationDevices;
        Object obj2;
        Object rk1;
        Object rk12;
        Resources resources;
        M72 m72;
        Object obj3;
        String str;
        EnumC7579tT enumC7579tT;
        AudioManager audioManager3;
        Object obj4;
        C7191rv c7191rv;
        Collection collection2;
        InterfaceC0543Ff0 interfaceC0543Ff0;
        Context context3;
        int i2;
        AbstractC8191vv abstractC8191vv;
        AudioManager audioManager4;
        Collection collection3;
        C0398Dv c0398Dv2;
        InterfaceC0543Ff0 interfaceC0543Ff02;
        C7191rv c7191rv2;
        MayaAccessibilityService mayaAccessibilityService;
        C6942qv n;
        Object rk13;
        boolean booleanValue;
        int i3;
        List<I31> list;
        AudioManager audioManager5;
        InterfaceC0543Ff0 interfaceC0543Ff03;
        MayaAccessibilityService mayaAccessibilityService2;
        C7191rv c7191rv3;
        Collection collection4;
        M72 m722;
        M72 m723;
        C0398Dv c0398Dv3;
        if (cs instanceof C0294Cv) {
            c0294Cv = (C0294Cv) cs;
            int i4 = c0294Cv.Z;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c0294Cv.Z = i4 - Integer.MIN_VALUE;
                Object obj5 = c0294Cv.X;
                EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
                i = c0294Cv.Z;
                M72 m724 = M72.N;
                switch (i) {
                    case 0:
                        LX2.c(obj5);
                        if (j(audioManager)) {
                            return "already";
                        }
                        try {
                            d = true;
                            if (Build.VERSION.SDK_INT >= 31) {
                                availableCommunicationDevices = audioManager.getAvailableCommunicationDevices();
                                Iterator it = availableCommunicationDevices.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        obj2 = it.next();
                                        if (((AudioDeviceInfo) obj2).getType() == 2) {
                                        }
                                    } else {
                                        obj2 = null;
                                    }
                                }
                                AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj2;
                                if (audioDeviceInfo != null) {
                                    audioManager.setCommunicationDevice(audioDeviceInfo);
                                }
                            }
                            audioManager.setSpeakerphoneOn(true);
                        } catch (Exception unused) {
                        }
                        c0294Cv.Q = this;
                        context2 = context;
                        c0294Cv.R = context2;
                        c0294Cv.S = audioManager;
                        c0294Cv.T = arrayList;
                        c0294Cv.Z = 1;
                        Object c2 = c(audioManager, 400L, c0294Cv);
                        if (c2 == enumC7579tT2) {
                            return enumC7579tT2;
                        }
                        c0398Dv = this;
                        audioManager2 = audioManager;
                        obj = c2;
                        collection = arrayList;
                        if (!((Boolean) obj).booleanValue()) {
                            return "audio";
                        }
                        collection.add("audio=ignored");
                        c0398Dv.getClass();
                        try {
                            Object systemService = context2.getSystemService("telecom");
                            TelecomManager telecomManager = systemService instanceof TelecomManager ? (TelecomManager) systemService : null;
                            rk1 = telecomManager != null ? telecomManager.getDefaultDialerPackage() : null;
                        } catch (Throwable th) {
                            rk1 = new RK1(th);
                        }
                        if (rk1 instanceof RK1) {
                            rk1 = null;
                        }
                        String str2 = (String) rk1;
                        J8 j8 = new J8(str2, 4);
                        if (str2 != null) {
                            try {
                                rk12 = context2.getPackageManager().getResourcesForApplication(str2);
                            } catch (Throwable th2) {
                                rk12 = new RK1(th2);
                            }
                            if (rk12 instanceof RK1) {
                                rk12 = null;
                            }
                            resources = (Resources) rk12;
                        } else {
                            resources = null;
                        }
                        m72 = m724;
                        K72 k72 = new K72(g(resources, str2, "notification_action_speaker_on"), g(resources, str2, "notification_action_speaker_off"), g(resources, str2, "notification_action_speaker_toggle"));
                        obj3 = "screen";
                        str = "telecom";
                        C7191rv c7191rv4 = new C7191rv(k72, new K72(g(resources, str2, "enabled_speaker_button_description"), g(resources, str2, "incall_label_speaker", "incall_content_description_speaker", "audioroute_speaker", "call_screen_speaker_toggle_button_content_description"), 2));
                        c0294Cv.Q = c0398Dv;
                        c0294Cv.R = context2;
                        c0294Cv.S = audioManager2;
                        c0294Cv.T = collection;
                        c0294Cv.U = j8;
                        c0294Cv.V = c7191rv4;
                        c0294Cv.W = 0;
                        c0294Cv.Z = 2;
                        Object k = c0398Dv.k(j8, k72, c0294Cv);
                        enumC7579tT = enumC7579tT2;
                        if (k == enumC7579tT) {
                            return enumC7579tT;
                        }
                        audioManager3 = audioManager2;
                        obj4 = k;
                        c7191rv = c7191rv4;
                        collection2 = collection;
                        interfaceC0543Ff0 = j8;
                        context3 = context2;
                        i2 = 0;
                        abstractC8191vv = (AbstractC8191vv) obj4;
                        if (!TX2.b(abstractC8191vv, C7441sv.a)) {
                            collection2.add("notification=no-access");
                        } else {
                            if (TX2.b(abstractC8191vv, C7441sv.d)) {
                                return "already(notification)";
                            }
                            if (abstractC8191vv instanceof C7941uv) {
                                String str3 = ((C7941uv) abstractC8191vv).a;
                                if (str3.length() == 0) {
                                    str3 = "nobody else either";
                                }
                                collection2.add("notification=none-from-dialer(" + ((Object) str3) + ")");
                            } else if (abstractC8191vv instanceof C7691tv) {
                                collection2.add("notification=no-speaker-button(" + ((C7691tv) abstractC8191vv).a + ")");
                            } else if (TX2.b(abstractC8191vv, C7441sv.c)) {
                                collection2.add("notification=press-refused");
                            } else if (TX2.b(abstractC8191vv, C7441sv.b)) {
                                c0294Cv.Q = c0398Dv;
                                c0294Cv.R = context3;
                                c0294Cv.S = audioManager3;
                                c0294Cv.T = collection2;
                                c0294Cv.U = interfaceC0543Ff0;
                                c0294Cv.V = c7191rv;
                                c0294Cv.Z = 3;
                                Object c3 = c0398Dv.c(audioManager3, 1200L, c0294Cv);
                                if (c3 == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                obj5 = c3;
                                if (!((Boolean) obj5).booleanValue()) {
                                    return "notification";
                                }
                                K72 k722 = c7191rv.a;
                                c0398Dv.getClass();
                                InterfaceC0543Ff0 interfaceC0543Ff04 = MayaNotificationListener.N;
                                J31 j = C1310Mp0.j(interfaceC0543Ff0);
                                if (j != null && (list = j.b) != null && !list.isEmpty()) {
                                    for (I31 i31 : list) {
                                        List list2 = N72.a;
                                        if (N72.a(i31.a, k722) == L72.O) {
                                            return "notification";
                                        }
                                    }
                                }
                                collection2.add("notification=pressed-unconfirmed");
                                audioManager4 = audioManager3;
                                collection3 = collection2;
                                i2 = 1;
                                c0398Dv2 = c0398Dv;
                                interfaceC0543Ff02 = interfaceC0543Ff0;
                                c7191rv2 = c7191rv;
                                C3707e c3707e = C3707e.a;
                                MayaAccessibilityService mayaAccessibilityService3 = MayaAccessibilityService.U;
                                mayaAccessibilityService = MayaAccessibilityService.U;
                                if (mayaAccessibilityService == null) {
                                    collection3.add("screen=no-accessibility");
                                    return null;
                                }
                                K72 k723 = c7191rv2.b;
                                c0398Dv2.getClass();
                                n = n(mayaAccessibilityService, interfaceC0543Ff02, k723);
                                if (n == null) {
                                    if (RQ2.b(context3, "android.permission.READ_PHONE_STATE") == 0) {
                                        Object systemService2 = context3.getSystemService(str);
                                        TelecomManager telecomManager2 = systemService2 instanceof TelecomManager ? (TelecomManager) systemService2 : null;
                                        if (telecomManager2 != null) {
                                            try {
                                                telecomManager2.showInCallScreen(false);
                                                rk13 = Boolean.TRUE;
                                            } catch (Throwable th3) {
                                                rk13 = new RK1(th3);
                                            }
                                            Object obj6 = Boolean.FALSE;
                                            if (rk13 instanceof RK1) {
                                                rk13 = obj6;
                                            }
                                            booleanValue = ((Boolean) rk13).booleanValue();
                                            if (booleanValue) {
                                                c0294Cv.Q = c0398Dv2;
                                                c0294Cv.R = audioManager4;
                                                c0294Cv.S = collection3;
                                                c0294Cv.T = interfaceC0543Ff02;
                                                c0294Cv.U = c7191rv2;
                                                c0294Cv.V = mayaAccessibilityService;
                                                c0294Cv.W = i2;
                                                c0294Cv.Z = 4;
                                                if (AbstractC4040fJ2.d(800L, c0294Cv) == enumC7579tT) {
                                                    return enumC7579tT;
                                                }
                                                i3 = i2;
                                                K72 k724 = c7191rv2.b;
                                                c0398Dv2.getClass();
                                                n = n(mayaAccessibilityService, interfaceC0543Ff02, k724);
                                                i2 = i3;
                                            }
                                        }
                                    }
                                    booleanValue = false;
                                    if (booleanValue) {
                                    }
                                }
                                InterfaceC0543Ff0 interfaceC0543Ff05 = interfaceC0543Ff02;
                                audioManager5 = audioManager4;
                                if (n != null) {
                                    collection3.add("screen=no-speaker-control");
                                    return null;
                                }
                                int ordinal = n.b.ordinal();
                                if (ordinal == 0) {
                                    return "already(screen)";
                                }
                                if (ordinal == 2 && i2 != 0) {
                                    collection3.add("screen=state-unreadable,not-pressed-twice");
                                    return null;
                                }
                                if (!e(mayaAccessibilityService, n)) {
                                    collection3.add("screen=click-refused");
                                    return null;
                                }
                                c0294Cv.Q = c0398Dv2;
                                c0294Cv.R = audioManager5;
                                c0294Cv.S = collection3;
                                c0294Cv.T = interfaceC0543Ff05;
                                c0294Cv.U = c7191rv2;
                                c0294Cv.V = mayaAccessibilityService;
                                c0294Cv.Z = 5;
                                obj5 = c0398Dv2.c(audioManager5, 1200L, c0294Cv);
                                if (obj5 == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                interfaceC0543Ff03 = interfaceC0543Ff05;
                                mayaAccessibilityService2 = mayaAccessibilityService;
                                c7191rv3 = c7191rv2;
                                collection4 = collection3;
                                if (!((Boolean) obj5).booleanValue()) {
                                    return obj3;
                                }
                                K72 k725 = c7191rv3.b;
                                c0398Dv2.getClass();
                                C6942qv n2 = n(mayaAccessibilityService2, interfaceC0543Ff03, k725);
                                if (n2 != null) {
                                    m723 = n2.b;
                                    m722 = m72;
                                } else {
                                    m722 = m72;
                                    m723 = null;
                                }
                                if (m723 == m722) {
                                    return obj3;
                                }
                                if ((n2 != null ? n2.b : null) == M72.O && e(mayaAccessibilityService2, n2)) {
                                    c0294Cv.Q = c0398Dv2;
                                    c0294Cv.R = collection4;
                                    c0294Cv.S = interfaceC0543Ff03;
                                    c0294Cv.T = c7191rv3;
                                    c0294Cv.U = mayaAccessibilityService2;
                                    c0294Cv.V = null;
                                    c0294Cv.Z = 6;
                                    obj5 = c0398Dv2.c(audioManager5, 1200L, c0294Cv);
                                    if (obj5 == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    c0398Dv3 = c0398Dv2;
                                    if (!((Boolean) obj5).booleanValue()) {
                                        return obj3;
                                    }
                                    K72 k726 = c7191rv3.b;
                                    c0398Dv3.getClass();
                                    C6942qv n3 = n(mayaAccessibilityService2, interfaceC0543Ff03, k726);
                                    if ((n3 != null ? n3.b : null) == m722) {
                                        return obj3;
                                    }
                                }
                                collection4.add("screen=pressed-unconfirmed");
                                return null;
                            }
                        }
                        audioManager4 = audioManager3;
                        collection3 = collection2;
                        c0398Dv2 = c0398Dv;
                        interfaceC0543Ff02 = interfaceC0543Ff0;
                        c7191rv2 = c7191rv;
                        C3707e c3707e2 = C3707e.a;
                        MayaAccessibilityService mayaAccessibilityService32 = MayaAccessibilityService.U;
                        mayaAccessibilityService = MayaAccessibilityService.U;
                        if (mayaAccessibilityService == null) {
                        }
                        break;
                    case 1:
                        Collection collection5 = (List) c0294Cv.T;
                        audioManager2 = (AudioManager) c0294Cv.S;
                        Context context4 = (Context) c0294Cv.R;
                        c0398Dv = c0294Cv.Q;
                        LX2.c(obj5);
                        collection = collection5;
                        obj = obj5;
                        context2 = context4;
                        if (!((Boolean) obj).booleanValue()) {
                        }
                        break;
                    case 2:
                        int i5 = c0294Cv.W;
                        C7191rv c7191rv5 = (C7191rv) c0294Cv.V;
                        InterfaceC0543Ff0 interfaceC0543Ff06 = (InterfaceC0543Ff0) c0294Cv.U;
                        Collection collection6 = (List) c0294Cv.T;
                        AudioManager audioManager6 = (AudioManager) c0294Cv.S;
                        Context context5 = (Context) c0294Cv.R;
                        C0398Dv c0398Dv4 = c0294Cv.Q;
                        LX2.c(obj5);
                        enumC7579tT = enumC7579tT2;
                        m72 = m724;
                        str = "telecom";
                        obj3 = "screen";
                        i2 = i5;
                        c7191rv = c7191rv5;
                        interfaceC0543Ff0 = interfaceC0543Ff06;
                        c0398Dv = c0398Dv4;
                        obj4 = obj5;
                        collection2 = collection6;
                        audioManager3 = audioManager6;
                        context3 = context5;
                        abstractC8191vv = (AbstractC8191vv) obj4;
                        if (!TX2.b(abstractC8191vv, C7441sv.a)) {
                        }
                        audioManager4 = audioManager3;
                        collection3 = collection2;
                        c0398Dv2 = c0398Dv;
                        interfaceC0543Ff02 = interfaceC0543Ff0;
                        c7191rv2 = c7191rv;
                        C3707e c3707e22 = C3707e.a;
                        MayaAccessibilityService mayaAccessibilityService322 = MayaAccessibilityService.U;
                        mayaAccessibilityService = MayaAccessibilityService.U;
                        if (mayaAccessibilityService == null) {
                        }
                        break;
                    case 3:
                        c7191rv = (C7191rv) c0294Cv.V;
                        interfaceC0543Ff0 = (InterfaceC0543Ff0) c0294Cv.U;
                        collection2 = (List) c0294Cv.T;
                        audioManager3 = (AudioManager) c0294Cv.S;
                        context3 = (Context) c0294Cv.R;
                        c0398Dv = c0294Cv.Q;
                        LX2.c(obj5);
                        enumC7579tT = enumC7579tT2;
                        m72 = m724;
                        str = "telecom";
                        obj3 = "screen";
                        if (!((Boolean) obj5).booleanValue()) {
                        }
                        break;
                    case 4:
                        i3 = c0294Cv.W;
                        mayaAccessibilityService = (MayaAccessibilityService) c0294Cv.V;
                        c7191rv2 = (C7191rv) c0294Cv.U;
                        interfaceC0543Ff02 = (InterfaceC0543Ff0) c0294Cv.T;
                        collection3 = (List) c0294Cv.S;
                        audioManager4 = (AudioManager) c0294Cv.R;
                        c0398Dv2 = c0294Cv.Q;
                        LX2.c(obj5);
                        enumC7579tT = enumC7579tT2;
                        m72 = m724;
                        obj3 = "screen";
                        K72 k7242 = c7191rv2.b;
                        c0398Dv2.getClass();
                        n = n(mayaAccessibilityService, interfaceC0543Ff02, k7242);
                        i2 = i3;
                        InterfaceC0543Ff0 interfaceC0543Ff052 = interfaceC0543Ff02;
                        audioManager5 = audioManager4;
                        if (n != null) {
                        }
                        break;
                    case 5:
                        mayaAccessibilityService2 = (MayaAccessibilityService) c0294Cv.V;
                        c7191rv3 = (C7191rv) c0294Cv.U;
                        InterfaceC0543Ff0 interfaceC0543Ff07 = (InterfaceC0543Ff0) c0294Cv.T;
                        Collection collection7 = (List) c0294Cv.S;
                        audioManager5 = (AudioManager) c0294Cv.R;
                        C0398Dv c0398Dv5 = c0294Cv.Q;
                        LX2.c(obj5);
                        enumC7579tT = enumC7579tT2;
                        interfaceC0543Ff03 = interfaceC0543Ff07;
                        m72 = m724;
                        collection4 = collection7;
                        c0398Dv2 = c0398Dv5;
                        obj3 = "screen";
                        if (!((Boolean) obj5).booleanValue()) {
                        }
                        break;
                    case 6:
                        mayaAccessibilityService2 = (MayaAccessibilityService) c0294Cv.U;
                        c7191rv3 = (C7191rv) c0294Cv.T;
                        interfaceC0543Ff03 = (InterfaceC0543Ff0) c0294Cv.S;
                        collection4 = (List) c0294Cv.R;
                        c0398Dv3 = c0294Cv.Q;
                        LX2.c(obj5);
                        m722 = m724;
                        obj3 = "screen";
                        if (!((Boolean) obj5).booleanValue()) {
                        }
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        c0294Cv = new C0294Cv(this, cs);
        Object obj52 = c0294Cv.X;
        EnumC7579tT enumC7579tT22 = EnumC7579tT.N;
        i = c0294Cv.Z;
        M72 m7242 = M72.N;
        switch (i) {
        }
    }
}
