package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: oq2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6425oq2 {
    public static final Object a = new Object();
    public static volatile boolean b;
    public static volatile boolean c;
    public static final M92 d;
    public static final M92 e;
    public static final ConcurrentHashMap f;

    static {
        M92 b2 = AbstractC8066vP2.b(EnumC5425kq2.Q);
        d = b2;
        e = b2;
        f = new ConcurrentHashMap();
    }

    public static String a(Context context) {
        Object rk1;
        try {
            rk1 = g(context).getString("ui_choice", null);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        return (String) (rk1 instanceof RK1 ? null : rk1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [RK1] */
    public static Context b(Context context, EnumC5425kq2 enumC5425kq2) {
        Context rk1;
        ConcurrentHashMap concurrentHashMap = f;
        Context context2 = (Context) concurrentHashMap.get(enumC5425kq2);
        if (context2 != null) {
            return context2;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        try {
            Locale forLanguageTag = Locale.forLanguageTag(enumC5425kq2.N);
            Configuration configuration = new Configuration();
            configuration.setLocale(forLanguageTag);
            configuration.setLayoutDirection(forLanguageTag);
            rk1 = context.createConfigurationContext(configuration);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (SK1.a(rk1) == null) {
            context = rk1;
        }
        Context context3 = context;
        Context context4 = (Context) concurrentHashMap.putIfAbsent(enumC5425kq2, context3);
        return context4 == null ? context3 : context4;
    }

    public static EnumC5425kq2 c(Context context) {
        if (!b) {
            synchronized (a) {
                d(context);
            }
        }
        return (EnumC5425kq2) d.getValue();
    }

    public static void d(Context context) {
        Object rk1;
        if (b) {
            return;
        }
        try {
            rk1 = g(context).getString("conversation_language", null);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        M92 m92 = d;
        EnumC5425kq2 h = h(a(context), (String) rk1);
        m92.getClass();
        m92.j(null, h);
        b = true;
    }

    public static EnumC5425kq2 e(Context context) {
        Object rk1;
        try {
            rk1 = g(context).getString("conversation_language", null);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        return h(null, (String) rk1);
    }

    public static Context f(Context context) {
        Object rk1;
        EnumC5425kq2 c2 = c(context);
        try {
            Locale locale = context.getResources().getConfiguration().getLocales().get(0);
            rk1 = locale != null ? locale.toLanguageTag() : null;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        return TX2.b((String) (rk1 instanceof RK1 ? null : rk1), c2.N) ? context : b(context, c2);
    }

    public static SharedPreferences g(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        return context.getSharedPreferences("maya_ui_language", 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0078, code lost:
    
        if (r2.equals("bn_bd") == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00b8, code lost:
    
        return defpackage.EnumC5425kq2.T;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00b1, code lost:
    
        if (r2.equals("bn") == false) goto L57;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static EnumC5425kq2 h(String str, String str2) {
        String obj;
        C3180bt0 c3180bt0 = EnumC5425kq2.O;
        C5917mo2 c5917mo2 = C5917mo2.X;
        c3180bt0.getClass();
        EnumC5425kq2 h = C3180bt0.h(str);
        if (h != null) {
            return h;
        }
        String lowerCase = (str2 == null || (obj = AbstractC1564Pa2.s0(str2).toString()) == null) ? null : obj.toLowerCase(Locale.ROOT);
        if (lowerCase == null) {
            lowerCase = "";
        }
        if (lowerCase.length() == 0 || lowerCase.equals("hinglish")) {
            return EnumC5425kq2.Q;
        }
        if (!EnumC5425kq2.P.contains(lowerCase) && ((Boolean) c5917mo2.l(lowerCase)).booleanValue()) {
            int hashCode = lowerCase.hashCode();
            if (hashCode != 3148) {
                if (hashCode != 3241) {
                    if (hashCode != 3329) {
                        if (hashCode != 3511) {
                            if (hashCode != 3741) {
                                if (hashCode == 93876501) {
                                }
                            } else if (lowerCase.equals("ur")) {
                                return EnumC5425kq2.U;
                            }
                        } else if (lowerCase.equals("ne")) {
                            return EnumC5425kq2.V;
                        }
                    } else if (lowerCase.equals("hi")) {
                        return EnumC5425kq2.S;
                    }
                } else if (lowerCase.equals("en")) {
                    return EnumC5425kq2.R;
                }
                return EnumC5425kq2.R;
            }
        }
        return EnumC5425kq2.Q;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [RK1] */
    public static Context i(Context context) {
        Context rk1;
        try {
            Locale forLanguageTag = Locale.forLanguageTag(c(context).N);
            Configuration configuration = new Configuration();
            configuration.setLocale(forLanguageTag);
            configuration.setLayoutDirection(forLanguageTag);
            rk1 = context.createConfigurationContext(configuration);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (SK1.a(rk1) == null) {
            context = rk1;
        }
        return context;
    }
}
