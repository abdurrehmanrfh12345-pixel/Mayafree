package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public final class UU1 {
    public static final /* synthetic */ WA0[] a;

    static {
        JD1 jd1 = new JD1(C1645Pv.N, UU1.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0);
        AbstractC5784mH1.a.getClass();
        a = new WA0[]{jd1};
    }

    public static final C2258Vs0 a(UU1 uu1, Context context) {
        C2258Vs0 c2258Vs0;
        uu1.getClass();
        C7009rB1 c7009rB1 = IW1.i;
        WA0 wa0 = a[0];
        c7009rB1.getClass();
        C2258Vs0 c2258Vs02 = c7009rB1.f;
        if (c2258Vs02 != null) {
            return c2258Vs02;
        }
        synchronized (c7009rB1.e) {
            try {
                if (c7009rB1.f == null) {
                    Context applicationContext = context.getApplicationContext();
                    CT ct = c7009rB1.b;
                    List list = (List) c7009rB1.c.l(applicationContext);
                    InterfaceC7329sT interfaceC7329sT = c7009rB1.d;
                    C1283Mi1 c1283Mi1 = new C1283Mi1(AbstractC8108va0.a, new D4(new C5982n41(22, applicationContext, c7009rB1), 13));
                    if (ct == null) {
                        ct = new C1310Mp0(6);
                    }
                    c7009rB1.f = new C2258Vs0(new C2258Vs0(new C4838iV(c1283Mi1, Collections.singletonList(new BU(list, null)), ct, interfaceC7329sT), 11), 11);
                }
                c2258Vs0 = c7009rB1.f;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c2258Vs0;
    }

    public static String b(String str) {
        String h = h(str);
        if (AbstractC2396Xa2.p(h) || IW1.O0.e(h(h))) {
            return null;
        }
        if (AbstractC1564Pa2.y(h, '@')) {
            return "That is an email address, not an API key. Create a key in Google AI Studio — it starts with \"AQ.\" (older keys with \"AIza\").";
        }
        for (int i = 0; i < h.length(); i++) {
            char charAt = h.charAt(i);
            if (charAt == '\n' || charAt == '\r' || charAt == '\t') {
                return "That is a whole block of text, not a key. Paste only the key itself — one line, starting with \"AQ.\" (or \"AIza\" for older keys).";
            }
        }
        return AbstractC1564Pa2.y(h, ' ') ? "An API key has no spaces in it. Copy and paste the whole key — it starts with \"AQ.\" (older keys with \"AIza\")." : (AbstractC2396Xa2.u(h, "AIza", false) || AbstractC2396Xa2.u(h, "AQ.", false)) ? AbstractC2396Xa2.u(h, "AIza", false) ? AbstractC5894mj.i("That key is incomplete — \"AIza\" needs 35 more characters after it (39 in total). This one has ", h.length(), ".") : "That key's format is not right. Copy it again from AI Studio." : "That does not look like an API key. It needs to be the key from Google, not your name or any other text — it starts with \"AQ.\" (older keys with \"AIza\").";
    }

    public static String c(String str) {
        Object obj;
        String str2;
        Iterator it = IW1.S0.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (TX2.b(((DT) obj).a, str)) {
                break;
            }
        }
        DT dt = (DT) obj;
        return (dt == null || (str2 = dt.b) == null) ? "+".concat(str) : str2;
    }

    public static ArrayList e() {
        List<C7935ut1> list = AbstractC0600Ft1.a;
        ArrayList arrayList = new ArrayList(UK.t(list, 10));
        for (C7935ut1 c7935ut1 : list) {
            arrayList.add(new C1727Qp1(c7935ut1.a.N, c7935ut1.b));
        }
        return arrayList;
    }

    public static boolean f(String str) {
        int i;
        if (!AbstractC2396Xa2.p(str)) {
            for (0; i < str.length(); i + 1) {
                char charAt = str.charAt(i);
                i = ('!' <= charAt && charAt < 127) ? i + 1 : 0;
            }
            return true;
        }
        return false;
    }

    public static C7266sD0 g(String str) {
        Object obj;
        Iterator it = IW1.T0.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (TX2.b(((C7266sD0) obj).a, str)) {
                break;
            }
        }
        C7266sD0 c7266sD0 = (C7266sD0) obj;
        return c7266sD0 == null ? (C7266sD0) SK.K(IW1.T0) : c7266sD0;
    }

    public static String h(String str) {
        String t0 = AbstractC1564Pa2.t0(AbstractC1564Pa2.s0(str).toString(), '\"', '\'', '`');
        C3577dT0 b = C6534pH1.b(IW1.O0, t0);
        return b != null ? AbstractC1564Pa2.v0(b.a.group(), '.') : t0;
    }

    public static String i(String str) {
        String obj;
        return TX2.b((str == null || (obj = AbstractC1564Pa2.s0(str).toString()) == null) ? null : obj.toLowerCase(Locale.ROOT), "female") ? "female" : "male";
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0038, code lost:
    
        if (r9 != 3) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:?, code lost:
    
        return "Aoede";
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:?, code lost:
    
        return "Charon";
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0054, code lost:
    
        if (r9 != 3) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String j(V41 v41, EnumC0392Dt1 enumC0392Dt1) {
        String str;
        List list = AbstractC2688Zv2.a;
        int ordinal = enumC0392Dt1.ordinal();
        if (ordinal == 0) {
            str = v41.d;
        } else if (ordinal == 1) {
            str = v41.e;
        } else if (ordinal == 2) {
            str = v41.f;
        } else {
            if (ordinal != 3) {
                throw new RuntimeException();
            }
            str = v41.g;
        }
        C3702dy2 a2 = AbstractC2688Zv2.a(str);
        if (a2 == null) {
            int ordinal2 = enumC0392Dt1.ordinal();
            if (ordinal2 == 1) {
                return "Kore";
            }
            if (ordinal2 != 2) {
            }
            return "Algenib";
        }
        if (a2.c == AbstractC0600Ft1.b(enumC0392Dt1)) {
            return a2.a;
        }
        int ordinal3 = enumC0392Dt1.ordinal();
        if (ordinal3 == 1) {
            return "Kore";
        }
        if (ordinal3 != 2) {
        }
        return "Algenib";
    }

    public final IW1 d(Context context) {
        IW1 iw1 = IW1.V0;
        if (iw1 == null) {
            synchronized (this) {
                iw1 = IW1.V0;
                if (iw1 == null) {
                    iw1 = new IW1(context.getApplicationContext());
                    IW1.V0 = iw1;
                }
            }
        }
        return iw1;
    }
}
