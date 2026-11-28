package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: ag, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2876ag {
    public static final C7562tO2 i = new C7562tO2(18);
    public static volatile C2876ag j;
    public final Context a;
    public final File b;
    public List e;
    public long g;
    public boolean h;
    public final Object c = new Object();
    public final AS d = AbstractC5815mP0.a(AbstractC6588pV.c(AbstractC5565lP0.a(), AbstractC7349sY.b));
    public final LinkedHashMap f = new LinkedHashMap();

    public C2876ag(Context context) {
        this.a = context;
        this.b = new File(context.getFilesDir(), "app_index.json");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v16, types: [zf] */
    public static final List a(C2876ag c2876ag) {
        List list;
        Set d;
        List list2;
        Object rk1;
        String str;
        PackageManager packageManager = c2876ag.a.getPackageManager();
        try {
            List<ResolveInfo> queryIntentActivities = packageManager.queryIntentActivities(new Intent("android.intent.action.MAIN").addCategory("android.intent.category.LAUNCHER"), 0);
            ArrayList arrayList = new ArrayList();
            for (ResolveInfo resolveInfo : queryIntentActivities) {
                ActivityInfo activityInfo = resolveInfo.activityInfo;
                String str2 = activityInfo != null ? activityInfo.packageName : null;
                if (str2 != null) {
                    try {
                        rk1 = resolveInfo.loadLabel(packageManager).toString();
                    } catch (Throwable th) {
                        rk1 = new RK1(th);
                    }
                    if (rk1 instanceof RK1) {
                        rk1 = null;
                    }
                    String str3 = (String) rk1;
                    if (str3 != null) {
                        str = AbstractC2396Xa2.p(str3) ^ true ? str3 : null;
                        str = str != null ? new C9127zf(str2, str) : null;
                    }
                    str = str2;
                }
                if (str != null) {
                    arrayList.add(str);
                }
            }
            HashSet hashSet = new HashSet();
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (hashSet.add(((C9127zf) next).a)) {
                    arrayList2.add(next);
                }
            }
            list = SK.k0(arrayList2, new C6108na(8));
        } catch (Exception e) {
            File file = W5.a;
            YK1.d("APPS scan failed: ", e.getMessage());
            synchronized (c2876ag.c) {
                c2876ag.d();
                List list3 = c2876ag.e;
                if (list3 != null) {
                    return list3;
                }
                list = H30.N;
            }
        }
        if (list.isEmpty()) {
            synchronized (c2876ag.c) {
                c2876ag.d();
                list2 = c2876ag.e;
            }
            if (list2 != null) {
                return list2;
            }
        }
        synchronized (c2876ag.c) {
            try {
                c2876ag.d();
                c2876ag.e = list;
                c2876ag.g = System.currentTimeMillis();
                Map map = AbstractC0862Ih.a;
                LinkedHashMap linkedHashMap = c2876ag.f;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(CP0.e(linkedHashMap.size()));
                for (Object obj : linkedHashMap.entrySet()) {
                    linkedHashMap2.put(((Map.Entry) obj).getKey(), ((C1685Qf) ((Map.Entry) obj).getValue()).b);
                }
                d = AbstractC0862Ih.d(linkedHashMap2, list);
                Iterator it2 = d.iterator();
                while (it2.hasNext()) {
                    c2876ag.f.remove((String) it2.next());
                }
                c2876ag.e();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        File file2 = W5.a;
        W5.c("APPS scanned " + list.size() + " apps" + (d.isEmpty() ? "" : AbstractC5894mj.i(", dropped ", d.size(), " alias(es) for uninstalled apps")));
        return list;
    }

    public final Object b(CS cs) {
        return KX2.h(AbstractC7349sY.b, new C1997Tf(this, null), cs);
    }

    public final void c() {
        synchronized (this.c) {
            d();
            this.g = 0L;
        }
        KX2.d(this.d, null, 0, new C2101Uf(this, null), 3);
    }

    public final void d() {
        LinkedHashMap linkedHashMap = this.f;
        if (this.h) {
            return;
        }
        this.h = true;
        try {
            String str = T03.c(this.b, C2085Ub.W).a;
            if (str == null) {
                return;
            }
            JSONObject jSONObject = new JSONObject(str);
            this.g = jSONObject.optLong("scanned_at");
            JSONArray optJSONArray = jSONObject.optJSONArray("apps");
            if (optJSONArray != null) {
                ArrayList arrayList = new ArrayList(optJSONArray.length());
                int length = optJSONArray.length();
                for (int i2 = 0; i2 < length; i2++) {
                    JSONObject optJSONObject = optJSONArray.optJSONObject(i2);
                    if (optJSONObject != null) {
                        String optString = optJSONObject.optString("p");
                        if (!AbstractC2396Xa2.p(optString)) {
                            String optString2 = optJSONObject.optString("l");
                            if (AbstractC2396Xa2.p(optString2)) {
                                optString2 = optString;
                            }
                            arrayList.add(new C9127zf(optString, optString2));
                        }
                    }
                }
                if (true ^ arrayList.isEmpty()) {
                    this.e = arrayList;
                }
            }
            JSONObject optJSONObject2 = jSONObject.optJSONObject("aliases");
            if (optJSONObject2 != null) {
                Iterator<String> keys = optJSONObject2.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    JSONObject optJSONObject3 = optJSONObject2.optJSONObject(next);
                    if (optJSONObject3 != null) {
                        String optString3 = optJSONObject3.optString("p");
                        if (!AbstractC2396Xa2.p(optString3)) {
                            String optString4 = optJSONObject3.optString("l");
                            linkedHashMap.put(next, new C1685Qf(optJSONObject3.optInt("n"), optJSONObject3.optLong("at"), next, optString3, AbstractC2396Xa2.p(optString4) ? optString3 : optString4));
                        }
                    }
                }
            }
        } catch (Exception e) {
            File file = W5.a;
            YK1.d("APPS index unreadable, starting fresh: ", e.getMessage());
            this.e = null;
            linkedHashMap.clear();
            this.g = 0L;
        }
    }

    public final void e() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("v", 1);
            jSONObject.put("scanned_at", this.g);
            JSONArray jSONArray = new JSONArray();
            List<C9127zf> list = this.e;
            if (list != null) {
                for (C9127zf c9127zf : list) {
                    jSONArray.put(new JSONObject().put("p", c9127zf.a).put("l", c9127zf.b));
                }
            }
            jSONObject.put("apps", jSONArray);
            JSONObject jSONObject2 = new JSONObject();
            for (C1685Qf c1685Qf : this.f.values()) {
                jSONObject2.put(c1685Qf.a, new JSONObject().put("p", c1685Qf.b).put("l", c1685Qf.c).put("at", c1685Qf.d).put("n", c1685Qf.e));
            }
            jSONObject.put("aliases", jSONObject2);
            if (AbstractC4084fU2.j(this.b, jSONObject.toString())) {
                return;
            }
            W5.c("APPS index not saved");
        } catch (Exception e) {
            File file = W5.a;
            YK1.d("APPS index not saved: ", e.getMessage());
        }
    }

    public final Object f(String str, DS ds) {
        return KX2.h(AbstractC7349sY.b, new C2517Yf(this, null, str), ds);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0043 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(CS cs) {
        C2621Zf c2621Zf;
        int i2;
        C2876ag c2876ag;
        List k0;
        if (cs instanceof C2621Zf) {
            c2621Zf = (C2621Zf) cs;
            int i3 = c2621Zf.T;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c2621Zf.T = i3 - Integer.MIN_VALUE;
                Object obj = c2621Zf.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = c2621Zf.T;
                if (i2 != 0) {
                    LX2.c(obj);
                    c2621Zf.Q = this;
                    c2621Zf.T = 1;
                    if (b(c2621Zf) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c2876ag = this;
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c2876ag = c2621Zf.Q;
                    LX2.c(obj);
                }
                synchronized (c2876ag.c) {
                    k0 = SK.k0(c2876ag.f.values(), new C6108na(9));
                }
                return k0;
            }
        }
        c2621Zf = new C2621Zf(this, cs);
        Object obj2 = c2621Zf.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = c2621Zf.T;
        if (i2 != 0) {
        }
        synchronized (c2876ag.c) {
        }
    }
}
