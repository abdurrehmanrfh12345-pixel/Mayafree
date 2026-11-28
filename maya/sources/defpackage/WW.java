package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.media.MediaCodec;
import android.os.Build;
import android.os.Handler;
import android.util.Size;
import androidx.work.impl.WorkDatabase;
import com.google.crypto.tink.subtle.Base64;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class WW implements InterfaceC2310Wf0, InterfaceC6231o40 {
    public static final C2027Tm1 Q = new Object();
    public static final C1923Sm1 R = new Object();
    public final /* synthetic */ int N;
    public Object O;
    public Object P;

    public /* synthetic */ WW(int i, Object obj, Object obj2) {
        this.N = i;
        this.O = obj;
        this.P = obj2;
    }

    public static C0129Bf2 f(C0129Bf2 c0129Bf2) {
        long j = c0129Bf2.a;
        long j2 = c0129Bf2.b;
        long m = BU2.m(j - j2, 0L, 10800000L);
        if (j2 <= 0 || m < 60000) {
            return c0129Bf2;
        }
        int i = c0129Bf2.e;
        if (i != 0) {
            long j3 = c0129Bf2.d;
            if (j3 > 0) {
                m = ((j3 * 3) + m) / 4;
            }
        }
        return C0129Bf2.a(c0129Bf2, 0L, m, i + 1, 7);
    }

    public static WW i(C0254Cl c0254Cl) {
        C4901il c4901il = C4901il.c;
        AbstractC9082zT2.g(c0254Cl, "quality cannot be null");
        AbstractC9082zT2.g(c4901il, "fallbackStrategy cannot be null");
        AbstractC9082zT2.d("Invalid quality: " + c0254Cl, C0254Cl.j.contains(c0254Cl));
        return new WW(Collections.singletonList(c0254Cl), c4901il);
    }

    public static WW j(List list, C4901il c4901il) {
        AbstractC9082zT2.g(list, "qualities cannot be null");
        AbstractC9082zT2.d("qualities cannot be empty", !list.isEmpty());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C0254Cl c0254Cl = (C0254Cl) it.next();
            AbstractC9082zT2.d("qualities contain invalid quality: " + c0254Cl, C0254Cl.j.contains(c0254Cl));
        }
        return new WW(list, c4901il);
    }

    public void a(UD0 ud0, boolean z) {
        C4862ib c4862ib = (C4862ib) this.P;
        C4862ib c4862ib2 = (C4862ib) this.O;
        if (z) {
            c4862ib2.h(ud0);
            c4862ib.h(ud0);
        } else {
            if (c4862ib2.l(ud0)) {
                return;
            }
            c4862ib.h(ud0);
        }
    }

    @Override // defpackage.InterfaceC6231o40
    public InterfaceC6481p40 b(int i) {
        InterfaceC6231o40 interfaceC6231o40 = (InterfaceC6231o40) this.O;
        InterfaceC6481p40 interfaceC6481p40 = null;
        if (!interfaceC6231o40.d(i)) {
            return null;
        }
        InterfaceC6481p40 b = interfaceC6231o40.b(i);
        C7700tx0 c7700tx0 = (C7700tx0) this.P;
        if (!(!((ArrayList) c7700tx0.O).isEmpty())) {
            return b;
        }
        if (b != null) {
            if (!((ArrayList) c7700tx0.O).isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (C3898el c3898el : b.c()) {
                    if (((Set) c7700tx0.P).contains(new Size(c3898el.e, c3898el.f))) {
                        arrayList.add(c3898el);
                    }
                }
                if (!arrayList.isEmpty()) {
                    interfaceC6481p40 = C3648dl.e(b.d(), b.a(), arrayList, b.b());
                }
            } else {
                interfaceC6481p40 = b;
            }
        }
        return interfaceC6481p40;
    }

    public Size[] c(Size[] sizeArr, int i) {
        List emptyList;
        ArrayList arrayList;
        ArrayList arrayList2 = new ArrayList(Arrays.asList(sizeArr));
        if (((J60) this.O) != null) {
            Size[] sizeArr2 = (i == 34 && "motorola".equalsIgnoreCase(Build.BRAND) && "moto e5 play".equalsIgnoreCase(Build.MODEL)) ? new Size[]{new Size(1920, 1080), new Size(1440, 1080), new Size(1280, 720), new Size(960, 720), new Size(864, 480), new Size(720, 480)} : new Size[0];
            if (sizeArr2.length > 0) {
                arrayList2.addAll(Arrays.asList(sizeArr2));
            }
        }
        R50 r50 = (R50) this.P;
        r50.getClass();
        if (((S50) MX.a.b(S50.class)) == null) {
            emptyList = new ArrayList();
        } else {
            String str = Build.BRAND;
            boolean z = "OnePlus".equalsIgnoreCase(str) && "OnePlus6".equalsIgnoreCase(Build.DEVICE);
            String str2 = r50.O;
            if (z) {
                arrayList = new ArrayList();
                if (str2.equals("0") && i == 256) {
                    arrayList.add(new Size(4160, 3120));
                    arrayList.add(new Size(4000, 3000));
                }
            } else if ("OnePlus".equalsIgnoreCase(str) && "OnePlus6T".equalsIgnoreCase(Build.DEVICE)) {
                arrayList = new ArrayList();
                if (str2.equals("0") && i == 256) {
                    arrayList.add(new Size(4160, 3120));
                    arrayList.add(new Size(4000, 3000));
                }
            } else {
                if ("HUAWEI".equalsIgnoreCase(str) && "HWANE".equalsIgnoreCase(Build.DEVICE)) {
                    ArrayList arrayList3 = new ArrayList();
                    if (str2.equals("0") && (i == 34 || i == 35)) {
                        arrayList3.add(new Size(720, 720));
                        arrayList3.add(new Size(400, 400));
                    }
                    emptyList = arrayList3;
                } else if (S50.d()) {
                    arrayList = new ArrayList();
                    if (str2.equals("0")) {
                        if (i == 34) {
                            arrayList.add(new Size(4128, 3096));
                            arrayList.add(new Size(4128, 2322));
                            arrayList.add(new Size(3088, 3088));
                            arrayList.add(new Size(3264, 2448));
                            arrayList.add(new Size(3264, 1836));
                            arrayList.add(new Size(2048, 1536));
                            arrayList.add(new Size(2048, 1152));
                            arrayList.add(new Size(1920, 1080));
                        } else if (i == 35) {
                            arrayList.add(new Size(4128, 2322));
                            arrayList.add(new Size(3088, 3088));
                            arrayList.add(new Size(3264, 2448));
                            arrayList.add(new Size(3264, 1836));
                            arrayList.add(new Size(2048, 1536));
                            arrayList.add(new Size(2048, 1152));
                            arrayList.add(new Size(1920, 1080));
                        }
                    } else if (str2.equals("1") && (i == 34 || i == 35)) {
                        arrayList.add(new Size(3264, 2448));
                        arrayList.add(new Size(3264, 1836));
                        arrayList.add(new Size(2448, 2448));
                        arrayList.add(new Size(1920, 1920));
                        arrayList.add(new Size(2048, 1536));
                        arrayList.add(new Size(2048, 1152));
                        arrayList.add(new Size(1920, 1080));
                    }
                } else if (S50.c()) {
                    arrayList = new ArrayList();
                    if (str2.equals("0")) {
                        if (i == 34) {
                            arrayList.add(new Size(4128, 3096));
                            arrayList.add(new Size(4128, 2322));
                            arrayList.add(new Size(3088, 3088));
                            arrayList.add(new Size(3264, 2448));
                            arrayList.add(new Size(3264, 1836));
                            arrayList.add(new Size(2048, 1536));
                            arrayList.add(new Size(2048, 1152));
                            arrayList.add(new Size(1920, 1080));
                        } else if (i == 35) {
                            arrayList.add(new Size(2048, 1536));
                            arrayList.add(new Size(2048, 1152));
                            arrayList.add(new Size(1920, 1080));
                        }
                    } else if (str2.equals("1") && (i == 34 || i == 35)) {
                        arrayList.add(new Size(2576, 1932));
                        arrayList.add(new Size(2560, 1440));
                        arrayList.add(new Size(1920, 1920));
                        arrayList.add(new Size(2048, 1536));
                        arrayList.add(new Size(2048, 1152));
                        arrayList.add(new Size(1920, 1080));
                    }
                } else if ("REDMI".equalsIgnoreCase(str) && "joyeuse".equalsIgnoreCase(Build.DEVICE)) {
                    ArrayList arrayList4 = new ArrayList();
                    if (str2.equals("0") && i == 256) {
                        arrayList4.add(new Size(9280, 6944));
                    }
                    emptyList = arrayList4;
                } else {
                    emptyList = Collections.emptyList();
                }
            }
            emptyList = arrayList;
        }
        if (!emptyList.isEmpty()) {
            arrayList2.removeAll(emptyList);
        }
        arrayList2.isEmpty();
        return (Size[]) arrayList2.toArray(new Size[0]);
    }

    @Override // defpackage.InterfaceC6231o40
    public boolean d(int i) {
        InterfaceC6231o40 interfaceC6231o40 = (InterfaceC6231o40) this.O;
        if (!interfaceC6231o40.d(i)) {
            return false;
        }
        C7700tx0 c7700tx0 = (C7700tx0) this.P;
        if (!(!((ArrayList) c7700tx0.O).isEmpty())) {
            return true;
        }
        InterfaceC6481p40 b = interfaceC6231o40.b(i);
        if (b == null) {
            return false;
        }
        if (!(!((ArrayList) c7700tx0.O).isEmpty())) {
            return !b.c().isEmpty();
        }
        for (C3898el c3898el : b.c()) {
            if (((Set) c7700tx0.P).contains(new Size(c3898el.e, c3898el.f))) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.InterfaceC2310Wf0
    public void e(Object obj) {
        ((C5231k40) this.P).j.n.remove((P30) this.O);
    }

    public boolean g(UD0 ud0, boolean z) {
        boolean l = ((C4862ib) this.O).l(ud0);
        return z ? l : l || ((C4862ib) this.P).l(ud0);
    }

    public C0129Bf2 h() {
        C0129Bf2 c0129Bf2 = (C0129Bf2) this.P;
        if (c0129Bf2 != null) {
            return c0129Bf2;
        }
        C6510pB1 c6510pB1 = (C6510pB1) this.O;
        C0129Bf2 c0129Bf22 = new C0129Bf2(c6510pB1.p().getInt("conversations", 0), c6510pB1.p().getLong("last_line_ms", 0L), c6510pB1.p().getLong("conversation_start_ms", 0L), c6510pB1.p().getLong("gap_before_ms", -1L), c6510pB1.p().getLong("usual_ms", 0L));
        this.P = c0129Bf22;
        return c0129Bf22;
    }

    public CameraCharacteristics k(String str) {
        try {
            return ((CameraManager) this.O).getCameraCharacteristics(str);
        } catch (CameraAccessException e) {
            throw C2944ax.a(e);
        }
    }

    public Set l() {
        return Collections.emptySet();
    }

    public ArrayList m(String str) {
        C2798aM1 g = C2798aM1.g(1, "SELECT work_spec_id FROM dependency WHERE prerequisite_id=?");
        if (str == null) {
            g.B(1);
        } else {
            g.q(1, str);
        }
        WorkDatabase workDatabase = (WorkDatabase) this.O;
        workDatabase.b();
        Cursor n = workDatabase.n(g, null);
        try {
            ArrayList arrayList = new ArrayList(n.getCount());
            while (n.moveToNext()) {
                arrayList.add(n.isNull(0) ? null : n.getString(0));
            }
            return arrayList;
        } finally {
            n.close();
            g.m();
        }
    }

    public boolean n(String str) {
        C2798aM1 g = C2798aM1.g(1, "SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)");
        if (str == null) {
            g.B(1);
        } else {
            g.q(1, str);
        }
        WorkDatabase workDatabase = (WorkDatabase) this.O;
        workDatabase.b();
        Cursor n = workDatabase.n(g, null);
        try {
            boolean z = false;
            if (n.moveToFirst()) {
                z = n.getInt(0) != 0;
            }
            return z;
        } finally {
            n.close();
            g.m();
        }
    }

    @Override // defpackage.InterfaceC2310Wf0
    public void o(Throwable th) {
        C5231k40 c5231k40 = (C5231k40) this.P;
        c5231k40.j.n.remove((P30) this.O);
        boolean z = th instanceof MediaCodec.CodecException;
        C5731m40 c5731m40 = c5231k40.j;
        if (!z) {
            c5731m40.b(0, th.getMessage(), th);
            return;
        }
        MediaCodec.CodecException codecException = (MediaCodec.CodecException) th;
        c5731m40.getClass();
        c5731m40.b(1, codecException.getMessage(), codecException);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0023 A[Catch: all -> 0x0046, TryCatch #0 {all -> 0x0046, blocks: (B:4:0x0005, B:6:0x0011, B:12:0x0023, B:16:0x0036, B:18:0x0056, B:23:0x0033, B:24:0x0048), top: B:3:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0048 A[Catch: all -> 0x0046, TryCatch #0 {all -> 0x0046, blocks: (B:4:0x0005, B:6:0x0011, B:12:0x0023, B:16:0x0036, B:18:0x0056, B:23:0x0033, B:24:0x0048), top: B:3:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized C0025Af2 p(long j) {
        boolean z;
        boolean z2;
        C0129Bf2 a;
        C0129Bf2 c0129Bf2;
        long j2;
        try {
            C0129Bf2 h = h();
            long j3 = h.a;
            if (j3 > 0 && j - j3 <= 1200000) {
                z = false;
                z2 = z;
                if (z2) {
                    a = C0129Bf2.a(h, Math.max(j3, j), 0L, 0, 30);
                } else {
                    C0129Bf2 f = f(h);
                    long j4 = h.a;
                    a = new C0129Bf2(f.e, j, j, j4 <= 0 ? -1L : j - j4, f.d);
                }
                c0129Bf2 = a;
                this.P = c0129Bf2;
                ((C6510pB1) this.O).t(c0129Bf2);
                j2 = c0129Bf2.b;
            }
            z = true;
            z2 = z;
            if (z2) {
            }
            c0129Bf2 = a;
            this.P = c0129Bf2;
            ((C6510pB1) this.O).t(c0129Bf2);
            j2 = c0129Bf2.b;
        } catch (Throwable th) {
            throw th;
        }
        return new C0025Af2(j2, c0129Bf2.c, BU2.f(j - j2, 0L), c0129Bf2.d, z2);
    }

    public boolean q() {
        return !(((C3416cp2) ((C4862ib) this.P).Q).isEmpty() && ((C3416cp2) ((C4862ib) this.O).Q).isEmpty());
    }

    public void r(AbstractC4817iP2 abstractC4817iP2) {
        ((C7371sd1) this.O).i(abstractC4817iP2);
        boolean z = abstractC4817iP2 instanceof C2027Tm1;
        C8085vU1 c8085vU1 = (C8085vU1) this.P;
        if (z) {
            c8085vU1.j((C2027Tm1) abstractC4817iP2);
        } else if (abstractC4817iP2 instanceof C1819Rm1) {
            c8085vU1.k(((C1819Rm1) abstractC4817iP2).c);
        }
    }

    public void s(C1366Nd0 c1366Nd0) {
        int i = c1366Nd0.b;
        Handler handler = (Handler) this.P;
        C2258Vs0 c2258Vs0 = (C2258Vs0) this.O;
        if (i != 0) {
            handler.post(new RunnableC2581Yv(c2258Vs0, i, 0));
        } else {
            handler.post(new RunnableC2622Zf0(2, c2258Vs0, c1366Nd0.a));
        }
    }

    public void t(String str, Executor executor, CameraDevice.StateCallback stateCallback) {
        executor.getClass();
        stateCallback.getClass();
        try {
            ((CameraManager) this.O).openCamera(str, new C8949yx(executor, stateCallback), ((C5454ky) this.P).b);
        } catch (CameraAccessException e) {
            throw C2944ax.a(e);
        }
    }

    public String toString() {
        switch (this.N) {
            case TYPE_ENUM_VALUE:
                return "QualitySelector{preferredQualities=" + ((List) this.O) + ", fallbackStrategy=" + ((C4901il) this.P) + "}";
            default:
                return super.toString();
        }
    }

    public synchronized C0025Af2 u(long j) {
        C0129Bf2 h = h();
        long j2 = h.a;
        if (j2 <= 0) {
            return null;
        }
        long j3 = j - j2;
        if (j3 > 1200000) {
            return new C0025Af2(0L, j3, 0L, f(h).d, true);
        }
        long j4 = h.b;
        return new C0025Af2(j4, h.c, BU2.f(j - j4, 0L), h.d, false);
    }

    public void v(ExecutorC3081bU1 executorC3081bU1, C7945uw c7945uw) {
        C4201fy c4201fy;
        C5454ky c5454ky = (C5454ky) this.P;
        synchronized (c5454ky.a) {
            try {
                c4201fy = (C4201fy) c5454ky.a.get(c7945uw);
                if (c4201fy == null) {
                    c4201fy = new C4201fy(executorC3081bU1, c7945uw);
                    c5454ky.a.put(c7945uw, c4201fy);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ((CameraManager) this.O).registerAvailabilityCallback(c4201fy, c5454ky.b);
    }

    public C1554Oy0 w(String str, String str2) {
        int i;
        JSONObject optJSONObject;
        JSONObject optJSONObject2;
        JSONArray optJSONArray;
        JSONObject optJSONObject3;
        String str3 = "";
        if (AbstractC2396Xa2.p("") || AbstractC2396Xa2.p(str)) {
            return null;
        }
        C6909qm2 c6909qm2 = C6909qm2.a;
        String c = C6909qm2.c("interjectionPrompt", new C1727Qp1("assistantName", str2), new C1727Qp1("ambient", str));
        String h = c != null ? AbstractC1668Qa2.h(c) : null;
        if (h == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("parts", new JSONArray().put(new JSONObject().put("text", h)));
            jSONObject.put("contents", jSONArray.put(jSONObject2));
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("responseMimeType", "application/json");
            jSONObject3.put("maxOutputTokens", 200);
            jSONObject3.put("temperature", 0);
            jSONObject.put("generationConfig", jSONObject3);
            AbstractC6829qS2 b = C9136zh0.a.b((String) this.O, jSONObject.toString(), "", (C0868Ii1) this.P);
            if (!(b instanceof C8886yh0) || 200 > (i = ((C8886yh0) b).a) || i >= 300) {
                return null;
            }
            JSONArray optJSONArray2 = new JSONObject(((C8886yh0) b).b).optJSONArray("candidates");
            String optString = (optJSONArray2 == null || (optJSONObject = optJSONArray2.optJSONObject(0)) == null || (optJSONObject2 = optJSONObject.optJSONObject("content")) == null || (optJSONArray = optJSONObject2.optJSONArray("parts")) == null || (optJSONObject3 = optJSONArray.optJSONObject(0)) == null) ? null : optJSONObject3.optString("text");
            if (optString != null) {
                str3 = optString;
            }
            if (AbstractC2396Xa2.p(str3)) {
                return null;
            }
            JSONObject jSONObject4 = new JSONObject(str3);
            String optString2 = jSONObject4.optString("category");
            if (C1658Py0.d.contains(optString2)) {
                return new C1554Oy0((float) jSONObject4.optDouble("score", 0.0d), optString2, jSONObject4.optString("reason"), AbstractC1564Pa2.s0(jSONObject4.optString("utterance")).toString());
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public void x(CameraManager.AvailabilityCallback availabilityCallback) {
        C4201fy c4201fy;
        if (availabilityCallback != null) {
            C5454ky c5454ky = (C5454ky) this.P;
            synchronized (c5454ky.a) {
                c4201fy = (C4201fy) c5454ky.a.remove(availabilityCallback);
            }
        } else {
            c4201fy = null;
        }
        if (c4201fy != null) {
            synchronized (c4201fy.c) {
                c4201fy.d = true;
            }
        }
        ((CameraManager) this.O).unregisterAvailabilityCallback(c4201fy);
    }

    public /* synthetic */ WW(int i, boolean z) {
        this.N = i;
    }

    public WW(C0556Fi1 c0556Fi1) {
        this.N = 21;
        this.P = new Object();
        this.O = c0556Fi1;
        C3841eW2.M();
    }

    public WW(C6510pB1 c6510pB1) {
        this.N = 17;
        this.O = c6510pB1;
    }

    public WW(WorkDatabase workDatabase) {
        this.N = 0;
        this.O = workDatabase;
        this.P = new VW(workDatabase, 0);
    }

    public WW(InterfaceC6231o40 interfaceC6231o40, C6522pE1 c6522pE1) {
        this.N = 15;
        this.O = interfaceC6231o40;
        this.P = new C7700tx0(c6522pE1.c(InterfaceC4768iD1.class));
    }

    public WW(int i) {
        this.N = i;
        switch (i) {
            case 6:
                this.O = new C4862ib(2);
                this.P = new C4862ib(2);
                return;
            case 10:
                this.O = "models/gemini-flash-latest";
                C0764Hi1 c0764Hi1 = new C0764Hi1();
                c0764Hi1.a(10L, TimeUnit.SECONDS);
                this.P = new C0868Ii1(c0764Hi1);
                return;
            case TYPE_SINT64_VALUE:
                this.O = new C5435kt0(15);
                this.P = new C3164bp0(16);
                return;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                this.O = new C2199Vd1(new Reference[16]);
                this.P = new ReferenceQueue();
                return;
            case 20:
                this.O = Collections.emptyList();
                this.P = Collections.emptyList();
                return;
            default:
                this.O = new OJ0();
                this.P = new Object();
                r(R);
                return;
        }
    }

    public WW(Context context, C5454ky c5454ky) {
        this.N = 4;
        this.O = (CameraManager) context.getSystemService("camera");
        this.P = c5454ky;
    }

    public WW(C5156jm0 c5156jm0, InterfaceC3945ew2 interfaceC3945ew2) {
        this.N = 9;
        this.O = c5156jm0;
        this.P = AbstractC6717q03.a();
    }

    public WW(String str, int i) {
        this.N = i;
        switch (i) {
            case TYPE_UINT32_VALUE:
                this.O = (J60) MX.a.b(J60.class);
                this.P = new R50(str, 0);
                return;
            default:
                this.O = AbstractC0748He1.p(str);
                this.P = AbstractC8824yR2.j(AbstractC8824yR2.h(str));
                return;
        }
    }

    public WW(List list, C4901il c4901il) {
        this.N = 14;
        AbstractC9082zT2.d("No preferred quality and fallback strategy.", (list.isEmpty() && c4901il == C4901il.c) ? false : true);
        this.O = Collections.unmodifiableList(new ArrayList(list));
        this.P = c4901il;
    }

    public WW(C5231k40 c5231k40, P30 p30) {
        this.N = 7;
        this.P = c5231k40;
        this.O = p30;
    }

    public WW(U41 u41) {
        this.N = 11;
        this.P = u41;
        this.O = new C0021Ae2(new C3979f41(u41, 14));
    }
}
