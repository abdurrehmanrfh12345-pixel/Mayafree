package defpackage;

import android.content.Context;
import android.media.AudioManager;
import com.getmaya.android.core.MayaForegroundService;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: jk1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5149jk1 {
    public static final C5149jk1 a = new Object();
    public static final AS b = AbstractC5815mP0.a(AbstractC6588pV.c(AbstractC5565lP0.a(), AbstractC7349sY.b));
    public static final AtomicBoolean c = new AtomicBoolean(false);
    public static final ConcurrentHashMap d = new ConcurrentHashMap();

    /* JADX WARN: Can't wrap try/catch for region: R(12:1|(2:3|(10:5|6|7|(1:(1:(1:(8:12|13|(1:15)(2:23|(1:25)(2:26|(1:28)(2:29|30)))|16|17|18|19|20)(2:31|32))(4:33|34|(2:35|(2:37|(6:44|45|46|18|19|20)(1:39))(8:47|48|(1:50)(1:74)|(1:73)(1:54)|55|(8:57|(1:68)|61|62|63|(1:65)|19|20)|69|(1:72)(8:71|13|(0)(0)|16|17|18|19|20)))|42))(1:75))(2:82|(1:85)(1:84))|76|(1:78)|79|(4:81|34|(2:35|(0)(0))|42)|19|20))|87|6|7|(0)(0)|76|(0)|79|(0)|19|20) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(long j, CS cs, Context context, String str) {
        C4147fk1 c4147fk1;
        int i;
        Context context2;
        C5149jk1 c5149jk1;
        String str2;
        C3896ek1 b2;
        long currentTimeMillis;
        Context context3;
        C4147fk1 c4147fk12;
        C5149jk1 c5149jk12;
        String str3;
        C3896ek1 c3896ek1;
        EnumC3646dk1 enumC3646dk1;
        J40 j40;
        String str4;
        J40 j402;
        InterfaceC2639Zj1 interfaceC2639Zj1;
        String str5;
        C5149jk1 c5149jk13 = a;
        if (cs instanceof C4147fk1) {
            C4147fk1 c4147fk13 = (C4147fk1) cs;
            int i2 = c4147fk13.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4147fk13.W = i2 - Integer.MIN_VALUE;
                c4147fk1 = c4147fk13;
                Object obj = c4147fk1.V;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c4147fk1.W;
                C0589Fq2 c0589Fq2 = C0589Fq2.a;
                if (i != 0) {
                    LX2.c(obj);
                    c4147fk1.Q = c5149jk13;
                    context2 = context;
                    c4147fk1.R = context2;
                    c4147fk1.S = str;
                    c4147fk1.W = 1;
                    if (AbstractC4040fJ2.d(j, c4147fk1) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c5149jk1 = c5149jk13;
                    str2 = str;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            enumC3646dk1 = (EnumC3646dk1) c4147fk1.T;
                            j40 = (J40) c4147fk1.S;
                            str3 = (String) c4147fk1.R;
                            c5149jk12 = c4147fk1.Q;
                            LX2.c(obj);
                            interfaceC2639Zj1 = (InterfaceC2639Zj1) obj;
                            if (!(interfaceC2639Zj1 instanceof C2535Yj1)) {
                                str5 = "usable";
                            } else if (interfaceC2639Zj1 instanceof C2431Xj1) {
                                str5 = "too_slow";
                            } else {
                                if (!(interfaceC2639Zj1 instanceof C2327Wj1)) {
                                    throw new RuntimeException();
                                }
                                str5 = "failed";
                            }
                            String lowerCase = enumC3646dk1.name().toLowerCase(Locale.ROOT);
                            String b3 = j40.b();
                            StringBuilder o = AbstractC8195vw.o("TTS-LOCAL speed auto (", str3, ", ", lowerCase, "): ");
                            o.append(str5);
                            o.append(" pack=");
                            o.append(b3);
                            String sb = o.toString();
                            c5149jk12.getClass();
                            W5.c(sb);
                            return c0589Fq2;
                        }
                        currentTimeMillis = c4147fk1.U;
                        c3896ek1 = (C3896ek1) c4147fk1.T;
                        str3 = (String) c4147fk1.S;
                        context3 = (Context) c4147fk1.R;
                        C5149jk1 c5149jk14 = c4147fk1.Q;
                        LX2.c(obj);
                        c4147fk12 = c4147fk1;
                        c5149jk12 = c5149jk14;
                        do {
                            c5149jk12.getClass();
                            if (!c(context3)) {
                                InterfaceC3916ep1 a2 = C1080Kj1.a(C1080Kj1.a, context3);
                                C3665dp1 c3665dp1 = a2 instanceof C3665dp1 ? (C3665dp1) a2 : null;
                                if (!TX2.b((c3665dp1 == null || (j402 = c3665dp1.a) == null) ? null : j402.d(), c3896ek1.a.d())) {
                                    C3896ek1 b4 = b(context3, str3);
                                    String b5 = c3896ek1.a.b();
                                    if (b4 == null || (str4 = AbstractC5894mj.s("checking ", b4.a.b())) == null) {
                                        str4 = "nothing to check";
                                    }
                                    StringBuilder o2 = AbstractC8195vw.o("TTS-LOCAL speed auto (", str3, "): the voice moved from ", b5, " while waiting: ");
                                    o2.append(str4);
                                    try {
                                        W5.c(o2.toString());
                                    } catch (Throwable unused) {
                                    }
                                    if (b4 != null) {
                                        c3896ek1 = b4;
                                    }
                                    return c0589Fq2;
                                }
                                J40 j403 = c3896ek1.a;
                                enumC3646dk1 = c3896ek1.b;
                                C4649hk1 c4649hk1 = new C4649hk1(context3, j403, new Object(), null);
                                c4147fk12.Q = c5149jk12;
                                c4147fk12.R = str3;
                                c4147fk12.S = j403;
                                c4147fk12.T = enumC3646dk1;
                                c4147fk12.W = 3;
                                obj = AbstractC5815mP0.c(c4649hk1, c4147fk12);
                                if (obj == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                j40 = j403;
                                interfaceC2639Zj1 = (InterfaceC2639Zj1) obj;
                                if (!(interfaceC2639Zj1 instanceof C2535Yj1)) {
                                }
                                String lowerCase2 = enumC3646dk1.name().toLowerCase(Locale.ROOT);
                                String b32 = j40.b();
                                StringBuilder o3 = AbstractC8195vw.o("TTS-LOCAL speed auto (", str3, ", ", lowerCase2, "): ");
                                o3.append(str5);
                                o3.append(" pack=");
                                o3.append(b32);
                                String sb2 = o3.toString();
                                c5149jk12.getClass();
                                W5.c(sb2);
                                return c0589Fq2;
                            }
                            if (System.currentTimeMillis() - currentTimeMillis > 10800000) {
                                W5.c(AbstractC1815Rl1.g("TTS-LOCAL speed auto (", str3, "): not run, no quiet moment in 180 min"));
                                return c0589Fq2;
                            }
                            c4147fk12.Q = c5149jk12;
                            c4147fk12.R = context3;
                            c4147fk12.S = str3;
                            c4147fk12.T = c3896ek1;
                            c4147fk12.U = currentTimeMillis;
                            c4147fk12.W = 2;
                        } while (AbstractC4040fJ2.d(30000L, c4147fk12) != enumC7579tT);
                        return enumC7579tT;
                    }
                    str2 = (String) c4147fk1.S;
                    Context context4 = (Context) c4147fk1.R;
                    c5149jk1 = c4147fk1.Q;
                    LX2.c(obj);
                    context2 = context4;
                }
                C1080Kj1 c1080Kj1 = C1080Kj1.a;
                if (!C1080Kj1.b) {
                    C1080Kj1.h(context2);
                }
                c5149jk1.getClass();
                b2 = b(context2, str2);
                if (b2 != null) {
                    currentTimeMillis = System.currentTimeMillis();
                    C5149jk1 c5149jk15 = c5149jk1;
                    context3 = context2;
                    c4147fk12 = c4147fk1;
                    c5149jk12 = c5149jk15;
                    str3 = str2;
                    c3896ek1 = b2;
                    do {
                        c5149jk12.getClass();
                        if (!c(context3)) {
                        }
                    } while (AbstractC4040fJ2.d(30000L, c4147fk12) != enumC7579tT);
                    return enumC7579tT;
                }
                return c0589Fq2;
            }
        }
        c4147fk1 = new DS(cs);
        Object obj2 = c4147fk1.V;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c4147fk1.W;
        C0589Fq2 c0589Fq22 = C0589Fq2.a;
        if (i != 0) {
        }
        C1080Kj1 c1080Kj12 = C1080Kj1.a;
        if (!C1080Kj1.b) {
        }
        c5149jk1.getClass();
        b2 = b(context2, str2);
        if (b2 != null) {
        }
        return c0589Fq22;
    }

    public static C3896ek1 b(Context context, String str) {
        J40 j40;
        InterfaceC3916ep1 a2 = C1080Kj1.a(C1080Kj1.a, context);
        C3665dp1 c3665dp1 = a2 instanceof C3665dp1 ? (C3665dp1) a2 : null;
        if (c3665dp1 == null || (j40 = c3665dp1.a) == null) {
            return null;
        }
        if (j40 instanceof I40) {
            C5496l8 c5496l8 = C5496l8.a;
            if (C5496l8.d.a(j40.b()) != EnumC5169jp1.N) {
                try {
                    W5.c(AbstractC1815Rl1.g("TTS-LOCAL speed auto (", str, "): not run, the pack's key is not in hand yet"));
                } catch (Throwable unused) {
                }
                return null;
            }
        }
        String z = C0767Hj0.z(j40);
        int p = C0767Hj0.p();
        C2223Vj1 R = C0767Hj0.R(context, j40.b());
        long currentTimeMillis = System.currentTimeMillis();
        EnumC3646dk1 enumC3646dk1 = EnumC3646dk1.N;
        EnumC3646dk1 enumC3646dk12 = (R == null || !TX2.b(R.a, z)) ? EnumC3646dk1.O : R.b != p ? EnumC3646dk1.P : (R.c || currentTimeMillis - R.f <= 86400000) ? enumC3646dk1 : EnumC3646dk1.Q;
        if (enumC3646dk12 == enumC3646dk1) {
            return null;
        }
        String str2 = j40.b() + "|" + z + "|" + p;
        ConcurrentHashMap concurrentHashMap = d;
        Integer num = (Integer) concurrentHashMap.get(str2);
        if (num == null) {
            num = 0;
        }
        int intValue = num.intValue();
        if (intValue >= 3) {
            return null;
        }
        concurrentHashMap.put(str2, Integer.valueOf(intValue + 1));
        return new C3896ek1(j40, enumC3646dk12);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024 A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:2:0x0000, B:4:0x0010, B:8:0x001a, B:10:0x0024, B:14:0x0030), top: B:1:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean c(Context context) {
        Object rk1;
        EnumC5732m41 enumC5732m41;
        boolean z;
        boolean z2;
        try {
            enumC5732m41 = (EnumC5732m41) MayaForegroundService.E5.N.getValue();
            z = true;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (enumC5732m41 != EnumC5732m41.N && enumC5732m41 != EnumC5732m41.R) {
            z2 = false;
            AudioManager audioManager = (AudioManager) context.getSystemService(AudioManager.class);
            int mode = audioManager == null ? audioManager.getMode() : 0;
            if (z2 || mode != 0) {
                z = false;
            }
            rk1 = Boolean.valueOf(z);
            Object obj = Boolean.FALSE;
            if (rk1 instanceof RK1) {
                rk1 = obj;
            }
            return ((Boolean) rk1).booleanValue();
        }
        z2 = true;
        AudioManager audioManager2 = (AudioManager) context.getSystemService(AudioManager.class);
        if (audioManager2 == null) {
        }
        if (z2) {
        }
        z = false;
        rk1 = Boolean.valueOf(z);
        Object obj2 = Boolean.FALSE;
        if (rk1 instanceof RK1) {
        }
        return ((Boolean) rk1).booleanValue();
    }

    public static void d(long j, Context context, String str) {
        Context applicationContext = context.getApplicationContext();
        if (c.compareAndSet(false, true)) {
            KX2.d(b, null, 0, new C4899ik1(j, null, applicationContext, str), 3);
        }
    }
}
