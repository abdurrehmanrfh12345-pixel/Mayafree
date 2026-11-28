package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import com.getmaya.android.automation.MayaAccessibilityService;
import com.getmaya.android.ui.browser.BrowserActivity;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class MV0 {
    public static final MV0 a = new Object();
    public static final M92 b;
    public static final ME1 c;
    public static final M92 d;
    public static volatile WeakReference e;
    public static volatile String f;
    public static volatile String g;
    public static volatile BB2 h;
    public static final AtomicLong i;

    /* JADX WARN: Type inference failed for: r0v0, types: [MV0, java.lang.Object] */
    static {
        M92 b2 = AbstractC8066vP2.b(new C8838yV0(0, 31, (String) null, (String) null, false));
        b = b2;
        c = new ME1(b2);
        d = AbstractC8066vP2.b(null);
        i = new AtomicLong(0L);
    }

    public static InterfaceC7838uV0 e() {
        WeakReference weakReference = e;
        if (weakReference != null) {
            return (InterfaceC7838uV0) weakReference.get();
        }
        return null;
    }

    public static void f(Context context, String str) {
        Object rk1;
        Intent addFlags = new Intent(context, (Class<?>) BrowserActivity.class).addFlags(268435456);
        if (str != null) {
            addFlags.putExtra("com.getmaya.android.browser.URL", str);
        }
        C3707e c3707e = C3707e.a;
        MayaAccessibilityService mayaAccessibilityService = MayaAccessibilityService.U;
        MayaAccessibilityService mayaAccessibilityService2 = MayaAccessibilityService.U;
        Object obj = C0589Fq2.a;
        if (mayaAccessibilityService2 != null) {
            try {
                mayaAccessibilityService2.startActivity(addFlags);
                rk1 = obj;
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            if (!(rk1 instanceof RK1)) {
                return;
            }
        }
        try {
            context.startActivity(addFlags);
        } catch (Throwable th2) {
            obj = new RK1(th2);
        }
        Throwable a2 = SK1.a(obj);
        if (a2 != null) {
            File file = W5.a;
            W5.c("WEB screen start refused: ".concat(a2.getClass().getSimpleName()));
        }
    }

    public static Object j(MV0 mv0, String str, DS ds) {
        mv0.getClass();
        InterfaceC7838uV0 e2 = e();
        if (e2 == null) {
            return null;
        }
        return AbstractC6067nP2.e(4000L, new LV0(e2, str, null), ds);
    }

    public static void k(Context context, String str) {
        InterfaceC7838uV0 e2 = e();
        if (e2 == null) {
            f = str;
        } else if (str != null) {
            ((BrowserActivity) e2).w(str);
        }
        if (e2 != null) {
            str = null;
        }
        f(context, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(long j, CS cs) {
        C9088zV0 c9088zV0;
        int i2;
        MV0 mv0;
        long elapsedRealtime;
        if (cs instanceof C9088zV0) {
            c9088zV0 = (C9088zV0) cs;
            int i3 = c9088zV0.U;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c9088zV0.U = i3 - Integer.MIN_VALUE;
                Object obj = c9088zV0.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = c9088zV0.U;
                if (i2 != 0) {
                    LX2.c(obj);
                    mv0 = this;
                    elapsedRealtime = SystemClock.elapsedRealtime() + j;
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    elapsedRealtime = c9088zV0.R;
                    mv0 = c9088zV0.Q;
                    LX2.c(obj);
                }
                while (SystemClock.elapsedRealtime() < elapsedRealtime) {
                    if (!((C8838yV0) b.getValue()).c) {
                        return Boolean.TRUE;
                    }
                    mv0.getClass();
                    if (e() == null) {
                        return Boolean.FALSE;
                    }
                    c9088zV0.Q = mv0;
                    c9088zV0.R = elapsedRealtime;
                    c9088zV0.U = 1;
                    if (AbstractC4040fJ2.d(120L, c9088zV0) == enumC7579tT) {
                        return enumC7579tT;
                    }
                }
                return Boolean.FALSE;
            }
        }
        c9088zV0 = new C9088zV0(this, cs);
        Object obj2 = c9088zV0.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = c9088zV0.U;
        if (i2 != 0) {
        }
        while (SystemClock.elapsedRealtime() < elapsedRealtime) {
        }
        return Boolean.FALSE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(long j, long j2, CS cs) {
        AV0 av0;
        int i2;
        MV0 mv0;
        long j3;
        long j4;
        if (cs instanceof AV0) {
            av0 = (AV0) cs;
            int i3 = av0.V;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                av0.V = i3 - Integer.MIN_VALUE;
                Object obj = av0.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = av0.V;
                if (i2 != 0) {
                    LX2.c(obj);
                    long elapsedRealtime = SystemClock.elapsedRealtime() + j2;
                    mv0 = this;
                    j3 = j;
                    j4 = elapsedRealtime;
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    j4 = av0.S;
                    j3 = av0.R;
                    mv0 = av0.Q;
                    LX2.c(obj);
                }
                while (SystemClock.elapsedRealtime() < j4) {
                    if (i.get() > j3 && !((C8838yV0) b.getValue()).c) {
                        return Boolean.TRUE;
                    }
                    mv0.getClass();
                    if (e() == null) {
                        return Boolean.FALSE;
                    }
                    av0.Q = mv0;
                    av0.R = j3;
                    av0.S = j4;
                    av0.V = 1;
                    if (AbstractC4040fJ2.d(120L, av0) == enumC7579tT) {
                        return enumC7579tT;
                    }
                }
                return Boolean.FALSE;
            }
        }
        av0 = new AV0(this, cs);
        Object obj2 = av0.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = av0.V;
        if (i2 != 0) {
        }
        while (SystemClock.elapsedRealtime() < j4) {
        }
        return Boolean.FALSE;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Context context, CS cs) {
        BV0 bv0;
        EnumC7579tT enumC7579tT;
        int i2;
        long elapsedRealtime;
        MV0 mv0;
        InterfaceC7838uV0 e2;
        if (cs instanceof BV0) {
            bv0 = (BV0) cs;
            int i3 = bv0.U;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                bv0.U = i3 - Integer.MIN_VALUE;
                Object obj = bv0.S;
                enumC7579tT = EnumC7579tT.N;
                i2 = bv0.U;
                if (i2 != 0) {
                    LX2.c(obj);
                    InterfaceC7838uV0 e3 = e();
                    if (e3 == null) {
                        return Boolean.FALSE;
                    }
                    if (((BrowserActivity) e3).l0) {
                        return Boolean.TRUE;
                    }
                    f(context, null);
                    elapsedRealtime = SystemClock.elapsedRealtime() + 3000;
                    mv0 = this;
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    elapsedRealtime = bv0.R;
                    mv0 = bv0.Q;
                    LX2.c(obj);
                }
                do {
                    mv0.getClass();
                    e2 = e();
                    if ((e2 == null && ((BrowserActivity) e2).l0) || SystemClock.elapsedRealtime() >= elapsedRealtime) {
                        InterfaceC7838uV0 e4 = e();
                        return Boolean.valueOf(e4 != null && ((BrowserActivity) e4).l0);
                    }
                    bv0.Q = mv0;
                    bv0.R = elapsedRealtime;
                    bv0.U = 1;
                } while (AbstractC4040fJ2.d(120L, bv0) != enumC7579tT);
                return enumC7579tT;
            }
        }
        bv0 = new BV0(this, cs);
        Object obj2 = bv0.S;
        enumC7579tT = EnumC7579tT.N;
        i2 = bv0.U;
        if (i2 != 0) {
        }
        do {
            mv0.getClass();
            e2 = e();
            if (e2 == null) {
            }
            bv0.Q = mv0;
            bv0.R = elapsedRealtime;
            bv0.U = 1;
        } while (AbstractC4040fJ2.d(120L, bv0) != enumC7579tT);
        return enumC7579tT;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0085 A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(CS cs) {
        CV0 cv0;
        EnumC7579tT enumC7579tT;
        int i2;
        MV0 mv0;
        long elapsedRealtime;
        if (cs instanceof CV0) {
            cv0 = (CV0) cs;
            int i3 = cv0.U;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                cv0.U = i3 - Integer.MIN_VALUE;
                Object obj = cv0.S;
                enumC7579tT = EnumC7579tT.N;
                i2 = cv0.U;
                if (i2 != 0) {
                    LX2.c(obj);
                    InterfaceC7838uV0 e2 = e();
                    if (e2 == null) {
                        return Boolean.FALSE;
                    }
                    RV rv = AbstractC7349sY.a;
                    C2646Zl0 c2646Zl0 = AbstractC5315kP0.a;
                    DV0 dv0 = new DV0(e2, null);
                    cv0.Q = this;
                    cv0.U = 1;
                    if (KX2.h(c2646Zl0, dv0, cv0) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    mv0 = this;
                } else {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        elapsedRealtime = cv0.R;
                        mv0 = cv0.Q;
                        LX2.c(obj);
                        do {
                            mv0.getClass();
                            if (e() == null || SystemClock.elapsedRealtime() >= elapsedRealtime) {
                                h = null;
                                return Boolean.TRUE;
                            }
                            cv0.Q = mv0;
                            cv0.R = elapsedRealtime;
                            cv0.U = 2;
                        } while (AbstractC4040fJ2.d(120L, cv0) != enumC7579tT);
                        return enumC7579tT;
                    }
                    mv0 = cv0.Q;
                    LX2.c(obj);
                }
                elapsedRealtime = SystemClock.elapsedRealtime() + 1500;
                do {
                    mv0.getClass();
                    if (e() == null) {
                    }
                    h = null;
                    return Boolean.TRUE;
                } while (AbstractC4040fJ2.d(120L, cv0) != enumC7579tT);
                return enumC7579tT;
            }
        }
        cv0 = new CV0(this, cs);
        Object obj2 = cv0.S;
        enumC7579tT = EnumC7579tT.N;
        i2 = cv0.U;
        if (i2 != 0) {
        }
        elapsedRealtime = SystemClock.elapsedRealtime() + 1500;
        do {
            mv0.getClass();
            if (e() == null) {
            }
            h = null;
            return Boolean.TRUE;
        } while (AbstractC4040fJ2.d(120L, cv0) != enumC7579tT);
        return enumC7579tT;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0090 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(CS cs, Context context, String str) {
        EV0 ev0;
        Object obj;
        EnumC7579tT enumC7579tT;
        int i2;
        long j;
        MV0 mv0;
        long elapsedRealtime;
        long j2;
        long j3;
        if (cs instanceof EV0) {
            ev0 = (EV0) cs;
            int i3 = ev0.W;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                ev0.W = i3 - Integer.MIN_VALUE;
                obj = ev0.U;
                enumC7579tT = EnumC7579tT.N;
                i2 = ev0.W;
                if (i2 != 0) {
                    LX2.c(obj);
                    j = i.get();
                    InterfaceC7838uV0 e2 = e();
                    if (e2 == null) {
                        f = str;
                        g = null;
                        f(context, str);
                        mv0 = this;
                        elapsedRealtime = SystemClock.elapsedRealtime() + 5000;
                        j2 = j;
                        do {
                            mv0.getClass();
                            if (e() != null) {
                            }
                            if (e() != null) {
                            }
                        } while (AbstractC4040fJ2.d(120L, ev0) != enumC7579tT);
                        return enumC7579tT;
                    }
                    RV rv = AbstractC7349sY.a;
                    C2646Zl0 c2646Zl0 = AbstractC5315kP0.a;
                    FV0 fv0 = new FV0(e2, str, null);
                    ev0.Q = this;
                    ev0.R = context;
                    ev0.S = j;
                    ev0.W = 1;
                    if (KX2.h(c2646Zl0, fv0, ev0) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    mv0 = this;
                    ev0.Q = mv0;
                    ev0.R = null;
                    ev0.S = j;
                    ev0.W = 2;
                    if (mv0.c(context, ev0) != enumC7579tT) {
                    }
                } else if (i2 == 1) {
                    long j4 = ev0.S;
                    Context context2 = ev0.R;
                    MV0 mv02 = ev0.Q;
                    LX2.c(obj);
                    j = j4;
                    context = context2;
                    mv0 = mv02;
                    ev0.Q = mv0;
                    ev0.R = null;
                    ev0.S = j;
                    ev0.W = 2;
                    if (mv0.c(context, ev0) != enumC7579tT) {
                        return enumC7579tT;
                    }
                    j3 = j;
                } else {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            if (i2 != 4) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            LX2.c(obj);
                            return new C8338wV0(((Boolean) obj).booleanValue());
                        }
                        elapsedRealtime = ev0.T;
                        j2 = ev0.S;
                        mv0 = ev0.Q;
                        LX2.c(obj);
                        do {
                            mv0.getClass();
                            if (e() != null && g == null && SystemClock.elapsedRealtime() < elapsedRealtime) {
                                ev0.Q = mv0;
                                ev0.S = j2;
                                ev0.T = elapsedRealtime;
                                ev0.W = 3;
                            } else {
                                if (e() != null) {
                                    f = null;
                                    return new C8088vV0(g);
                                }
                                j3 = j2;
                            }
                        } while (AbstractC4040fJ2.d(120L, ev0) != enumC7579tT);
                        return enumC7579tT;
                    }
                    j3 = ev0.S;
                    mv0 = ev0.Q;
                    LX2.c(obj);
                }
                ev0.Q = null;
                ev0.W = 4;
                obj = mv0.b(j3, 15000L, ev0);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
                return new C8338wV0(((Boolean) obj).booleanValue());
            }
        }
        ev0 = new EV0(this, cs);
        obj = ev0.U;
        enumC7579tT = EnumC7579tT.N;
        i2 = ev0.W;
        if (i2 != 0) {
        }
        ev0.Q = null;
        ev0.W = 4;
        obj = mv0.b(j3, 15000L, ev0);
        if (obj == enumC7579tT) {
        }
        return new C8338wV0(((Boolean) obj).booleanValue());
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Enum h(CS cs, Context context, String str) {
        GV0 gv0;
        Object obj;
        int i2;
        String str2;
        Context context2;
        MayaAccessibilityService mayaAccessibilityService;
        String str3;
        Context context3;
        long elapsedRealtime;
        if (cs instanceof GV0) {
            gv0 = (GV0) cs;
            int i3 = gv0.W;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                gv0.W = i3 - Integer.MIN_VALUE;
                obj = gv0.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = gv0.W;
                if (i2 != 0) {
                    LX2.c(obj);
                    C3707e c3707e = C3707e.a;
                    MayaAccessibilityService mayaAccessibilityService2 = MayaAccessibilityService.U;
                    MayaAccessibilityService mayaAccessibilityService3 = MayaAccessibilityService.U;
                    String k = mayaAccessibilityService3 != null ? mayaAccessibilityService3.k() : null;
                    RV rv = AbstractC7349sY.a;
                    C2646Zl0 c2646Zl0 = AbstractC5315kP0.a;
                    HV0 hv0 = new HV0(null, context, str);
                    gv0.Q = context;
                    gv0.R = k;
                    gv0.W = 1;
                    Object h2 = KX2.h(c2646Zl0, hv0, gv0);
                    if (h2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    str2 = k;
                    obj = h2;
                    context2 = context;
                } else {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        elapsedRealtime = gv0.T;
                        mayaAccessibilityService = gv0.S;
                        str3 = gv0.R;
                        context3 = gv0.Q;
                        LX2.c(obj);
                        while (SystemClock.elapsedRealtime() < elapsedRealtime) {
                            String k2 = mayaAccessibilityService.k();
                            if (k2 != null && !k2.equals(str3) && !k2.equals(context3.getPackageName())) {
                                return EnumC7588tV0.N;
                            }
                            gv0.Q = context3;
                            gv0.R = str3;
                            gv0.S = mayaAccessibilityService;
                            gv0.T = elapsedRealtime;
                            gv0.W = 2;
                            if (AbstractC4040fJ2.d(120L, gv0) == enumC7579tT) {
                                return enumC7579tT;
                            }
                        }
                        return EnumC7588tV0.P;
                    }
                    str2 = gv0.R;
                    context2 = gv0.Q;
                    LX2.c(obj);
                }
                if (((Boolean) obj).booleanValue()) {
                    return EnumC7588tV0.Q;
                }
                C3707e c3707e2 = C3707e.a;
                MayaAccessibilityService mayaAccessibilityService4 = MayaAccessibilityService.U;
                MayaAccessibilityService mayaAccessibilityService5 = MayaAccessibilityService.U;
                if (mayaAccessibilityService5 == null) {
                    return EnumC7588tV0.O;
                }
                mayaAccessibilityService = mayaAccessibilityService5;
                str3 = str2;
                context3 = context2;
                elapsedRealtime = SystemClock.elapsedRealtime() + 3000;
                while (SystemClock.elapsedRealtime() < elapsedRealtime) {
                }
                return EnumC7588tV0.P;
            }
        }
        gv0 = new GV0(this, cs);
        obj = gv0.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = gv0.W;
        if (i2 != 0) {
        }
        if (((Boolean) obj).booleanValue()) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0046 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x026c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(CS cs) {
        IV0 iv0;
        int i2;
        String str;
        int i3;
        C1727Qp1 c1727Qp1;
        C3507dB2 r;
        ArrayList arrayList;
        int i4 = 1;
        if (cs instanceof IV0) {
            iv0 = (IV0) cs;
            int i5 = iv0.S;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                iv0.S = i5 - Integer.MIN_VALUE;
                Object obj = iv0.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = iv0.S;
                if (i2 != 0) {
                    LX2.c(obj);
                    iv0.S = 1;
                    obj = j(this, "(function(){try{\nvar W=window,D=document;\nif(!W.__mayaPage||!W.__mayaIds){W.__mayaPage=Date.now().toString(36)+Math.random().toString(36).slice(2,8);W.__mayaNext=1;W.__mayaEls={};W.__mayaIds=new WeakMap();}\nfunction T(s,n){s=(s==null?'':String(s)).replace(/\\s+/g,' ').trim();return n&&s.length>n?s.slice(0,n):s;}\nfunction A(el,k){var v=el.getAttribute?el.getAttribute(k):null;return v==null?'':String(v);}\nfunction vis(el){try{if(!el.getClientRects||el.getClientRects().length===0)return false;var s=W.getComputedStyle(el);if(s.visibility==='hidden'||s.display==='none'||parseFloat(s.opacity)===0)return false;var r=el.getBoundingClientRect();return r.width>1&&r.height>1;}catch(e){return false;}}\nfunction byIds(ids){var o=[];ids.split(/\\s+/).forEach(function(i){var e=i?D.getElementById(i):null;if(e)o.push(e.innerText||e.textContent||'');});return o.join(' ');}\nfunction lab(el){var t=A(el,'aria-labelledby');if(t){t=T(byIds(t),120);if(t)return t;}t=T(A(el,'aria-label'),120);if(t)return t;if(el.labels&&el.labels.length){t=T(el.labels[0].innerText||el.labels[0].textContent,120);if(t)return t;}t=T(A(el,'title'),120);if(t)return t;var p=el.parentElement,h=0;while(p&&h<3){t=T(p.innerText,200);if(t&&t.length<=80)return t;p=p.parentElement;h++;}return '';}\nfunction idOf(el){var id=W.__mayaIds.get(el);if(!id){id=W.__mayaNext++;W.__mayaIds.set(el,id);}W.__mayaEls[id]=el;return id;}\nfunction typ(el){var tg=el.tagName.toLowerCase(),t=A(el,'type').toLowerCase();if(tg==='input')return t||'text';if(tg==='button')return t||'submit';return t;}\nfunction desc(el,full){var tg=el.tagName.toLowerCase(),ty=typ(el),role=A(el,'role').toLowerCase(),ce=el.isContentEditable&&tg!=='input'&&tg!=='textarea',o={};\no.id=idOf(el);o.tag=ce?'editable':tg;o.type=ty;o.role=role;o.label=lab(el);\nvar txt='';if(tg==='input'&&(ty==='submit'||ty==='button'||ty==='reset'||ty==='image'))txt=el.value||A(el,'alt');else if(!ce&&tg!=='input'&&tg!=='textarea'&&tg!=='select')txt=el.innerText||el.textContent||'';\nif(!T(txt)&&el.querySelector){var im=el.querySelector('img[alt]');if(im)txt=A(im,'alt');}\no.text=T(txt,100);o.placeholder=T(A(el,'placeholder'),100);o.name=T(A(el,'name'),80);o.hid=T(el.id,80);o.ac=T(A(el,'autocomplete'),60).toLowerCase();o.im=T(A(el,'inputmode'),20).toLowerCase();\no.value='';o.filled=false;o.checked=null;o.sel=-1;o.optEmpty=true;o.options=[];\nif(tg==='select'){o.sel=el.selectedIndex;var op=el.options[el.selectedIndex];o.optEmpty=op?op.value==='':true;var n=full?400:60;for(var i=0;i<el.options.length&&i<n;i++)o.options.push(T(el.options[i].text,50));}\nelse if(ty==='checkbox'||ty==='radio'){if(tg==='input')o.checked=!!el.checked;}\nelse if(role==='checkbox'||role==='radio'||role==='switch'){o.checked=A(el,'aria-checked')==='true';}\nif(tg==='input'&&ty!=='checkbox'&&ty!=='radio'||tg==='textarea'){o.filled=!!el.value;o.value=ty==='password'?'':T(el.value,200);}\nelse if(ce){o.value=T(el.innerText,200);o.filled=!!o.value;}\no.required=!!el.required||A(el,'aria-required')==='true';o.disabled=!!el.disabled||A(el,'aria-disabled')==='true';o.readonly=!!el.readOnly;\no.maxlength=(typeof el.maxLength==='number')?el.maxLength:-1;\no.form=el.form?Array.prototype.indexOf.call(D.forms,el.form):-1;\no.submit=(tg==='button'&&ty==='submit'&&!!el.form)||(tg==='input'&&(ty==='submit'||ty==='image'));\no.href=tg==='a'?T(el.href,200):'';\no.visible=vis(el)||((ty==='checkbox'||ty==='radio')&&!!el.labels&&el.labels.length>0&&vis(el.labels[0]));\nreturn o;}\nfunction find(id,page){if(W.__mayaPage!==page)return {why:'stale'};var el=W.__mayaEls?W.__mayaEls[id]:null;if(!el||!D.contains(el))return {why:'missing'};return {el:el};}\n\nvar sel='input,textarea,select,button,a[href],[role=button],[role=link],[role=checkbox],[role=radio],[role=switch],[role=tab],[role=menuitem],[role=textbox],[contenteditable=\"\"],[contenteditable=\"true\"],[onclick]';\nvar ns=D.querySelectorAll(sel),els=[];\nfor(var i=0;i<ns.length&&els.length<300;i++){var el=ns[i];if(el.tagName==='INPUT'&&A(el,'type').toLowerCase()==='hidden')continue;var d=desc(el,false);if(d.visible)els.push(d);}\nvar fs=[];for(var f=0;f<D.forms.length&&f<30;f++){var fm=D.forms[f],ins=fm.querySelectorAll('input,textarea,select'),li=[];for(var j=0;j<ins.length&&j<40;j++){var t=ins[j].tagName==='INPUT'?(A(ins[j],'type').toLowerCase()||'text'):ins[j].tagName.toLowerCase();if(t==='hidden')continue;li.push({type:t,name:T(A(ins[j],'name'),40).toLowerCase()});}fs.push({i:f,action:T(A(fm,'action'),200),method:T(A(fm,'method'),10).toLowerCase(),role:T(A(fm,'role'),20).toLowerCase(),inputs:li});}\nvar fr=0,ifr=D.querySelectorAll('iframe');for(var k=0;k<ifr.length;k++)if(vis(ifr[k]))fr++;\nreturn {url:location.href,title:T(D.title,150),page:W.__mayaPage,ready:D.readyState,text:T(D.body?D.body.innerText:'',6000),els:els,forms:fs,frames:fr};\n}catch(e){return {error:String(e&&e.message||e)};}})()", iv0);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                str = (String) obj;
                BB2 bb2 = null;
                if (str != null) {
                    return null;
                }
                JSONObject a2 = C7004rA0.a(str);
                int i6 = 0;
                if (a2 != null) {
                    String o = C6035nH2.o("page", a2);
                    if (o.length() != 0) {
                        JSONArray optJSONArray = a2.optJSONArray("els");
                        if (optJSONArray == null) {
                            optJSONArray = new JSONArray();
                        }
                        ArrayList arrayList2 = new ArrayList(optJSONArray.length());
                        int length = optJSONArray.length();
                        for (int i7 = 0; i7 < length; i7++) {
                            JSONObject optJSONObject = optJSONArray.optJSONObject(i7);
                            if (optJSONObject != null && (r = AbstractC8082vT2.r(optJSONObject)) != null) {
                                arrayList2.add(r);
                            }
                        }
                        JSONArray optJSONArray2 = a2.optJSONArray("forms");
                        if (optJSONArray2 == null) {
                            optJSONArray2 = new JSONArray();
                        }
                        ArrayList arrayList3 = new ArrayList(optJSONArray2.length());
                        int length2 = optJSONArray2.length();
                        int i8 = 0;
                        while (i8 < length2) {
                            JSONObject optJSONObject2 = optJSONArray2.optJSONObject(i8);
                            if (optJSONObject2 != null) {
                                JSONArray optJSONArray3 = optJSONObject2.optJSONArray("inputs");
                                if (optJSONArray3 == null) {
                                    optJSONArray3 = new JSONArray();
                                }
                                C9204zy0 v = BU2.v(i6, optJSONArray3.length());
                                ArrayList arrayList4 = new ArrayList();
                                C8954yy0 it = v.iterator();
                                while (it.P) {
                                    JSONObject optJSONObject3 = optJSONArray3.optJSONObject(it.a());
                                    if (optJSONObject3 != null) {
                                        String o2 = C6035nH2.o("type", optJSONObject3);
                                        Locale locale = Locale.ROOT;
                                        c1727Qp1 = new C1727Qp1(o2.toLowerCase(locale), C6035nH2.o("name", optJSONObject3).toLowerCase(locale));
                                    } else {
                                        c1727Qp1 = null;
                                    }
                                    if (c1727Qp1 != null) {
                                        arrayList4.add(c1727Qp1);
                                    }
                                }
                                int optInt = optJSONObject2.optInt("i", i8);
                                String o3 = C6035nH2.o("action", optJSONObject2);
                                String o4 = C6035nH2.o("method", optJSONObject2);
                                Locale locale2 = Locale.ROOT;
                                arrayList3.add(new C3757eB2(optInt, o3, o4.toLowerCase(locale2), C6035nH2.o("role", optJSONObject2).toLowerCase(locale2), arrayList4));
                                i4 = 1;
                            }
                            i8 += i4;
                            i6 = 0;
                        }
                        i3 = 0;
                        bb2 = new BB2(C6035nH2.o("url", a2), C6035nH2.o("title", a2), o, C6035nH2.o("ready", a2), C6035nH2.o("text", a2), arrayList2, arrayList3, a2.optInt("frames", 0));
                        if (bb2 != null) {
                            return null;
                        }
                        C4608ha0 c4608ha0 = C4608ha0.a;
                        ArrayList arrayList5 = new ArrayList();
                        List<C3507dB2> list = bb2.f;
                        for (Object obj2 : list) {
                            if (((C3507dB2) obj2).b()) {
                                arrayList5.add(obj2);
                            }
                        }
                        ArrayList arrayList6 = new ArrayList(UK.t(list, 10));
                        for (C3507dB2 c3507dB2 : list) {
                            if (c3507dB2.b() && c3507dB2.l.length() != 0) {
                                int i9 = c3507dB2.t;
                                if (i9 >= 0) {
                                    arrayList = new ArrayList();
                                    Iterator it2 = arrayList5.iterator();
                                    while (it2.hasNext()) {
                                        Object next = it2.next();
                                        if (((C3507dB2) next).t == i9) {
                                            arrayList.add(next);
                                        }
                                    }
                                } else {
                                    arrayList = arrayList5;
                                }
                                C4608ha0 c4608ha02 = C4608ha0.a;
                                if (C4608ha0.c(c3507dB2) || C4608ha0.b(c3507dB2, arrayList) != null) {
                                    c3507dB2 = new C3507dB2(c3507dB2.a, c3507dB2.b, c3507dB2.c, c3507dB2.d, c3507dB2.e, c3507dB2.f, c3507dB2.g, c3507dB2.h, c3507dB2.i, c3507dB2.j, c3507dB2.k, "", true, c3507dB2.n, c3507dB2.o, c3507dB2.p, c3507dB2.q, c3507dB2.r, c3507dB2.s, c3507dB2.t, c3507dB2.u, c3507dB2.v, c3507dB2.w, c3507dB2.x, c3507dB2.y);
                                    i3 = i4;
                                }
                            }
                            arrayList6.add(c3507dB2);
                        }
                        if (i3 != 0) {
                            bb2 = new BB2(bb2.a, bb2.b, bb2.c, bb2.d, bb2.e, arrayList6, bb2.g, bb2.h);
                        }
                        h = bb2;
                        return bb2;
                    }
                }
                i3 = 0;
                if (bb2 != null) {
                }
            }
        }
        iv0 = new IV0(this, cs);
        Object obj3 = iv0.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = iv0.S;
        if (i2 != 0) {
        }
        str = (String) obj3;
        BB2 bb22 = null;
        if (str != null) {
        }
    }
}
