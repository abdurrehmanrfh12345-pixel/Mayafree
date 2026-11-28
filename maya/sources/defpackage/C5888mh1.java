package defpackage;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.provider.Settings;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.MainActivity;
import com.getmaya.android.R;
import java.io.File;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: mh1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5888mh1 {
    public static final C5435kt0 k = new C5435kt0(6);
    public static final SimpleDateFormat l;
    public static volatile C5888mh1 m;
    public final Context a;
    public final IW1 b;
    public final File c;
    public final Object d;
    public final M92 e;
    public final M92 f;
    public final M92 g;
    public final M92 h;
    public volatile long i;
    public final C0868Ii1 j;

    static {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        l = simpleDateFormat;
    }

    public C5888mh1(Context context) {
        this.a = context;
        this.b = IW1.g.d(context);
        this.c = new File(context.getFilesDir(), "maya_notices.json");
        Object obj = new Object();
        this.d = obj;
        M92 b = AbstractC8066vP2.b(H30.N);
        this.e = b;
        this.f = b;
        M92 b2 = AbstractC8066vP2.b(0);
        this.g = b2;
        this.h = b2;
        C0764Hi1 c0764Hi1 = new C0764Hi1();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c0764Hi1.b(10L, timeUnit);
        this.j = AbstractC8195vw.d(c0764Hi1, 20L, timeUnit, c0764Hi1);
        synchronized (obj) {
            e(c());
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00cf A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00d5 A[Catch: Exception -> 0x0037, TryCatch #5 {Exception -> 0x0037, blocks: (B:11:0x0032, B:12:0x00c6, B:15:0x00d1, B:17:0x00d5, B:20:0x00de, B:21:0x00e2, B:24:0x00eb, B:25:0x00ec, B:28:0x00f1, B:29:0x00f2, B:31:0x00f3, B:33:0x0122, B:34:0x0139, B:44:0x0186, B:110:0x018c, B:111:0x018f, B:23:0x00e3, B:36:0x015d, B:38:0x0163, B:41:0x016f, B:43:0x017a, B:107:0x018a), top: B:10:0x0032, inners: #2, #4, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00de A[Catch: Exception -> 0x0037, TryCatch #5 {Exception -> 0x0037, blocks: (B:11:0x0032, B:12:0x00c6, B:15:0x00d1, B:17:0x00d5, B:20:0x00de, B:21:0x00e2, B:24:0x00eb, B:25:0x00ec, B:28:0x00f1, B:29:0x00f2, B:31:0x00f3, B:33:0x0122, B:34:0x0139, B:44:0x0186, B:110:0x018c, B:111:0x018f, B:23:0x00e3, B:36:0x015d, B:38:0x0163, B:41:0x016f, B:43:0x017a, B:107:0x018a), top: B:10:0x0032, inners: #2, #4, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0122 A[Catch: Exception -> 0x0037, TryCatch #5 {Exception -> 0x0037, blocks: (B:11:0x0032, B:12:0x00c6, B:15:0x00d1, B:17:0x00d5, B:20:0x00de, B:21:0x00e2, B:24:0x00eb, B:25:0x00ec, B:28:0x00f1, B:29:0x00f2, B:31:0x00f3, B:33:0x0122, B:34:0x0139, B:44:0x0186, B:110:0x018c, B:111:0x018f, B:23:0x00e3, B:36:0x015d, B:38:0x0163, B:41:0x016f, B:43:0x017a, B:107:0x018a), top: B:10:0x0032, inners: #2, #4, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0163 A[Catch: all -> 0x0168, TryCatch #4 {all -> 0x0168, blocks: (B:36:0x015d, B:38:0x0163, B:41:0x016f, B:43:0x017a), top: B:35:0x015d, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x017a A[Catch: all -> 0x0168, TRY_LEAVE, TryCatch #4 {all -> 0x0168, blocks: (B:36:0x015d, B:38:0x0163, B:41:0x016f, B:43:0x017a), top: B:35:0x015d, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(C5888mh1 c5888mh1, CS cs) {
        C5638lh1 c5638lh1;
        Object obj;
        int i;
        Long l2;
        long longValue;
        C5888mh1 c5888mh12;
        Exception e;
        long j;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        List list;
        String str;
        Charset a;
        JK1 f;
        String y;
        String format;
        c5888mh1.getClass();
        try {
            if (cs instanceof C5638lh1) {
                c5638lh1 = (C5638lh1) cs;
                int i2 = c5638lh1.W;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    c5638lh1.W = i2 - Integer.MIN_VALUE;
                    obj = c5638lh1.U;
                    EnumC7579tT enumC7579tT = EnumC7579tT.N;
                    i = c5638lh1.W;
                    ArrayList<C5137jh1> arrayList = null;
                    if (i != 0) {
                        LX2.c(obj);
                        synchronized (c5888mh1.d) {
                            try {
                                Iterator it = c5888mh1.c().iterator();
                                if (it.hasNext()) {
                                    l2 = new Long(((C5137jh1) it.next()).i);
                                    while (it.hasNext()) {
                                        Long l3 = new Long(((C5137jh1) it.next()).i);
                                        if (l2.compareTo(l3) < 0) {
                                            l2 = l3;
                                        }
                                    }
                                } else {
                                    l2 = null;
                                }
                                longValue = l2 != null ? l2.longValue() : 0L;
                            } finally {
                            }
                        }
                        try {
                            JSONObject jSONObject3 = new JSONObject();
                            String string = Settings.Secure.getString(c5888mh1.a.getContentResolver(), "android_id");
                            if (string == null) {
                                string = "unknown";
                            }
                            jSONObject3.put("device_id", string);
                            jSONObject3.put("version_code", MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE);
                            IW1 iw1 = c5888mh1.b;
                            c5638lh1.Q = c5888mh1;
                            c5638lh1.R = jSONObject3;
                            c5638lh1.S = jSONObject3;
                            c5638lh1.T = longValue;
                            c5638lh1.W = 1;
                            Object k2 = iw1.k(c5638lh1);
                            if (k2 == enumC7579tT) {
                                return enumC7579tT;
                            }
                            j = longValue;
                            jSONObject = jSONObject3;
                            obj = k2;
                            c5888mh12 = c5888mh1;
                            jSONObject2 = jSONObject;
                        } catch (Exception e2) {
                            c5888mh12 = c5888mh1;
                            e = e2;
                            e.getMessage();
                            list = null;
                            if (list != null) {
                            }
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        j = c5638lh1.T;
                        jSONObject2 = c5638lh1.S;
                        jSONObject = c5638lh1.R;
                        c5888mh12 = c5638lh1.Q;
                        try {
                            LX2.c(obj);
                        } catch (Exception e3) {
                            e = e3;
                            e.getMessage();
                            list = null;
                            if (list != null) {
                            }
                        }
                    }
                    if (((String) obj).length() > 0) {
                        obj = null;
                    }
                    str = (String) obj;
                    if (str != null) {
                        jSONObject2.put("license_key", str);
                    }
                    if (j > 0) {
                        SimpleDateFormat simpleDateFormat = l;
                        synchronized (simpleDateFormat) {
                            format = simpleDateFormat.format(Long.valueOf(j));
                        }
                        jSONObject2.put("since", format);
                    }
                    OJ1 oj1 = new OJ1();
                    oj1.f(C4536hI0.x + "/api/android/notices");
                    String jSONObject4 = jSONObject.toString();
                    Pattern pattern = C5744m71.d;
                    C5744m71 c = AbstractC7583tU.c("application/json");
                    Charset charset = GC.a;
                    a = c.a(null);
                    if (a != null) {
                        c = AbstractC7583tU.d(c + "; charset=utf-8");
                    } else {
                        charset = a;
                    }
                    byte[] bytes = jSONObject4.getBytes(charset);
                    int length = bytes.length;
                    AbstractC1013Js2.c(bytes.length, 0, length);
                    oj1.d("POST", new RJ1(c, length, bytes, 0));
                    f = c5888mh12.j.b(oj1.a()).f();
                    YE1 ye1 = f.T;
                    y = ye1 == null ? ye1.y() : null;
                    if (y == null) {
                        y = "";
                    }
                    JSONObject jSONObject5 = new JSONObject(y);
                    list = !jSONObject5.optBoolean("success", false) ? d(jSONObject5.optJSONArray("notices")) : null;
                    PZ2.s(f, null);
                    if (list != null) {
                        return C0589Fq2.a;
                    }
                    c5888mh12.i = System.currentTimeMillis();
                    if (list.isEmpty()) {
                        return C0589Fq2.a;
                    }
                    synchronized (c5888mh12.d) {
                        try {
                            ArrayList c2 = c5888mh12.c();
                            HashSet hashSet = new HashSet();
                            Iterator it2 = c2.iterator();
                            while (it2.hasNext()) {
                                hashSet.add(((C5137jh1) it2.next()).a);
                            }
                            ArrayList arrayList2 = new ArrayList();
                            for (Object obj2 : list) {
                                if (!hashSet.contains(((C5137jh1) obj2).a)) {
                                    arrayList2.add(obj2);
                                }
                            }
                            if (!arrayList2.isEmpty()) {
                                ArrayList arrayList3 = new ArrayList(SK.l0(SK.k0(SK.d0(arrayList2, c2), new C4528hG0(27)), 100));
                                c5888mh12.f(arrayList3);
                                c5888mh12.e(arrayList3);
                                arrayList = arrayList2;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (arrayList == null) {
                        return C0589Fq2.a;
                    }
                    for (C5137jh1 c5137jh1 : arrayList) {
                        Context context = c5888mh12.a;
                        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
                        notificationManager.createNotificationChannel(new NotificationChannel("maya_notices", AbstractC8320wQ2.h(context, R.string.system_channel_notices, new Object[0]), 3));
                        PendingIntent activity = PendingIntent.getActivity(context, c5137jh1.a.hashCode(), new Intent(context, (Class<?>) MainActivity.class).putExtra("open_route", "notices").addFlags(335544320), 201326592);
                        C6888qh1 c6888qh1 = new C6888qh1(context, "maya_notices");
                        c6888qh1.v.icon = R.drawable.ic_stat_maya;
                        c6888qh1.e = C6888qh1.c(c5137jh1.c);
                        String str2 = c5137jh1.d;
                        c6888qh1.f = C6888qh1.c(AbstractC2396Xa2.p(str2) ? c5137jh1.h : str2);
                        C6510pB1 c6510pB1 = new C6510pB1(12);
                        c6510pB1.P = C6888qh1.c(str2);
                        c6888qh1.e(c6510pB1);
                        c6888qh1.d(16);
                        c6888qh1.g = activity;
                        try {
                            notificationManager.notify(c5137jh1.a.hashCode(), c6888qh1.b());
                        } catch (Throwable unused) {
                        }
                    }
                    return C0589Fq2.a;
                }
            }
            YE1 ye12 = f.T;
            if (ye12 == null) {
            }
            if (y == null) {
            }
            JSONObject jSONObject52 = new JSONObject(y);
            if (!jSONObject52.optBoolean("success", false)) {
            }
            PZ2.s(f, null);
            if (list != null) {
            }
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                PZ2.s(f, th2);
                throw th3;
            }
        }
        c5638lh1 = new C5638lh1(c5888mh1, cs);
        obj = c5638lh1.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c5638lh1.W;
        ArrayList<C5137jh1> arrayList4 = null;
        if (i != 0) {
        }
        if (((String) obj).length() > 0) {
        }
        str = (String) obj;
        if (str != null) {
        }
        if (j > 0) {
        }
        OJ1 oj12 = new OJ1();
        oj12.f(C4536hI0.x + "/api/android/notices");
        String jSONObject42 = jSONObject.toString();
        Pattern pattern2 = C5744m71.d;
        C5744m71 c3 = AbstractC7583tU.c("application/json");
        Charset charset2 = GC.a;
        a = c3.a(null);
        if (a != null) {
        }
        byte[] bytes2 = jSONObject42.getBytes(charset2);
        int length2 = bytes2.length;
        AbstractC1013Js2.c(bytes2.length, 0, length2);
        oj12.d("POST", new RJ1(c3, length2, bytes2, 0));
        f = c5888mh12.j.b(oj12.a()).f();
    }

    public static List d(JSONArray jSONArray) {
        long currentTimeMillis;
        Object rk1;
        Long l2;
        if (jSONArray == null) {
            return H30.N;
        }
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject optJSONObject = jSONArray.optJSONObject(i);
            if (optJSONObject != null) {
                String optString = optJSONObject.optString("id");
                String optString2 = optJSONObject.optString("title");
                if (optString.length() != 0 && !AbstractC2396Xa2.p(optString2)) {
                    String optString3 = optJSONObject.optString("icon", "info");
                    String optString4 = optJSONObject.optString("body", "");
                    String optString5 = optJSONObject.optString("type", "info");
                    String optString6 = optJSONObject.optString("kind", "notice");
                    String optString7 = optJSONObject.optString("linkUrl", "");
                    String optString8 = optJSONObject.optString("linkLabel", "");
                    String optString9 = optJSONObject.optString("createdAt");
                    if (optString9 == null || AbstractC2396Xa2.p(optString9)) {
                        currentTimeMillis = System.currentTimeMillis();
                    } else {
                        SimpleDateFormat simpleDateFormat = l;
                        synchronized (simpleDateFormat) {
                            try {
                                Date parse = simpleDateFormat.parse(optString9);
                                rk1 = parse != null ? Long.valueOf(parse.getTime()) : null;
                            } catch (Throwable th) {
                                rk1 = new RK1(th);
                            }
                            l2 = (Long) (rk1 instanceof RK1 ? null : rk1);
                        }
                        currentTimeMillis = l2 != null ? l2.longValue() : System.currentTimeMillis();
                    }
                    arrayList.add(new C5137jh1(optString, optString3, optString2, optString4, optString5, optString6, optString7, optString8, currentTimeMillis, false));
                }
            }
        }
        return arrayList;
    }

    public final Object b(boolean z, CS cs) {
        Object h;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        return ((z || System.currentTimeMillis() - this.i >= 300000) && (h = KX2.h(AbstractC7349sY.b, new C5388kh1(this, null), cs)) == EnumC7579tT.N) ? h : c0589Fq2;
    }

    public final ArrayList c() {
        String str;
        String str2;
        String str3;
        String str4 = "info";
        String str5 = "";
        ArrayList arrayList = new ArrayList();
        try {
            str = T03.c(this.c, C0644Ge1.f0).a;
        } catch (Exception e) {
            e.getMessage();
        }
        if (str == null) {
            return arrayList;
        }
        JSONArray jSONArray = new JSONArray(str);
        int length = jSONArray.length();
        int i = 0;
        while (i < length) {
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            String optString = jSONObject.optString("id");
            if (optString.length() == 0) {
                str2 = str4;
                str3 = str5;
            } else {
                str2 = str4;
                str3 = str5;
                arrayList.add(new C5137jh1(optString, jSONObject.optString("icon", str4), jSONObject.optString("title"), jSONObject.optString("body", str5), jSONObject.optString("type", str4), jSONObject.optString("kind", "notice"), jSONObject.optString("linkUrl", str5), jSONObject.optString("linkLabel", str5), jSONObject.optLong("createdAt", 0L), jSONObject.optBoolean("read", false)));
            }
            i++;
            str4 = str2;
            str5 = str3;
        }
        return arrayList;
    }

    public final void e(ArrayList arrayList) {
        List k0 = SK.k0(arrayList, new C4528hG0(28));
        M92 m92 = this.e;
        m92.getClass();
        m92.j(null, k0);
        int i = 0;
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if ((!((C5137jh1) it.next()).j) && (i = i + 1) < 0) {
                    TK.r();
                    throw null;
                }
            }
        }
        Integer valueOf = Integer.valueOf(i);
        M92 m922 = this.g;
        m922.getClass();
        m922.j(null, valueOf);
    }

    public final void f(ArrayList arrayList) {
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C5137jh1 c5137jh1 = (C5137jh1) it.next();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", c5137jh1.a);
                jSONObject.put("icon", c5137jh1.b);
                jSONObject.put("title", c5137jh1.c);
                jSONObject.put("body", c5137jh1.d);
                jSONObject.put("type", c5137jh1.e);
                jSONObject.put("kind", c5137jh1.f);
                jSONObject.put("linkUrl", c5137jh1.g);
                jSONObject.put("linkLabel", c5137jh1.h);
                jSONObject.put("createdAt", c5137jh1.i);
                jSONObject.put("read", c5137jh1.j);
                jSONArray.put(jSONObject);
            }
            AbstractC4084fU2.j(this.c, jSONArray.toString());
        } catch (Exception unused) {
        }
    }
}
