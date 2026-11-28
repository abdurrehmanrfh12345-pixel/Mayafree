package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Debug;
import java.io.File;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: t71, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7493t71 {
    public static final C7493t71 a = new Object();
    public static final AtomicBoolean b = new AtomicBoolean(false);
    public static final AS c = AbstractC5815mP0.a(AbstractC6588pV.c(AbstractC5565lP0.a(), AbstractC7349sY.a));

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0f10  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0a06  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0eef  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0ef1  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0eac  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0f1a  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0921  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x09c4  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0bf7 A[LOOP:0: B:21:0x0bf1->B:23:0x0bf7, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0c38 A[LOOP:1: B:26:0x0c34->B:28:0x0c38, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0c56  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0b01  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0d03  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0ca5  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0045  */
    /* JADX WARN: Type inference failed for: r0v108, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v110, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v114, types: [Ff0] */
    /* JADX WARN: Type inference failed for: r0v152, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v2, types: [o71] */
    /* JADX WARN: Type inference failed for: r11v73 */
    /* JADX WARN: Type inference failed for: r11v74 */
    /* JADX WARN: Type inference failed for: r13v41, types: [Sz0] */
    /* JADX WARN: Type inference failed for: r13v44, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r14v74, types: [Sz0] */
    /* JADX WARN: Type inference failed for: r14v77, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v44, types: [Ff0] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:106:0x0ef1 -> B:94:0x0efa). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:121:0x0999 -> B:115:0x09b6). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x0ba7 -> B:20:0x0bcb). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(Context context, File file, int i, JSONObject jSONObject, JSONArray jSONArray, C6362ob c6362ob, CS cs) {
        ?? r11;
        int i2;
        ArrayList arrayList;
        EnumC7579tT enumC7579tT;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        int i3;
        int i4;
        ArrayList arrayList2;
        C6362ob c6362ob2;
        ArrayList arrayList3;
        Iterator it;
        File file2;
        C7493t71 c7493t71;
        C7493t71 c7493t712;
        F82 f82;
        JSONObject jSONObject4;
        C7680ts0 c7680ts0;
        InterfaceC7329sT interfaceC7329sT;
        int i5;
        Context context2;
        C2972b30 c2972b30;
        C6244o71 c6244o71;
        long j;
        JSONObject jSONObject5;
        AtomicLong atomicLong;
        FloatBuffer floatBuffer;
        String str;
        C8954yy0 c8954yy0;
        T71 t71;
        EnumC7579tT enumC7579tT2;
        ArrayList arrayList4;
        C6244o71 c6244o712;
        ArrayList arrayList5;
        JSONObject jSONObject6;
        AtomicLong atomicLong2;
        List list;
        InterfaceC7329sT interfaceC7329sT2;
        C6362ob c6362ob3;
        C7680ts0 c7680ts02;
        JSONObject jSONObject7;
        long nanoTime;
        JSONObject jSONObject8;
        Context context3;
        long j2;
        C7680ts0 c7680ts03;
        InterfaceC7329sT interfaceC7329sT3;
        ArrayList arrayList6;
        EnumC7579tT enumC7579tT3;
        C7680ts0 c7680ts04;
        EnumC7579tT enumC7579tT4;
        JSONObject jSONObject9;
        InterfaceC7329sT interfaceC7329sT4;
        InterfaceC1974Sz0 interfaceC1974Sz0;
        JSONObject jSONObject10;
        InterfaceC0543Ff0 interfaceC0543Ff0;
        JSONObject jSONObject11;
        ArrayList arrayList7;
        ArrayList arrayList8;
        File file3;
        C6244o71 c6244o713;
        C2972b30 c2972b302;
        ArrayList arrayList9;
        InterfaceC7329sT interfaceC7329sT5;
        EnumC7579tT enumC7579tT5;
        Iterator it2;
        double d;
        C6244o71 c6244o714;
        C7493t71 c7493t713;
        JSONObject jSONObject12;
        C7493t71 c7493t714;
        C7680ts0 c7680ts05;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        Context context4;
        ArrayList arrayList10;
        ArrayList arrayList11;
        List l0;
        Context context5;
        AtomicLong atomicLong3;
        JSONObject jSONObject13;
        C7493t71 c7493t715;
        File file4 = file;
        C7493t71 c7493t716 = a;
        if (cs instanceof C6244o71) {
            C6244o71 c6244o715 = (C6244o71) cs;
            int i13 = c6244o715.r0;
            if ((i13 & Integer.MIN_VALUE) != 0) {
                c6244o715.r0 = i13 - Integer.MIN_VALUE;
                r11 = c6244o715;
                Object obj = r11.q0;
                EnumC7579tT enumC7579tT6 = EnumC7579tT.N;
                i2 = r11.r0;
                if (i2 != 0) {
                    LX2.c(obj);
                    ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
                    ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                    activityManager.getMemoryInfo(memoryInfo);
                    C6244o71 c6244o716 = r11;
                    long j3 = 1048576;
                    jSONObject.put("device", new JSONObject().put("model", Build.MODEL).put("manufacturer", Build.MANUFACTURER).put("sdk", Build.VERSION.SDK_INT).put("abis", new JSONArray((Collection) AbstractC6140ni.K(Build.SUPPORTED_ABIS))).put("cores", Runtime.getRuntime().availableProcessors()).put("total_ram_mb", memoryInfo.totalMem / j3).put("avail_ram_mb", memoryInfo.availMem / j3).put("low_ram_device", activityManager.isLowRamDevice()));
                    jSONObject.put("files_mb", new JSONObject().put("model_onnx", new File(file4, "model.onnx").length() / 1048576.0d).put("model_onnx_data", new File(file4, "model.onnx_data").length() / 1048576.0d).put("tokenizer_bin", new File(file4, "tokenizer.bin").length() / 1048576.0d));
                    jSONObject.put("battery_before", b(context));
                    jSONObject.put("pss_before_mb", Debug.getPss() / 1024.0d);
                    jSONObject.put("rss_before_mb", e("VmRSS"));
                    File file5 = new File(file4, "bench_synthetic.json");
                    if (!file5.isFile()) {
                        throw new IllegalArgumentException("bench_synthetic.json missing".toString());
                    }
                    JSONObject jSONObject14 = new JSONObject(AbstractC1250Ma0.k(file5));
                    JSONArray jSONArray2 = jSONObject14.getJSONArray("items");
                    JSONArray jSONArray3 = jSONObject14.getJSONArray("queries");
                    C9204zy0 v = BU2.v(0, jSONArray2.length());
                    arrayList = new ArrayList(UK.t(v, 10));
                    C8954yy0 it3 = v.iterator();
                    while (it3.P) {
                        JSONObject jSONObject15 = jSONArray2.getJSONObject(it3.a());
                        String string = jSONObject15.getString("id");
                        String string2 = jSONObject15.getString("kind");
                        T71[] values = T71.values();
                        JSONArray jSONArray4 = jSONArray2;
                        int length = values.length;
                        int i14 = 0;
                        while (true) {
                            if (i14 >= length) {
                                c8954yy0 = it3;
                                t71 = null;
                                break;
                            }
                            int i15 = length;
                            t71 = values[i14];
                            c8954yy0 = it3;
                            if (TX2.b(t71.N, string2)) {
                                break;
                            }
                            i14++;
                            length = i15;
                            it3 = c8954yy0;
                        }
                        arrayList.add(new C6494p71(string, t71, jSONObject15.getString("text")));
                        jSONArray2 = jSONArray4;
                        it3 = c8954yy0;
                    }
                    C9204zy0 v2 = BU2.v(0, jSONArray3.length());
                    ArrayList arrayList12 = new ArrayList(UK.t(v2, 10));
                    C8954yy0 it4 = v2.iterator();
                    while (it4.P) {
                        arrayList12.add(jSONArray3.getJSONObject(it4.a()));
                    }
                    int i16 = jSONObject14.getInt("dims");
                    AtomicLong atomicLong4 = new AtomicLong(0L);
                    F82 d2 = KX2.d(c, AbstractC7349sY.b, 0, new C6744q71(atomicLong4, null), 2);
                    JSONObject jSONObject16 = new JSONObject();
                    List l02 = SK.l0(arrayList12, 40);
                    ArrayList arrayList13 = new ArrayList(UK.t(l02, 10));
                    Iterator it5 = l02.iterator();
                    while (it5.hasNext()) {
                        arrayList13.add(((JSONObject) it5.next()).getString("text"));
                    }
                    ArrayList arrayList14 = new ArrayList();
                    Iterator it6 = arrayList.iterator();
                    while (it6.hasNext()) {
                        Object next = it6.next();
                        AtomicLong atomicLong5 = atomicLong4;
                        F82 f822 = d2;
                        if (((C6494p71) next).b == T71.FACT) {
                            arrayList14.add(next);
                        }
                        atomicLong4 = atomicLong5;
                        d2 = f822;
                    }
                    AtomicLong atomicLong6 = atomicLong4;
                    F82 f823 = d2;
                    List l03 = SK.l0(arrayList14, 30);
                    ArrayList arrayList15 = new ArrayList(UK.t(l03, 10));
                    Iterator it7 = l03.iterator();
                    while (it7.hasNext()) {
                        arrayList15.add(((C6494p71) it7.next()).c);
                    }
                    ArrayList arrayList16 = new ArrayList();
                    Iterator it8 = arrayList.iterator();
                    while (it8.hasNext()) {
                        Object next2 = it8.next();
                        Iterator it9 = it8;
                        if (((C6494p71) next2).b == T71.CONVO) {
                            arrayList16.add(next2);
                        }
                        it8 = it9;
                    }
                    ArrayList arrayList17 = new ArrayList();
                    Iterator it10 = arrayList16.iterator();
                    int i17 = 0;
                    while (it10.hasNext()) {
                        Object next3 = it10.next();
                        int i18 = i17 + 1;
                        if (i17 < 0) {
                            TK.s();
                            throw null;
                        }
                        if (i17 % 8 == 0) {
                            arrayList17.add(next3);
                        }
                        i17 = i18;
                    }
                    List l04 = SK.l0(arrayList17, 20);
                    ArrayList arrayList18 = new ArrayList(UK.t(l04, 10));
                    Iterator it11 = l04.iterator();
                    while (it11.hasNext()) {
                        arrayList18.add(((C6494p71) it11.next()).c);
                    }
                    ArrayList arrayList19 = new ArrayList();
                    Iterator it12 = arrayList.iterator();
                    while (it12.hasNext()) {
                        Object next4 = it12.next();
                        Iterator it13 = it12;
                        EnumC7579tT enumC7579tT7 = enumC7579tT6;
                        if (((C6494p71) next4).b == T71.DOC) {
                            arrayList19.add(next4);
                        }
                        it12 = it13;
                        enumC7579tT6 = enumC7579tT7;
                    }
                    enumC7579tT = enumC7579tT6;
                    ArrayList arrayList20 = new ArrayList();
                    Iterator it14 = arrayList19.iterator();
                    int i19 = 0;
                    while (it14.hasNext()) {
                        Object next5 = it14.next();
                        int i20 = i19 + 1;
                        if (i19 < 0) {
                            TK.s();
                            throw null;
                        }
                        if (i19 % 5 == 0) {
                            arrayList20.add(next5);
                        }
                        i19 = i20;
                    }
                    List l05 = SK.l0(arrayList20, 10);
                    ArrayList arrayList21 = new ArrayList(UK.t(l05, 10));
                    Iterator it15 = l05.iterator();
                    while (it15.hasNext()) {
                        arrayList21.add(((C6494p71) it15.next()).c);
                    }
                    Iterator it16 = TK.m(new Integer(1), new Integer(4)).iterator();
                    while (it16.hasNext()) {
                        int intValue = ((Number) it16.next()).intValue();
                        Iterator it17 = it16;
                        c6362ob.l("speed threads=" + intValue + " load");
                        long nanoTime2 = System.nanoTime();
                        AbstractC8312wO2 g = AbstractC7062rO2.g(file4, intValue);
                        int i21 = i16;
                        ArrayList arrayList22 = arrayList12;
                        double nanoTime3 = (System.nanoTime() - nanoTime2) / 1000000.0d;
                        if (g instanceof C2721a30) {
                            C2972b30 c2972b303 = ((C2721a30) g).b;
                            JSONObject put = new JSONObject().put("load_ms", nanoTime3).put("rss_after_load_mb", e("VmRSS")).put("pss_after_load_mb", Debug.getPss() / 1024.0d);
                            for (int i22 = 0; i22 < 3; i22++) {
                                c2972b303.n0((String) arrayList13.get(i22));
                            }
                            c6362ob.l("speed threads=" + intValue + " embed");
                            put.put("query", d(c2972b303, arrayList13, true)).put("fact", d(c2972b303, arrayList15, false)).put("convo", d(c2972b303, arrayList18, false)).put("doc_chunk", d(c2972b303, arrayList21, false));
                            put.put("rss_after_run_mb", e("VmRSS")).put("pss_after_run_mb", ((double) Debug.getPss()) / 1024.0d);
                            c2972b303.close();
                            jSONObject16.put(String.valueOf(intValue), put);
                            file4 = file;
                            arrayList15 = arrayList15;
                            arrayList18 = arrayList18;
                            it16 = it17;
                            arrayList12 = arrayList22;
                        } else {
                            Y20 y20 = g instanceof Y20 ? (Y20) g : null;
                            if (y20 == null || (str = y20.b) == null) {
                                str = "";
                            }
                            jSONArray.put("open threads=" + intValue + ": " + g + " " + str);
                            file4 = file;
                            arrayList12 = arrayList22;
                            it16 = it17;
                        }
                        i16 = i21;
                    }
                    int i23 = i16;
                    ArrayList arrayList23 = arrayList12;
                    jSONObject2 = jSONObject;
                    jSONObject2.put("speed", jSONObject16);
                    c6362ob.l("full load threads=" + i);
                    AbstractC8312wO2 g2 = AbstractC7062rO2.g(file, i);
                    if (!(g2 instanceof C2721a30)) {
                        throw new IllegalArgumentException(("open threads=" + i + ": " + g2).toString());
                    }
                    C2972b30 c2972b304 = ((C2721a30) g2).b;
                    jSONObject2.put("full_threads", i);
                    jSONObject2.put("model_tag", c2972b304.P);
                    c6362ob.l("equality");
                    byte[] decode = Base64.getDecoder().decode(jSONObject14.getString("store_int8"));
                    ByteBuffer wrap = ByteBuffer.wrap(Base64.getDecoder().decode(jSONObject14.getString("store_scale")));
                    ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                    FloatBuffer asFloatBuffer = wrap.order(byteOrder).asFloatBuffer();
                    FloatBuffer asFloatBuffer2 = ByteBuffer.wrap(Base64.getDecoder().decode(jSONObject14.getString("query_f32"))).order(byteOrder).asFloatBuffer();
                    ArrayList arrayList24 = new ArrayList();
                    int b2 = RT2.b(0, arrayList.size() - 1, 9);
                    if (b2 >= 0) {
                        int i24 = 0;
                        i4 = 0;
                        while (true) {
                            float[] Q = c2972b304.Q(((C6494p71) arrayList.get(i24)).c);
                            if (Q == null) {
                                floatBuffer = asFloatBuffer;
                                jSONObject3 = jSONObject14;
                                i3 = i23;
                            } else {
                                i3 = i23;
                                float[] fArr = new float[i3];
                                int i25 = 0;
                                while (i25 < i3) {
                                    fArr[i25] = asFloatBuffer.get(i24) * decode[(i24 * i3) + i25];
                                    i25++;
                                    jSONObject14 = jSONObject14;
                                }
                                jSONObject3 = jSONObject14;
                                arrayList24.add(new Double(c(Q, fArr) / Math.sqrt(c(fArr, fArr))));
                                byte[] bArr = new byte[i3];
                                floatBuffer = asFloatBuffer;
                                float f = 0.0f;
                                int i26 = 0;
                                for (int length2 = Q.length; i26 < length2; length2 = length2) {
                                    f = Math.max(f, Math.abs(Q[i26]));
                                    i26++;
                                }
                                if (f == 0.0f) {
                                    Arrays.fill(bArr, 0, i3, (byte) 0);
                                } else {
                                    float f2 = f / 127.0f;
                                    int length3 = Q.length;
                                    int i27 = 0;
                                    while (i27 < length3) {
                                        bArr[i27] = (byte) BU2.j(Math.rint(Q[i27] / f2), -127.0d, 127.0d);
                                        i27++;
                                        Q = Q;
                                        f2 = f2;
                                    }
                                }
                                if (Arrays.equals(bArr, AbstractC6140ni.m(decode, i24 * i3, (i24 + 1) * i3))) {
                                    i4++;
                                }
                            }
                            if (i24 == b2) {
                                break;
                            }
                            i24 += 9;
                            asFloatBuffer = floatBuffer;
                            i23 = i3;
                            jSONObject14 = jSONObject3;
                        }
                    } else {
                        jSONObject3 = jSONObject14;
                        i3 = i23;
                        i4 = 0;
                    }
                    ArrayList arrayList25 = new ArrayList();
                    int b3 = RT2.b(0, arrayList23.size() - 1, 5);
                    arrayList2 = arrayList23;
                    if (b3 >= 0) {
                        int i28 = 0;
                        while (true) {
                            float[] n0 = c2972b304.n0(((JSONObject) arrayList2.get(i28)).getString("text"));
                            if (n0 != null) {
                                float[] fArr2 = new float[i3];
                                for (int i29 = 0; i29 < i3; i29++) {
                                    fArr2[i29] = asFloatBuffer2.get((i28 * i3) + i29);
                                }
                                arrayList25.add(new Double(c(n0, fArr2)));
                            }
                            if (i28 == b3) {
                                break;
                            }
                            i28 += 5;
                        }
                    }
                    JSONObject put2 = new JSONObject().put("items", arrayList24.size());
                    Double a0 = SK.a0(arrayList24);
                    JSONObject put3 = put2.put("items_min_cos", a0 != null ? a0.doubleValue() : -1.0d).put("items_mean_cos", SK.C(arrayList24)).put("items_int8_identical", i4).put("queries", arrayList25.size());
                    Double a02 = SK.a0(arrayList25);
                    jSONObject2.put("equality_vs_pc", put3.put("queries_min_cos", a02 != null ? a02.doubleValue() : -1.0d).put("queries_mean_cos", SK.C(arrayList25)));
                    c6362ob2 = c6362ob;
                    c6362ob2.l("engine index");
                    File file6 = new File(context.getFilesDir(), "memsearch_bench");
                    AbstractC1250Ma0.f(file6);
                    arrayList3 = new ArrayList();
                    C6993r71 c6993r71 = new C6993r71(c2972b304);
                    AS a2 = AbstractC5815mP0.a(AbstractC6588pV.c(AbstractC5565lP0.a(), AbstractC7349sY.b));
                    C7680ts0 c7680ts06 = new C7680ts0(file6, new C7700tx0(10, c2972b304, c6993r71), C7294sK0.o0, new C1354Na0(arrayList3, 1), a2, 224);
                    JSONObject jSONObject17 = new JSONObject();
                    long nanoTime4 = System.nanoTime();
                    it = arrayList.iterator();
                    file2 = file6;
                    c7493t71 = c7493t716;
                    c7493t712 = c7493t71;
                    f82 = f823;
                    jSONObject4 = jSONObject3;
                    c7680ts0 = c7680ts06;
                    interfaceC7329sT = a2;
                    i5 = 0;
                    context2 = context;
                    c2972b30 = c2972b304;
                    c6244o71 = c6244o716;
                    j = nanoTime4;
                    jSONObject5 = jSONObject17;
                    atomicLong = atomicLong6;
                    if (it.hasNext()) {
                    }
                } else if (i2 == 1) {
                    int i30 = r11.i0;
                    long j4 = r11.h0;
                    Iterator it18 = (Iterator) r11.g0;
                    C7493t71 c7493t717 = (C7493t71) r11.f0;
                    JSONObject jSONObject18 = (JSONObject) r11.e0;
                    C7680ts0 c7680ts07 = (C7680ts0) r11.d0;
                    interfaceC7329sT = (InterfaceC7329sT) r11.c0;
                    ArrayList arrayList26 = (ArrayList) r11.b0;
                    File file7 = (File) r11.a0;
                    C2972b30 c2972b305 = (C2972b30) r11.Z;
                    ?? r14 = (InterfaceC1974Sz0) r11.Y;
                    AtomicLong atomicLong7 = (AtomicLong) r11.X;
                    int i31 = i30;
                    ?? r0 = (List) r11.W;
                    ?? r02 = (List) r11.V;
                    JSONObject jSONObject19 = (JSONObject) r11.U;
                    ?? r03 = (InterfaceC0543Ff0) r11.T;
                    JSONObject jSONObject20 = r11.S;
                    Context context6 = r11.R;
                    C7493t71 c7493t718 = r11.Q;
                    LX2.c(obj);
                    JSONObject jSONObject21 = jSONObject18;
                    C7680ts0 c7680ts08 = c7680ts07;
                    arrayList3 = arrayList26;
                    EnumC7579tT enumC7579tT8 = enumC7579tT6;
                    arrayList2 = r0;
                    arrayList = r02;
                    it = it18;
                    c6362ob2 = r03;
                    jSONObject4 = jSONObject19;
                    jSONObject2 = jSONObject20;
                    C7493t71 c7493t719 = c7493t717;
                    atomicLong = atomicLong7;
                    f82 = r14;
                    file2 = file7;
                    c6244o71 = r11;
                    c2972b30 = c2972b305;
                    c7493t71 = c7493t718;
                    context2 = context6;
                    long j5 = j4;
                    enumC7579tT = enumC7579tT8;
                    i5 = i31;
                    c7493t712 = c7493t719;
                    j = j5;
                    jSONObject5 = jSONObject21;
                    c7680ts0 = c7680ts08;
                    if (it.hasNext()) {
                        InterfaceC7329sT interfaceC7329sT6 = interfaceC7329sT;
                        int i32 = i5 + 1;
                        C6494p71 c6494p71 = (C6494p71) it.next();
                        C2972b30 c2972b306 = c2972b30;
                        Iterator it19 = it;
                        long j6 = i5;
                        long j7 = j6 + 1;
                        String str2 = c6494p71.c;
                        T71 t712 = c6494p71.b;
                        long j8 = j6 + 1700000000000L;
                        c6244o71.Q = c7493t71;
                        c6244o71.R = context2;
                        c6244o71.S = jSONObject2;
                        c6244o71.T = c6362ob2;
                        c6244o71.U = jSONObject4;
                        c6244o71.V = arrayList;
                        c6244o71.W = arrayList2;
                        c6244o71.X = atomicLong;
                        c6244o71.Y = f82;
                        c2972b30 = c2972b306;
                        c6244o71.Z = c2972b30;
                        c6244o71.a0 = file2;
                        c6244o71.b0 = arrayList3;
                        c6244o71.c0 = interfaceC7329sT6;
                        Context context7 = context2;
                        C7680ts0 c7680ts09 = c7680ts0;
                        c6244o71.d0 = c7680ts09;
                        JSONObject jSONObject22 = jSONObject2;
                        JSONObject jSONObject23 = jSONObject5;
                        c6244o71.e0 = jSONObject23;
                        JSONObject jSONObject24 = jSONObject4;
                        c6244o71.f0 = c7493t712;
                        c6244o71.g0 = it19;
                        C6362ob c6362ob4 = c6362ob2;
                        long j9 = j;
                        c6244o71.h0 = j9;
                        ArrayList arrayList27 = arrayList3;
                        c6244o71.i0 = i32;
                        c6244o71.r0 = 1;
                        Object p = c7680ts09.p(j7, str2, t712, j8, c6244o71);
                        enumC7579tT8 = enumC7579tT;
                        if (p == enumC7579tT8) {
                            return enumC7579tT8;
                        }
                        interfaceC7329sT = interfaceC7329sT6;
                        arrayList3 = arrayList27;
                        it = it19;
                        c7493t719 = c7493t712;
                        i31 = i32;
                        c7680ts08 = c7680ts09;
                        context2 = context7;
                        jSONObject21 = jSONObject23;
                        jSONObject2 = jSONObject22;
                        jSONObject4 = jSONObject24;
                        j5 = j9;
                        c6362ob2 = c6362ob4;
                        enumC7579tT = enumC7579tT8;
                        i5 = i31;
                        c7493t712 = c7493t719;
                        j = j5;
                        jSONObject5 = jSONObject21;
                        c7680ts0 = c7680ts08;
                        if (it.hasNext()) {
                            Context context8 = context2;
                            C7680ts0 c7680ts010 = c7680ts0;
                            JSONObject jSONObject25 = jSONObject2;
                            JSONObject jSONObject26 = jSONObject5;
                            jSONObject26.put("upsert_630_ms", (System.nanoTime() - j) / 1000000.0d);
                            c7680ts010.r();
                            enumC7579tT2 = enumC7579tT;
                            arrayList4 = arrayList;
                            c6244o712 = c6244o71;
                            arrayList5 = arrayList3;
                            jSONObject6 = jSONObject4;
                            atomicLong2 = atomicLong;
                            list = arrayList2;
                            interfaceC7329sT2 = interfaceC7329sT;
                            c6362ob3 = c6362ob2;
                            c7680ts02 = c7680ts010;
                            jSONObject7 = jSONObject26;
                            nanoTime = System.nanoTime();
                            jSONObject8 = jSONObject25;
                            context3 = context8;
                            if (c7680ts02.t > 0) {
                            }
                            ArrayList arrayList28 = arrayList4;
                            c6244o712.Q = c7493t71;
                            c6244o712.R = context3;
                            c6244o712.S = jSONObject8;
                            c6244o712.T = c6362ob3;
                            c6244o712.U = jSONObject6;
                            c6244o712.V = arrayList28;
                            c6244o712.W = list;
                            c6244o712.X = atomicLong2;
                            c6244o712.Y = f82;
                            c6244o712.Z = c2972b30;
                            c6244o712.a0 = file2;
                            c6244o712.b0 = arrayList6;
                            c6244o712.c0 = interfaceC7329sT3;
                            c6244o712.d0 = c7680ts03;
                            c6244o712.e0 = jSONObject7;
                            c6244o712.f0 = c7493t712;
                            c6244o712.g0 = null;
                            C7680ts0 c7680ts011 = c7680ts03;
                            c6244o712.h0 = j2;
                            c6244o712.r0 = 2;
                            enumC7579tT3 = enumC7579tT2;
                            if (AbstractC4040fJ2.d(200L, c6244o712) != enumC7579tT3) {
                            }
                        }
                    }
                } else if (i2 == 2) {
                    long j10 = r11.h0;
                    C7493t71 c7493t7110 = (C7493t71) r11.f0;
                    JSONObject jSONObject27 = (JSONObject) r11.e0;
                    C7680ts0 c7680ts012 = (C7680ts0) r11.d0;
                    InterfaceC7329sT interfaceC7329sT7 = (InterfaceC7329sT) r11.c0;
                    ArrayList arrayList29 = (ArrayList) r11.b0;
                    File file8 = (File) r11.a0;
                    C2972b30 c2972b307 = (C2972b30) r11.Z;
                    ?? r13 = (InterfaceC1974Sz0) r11.Y;
                    AtomicLong atomicLong8 = (AtomicLong) r11.X;
                    List list2 = (List) r11.W;
                    ?? r142 = (List) r11.V;
                    JSONObject jSONObject28 = (JSONObject) r11.U;
                    ?? r1 = (InterfaceC0543Ff0) r11.T;
                    JSONObject jSONObject29 = r11.S;
                    Context context9 = r11.R;
                    C7493t71 c7493t7111 = r11.Q;
                    LX2.c(obj);
                    jSONObject6 = jSONObject28;
                    j2 = j10;
                    interfaceC7329sT2 = interfaceC7329sT7;
                    arrayList5 = arrayList29;
                    c7680ts02 = c7680ts012;
                    jSONObject7 = jSONObject27;
                    jSONObject8 = jSONObject29;
                    c7493t712 = c7493t7110;
                    context3 = context9;
                    c7493t71 = c7493t7111;
                    File file9 = file8;
                    atomicLong2 = atomicLong8;
                    f82 = r13;
                    c6362ob3 = r1;
                    enumC7579tT3 = enumC7579tT6;
                    list = list2;
                    c6244o712 = r11;
                    c2972b30 = c2972b307;
                    ArrayList arrayList30 = r142;
                    File file10 = file9;
                    enumC7579tT2 = enumC7579tT3;
                    if ((System.nanoTime() - j2) / 1.0E9d > 1800.0d) {
                        nanoTime = j2;
                        ArrayList arrayList31 = arrayList30;
                        file2 = file10;
                        arrayList4 = arrayList31;
                        if (c7680ts02.t > 0) {
                            c7680ts04 = c7680ts02;
                            if (c7680ts02.i() != UQ1.HYBRID) {
                                j2 = nanoTime;
                                interfaceC7329sT3 = interfaceC7329sT2;
                                arrayList6 = arrayList5;
                                c7680ts03 = c7680ts04;
                            } else {
                                double nanoTime5 = (System.nanoTime() - nanoTime) / 1.0E9d;
                                JSONObject jSONObject30 = jSONObject7;
                                File file11 = file2;
                                F82 f824 = f82;
                                jSONObject7.put("index_total_s", nanoTime5).put("index_ms_per_item", (nanoTime5 * 1000) / arrayList4.size());
                                c6244o712.Q = c7493t71;
                                c6244o712.R = context3;
                                c6244o712.S = jSONObject8;
                                c6244o712.T = c6362ob3;
                                c6244o712.U = jSONObject6;
                                ArrayList arrayList32 = arrayList4;
                                c6244o712.V = arrayList32;
                                c6244o712.W = list;
                                c6244o712.X = atomicLong2;
                                c6244o712.Y = f824;
                                c6244o712.Z = c2972b30;
                                c6244o712.a0 = file11;
                                ArrayList arrayList33 = arrayList5;
                                c6244o712.b0 = arrayList33;
                                InterfaceC7329sT interfaceC7329sT8 = interfaceC7329sT2;
                                c6244o712.c0 = interfaceC7329sT8;
                                c6244o712.d0 = c7680ts04;
                                c6244o712.e0 = jSONObject30;
                                c6244o712.f0 = c7493t712;
                                c6244o712.g0 = null;
                                c6244o712.r0 = 3;
                                enumC7579tT4 = enumC7579tT2;
                                if (c7680ts04.g(c6244o712) == enumC7579tT4) {
                                    return enumC7579tT4;
                                }
                                jSONObject9 = jSONObject8;
                                interfaceC7329sT4 = interfaceC7329sT8;
                                interfaceC1974Sz0 = f824;
                                jSONObject10 = jSONObject30;
                                interfaceC0543Ff0 = c6362ob3;
                                jSONObject11 = jSONObject6;
                                arrayList7 = arrayList32;
                                arrayList8 = arrayList33;
                                file3 = file11;
                                C2972b30 c2972b308 = c2972b30;
                                c6244o713 = c6244o712;
                                c2972b302 = c2972b308;
                                C1727Qp1 e = c7680ts04.e();
                                Context context10 = context3;
                                InterfaceC7329sT interfaceC7329sT9 = interfaceC7329sT4;
                                jSONObject10.put("state_file_kb", ((Number) e.N).longValue() / 1024.0d).put("vector_file_kb", ((Number) e.O).longValue() / 1024.0d);
                                interfaceC0543Ff0.l("engine search");
                                arrayList9 = new ArrayList();
                                Iterator it20 = list.iterator();
                                interfaceC7329sT5 = interfaceC7329sT9;
                                enumC7579tT5 = enumC7579tT4;
                                it2 = it20;
                                d = 0.0d;
                                c6244o714 = c6244o713;
                                c7493t713 = c7493t71;
                                jSONObject12 = jSONObject9;
                                c7493t714 = c7493t712;
                                c7680ts05 = c7680ts04;
                                i6 = 0;
                                i7 = 0;
                                i8 = 0;
                                i9 = 0;
                                i10 = 0;
                                i11 = 0;
                                i12 = 0;
                                context4 = context10;
                                arrayList10 = arrayList8;
                                arrayList11 = arrayList7;
                                if (!it2.hasNext()) {
                                }
                            }
                        } else {
                            j2 = nanoTime;
                            c7680ts03 = c7680ts02;
                            interfaceC7329sT3 = interfaceC7329sT2;
                            arrayList6 = arrayList5;
                        }
                        ArrayList arrayList282 = arrayList4;
                        c6244o712.Q = c7493t71;
                        c6244o712.R = context3;
                        c6244o712.S = jSONObject8;
                        c6244o712.T = c6362ob3;
                        c6244o712.U = jSONObject6;
                        c6244o712.V = arrayList282;
                        c6244o712.W = list;
                        c6244o712.X = atomicLong2;
                        c6244o712.Y = f82;
                        c6244o712.Z = c2972b30;
                        c6244o712.a0 = file2;
                        c6244o712.b0 = arrayList6;
                        c6244o712.c0 = interfaceC7329sT3;
                        c6244o712.d0 = c7680ts03;
                        c6244o712.e0 = jSONObject7;
                        c6244o712.f0 = c7493t712;
                        c6244o712.g0 = null;
                        C7680ts0 c7680ts0112 = c7680ts03;
                        c6244o712.h0 = j2;
                        c6244o712.r0 = 2;
                        enumC7579tT3 = enumC7579tT2;
                        if (AbstractC4040fJ2.d(200L, c6244o712) != enumC7579tT3) {
                            return enumC7579tT3;
                        }
                        arrayList5 = arrayList6;
                        file9 = file2;
                        arrayList30 = arrayList282;
                        c7680ts02 = c7680ts0112;
                        interfaceC7329sT2 = interfaceC7329sT3;
                        File file102 = file9;
                        enumC7579tT2 = enumC7579tT3;
                        if ((System.nanoTime() - j2) / 1.0E9d > 1800.0d) {
                            throw new IllegalStateException("indexing did not finish in 30 min".toString());
                        }
                    }
                } else if (i2 == 3) {
                    C7493t71 c7493t7112 = (C7493t71) r11.f0;
                    jSONObject10 = (JSONObject) r11.e0;
                    C7680ts0 c7680ts013 = (C7680ts0) r11.d0;
                    interfaceC7329sT4 = (InterfaceC7329sT) r11.c0;
                    arrayList8 = (ArrayList) r11.b0;
                    file3 = (File) r11.a0;
                    c2972b302 = (C2972b30) r11.Z;
                    interfaceC1974Sz0 = (InterfaceC1974Sz0) r11.Y;
                    atomicLong2 = (AtomicLong) r11.X;
                    list = (List) r11.W;
                    ?? r132 = (List) r11.V;
                    jSONObject11 = (JSONObject) r11.U;
                    interfaceC0543Ff0 = (InterfaceC0543Ff0) r11.T;
                    jSONObject9 = r11.S;
                    Context context11 = r11.R;
                    C7493t71 c7493t7113 = r11.Q;
                    LX2.c(obj);
                    c7493t712 = c7493t7112;
                    c7680ts04 = c7680ts013;
                    arrayList7 = r132;
                    context3 = context11;
                    c7493t71 = c7493t7113;
                    enumC7579tT4 = enumC7579tT6;
                    c6244o713 = r11;
                    C1727Qp1 e2 = c7680ts04.e();
                    Context context102 = context3;
                    InterfaceC7329sT interfaceC7329sT92 = interfaceC7329sT4;
                    jSONObject10.put("state_file_kb", ((Number) e2.N).longValue() / 1024.0d).put("vector_file_kb", ((Number) e2.O).longValue() / 1024.0d);
                    interfaceC0543Ff0.l("engine search");
                    arrayList9 = new ArrayList();
                    Iterator it202 = list.iterator();
                    interfaceC7329sT5 = interfaceC7329sT92;
                    enumC7579tT5 = enumC7579tT4;
                    it2 = it202;
                    d = 0.0d;
                    c6244o714 = c6244o713;
                    c7493t713 = c7493t71;
                    jSONObject12 = jSONObject9;
                    c7493t714 = c7493t712;
                    c7680ts05 = c7680ts04;
                    i6 = 0;
                    i7 = 0;
                    i8 = 0;
                    i9 = 0;
                    i10 = 0;
                    i11 = 0;
                    i12 = 0;
                    context4 = context102;
                    arrayList10 = arrayList8;
                    arrayList11 = arrayList7;
                    if (!it2.hasNext()) {
                    }
                } else {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        atomicLong3 = (AtomicLong) r11.T;
                        jSONObject13 = r11.S;
                        context5 = r11.R;
                        c7493t715 = r11.Q;
                        LX2.c(obj);
                        JSONObject put4 = new JSONObject().put("pss_peak_sampled_mb", atomicLong3.get() / 1024.0d);
                        c7493t715.getClass();
                        jSONObject13.put("memory", put4.put("pss_steady_after_close_mb", Debug.getPss() / 1024.0d).put("vm_hwm_mb", e("VmHWM")).put("rss_end_mb", e("VmRSS")).put("native_heap_mb", Debug.getNativeHeapAllocatedSize() / 1048576.0d));
                        jSONObject13.put("battery_after", b(context5));
                        JSONObject jSONObject31 = new JSONObject();
                        C3494d81 c3494d81 = C3494d81.a;
                        jSONObject13.put("gate", jSONObject31.put("verdict_unmeasured", AbstractC3830eU.d(C3494d81.a(context5, null))).put("min_total_ram_mb", 5245L).put("max_warm_query_ms", 400L));
                        return C0589Fq2.a;
                    }
                    long j11 = r11.h0;
                    int i33 = r11.o0;
                    int i34 = r11.n0;
                    int i35 = r11.m0;
                    int i36 = r11.l0;
                    double d3 = r11.p0;
                    int i37 = r11.k0;
                    int i38 = r11.j0;
                    int i39 = r11.i0;
                    JSONObject jSONObject32 = (JSONObject) r11.g0;
                    Iterator it21 = (Iterator) r11.f0;
                    ArrayList arrayList34 = (ArrayList) r11.e0;
                    C7493t71 c7493t7114 = (C7493t71) r11.d0;
                    JSONObject jSONObject33 = (JSONObject) r11.c0;
                    C7680ts0 c7680ts014 = (C7680ts0) r11.b0;
                    InterfaceC7329sT interfaceC7329sT10 = (InterfaceC7329sT) r11.a0;
                    ArrayList arrayList35 = (ArrayList) r11.Z;
                    File file12 = (File) r11.Y;
                    C2972b30 c2972b309 = (C2972b30) r11.X;
                    InterfaceC1974Sz0 interfaceC1974Sz02 = (InterfaceC1974Sz0) r11.W;
                    AtomicLong atomicLong9 = (AtomicLong) r11.V;
                    ?? r04 = (List) r11.U;
                    JSONObject jSONObject34 = (JSONObject) r11.T;
                    JSONObject jSONObject35 = r11.S;
                    Context context12 = r11.R;
                    C7493t71 c7493t7115 = r11.Q;
                    LX2.c(obj);
                    InterfaceC7329sT interfaceC7329sT11 = interfaceC7329sT10;
                    File file13 = file12;
                    int i40 = i34;
                    i11 = i35;
                    i12 = i36;
                    EnumC7579tT enumC7579tT9 = enumC7579tT6;
                    d = d3;
                    jSONObject11 = jSONObject34;
                    jSONObject12 = jSONObject35;
                    ArrayList arrayList36 = arrayList34;
                    c7680ts05 = c7680ts014;
                    C7493t71 c7493t7116 = c7493t7115;
                    JSONObject jSONObject36 = jSONObject32;
                    Iterator it22 = it21;
                    ArrayList arrayList37 = r04;
                    int i41 = i39;
                    c6244o714 = r11;
                    atomicLong2 = atomicLong9;
                    c7493t714 = c7493t7114;
                    int i42 = i38;
                    long j12 = j11;
                    interfaceC1974Sz0 = interfaceC1974Sz02;
                    ArrayList arrayList38 = arrayList35;
                    int i43 = i33;
                    int i44 = i37;
                    JSONObject jSONObject37 = jSONObject33;
                    WQ1 wq1 = (WQ1) obj;
                    arrayList36.add(new Double((System.nanoTime() - j12) / 1000000.0d));
                    List list3 = wq1.c;
                    JSONObject jSONObject38 = jSONObject37;
                    ArrayList arrayList39 = new ArrayList(UK.t(list3, 10));
                    Iterator it23 = list3.iterator();
                    while (it23.hasNext()) {
                        arrayList39.add(((C6494p71) arrayList37.get((int) (((SQ1) it23.next()).a - 1))).a);
                        c7680ts05 = c7680ts05;
                    }
                    C7680ts0 c7680ts015 = c7680ts05;
                    JSONArray jSONArray5 = jSONObject36.getJSONArray("gold");
                    C9204zy0 v3 = BU2.v(0, jSONArray5.length());
                    ArrayList arrayList40 = arrayList37;
                    ArrayList arrayList41 = new ArrayList(UK.t(v3, 10));
                    C8954yy0 it24 = v3.iterator();
                    while (it24.P) {
                        arrayList41.add(jSONArray5.getString(it24.a()));
                    }
                    Set t0 = SK.t0(arrayList41);
                    if (TX2.b(jSONObject36.getString("group"), "f")) {
                        int i45 = i41 + 1;
                        Iterator it25 = arrayList39.iterator();
                        int i46 = 0;
                        while (true) {
                            if (!it25.hasNext()) {
                                i46 = -1;
                                break;
                            }
                            if (t0.contains((String) it25.next())) {
                                break;
                            }
                            i46++;
                        }
                        int i47 = i46 + 1;
                        if (i47 == 1) {
                            i42++;
                        }
                        if (1 <= i47 && i47 < 6) {
                            i44++;
                            i12++;
                            if (wq1.a) {
                                i11++;
                            }
                        }
                        if (i47 > 0) {
                            d = (1.0d / i47) + d;
                        }
                        jSONObject10 = jSONObject38;
                        c7680ts05 = c7680ts015;
                        enumC7579tT5 = enumC7579tT9;
                        arrayList10 = arrayList38;
                        i6 = i43;
                        c2972b302 = c2972b309;
                        i7 = i40;
                        arrayList11 = arrayList40;
                        i8 = i44;
                        i9 = i42;
                        it2 = it22;
                        c7493t713 = c7493t7116;
                        file3 = file13;
                        interfaceC7329sT5 = interfaceC7329sT11;
                        i10 = i45;
                        arrayList9 = arrayList36;
                        context4 = context12;
                    } else {
                        int i48 = i40 + 1;
                        if (wq1.a) {
                            jSONObject10 = jSONObject38;
                            c7680ts05 = c7680ts015;
                            enumC7579tT5 = enumC7579tT9;
                            arrayList9 = arrayList36;
                            arrayList10 = arrayList38;
                            i6 = i43;
                            c2972b302 = c2972b309;
                            arrayList11 = arrayList40;
                            i8 = i44;
                            i9 = i42;
                            i10 = i41;
                            it2 = it22;
                            context4 = context12;
                            file3 = file13;
                            interfaceC7329sT5 = interfaceC7329sT11;
                            i7 = i48;
                            c7493t713 = c7493t7116;
                        } else {
                            int i49 = i43 + 1;
                            c7680ts05 = c7680ts015;
                            i7 = i48;
                            enumC7579tT5 = enumC7579tT9;
                            arrayList9 = arrayList36;
                            arrayList10 = arrayList38;
                            c2972b302 = c2972b309;
                            arrayList11 = arrayList40;
                            i8 = i44;
                            i9 = i42;
                            i10 = i41;
                            it2 = it22;
                            c7493t713 = c7493t7116;
                            context4 = context12;
                            file3 = file13;
                            interfaceC7329sT5 = interfaceC7329sT11;
                            i6 = i49;
                            jSONObject10 = jSONObject38;
                        }
                    }
                    if (!it2.hasNext()) {
                        ArrayList arrayList42 = arrayList9;
                        JSONObject jSONObject39 = (JSONObject) it2.next();
                        InterfaceC7329sT interfaceC7329sT12 = interfaceC7329sT5;
                        C7493t71 c7493t7117 = c7493t714;
                        long nanoTime6 = System.nanoTime();
                        String string3 = jSONObject39.getString("text");
                        int size = arrayList11.size();
                        c6244o714.Q = c7493t713;
                        c6244o714.R = context4;
                        c6244o714.S = jSONObject12;
                        c6244o714.T = jSONObject11;
                        c6244o714.U = arrayList11;
                        c6244o714.V = atomicLong2;
                        c6244o714.W = interfaceC1974Sz0;
                        c6244o714.X = c2972b302;
                        c6244o714.Y = file3;
                        c6244o714.Z = arrayList10;
                        ArrayList arrayList43 = arrayList11;
                        c6244o714.a0 = interfaceC7329sT12;
                        c6244o714.b0 = c7680ts05;
                        c6244o714.c0 = jSONObject10;
                        AtomicLong atomicLong10 = atomicLong2;
                        c6244o714.d0 = c7493t7117;
                        context12 = context4;
                        arrayList36 = arrayList42;
                        c6244o714.e0 = arrayList36;
                        c7493t7116 = c7493t713;
                        c6244o714.f0 = it2;
                        c6244o714.g0 = jSONObject39;
                        int i50 = i10;
                        c6244o714.i0 = i50;
                        int i51 = i9;
                        c6244o714.j0 = i51;
                        InterfaceC1974Sz0 interfaceC1974Sz03 = interfaceC1974Sz0;
                        int i52 = i8;
                        c6244o714.k0 = i52;
                        file13 = file3;
                        c2972b309 = c2972b302;
                        double d4 = d;
                        c6244o714.p0 = d4;
                        JSONObject jSONObject40 = jSONObject12;
                        int i53 = i12;
                        c6244o714.l0 = i53;
                        interfaceC7329sT11 = interfaceC7329sT12;
                        int i54 = i11;
                        c6244o714.m0 = i54;
                        JSONObject jSONObject41 = jSONObject11;
                        c6244o714.n0 = i7;
                        int i55 = i6;
                        c6244o714.o0 = i55;
                        arrayList38 = arrayList10;
                        c6244o714.h0 = nanoTime6;
                        c6244o714.r0 = 4;
                        c7680ts05.getClass();
                        obj = AbstractC5815mP0.e(c7680ts05, string3, size, null, null, c6244o714);
                        enumC7579tT9 = enumC7579tT5;
                        if (obj == enumC7579tT9) {
                            return enumC7579tT9;
                        }
                        d = d4;
                        c7493t714 = c7493t7117;
                        i12 = i53;
                        i40 = i7;
                        jSONObject36 = jSONObject39;
                        atomicLong2 = atomicLong10;
                        arrayList37 = arrayList43;
                        jSONObject12 = jSONObject40;
                        i11 = i54;
                        i42 = i51;
                        i43 = i55;
                        it22 = it2;
                        jSONObject11 = jSONObject41;
                        i41 = i50;
                        jSONObject37 = jSONObject10;
                        j12 = nanoTime6;
                        i44 = i52;
                        interfaceC1974Sz0 = interfaceC1974Sz03;
                        WQ1 wq12 = (WQ1) obj;
                        arrayList36.add(new Double((System.nanoTime() - j12) / 1000000.0d));
                        List list32 = wq12.c;
                        JSONObject jSONObject382 = jSONObject37;
                        ArrayList arrayList392 = new ArrayList(UK.t(list32, 10));
                        Iterator it232 = list32.iterator();
                        while (it232.hasNext()) {
                        }
                        C7680ts0 c7680ts0152 = c7680ts05;
                        JSONArray jSONArray52 = jSONObject36.getJSONArray("gold");
                        C9204zy0 v32 = BU2.v(0, jSONArray52.length());
                        ArrayList arrayList402 = arrayList37;
                        ArrayList arrayList412 = new ArrayList(UK.t(v32, 10));
                        C8954yy0 it242 = v32.iterator();
                        while (it242.P) {
                        }
                        Set t02 = SK.t0(arrayList412);
                        if (TX2.b(jSONObject36.getString("group"), "f")) {
                        }
                        if (!it2.hasNext()) {
                            C7493t71 c7493t7118 = c7493t713;
                            File file14 = file3;
                            AtomicLong atomicLong11 = atomicLong2;
                            InterfaceC7329sT interfaceC7329sT13 = interfaceC7329sT5;
                            JSONObject jSONObject42 = jSONObject12;
                            Context context13 = context4;
                            JSONObject jSONObject43 = jSONObject11;
                            int i56 = i6;
                            int i57 = i10;
                            EnumC7579tT enumC7579tT10 = enumC7579tT5;
                            int i58 = i11;
                            int i59 = i12;
                            ArrayList arrayList44 = arrayList9;
                            ArrayList arrayList45 = arrayList10;
                            int i60 = i9;
                            InterfaceC1974Sz0 interfaceC1974Sz04 = interfaceC1974Sz0;
                            int i61 = i8;
                            C2972b30 c2972b3010 = c2972b302;
                            c7493t714.getClass();
                            jSONObject10.put("search_end_to_end", f(arrayList44, null));
                            double d5 = i57;
                            jSONObject10.put("answerable", i57).put("hit1", i60 / d5).put("hit5", i61 / d5).put("mrr", d / d5);
                            jSONObject10.put("z_found_kept", i59 > 0 ? i58 / i59 : -1.0d);
                            jSONObject10.put("z_unanswerable_rejected", i7 > 0 ? i56 / i7 : -1.0d);
                            jSONObject10.put("pc_expected", jSONObject43.getJSONObject("expected"));
                            InterfaceC1974Sz0 interfaceC1974Sz05 = (InterfaceC1974Sz0) interfaceC7329sT13.i().P(C1779Rc1.S);
                            if (interfaceC1974Sz05 != null) {
                                interfaceC1974Sz05.g(null);
                            }
                            c2972b3010.close();
                            AbstractC1250Ma0.f(file14);
                            jSONObject42.put("engine", jSONObject10);
                            synchronized (arrayList45) {
                                try {
                                    ArrayList arrayList46 = new ArrayList();
                                    for (Object obj2 : arrayList45) {
                                        String str3 = (String) obj2;
                                        if (!AbstractC2396Xa2.u(str3, "MEMSEARCH index", false) && !AbstractC2396Xa2.u(str3, "MEMSEARCH model", false)) {
                                        }
                                        arrayList46.add(obj2);
                                    }
                                    l0 = SK.l0(arrayList46, 20);
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            jSONObject42.put("engine_trace_sample", new JSONArray((Collection) l0));
                            interfaceC1974Sz04.g(null);
                            System.gc();
                            c6244o714.Q = c7493t7118;
                            c6244o714.R = context13;
                            c6244o714.S = jSONObject42;
                            c6244o714.T = atomicLong11;
                            c6244o714.U = null;
                            c6244o714.V = null;
                            c6244o714.W = null;
                            c6244o714.X = null;
                            c6244o714.Y = null;
                            c6244o714.Z = null;
                            c6244o714.a0 = null;
                            c6244o714.b0 = null;
                            c6244o714.c0 = null;
                            c6244o714.d0 = null;
                            c6244o714.e0 = null;
                            c6244o714.f0 = null;
                            c6244o714.g0 = null;
                            c6244o714.r0 = 5;
                            if (AbstractC4040fJ2.d(1500L, c6244o714) == enumC7579tT10) {
                                return enumC7579tT10;
                            }
                            context5 = context13;
                            atomicLong3 = atomicLong11;
                            jSONObject13 = jSONObject42;
                            c7493t715 = c7493t7118;
                            JSONObject put42 = new JSONObject().put("pss_peak_sampled_mb", atomicLong3.get() / 1024.0d);
                            c7493t715.getClass();
                            jSONObject13.put("memory", put42.put("pss_steady_after_close_mb", Debug.getPss() / 1024.0d).put("vm_hwm_mb", e("VmHWM")).put("rss_end_mb", e("VmRSS")).put("native_heap_mb", Debug.getNativeHeapAllocatedSize() / 1048576.0d));
                            jSONObject13.put("battery_after", b(context5));
                            JSONObject jSONObject312 = new JSONObject();
                            C3494d81 c3494d812 = C3494d81.a;
                            jSONObject13.put("gate", jSONObject312.put("verdict_unmeasured", AbstractC3830eU.d(C3494d81.a(context5, null))).put("min_total_ram_mb", 5245L).put("max_warm_query_ms", 400L));
                            return C0589Fq2.a;
                        }
                    }
                }
            }
        }
        r11 = new DS(cs);
        Object obj3 = r11.q0;
        EnumC7579tT enumC7579tT62 = EnumC7579tT.N;
        i2 = r11.r0;
        if (i2 != 0) {
        }
    }

    public static JSONObject b(Context context) {
        Intent registerReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        JSONObject jSONObject = new JSONObject();
        if (registerReceiver != null) {
            jSONObject.put("temp_c", registerReceiver.getIntExtra("temperature", 0) / 10.0d);
            jSONObject.put("level", registerReceiver.getIntExtra("level", -1));
            jSONObject.put("plugged", registerReceiver.getIntExtra("plugged", 0));
        }
        return jSONObject;
    }

    public static final double c(float[] fArr, float[] fArr2) {
        Iterator it = new C8704xy0(0, fArr.length - 1, 1).iterator();
        double d = 0.0d;
        while (((C8954yy0) it).P) {
            int a2 = ((AbstractC7704ty0) it).a();
            d += fArr[a2] * fArr2[a2];
        }
        return d;
    }

    public static final JSONObject d(C2972b30 c2972b30, ArrayList arrayList, boolean z) {
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            c2972b30.getClass();
            arrayList3.add(Integer.valueOf(C0863Ih0.c(c2972b30.N, (z ? "task: search result | query: " : "title: none | text: ").concat(str)).length));
            long nanoTime = System.nanoTime();
            if (z) {
                c2972b30.n0(str);
            } else {
                c2972b30.Q(str);
            }
            arrayList2.add(Double.valueOf((System.nanoTime() - nanoTime) / 1000000.0d));
        }
        return f(arrayList2, arrayList3);
    }

    public static double e(String str) {
        Object rk1;
        Object obj;
        String str2;
        try {
            Iterator it = AbstractC1250Ma0.j(new File("/proc/self/status")).iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (AbstractC2396Xa2.u((String) obj, str + ":", false)) {
                    break;
                }
            }
            String str3 = (String) obj;
            rk1 = Double.valueOf((str3 == null || (str2 = (String) SK.N(1, new C6534pH1("\\s+").h(0, str3))) == null) ? -1.0d : Double.parseDouble(str2) / 1024.0d);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Object valueOf = Double.valueOf(-1.0d);
        if (rk1 instanceof RK1) {
            rk1 = valueOf;
        }
        return ((Number) rk1).doubleValue();
    }

    public static JSONObject f(ArrayList arrayList, List list) {
        double doubleValue;
        List j0 = SK.j0(arrayList);
        JSONObject put = new JSONObject().put("n", j0.size()).put("mean_ms", j0.isEmpty() ? -1.0d : SK.C(j0)).put("p50_ms", j0.isEmpty() ? -1.0d : ((Number) j0.get(j0.size() / 2)).doubleValue());
        if (j0.isEmpty()) {
            doubleValue = -1.0d;
        } else {
            int size = (j0.size() * 9) / 10;
            int size2 = j0.size() - 1;
            if (size > size2) {
                size = size2;
            }
            doubleValue = ((Number) j0.get(size)).doubleValue();
        }
        JSONObject put2 = put.put("p90_ms", doubleValue).put("max_ms", j0.isEmpty() ? -1.0d : ((Number) SK.S(j0)).doubleValue());
        if (list != null && (!list.isEmpty())) {
            Iterator it = list.iterator();
            double d = 0.0d;
            int i = 0;
            while (it.hasNext()) {
                d += ((Number) it.next()).intValue();
                i++;
                if (i < 0) {
                    TK.r();
                    throw null;
                }
            }
            put2.put("mean_tokens", i == 0 ? Double.NaN : d / i);
        }
        return put2;
    }
}
