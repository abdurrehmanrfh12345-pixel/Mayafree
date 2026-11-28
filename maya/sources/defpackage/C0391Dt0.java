package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.ExifInterface;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.nio.charset.Charset;
import java.util.Base64;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: Dt0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0391Dt0 {
    public static final int[] c = {90, 75, 60};
    public static final List d = TK.m("google/gemini-3.1-flash-image", "google/gemini-2.5-flash-image");
    public static final C5744m71 e;
    public final C1742Qt0 a;
    public final Context b;

    static {
        Pattern pattern = C5744m71.d;
        e = AbstractC7583tU.c("application/json; charset=utf-8");
    }

    public C0391Dt0(Context context, C1742Qt0 c1742Qt0) {
        this.a = c1742Qt0;
        this.b = context.getApplicationContext();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:1|(2:3|(9:5|6|7|(1:(2:10|11)(2:24|25))(2:26|(2:28|29)(6:30|31|(2:33|(2:35|36)(1:37))|14|15|(2:17|18)(2:20|21)))|12|(3:22|15|(0)(0))|14|15|(0)(0)))|40|6|7|(0)(0)|12|(0)|14|15|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x002d, code lost:
    
        r7 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0094, code lost:
    
        r1 = new defpackage.RK1(r7);
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0079 A[Catch: all -> 0x002d, TRY_LEAVE, TryCatch #0 {all -> 0x002d, blocks: (B:11:0x0029, B:12:0x0069, B:22:0x0079, B:31:0x0044, B:33:0x0054), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(C0391Dt0 c0391Dt0, CS cs) {
        C0183Bt0 c0183Bt0;
        int i;
        Object rk1;
        C3233c6 c3233c6;
        String obj;
        c0391Dt0.getClass();
        if (cs instanceof C0183Bt0) {
            c0183Bt0 = (C0183Bt0) cs;
            int i2 = c0183Bt0.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0183Bt0.T = i2 - Integer.MIN_VALUE;
                Object obj2 = c0183Bt0.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c0183Bt0.T;
                if (i != 0) {
                    LX2.c(obj2);
                    C0079At0 e2 = c0391Dt0.e();
                    if (e2 != null) {
                        return e2;
                    }
                    Context context = c0391Dt0.b;
                    C3233c6 e3 = OR2.e(context);
                    if (AbstractC1564Pa2.x(e3.b, "openrouter.ai", true)) {
                        c0183Bt0.Q = e3;
                        c0183Bt0.T = 1;
                        Object h = KX2.h(AbstractC7349sY.b, new C0486Er(context, 1, null), c0183Bt0);
                        if (h == enumC7579tT) {
                            return enumC7579tT;
                        }
                        obj2 = h;
                        c3233c6 = e3;
                    }
                    rk1 = null;
                    if (rk1 instanceof RK1) {
                        return rk1;
                    }
                    return null;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c3233c6 = c0183Bt0.Q;
                LX2.c(obj2);
                obj = AbstractC1564Pa2.s0((String) obj2).toString();
                if (obj.length() > 0) {
                    rk1 = new C0079At0(AbstractC1564Pa2.v0(AbstractC1564Pa2.s0(c3233c6.b).toString(), '/'), obj);
                    if (rk1 instanceof RK1) {
                    }
                }
                rk1 = null;
                if (rk1 instanceof RK1) {
                }
            }
        }
        c0183Bt0 = new C0183Bt0(c0391Dt0, cs);
        Object obj22 = c0183Bt0.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c0183Bt0.T;
        if (i != 0) {
        }
        obj = AbstractC1564Pa2.s0((String) obj22).toString();
        if (obj.length() > 0) {
        }
        rk1 = null;
        if (rk1 instanceof RK1) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:94|(4:95|96|97|98)|(3:111|112|(5:116|101|102|103|(3:106|107|108)(1:105)))|100|101|102|103|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x042d, code lost:
    
        r11 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:?, code lost:
    
        return r1;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:48:0x0259. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0430 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:237:0x01f8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x03d3 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r14v9, types: [org.json.JSONObject, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r4v33, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r6v36, types: [org.json.JSONArray] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final AbstractC0703Gt0 b(C0391Dt0 c0391Dt0, C0079At0 c0079At0, String str, String str2) {
        C0495Et0 c0495Et0;
        EnumC1430Nt0 enumC1430Nt0;
        LinkedHashSet linkedHashSet;
        int i;
        JSONObject r;
        String str3;
        String str4;
        String str5;
        C1727Qp1 c1727Qp1;
        LinkedHashSet linkedHashSet2;
        Object rk1;
        String str6;
        XU2 xu2;
        C6935qt0 c6935qt0;
        JSONObject optJSONObject;
        ?? r4;
        byte[] bArr;
        JK1 f;
        Throwable th;
        YE1 ye1;
        byte[] bArr2;
        byte[] bArr3;
        byte[] decode;
        OJ1 oj1;
        C5744m71 c5744m71;
        byte[] bytes;
        int length;
        C0079At0 c0079At02 = c0079At0;
        String str7 = str;
        c0391Dt0.getClass();
        String str8 = "";
        IW1.g.getClass();
        String str9 = c0079At02.b;
        boolean f2 = UU1.f(str9);
        EnumC1430Nt0 enumC1430Nt02 = EnumC1430Nt0.Q;
        if (!f2) {
            return new C0495Et0("OpenRouter key galat hai — usme space ya line break hai", enumC1430Nt02);
        }
        c0391Dt0.a.getClass();
        String str10 = "openrouter-edit";
        long b = C1742Qt0.b("openrouter-edit");
        EnumC1430Nt0 enumC1430Nt03 = EnumC1430Nt0.O;
        if (b > 0) {
            return new C0495Et0(AbstractC1815Rl1.f(b / 1000, "rate limit (", "s baaki)"), enumC1430Nt03);
        }
        AbstractC2396Xa2.p("image/jpeg");
        String concat = "data:image/jpeg;base64,".concat(str2);
        LinkedHashSet linkedHashSet3 = new LinkedHashSet();
        Iterator it = d.iterator();
        while (true) {
            if (it.hasNext()) {
                String str11 = (String) it.next();
                int[] D = AbstractC8195vw.D(2);
                int length2 = D.length;
                int i2 = 0;
                while (i2 < length2) {
                    int i3 = D[i2];
                    int C = AbstractC8195vw.C(i3);
                    String str12 = str8;
                    Iterator it2 = it;
                    int[] iArr = D;
                    int i4 = length2;
                    EnumC1430Nt0 enumC1430Nt04 = enumC1430Nt03;
                    String str13 = str10;
                    if (C != 0) {
                        enumC1430Nt0 = enumC1430Nt02;
                        if (C != 1) {
                            throw new RuntimeException();
                        }
                        r = AT0.k("model", str11);
                        r.put("modalities", new JSONArray().put("image").put("text"));
                        ?? jSONArray = new JSONArray();
                        i = i2;
                        ?? k = AT0.k("role", "user");
                        JSONArray jSONArray2 = new JSONArray();
                        linkedHashSet = linkedHashSet3;
                        jSONArray2.put(new JSONObject().put("type", "text").put("text", str7));
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("type", "image_url");
                        jSONObject.put("image_url", new JSONObject().put("url", concat));
                        jSONArray2.put(jSONObject);
                        k.put("content", jSONArray2);
                        r.put("messages", jSONArray.put(k));
                    } else {
                        enumC1430Nt0 = enumC1430Nt02;
                        linkedHashSet = linkedHashSet3;
                        i = i2;
                        r = AbstractC8195vw.r("model", str11, "prompt", str7);
                        JSONArray jSONArray3 = new JSONArray();
                        JSONObject k2 = AT0.k("type", "image_url");
                        k2.put("image_url", new JSONObject().put("url", concat));
                        r.put("input_references", jSONArray3.put(k2));
                    }
                    String g = AbstractC6454oy.g(new StringBuilder(), c0079At02.a, i3 == 1 ? "/images" : "/chat/completions");
                    try {
                        oj1 = new OJ1();
                        oj1.f(g);
                        oj1.c.p("Authorization", "Bearer " + str9);
                        oj1.c.p("Content-Type", "application/json");
                        String jSONObject2 = r.toString();
                        c5744m71 = e;
                        Charset charset = GC.a;
                        if (c5744m71 != null) {
                            Charset a = c5744m71.a(null);
                            if (a == null) {
                                Pattern pattern = C5744m71.d;
                                c5744m71 = AbstractC7583tU.d(c5744m71 + "; charset=utf-8");
                            } else {
                                charset = a;
                            }
                        }
                        bytes = jSONObject2.getBytes(charset);
                        length = bytes.length;
                        str5 = str11;
                        str3 = "content";
                        str4 = str9;
                    } catch (Exception unused) {
                        str3 = "content";
                        str4 = str9;
                        str5 = str11;
                    }
                    try {
                        AbstractC1013Js2.c(bytes.length, 0, length);
                        oj1.d("POST", new RJ1(c5744m71, length, bytes, 0));
                        JK1 f3 = C1742Qt0.f.b(oj1.a()).f();
                        try {
                            Integer valueOf = Integer.valueOf(f3.Q);
                            YE1 ye12 = f3.T;
                            String y = ye12 != null ? ye12.y() : null;
                            if (y == null) {
                                y = str12;
                            }
                            c1727Qp1 = new C1727Qp1(valueOf, y);
                            PZ2.s(f3, null);
                        } catch (Throwable th2) {
                            try {
                                throw th2;
                            } catch (Throwable th3) {
                                PZ2.s(f3, th2);
                                throw th3;
                            }
                        }
                    } catch (Exception unused2) {
                        c1727Qp1 = null;
                        if (c1727Qp1 != null) {
                        }
                    }
                    if (c1727Qp1 != null) {
                        File file = W5.a;
                        W5.c("IMAGE edit openrouter/" + AbstractC3637di0.r(i3).toLowerCase(Locale.ROOT) + " " + str5 + " -> no reply");
                        return new C0495Et0("network", EnumC1430Nt0.P);
                    }
                    String str14 = str5;
                    int intValue = ((Number) c1727Qp1.N).intValue();
                    String str15 = (String) c1727Qp1.O;
                    File file2 = W5.a;
                    StringBuilder o = AbstractC8195vw.o("IMAGE edit openrouter/", AbstractC3637di0.r(i3).toLowerCase(Locale.ROOT), " ", str14, " -> HTTP ");
                    o.append(intValue);
                    W5.c(o.toString());
                    if (intValue == 429) {
                        C1742Qt0.e.put(str13, Long.valueOf(System.currentTimeMillis() + 90000));
                        return new C0495Et0(AbstractC3086bV2.a(intValue, str15), enumC1430Nt04);
                    }
                    switch (intValue) {
                        case 401:
                        case 403:
                            C5744m71 c5744m712 = C1742Qt0.d;
                            return new C0495Et0(AbstractC3086bV2.a(intValue, str15), enumC1430Nt0);
                        case 402:
                            return new C0495Et0("HTTP 402 (OpenRouter credits khatam ya is model ke liye kam)", enumC1430Nt0);
                        default:
                            if (200 > intValue || intValue >= 300) {
                                linkedHashSet2 = linkedHashSet;
                                C5744m71 c5744m713 = C1742Qt0.d;
                                linkedHashSet2.add(AbstractC3086bV2.a(intValue, str15));
                            } else {
                                try {
                                    rk1 = new JSONObject(str15);
                                } catch (Throwable th4) {
                                    rk1 = new RK1(th4);
                                }
                                if (rk1 instanceof RK1) {
                                    rk1 = null;
                                }
                                JSONObject jSONObject3 = (JSONObject) rk1;
                                if (jSONObject3 == null) {
                                    linkedHashSet2 = linkedHashSet;
                                    linkedHashSet2.add("bad JSON");
                                    it = it2;
                                    i2 = i + 1;
                                    linkedHashSet3 = linkedHashSet2;
                                    str11 = str14;
                                    str8 = str12;
                                    D = iArr;
                                    length2 = i4;
                                    enumC1430Nt03 = enumC1430Nt04;
                                    str10 = str13;
                                    enumC1430Nt02 = enumC1430Nt0;
                                    str9 = str4;
                                    c0079At02 = c0079At0;
                                    str7 = str;
                                } else {
                                    linkedHashSet2 = linkedHashSet;
                                    if (i3 == 1) {
                                        JSONArray optJSONArray = jSONObject3.optJSONArray("data");
                                        JSONObject optJSONObject2 = optJSONArray != null ? optJSONArray.optJSONObject(0) : null;
                                        if (optJSONObject2 != null) {
                                            String j = ZU2.j("b64_json", optJSONObject2);
                                            if (!(!AbstractC2396Xa2.p(j))) {
                                                j = null;
                                            }
                                            if (j != null) {
                                                xu2 = new C7184rt0(ZU2.i(j));
                                            } else {
                                                String j2 = ZU2.j("url", optJSONObject2);
                                                if (AbstractC2396Xa2.p(j2)) {
                                                    JSONObject optJSONObject3 = optJSONObject2.optJSONObject("image_url");
                                                    String j3 = optJSONObject3 != null ? ZU2.j("url", optJSONObject3) : null;
                                                    j2 = j3 == null ? str12 : j3;
                                                }
                                                if (!AbstractC2396Xa2.p(j2)) {
                                                    xu2 = ZU2.g(j2);
                                                }
                                            }
                                        }
                                        xu2 = new C6935qt0(ZU2.e(jSONObject3));
                                    } else {
                                        JSONArray optJSONArray2 = jSONObject3.optJSONArray("choices");
                                        JSONObject optJSONObject4 = (optJSONArray2 == null || (optJSONObject = optJSONArray2.optJSONObject(0)) == null) ? null : optJSONObject.optJSONObject("message");
                                        if (optJSONObject4 == null) {
                                            c6935qt0 = new C6935qt0(ZU2.e(jSONObject3));
                                        } else {
                                            JSONArray optJSONArray3 = optJSONObject4.optJSONArray("images");
                                            if (optJSONArray3 != null) {
                                                int length3 = optJSONArray3.length();
                                                for (int i5 = 0; i5 < length3; i5++) {
                                                    Object opt = optJSONArray3.opt(i5);
                                                    if ((opt instanceof String) && (!AbstractC2396Xa2.p((CharSequence) opt))) {
                                                        xu2 = ZU2.g((String) opt);
                                                    } else {
                                                        XU2 h = ZU2.h(opt instanceof JSONObject ? (JSONObject) opt : null);
                                                        if (h != null) {
                                                            xu2 = h;
                                                        }
                                                    }
                                                }
                                            }
                                            Object opt2 = optJSONObject4.opt(str3);
                                            if (opt2 instanceof String) {
                                                str6 = (String) opt2;
                                            } else if (opt2 instanceof JSONArray) {
                                                JSONArray jSONArray4 = (JSONArray) opt2;
                                                int length4 = jSONArray4.length();
                                                String str16 = str12;
                                                for (int i6 = 0; i6 < length4; i6++) {
                                                    JSONObject optJSONObject5 = jSONArray4.optJSONObject(i6);
                                                    if (optJSONObject5 != null) {
                                                        XU2 h2 = ZU2.h(optJSONObject5);
                                                        if (h2 != null) {
                                                            xu2 = h2;
                                                        } else if (AbstractC2396Xa2.p(str16)) {
                                                            str16 = ZU2.j("text", optJSONObject5);
                                                        }
                                                    }
                                                }
                                                str6 = str16;
                                            } else {
                                                str6 = str12;
                                            }
                                            if (AbstractC2396Xa2.p(str6)) {
                                                str6 = ZU2.j("refusal", optJSONObject4);
                                            }
                                            if (!AbstractC2396Xa2.p(str6)) {
                                                xu2 = new C7684tt0(AbstractC1564Pa2.s0(str6).toString());
                                            } else {
                                                c6935qt0 = new C6935qt0(ZU2.e(jSONObject3));
                                            }
                                        }
                                        xu2 = c6935qt0;
                                    }
                                    if (xu2 instanceof C7184rt0) {
                                        try {
                                            decode = Base64.getMimeDecoder().decode(((C7184rt0) xu2).a);
                                        } catch (Exception unused3) {
                                        }
                                        if (decode.length > 2048) {
                                            bArr3 = decode;
                                            if (bArr3 == null) {
                                                return new C0599Ft0(bArr3);
                                            }
                                            linkedHashSet2.add("image ka data khaali ya kharab tha");
                                        }
                                        bArr3 = null;
                                        if (bArr3 == null) {
                                        }
                                    } else if (xu2 instanceof C7434st0) {
                                        String str17 = ((C7434st0) xu2).a;
                                        try {
                                            C0868Ii1 c0868Ii1 = C1742Qt0.f;
                                            OJ1 oj12 = new OJ1();
                                            oj12.f(str17);
                                            f = c0868Ii1.b(oj12.a()).f();
                                            try {
                                                ye1 = f.T;
                                            } catch (Throwable th5) {
                                                r4 = 0;
                                                th = th5;
                                            }
                                        } catch (Exception unused4) {
                                            r4 = 0;
                                            break;
                                        }
                                        if (ye1 != null) {
                                            try {
                                                byte[] d2 = ye1.d();
                                                if (f.c() && d2.length > 2048) {
                                                    bArr2 = d2;
                                                    r4 = 0;
                                                    PZ2.s(f, r4);
                                                    bArr = bArr2;
                                                    if (bArr != null) {
                                                        return new C0599Ft0(bArr);
                                                    }
                                                    linkedHashSet2.add("image ka link khula nahi");
                                                }
                                            } catch (Throwable th6) {
                                                th = th6;
                                                r4 = 0;
                                                try {
                                                    throw th;
                                                } catch (Throwable th7) {
                                                    PZ2.s(f, th);
                                                    throw th7;
                                                    break;
                                                }
                                            }
                                        }
                                        r4 = 0;
                                        bArr2 = null;
                                        PZ2.s(f, r4);
                                        bArr = bArr2;
                                        if (bArr != null) {
                                        }
                                    } else {
                                        boolean z = xu2 instanceof C7684tt0;
                                        EnumC1430Nt0 enumC1430Nt05 = EnumC1430Nt0.N;
                                        if (z) {
                                            c0495Et0 = new C0495Et0("model ne kaha: ".concat(AbstractC1564Pa2.p0(160, ((C7684tt0) xu2).a)), enumC1430Nt05);
                                            break;
                                        } else if (xu2 instanceof C6685pt0) {
                                            c0495Et0 = new C0495Et0("blocked: " + ((C6685pt0) xu2).a, enumC1430Nt05);
                                            break;
                                        } else if (xu2 instanceof C6935qt0) {
                                            String str18 = ((C6935qt0) xu2).a;
                                            linkedHashSet2.add(str18 != null ? AbstractC1564Pa2.p0(140, str18) : "jawab me image nahi thi");
                                        }
                                    }
                                }
                            }
                            it = it2;
                            i2 = i + 1;
                            linkedHashSet3 = linkedHashSet2;
                            str11 = str14;
                            str8 = str12;
                            D = iArr;
                            length2 = i4;
                            enumC1430Nt03 = enumC1430Nt04;
                            str10 = str13;
                            enumC1430Nt02 = enumC1430Nt0;
                            str9 = str4;
                            c0079At02 = c0079At0;
                            str7 = str;
                            break;
                    }
                }
                c0079At02 = c0079At0;
                str7 = str;
            } else {
                EnumC1430Nt0 enumC1430Nt06 = enumC1430Nt02;
                String R = SK.R(linkedHashSet3, " | ", null, null, null, 62);
                if (AbstractC2396Xa2.p(R)) {
                    R = "koi jawab nahi";
                }
                c0495Et0 = new C0495Et0(R, enumC1430Nt06);
            }
        }
    }

    public static Bitmap c(byte[] bArr) {
        Object rk1;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        if (options.outWidth <= 0 || options.outHeight <= 0) {
            return null;
        }
        int i = 1;
        while (true) {
            int i2 = i * 2;
            if (Math.max(options.outWidth, options.outHeight) / i2 < 1536) {
                break;
            }
            i = i2;
        }
        int length = bArr.length;
        BitmapFactory.Options options2 = new BitmapFactory.Options();
        options2.inSampleSize = i;
        Bitmap decodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, length, options2);
        if (decodeByteArray == null) {
            return null;
        }
        try {
            int attributeInt = new ExifInterface(new ByteArrayInputStream(bArr)).getAttributeInt("Orientation", 1);
            rk1 = Float.valueOf(attributeInt != 3 ? attributeInt != 6 ? attributeInt != 8 ? 0.0f : 270.0f : 90.0f : 180.0f);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Object valueOf = Float.valueOf(0.0f);
        if (rk1 instanceof RK1) {
            rk1 = valueOf;
        }
        float floatValue = ((Number) rk1).floatValue();
        float min = Math.min(1.0f, 1536.0f / Math.max(decodeByteArray.getWidth(), decodeByteArray.getHeight()));
        if (floatValue == 0.0f && min >= 1.0f) {
            return decodeByteArray;
        }
        Matrix matrix = new Matrix();
        if (min < 1.0f) {
            matrix.postScale(min, min);
        }
        if (floatValue != 0.0f) {
            matrix.postRotate(floatValue);
        }
        Bitmap createBitmap = Bitmap.createBitmap(decodeByteArray, 0, 0, decodeByteArray.getWidth(), decodeByteArray.getHeight(), matrix, true);
        if (createBitmap != decodeByteArray) {
            decodeByteArray.recycle();
        }
        return createBitmap;
    }

    public static byte[] d(Bitmap bitmap) {
        int[] iArr = c;
        for (int i = 0; i < 3; i++) {
            int i2 = iArr[i];
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((bitmap.getHeight() * bitmap.getWidth()) / 4);
            try {
                bitmap.compress(Bitmap.CompressFormat.JPEG, i2, byteArrayOutputStream);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                PZ2.s(byteArrayOutputStream, null);
                if (byteArray.length == 0) {
                    return null;
                }
                int length = byteArray.length;
                if (1 <= length && length < 4194305) {
                    return byteArray;
                }
            } finally {
            }
        }
        return null;
    }

    public final C0079At0 e() {
        Object obj;
        Iterator it = this.a.k().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            C5188ju0 c5188ju0 = (C5188ju0) obj;
            if (TX2.b(c5188ju0.c, "openai") && AbstractC1564Pa2.x(c5188ju0.d, "openrouter.ai", true) && (!AbstractC2396Xa2.p(c5188ju0.e))) {
                break;
            }
        }
        C5188ju0 c5188ju02 = (C5188ju0) obj;
        if (c5188ju02 != null) {
            return new C0079At0(AbstractC1564Pa2.v0(AbstractC1564Pa2.s0(c5188ju02.d).toString(), '/'), AbstractC1564Pa2.s0(c5188ju02.e).toString());
        }
        return null;
    }

    public final boolean f() {
        Object rk1;
        if (e() != null) {
            return true;
        }
        Context context = this.b;
        try {
            rk1 = Boolean.valueOf(AbstractC1564Pa2.x(OR2.e(context).b, "openrouter.ai", true) && IW1.g.d(context).s());
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Object obj = Boolean.FALSE;
        if (rk1 instanceof RK1) {
            rk1 = obj;
        }
        return ((Boolean) rk1).booleanValue();
    }
}
