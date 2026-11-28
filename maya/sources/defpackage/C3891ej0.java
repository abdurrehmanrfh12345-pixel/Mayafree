package defpackage;

import android.content.Context;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* renamed from: ej0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3891ej0 {
    public static final Set b = AbstractC7835uU1.h("node_modules", "build", ".gradle", ".idea", "__pycache__", "vendor");
    public final Context a;

    public C3891ej0(Context context) {
        this.a = context;
    }

    public static String e(AbstractC5391ki0 abstractC5391ki0, String str) {
        if (abstractC5391ki0 instanceof C4890ii0) {
            return C3841eW2.j(str, 1, 0, null, null, null, 124);
        }
        if (abstractC5391ki0 instanceof C4640hi0) {
            C4640hi0 c4640hi0 = (C4640hi0) abstractC5391ki0;
            return C3841eW2.j(str, C3841eW2.m(c4640hi0.b, c4640hi0.a, c4640hi0.c), c4640hi0.a, c4640hi0.b, c4640hi0.d, c4640hi0.e, 64);
        }
        if (abstractC5391ki0 instanceof C5140ji0) {
            return "";
        }
        throw new RuntimeException();
    }

    public static C3390cj0 i(File file) {
        Object rk1;
        Iterator<String> keys;
        if (!file.isFile()) {
            return null;
        }
        try {
            rk1 = new JSONObject(AbstractC1250Ma0.k(file));
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        JSONObject jSONObject = (JSONObject) rk1;
        if (jSONObject == null) {
            return null;
        }
        String optString = jSONObject.optString("repo");
        if (AbstractC2396Xa2.p(optString)) {
            return null;
        }
        JSONObject optJSONObject = jSONObject.optJSONObject("hashes");
        HashMap hashMap = new HashMap();
        if (optJSONObject != null && (keys = optJSONObject.keys()) != null) {
            while (keys.hasNext()) {
                String next = keys.next();
                hashMap.put(next, optJSONObject.optString(next));
            }
        }
        String optString2 = jSONObject.optString("branch");
        if (AbstractC2396Xa2.p(optString2)) {
            optString2 = "main";
        }
        String str = optString2;
        String optString3 = jSONObject.optString("base_sha");
        long optLong = jSONObject.optLong("cloned_at");
        File parentFile = file.getParentFile();
        if (parentFile == null) {
            return null;
        }
        return new C3390cj0(optString, str, optString3, optLong, hashMap, parentFile);
    }

    public static HS2 j(C8890yi0 c8890yi0, String str, String str2) {
        Object rk1;
        C5744m71 c5744m71 = C8890yi0.b;
        AbstractC5391ki0 c = c8890yi0.c(AbstractC3830eU.k("/repos/", str, "/git/ref/heads/", q13.r(str2)), "application/vnd.github+json");
        boolean z = c instanceof C5140ji0;
        C2010Ti0 c2010Ti0 = C2010Ti0.a;
        if (z) {
            try {
                JSONObject optJSONObject = new JSONObject(((C5140ji0) c).a).optJSONObject("object");
                rk1 = optJSONObject != null ? optJSONObject.optString("sha") : null;
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            String str3 = (String) (rk1 instanceof RK1 ? null : rk1);
            if (str3 == null) {
                str3 = "";
            }
            return AbstractC2396Xa2.p(str3) ? c2010Ti0 : new C1802Ri0(str3);
        }
        if ((c instanceof C4640hi0) && ((C4640hi0) c).a == 404) {
            return c2010Ti0;
        }
        return new C1906Si0(e(c, str + " (" + str2 + ")"));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.List, H30] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.ArrayList] */
    public final C1386Ni0 a(String str) {
        Map map;
        Object rk1;
        C3390cj0 l = l(str);
        ?? r1 = H30.N;
        if (l == null) {
            return new C1386Ni0(r1, r1, r1, false);
        }
        C3641dj0 m = m(str);
        HashMap hashMap = new HashMap();
        List<String> list = m.a;
        for (String str2 : list) {
            try {
                rk1 = AbstractC1250Ma0.i(new File(l.f, str2));
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            if (rk1 instanceof RK1) {
                rk1 = null;
            }
            byte[] bArr = (byte[]) rk1;
            if (bArr != null && FS2.b(bArr)) {
                hashMap.put(str2, FS2.c(bArr));
            }
        }
        Set t0 = SK.t0(list);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = hashMap.entrySet().iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            map = l.e;
            if (!hasNext) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            String str3 = (String) entry.getKey();
            String str4 = (String) entry.getValue();
            String str5 = (String) map.get(str3);
            if (str5 == null) {
                arrayList.add(str3);
            } else if (!str5.equals(str4)) {
                arrayList2.add(str3);
            }
        }
        boolean z = m.b;
        if (z) {
            Set keySet = map.keySet();
            r1 = new ArrayList();
            for (Object obj : keySet) {
                if (!t0.contains((String) obj)) {
                    r1.add(obj);
                }
            }
        }
        return new C1386Ni0(SK.j0(arrayList), SK.j0(arrayList2), SK.j0(r1), !z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:75:0x0149, code lost:
    
        if (((java.lang.Boolean) r0).booleanValue() == false) goto L121;
     */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.lang.Object, SG1] */
    /* JADX WARN: Type inference failed for: r14v0, types: [java.lang.Object, SG1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final DS2 b(C8890yi0 c8890yi0, String str, String str2, String str3, boolean z) {
        AbstractC5391ki0 c5140ji0;
        Object rk1;
        Object rk12;
        Object rk13;
        File d = d(str);
        if (!z && l(str) != null) {
            C1386Ni0 a = a(str);
            if (!a.b() || a.d) {
                return new C1698Qi0(a);
            }
        }
        File file = new File(f(), AbstractC5894mj.j(d.getName(), ".incoming"));
        try {
            if (file.exists()) {
                AbstractC1250Ma0.f(file);
            }
        } catch (Throwable unused) {
        }
        file.mkdirs();
        ?? obj = new Object();
        ?? obj2 = new Object();
        HashMap hashMap = new HashMap();
        String k = AbstractC3830eU.k("/repos/", str, "/zipball/", str3);
        P2 p2 = new P2(this, obj2, file, obj, hashMap, 7);
        c8890yi0.getClass();
        AbstractC5391ki0 e = C8890yi0.e(k);
        if (e == null) {
            try {
                C0868Ii1 a2 = q13.a();
                OJ1 f = c8890yi0.f(k, "application/vnd.github+json");
                f.b();
                JK1 f2 = a2.b(f.a()).f();
                try {
                    if (f2.c()) {
                        YE1 ye1 = f2.T;
                        if (ye1 != null) {
                            InputStream c = ye1.c();
                            try {
                                p2.l(c);
                                PZ2.s(c, null);
                            } finally {
                            }
                        }
                        c5140ji0 = new C5140ji0("", null);
                    } else {
                        c5140ji0 = C8890yi0.b(f2.Q, "", f2);
                    }
                    PZ2.s(f2, null);
                    e = c5140ji0;
                } finally {
                }
            } catch (IOException e2) {
                String message = e2.getMessage();
                if (message == null) {
                    message = "network";
                }
                e = new C4890ii0(message);
            }
        }
        if (!(e instanceof C5140ji0)) {
            try {
                AbstractC1250Ma0.f(file);
            } catch (Throwable unused2) {
            }
            return new C1594Pi0(e(e, str));
        }
        File file2 = new File(f(), AbstractC5894mj.j(d.getName(), ".previous"));
        try {
            if (file2.exists()) {
                AbstractC1250Ma0.f(file2);
            }
        } catch (Throwable unused3) {
        }
        boolean exists = d.exists();
        if (exists) {
            try {
                rk1 = Boolean.valueOf(d.renameTo(file2));
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            Object obj3 = Boolean.FALSE;
            if (rk1 instanceof RK1) {
                rk1 = obj3;
            }
            if (!((Boolean) rk1).booleanValue()) {
                try {
                    rk12 = Boolean.valueOf(AbstractC1250Ma0.f(d));
                } catch (Throwable th2) {
                    rk12 = new RK1(th2);
                }
                Object obj4 = Boolean.FALSE;
                if (rk12 instanceof RK1) {
                    rk12 = obj4;
                }
            }
        }
        try {
            rk13 = Boolean.valueOf(file.renameTo(d));
        } catch (Throwable th3) {
            rk13 = new RK1(th3);
        }
        Object obj5 = Boolean.FALSE;
        if (rk13 instanceof RK1) {
            rk13 = obj5;
        }
        if (((Boolean) rk13).booleanValue()) {
            try {
                AbstractC1250Ma0.f(file2);
            } catch (Throwable unused4) {
            }
            C3390cj0 c3390cj0 = new C3390cj0(str, str2, str3, System.currentTimeMillis(), hashMap, d);
            o(c3390cj0);
            return new C1490Oi0(c3390cj0, obj.N, obj2.N);
        }
        if (exists && file2.exists() && !d.exists()) {
            try {
                file2.renameTo(d);
            } catch (Throwable unused5) {
            }
        }
        try {
            AbstractC1250Ma0.f(file);
        } catch (Throwable unused6) {
        }
        return new C1594Pi0(str.concat(" download ho gaya par phone pe save nahi ho paya — storage bhara ho sakta hai. Purani copy waise hi hai."));
    }

    public final List c() {
        File[] listFiles = f().listFiles();
        if (listFiles == null) {
            listFiles = new File[0];
        }
        ArrayList arrayList = new ArrayList();
        for (File file : listFiles) {
            C3390cj0 i = (!file.isDirectory() || AbstractC2396Xa2.m(file.getName(), ".incoming", false) || AbstractC2396Xa2.m(file.getName(), ".previous", false)) ? null : i(new File(file, ".maya-clone.json"));
            if (i != null) {
                arrayList.add(i);
            }
        }
        return SK.k0(arrayList, new IT(23));
    }

    public final File d(String str) {
        return new File(f(), str.replace('/', '~'));
    }

    public final File f() {
        File file = new File(this.a.getExternalFilesDir(null), "repos");
        file.mkdirs();
        return file;
    }

    public final List g(String str, int i, String str2) {
        File d = d(str);
        File file = AbstractC2396Xa2.p(str2) ? d : new File(d, str2);
        if (!file.exists()) {
            return H30.N;
        }
        ArrayList arrayList = new ArrayList(i);
        C0211Ca0 m = AbstractC1250Ma0.m(file, 1);
        C0003Aa0 c0003Aa0 = new C0003Aa0(new C0211Ca0(m.a, m.b, C0551Fh0.W, m.d, m.e, m.f));
        while (c0003Aa0.hasNext()) {
            File file2 = (File) c0003Aa0.next();
            if (file2.isFile() && !TX2.b(file2.getName(), ".maya-clone.json") && arrayList.size() < i) {
                arrayList.add(AbstractC1250Ma0.l(file2, d).getPath().replace('\\', '/'));
            }
        }
        return SK.j0(arrayList);
    }

    public final String h(String str, String str2) {
        Object rk1;
        File k = k(str, str2);
        if (k == null || !k.isFile()) {
            return null;
        }
        try {
            rk1 = AbstractC1250Ma0.i(k);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        byte[] bArr = (byte[]) rk1;
        if (bArr != null && FS2.b(bArr)) {
            return new String(bArr, GC.a);
        }
        return null;
    }

    public final File k(String str, String str2) {
        Object rk1;
        Object rk12;
        File d = d(str);
        String t0 = AbstractC1564Pa2.t0(AbstractC1564Pa2.s0(str2).toString(), '/');
        if (t0.length() == 0 || AbstractC1564Pa2.x(t0, "..", false)) {
            return null;
        }
        File file = new File(d, t0);
        try {
            rk1 = d.getCanonicalPath();
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        String str3 = (String) rk1;
        if (str3 == null) {
            return null;
        }
        try {
            rk12 = file.getCanonicalPath();
        } catch (Throwable th2) {
            rk12 = new RK1(th2);
        }
        if (rk12 instanceof RK1) {
            rk12 = null;
        }
        String str4 = (String) rk12;
        if (str4 != null && AbstractC2396Xa2.u(str4, str3, false)) {
            return file;
        }
        return null;
    }

    public final C3390cj0 l(String str) {
        return i(new File(d(str), ".maya-clone.json"));
    }

    public final C3641dj0 m(String str) {
        File d = d(str);
        boolean z = true;
        if (!d.exists()) {
            return new C3641dj0(H30.N, true);
        }
        ArrayList arrayList = new ArrayList();
        C0211Ca0 m = AbstractC1250Ma0.m(d, 1);
        C0003Aa0 c0003Aa0 = new C0003Aa0(new C0211Ca0(m.a, m.b, C0551Fh0.X, m.d, m.e, m.f));
        while (c0003Aa0.hasNext()) {
            File file = (File) c0003Aa0.next();
            if (file.isFile() && !TX2.b(file.getName(), ".maya-clone.json")) {
                if (arrayList.size() >= 4000) {
                    z = false;
                } else {
                    arrayList.add(AbstractC1250Ma0.l(file, d).getPath().replace('\\', '/'));
                }
            }
        }
        return new C3641dj0(SK.j0(arrayList), z);
    }

    public final boolean n(String str, String str2, String str3) {
        Object rk1;
        File k = k(str, str2);
        if (k == null) {
            return false;
        }
        File parentFile = k.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        try {
            AbstractC1250Ma0.o(k, str3);
            rk1 = Boolean.TRUE;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Object obj = Boolean.FALSE;
        if (rk1 instanceof RK1) {
            rk1 = obj;
        }
        return ((Boolean) rk1).booleanValue();
    }

    public final void o(C3390cj0 c3390cj0) {
        JSONObject jSONObject = new JSONObject();
        String str = c3390cj0.a;
        JSONObject put = jSONObject.put("repo", str).put("branch", c3390cj0.b).put("base_sha", c3390cj0.c).put("cloned_at", c3390cj0.d);
        JSONObject jSONObject2 = new JSONObject();
        for (Map.Entry entry : c3390cj0.e.entrySet()) {
            jSONObject2.put((String) entry.getKey(), (String) entry.getValue());
        }
        try {
            AbstractC1250Ma0.o(new File(d(str), ".maya-clone.json"), put.put("hashes", jSONObject2).toString());
        } catch (Throwable unused) {
        }
    }
}
