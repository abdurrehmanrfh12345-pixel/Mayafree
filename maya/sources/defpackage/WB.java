package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.pdf.PdfRenderer;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.provider.ContactsContract;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.net.URLEncoder;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class WB implements InterfaceC6659pm2 {
    public final /* synthetic */ int a;
    public final List b;
    public final Object c;
    public final Object d;
    public final Object e;

    public WB(C9158zm2 c9158zm2, C9158zm2 c9158zm22, C9158zm2 c9158zm23) {
        this.a = 0;
        this.c = c9158zm2;
        this.d = c9158zm22;
        this.e = c9158zm23;
        this.b = TK.m("find_tool", "run_tool");
    }

    public static final JSONObject d(WB wb, String str) {
        wb.getClass();
        String u = wb.u(AbstractC2396Xa2.p(str) ? (String) wb.d : str);
        if (u == null) {
            return wb.n(str);
        }
        JSONArray optJSONArray = wb.l("channels", "part=snippet,statistics&id=".concat(u)).optJSONArray("items");
        JSONObject optJSONObject = optJSONArray != null ? optJSONArray.optJSONObject(0) : null;
        if (optJSONObject == null) {
            return AbstractC8195vw.s("success", "message", "Us channel ki detail nahi mili.", false);
        }
        JSONObject jSONObject = optJSONObject.getJSONObject("snippet");
        JSONObject jSONObject2 = optJSONObject.getJSONObject("statistics");
        return AbstractC8195vw.s("success", "message", AbstractC5894mj.k(jSONObject2.optString("viewCount", "0"), "\nVideos: ", jSONObject2.optString("videoCount", "0"), AbstractC8195vw.o("Channel: ", jSONObject.optString("title"), "\nSubscribers: ", jSONObject2.optBoolean("hiddenSubscriberCount", false) ? "chhupaye hue" : jSONObject2.optString("subscriberCount", "0"), "\nTotal views: ")), true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0444  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x044b  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0456 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x05b4  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x01d7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x034c  */
    /* JADX WARN: Type inference failed for: r4v16, types: [java.lang.Throwable, android.graphics.Rect, android.graphics.Matrix] */
    /* JADX WARN: Type inference failed for: r4v41, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r6v10, types: [android.graphics.pdf.PdfRenderer$Page, java.lang.AutoCloseable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object e(WB wb, JSONObject jSONObject, CS cs) {
        InputStream inputStream;
        String str;
        Object rk1;
        String name;
        String d;
        Object c1440Nv2;
        String str2;
        Object obj;
        boolean z;
        Object rk12;
        String concat;
        Object c1336Mv2;
        String str3;
        String str4;
        Object openFileDescriptor;
        ParcelFileDescriptor parcelFileDescriptor;
        String str5;
        JSONObject jSONObject2;
        Object rk13;
        InputStream inputStream2;
        byte[] bArr;
        Throwable th;
        wb.getClass();
        String obj2 = AbstractC1564Pa2.s0(jSONObject.optString("path")).toString();
        if (obj2.length() == 0) {
            obj2 = AbstractC8195vw.k("query", jSONObject);
        }
        if (V61.b(obj2)) {
            JSONObject s = AbstractC8195vw.s("success", "message", AT0.i("'", obj2, "' Termux ke apne private folder me hai — use sirf Termux khol sakta hai, main seedhe nahi. Pehle termux_run se file ko internal storage me copy karo (jaise: cp ", obj2, " /sdcard/Maya/), phir look_at_file ko us naye path ke saath dobara chalao. Text file ho to termux_read_file se seedha padh sakti ho."), false);
            if (AbstractC2396Xa2.p("needs_input")) {
                return s;
            }
            s.put("_reason", "needs_input");
            return s;
        }
        int length = obj2.length();
        Context context = (Context) wb.c;
        C4493h71 c4493h71 = (C4493h71) wb.e;
        if (length == 0) {
            if (c4493h71.d()) {
                C4242g71 c = c4493h71.c("", EnumC3991f71.N);
                if (c == null) {
                    JSONObject s2 = AbstractC8195vw.s("success", "message", "Gallery me koi photo nahi mili.", false);
                    if (!AbstractC2396Xa2.p("not_found")) {
                        s2.put("_reason", "not_found");
                    }
                    obj = new C1336Mv2(s2);
                } else {
                    inputStream = null;
                    c1336Mv2 = new C1440Nv2(new C1476Oe2(c.a, c.b, inputStream, c.d, 19));
                    obj = c1336Mv2;
                }
            } else {
                obj = new C1336Mv2(o());
            }
            str = "";
            inputStream = null;
            if (!(obj instanceof C1440Nv2)) {
                if (obj instanceof C1336Mv2) {
                    return ((C1336Mv2) obj).a;
                }
                throw new RuntimeException();
            }
            C1476Oe2 c1476Oe2 = ((C1440Nv2) obj).a;
            String str6 = (String) c1476Oe2.O;
            String str7 = (String) c1476Oe2.R;
            if (!AbstractC2396Xa2.u(str7, "image/", false)) {
                if (!V61.c.contains(V61.a(str6))) {
                    boolean equals = str7.equals("application/pdf");
                    File file = (File) c1476Oe2.Q;
                    Uri uri = (Uri) c1476Oe2.P;
                    String str8 = (String) c1476Oe2.O;
                    if (!equals && !V61.a(str6).equals("pdf")) {
                        InputStream inputStream3 = null;
                        if (AbstractC2396Xa2.u(str7, "video/", false) || AbstractC2396Xa2.u(str7, "audio/", false)) {
                            return AbstractC8195vw.s("success", "message", AT0.i("'", str6, "' ek ", AbstractC1564Pa2.l0(str7, '/', str7), " file hai — ise main dekh ya sun kar samajh nahi sakti. open_file se chala sakti hoon, ya kisi ko bhej sakti hoon."), false);
                        }
                        int optInt = jSONObject.optInt("offset", 0);
                        int i = optInt < 0 ? 0 : optInt;
                        try {
                            InputStream openInputStream = uri != null ? context.getContentResolver().openInputStream(uri) : file != null ? new FileInputStream(file) : inputStream;
                            try {
                                if (openInputStream != null) {
                                    try {
                                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                        byte[] bArr2 = new byte[16384];
                                        while (byteArrayOutputStream.size() < 524288) {
                                            try {
                                                int read = openInputStream.read(bArr2);
                                                if (read < 0) {
                                                    break;
                                                }
                                                byteArrayOutputStream.write(bArr2, 0, read);
                                            } catch (Throwable th2) {
                                                th = th2;
                                                inputStream3 = inputStream;
                                                try {
                                                    throw th;
                                                } catch (Throwable th3) {
                                                    PZ2.s(openInputStream, th);
                                                    throw th3;
                                                }
                                            }
                                        }
                                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                                        ?? r4 = inputStream;
                                        PZ2.s(openInputStream, r4);
                                        rk13 = byteArray;
                                        inputStream2 = r4;
                                    } catch (Throwable th4) {
                                        inputStream3 = inputStream;
                                        th = th4;
                                    }
                                } else {
                                    InputStream inputStream4 = inputStream;
                                    rk13 = inputStream4;
                                    inputStream2 = inputStream4;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                rk13 = new RK1(th);
                                inputStream2 = inputStream3;
                                if (rk13 instanceof RK1) {
                                }
                                bArr = (byte[]) rk13;
                                if (bArr != null) {
                                }
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            inputStream3 = inputStream;
                        }
                        if (rk13 instanceof RK1) {
                            rk13 = inputStream2;
                        }
                        bArr = (byte[]) rk13;
                        if (bArr != null) {
                            return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", str8, "' khul nahi paayi."), false);
                        }
                        if (bArr.length == 0) {
                            return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", str8, "' khaali hai — usme kuch likha nahi."), true);
                        }
                        List G = AbstractC6140ni.G(2048, bArr);
                        if (!G.isEmpty()) {
                            Iterator it = G.iterator();
                            while (it.hasNext()) {
                                if (((Number) it.next()).byteValue() == 0) {
                                    return AbstractC8195vw.s("success", "message", AbstractC5894mj.m(AbstractC8195vw.o("'", str8, "' text file nahi hai (", str7, ", "), bArr.length / 1024, " KB) — ise main padh nahi sakti. open_file se uski app me khol sakti hoon."), false);
                                }
                            }
                        }
                        String str9 = new String(bArr, GC.a);
                        if (i >= str9.length()) {
                            return AbstractC8195vw.s("success", "message", AbstractC5894mj.m(AbstractC5894mj.q("'", str9.length(), str8, "' me ", " hi characters hain — offset "), i, " uske baad hai."), false);
                        }
                        int min = Math.min(str9.length(), i + 5000);
                        String i2 = min < str9.length() ? AbstractC5894mj.i("\n[Aage aur hai — baaki ke liye offset=", min, " ke saath dobara chalao.]") : bArr.length >= 524288 ? "\n[File bahut badi hai; sirf pehla 512 KB padha gaya.]" : str;
                        int length2 = str9.length();
                        String substring = str9.substring(i, min);
                        StringBuilder q = AbstractC5894mj.q("'", i, str8, "' (characters ", "-");
                        AbstractC8195vw.x(q, min, ", kul ", length2, "):\n");
                        return AbstractC8195vw.s("success", "message", AbstractC6454oy.g(q, substring, i2), true);
                    }
                    ?? r42 = inputStream;
                    int optInt2 = jSONObject.optInt("page", 1);
                    if (file != null) {
                        try {
                            openFileDescriptor = ParcelFileDescriptor.open(file, 268435456);
                            if (openFileDescriptor == null) {
                            }
                        } catch (Throwable th7) {
                            openFileDescriptor = new RK1(th7);
                        }
                        if (openFileDescriptor instanceof RK1) {
                            openFileDescriptor = r42;
                        }
                        parcelFileDescriptor = (ParcelFileDescriptor) openFileDescriptor;
                        if (parcelFileDescriptor != null) {
                            return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("PDF '", str8, "' khul nahi paayi."), false);
                        }
                        try {
                            try {
                                PdfRenderer pdfRenderer = new PdfRenderer(parcelFileDescriptor);
                                try {
                                    int pageCount = pdfRenderer.getPageCount();
                                    if (pageCount == 0) {
                                        JSONObject jSONObject3 = new JSONObject();
                                        jSONObject3.put("success", false);
                                        jSONObject3.put("message", "PDF '" + str8 + "' me koi page nahi hai.");
                                        try {
                                            pdfRenderer.close();
                                        } catch (Throwable unused) {
                                        }
                                        try {
                                            parcelFileDescriptor.close();
                                        } catch (Throwable unused2) {
                                        }
                                        return jSONObject3;
                                    }
                                    int l = BU2.l(optInt2 - 1, 0, pageCount - 1);
                                    ?? openPage = pdfRenderer.openPage(l);
                                    try {
                                        float max = 1600.0f / Math.max(openPage.getWidth(), openPage.getHeight());
                                        int width = (int) (openPage.getWidth() * max);
                                        if (width < 1) {
                                            width = 1;
                                        }
                                        int height = (int) (openPage.getHeight() * max);
                                        if (height < 1) {
                                            height = 1;
                                        }
                                        Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                                        createBitmap.eraseColor(-1);
                                        openPage.render(createBitmap, r42, r42, 1);
                                        BU2.c(openPage, r42);
                                        try {
                                            WW0 ww0 = (WW0) wb.d;
                                            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                                            createBitmap.compress(Bitmap.CompressFormat.JPEG, 85, byteArrayOutputStream2);
                                            int i3 = l + 1;
                                            boolean u = ww0.u(String.format("[FILE] Ye PDF '%s' ka page %d (kul %d) hai, tasveer ke roop me. Ise padh kar user ke sawaal ka jawab do.", Arrays.copyOf(new Object[]{str8, Integer.valueOf(i3), Integer.valueOf(pageCount)}, 3)), byteArrayOutputStream2.toByteArray());
                                            if (i3 < pageCount) {
                                                str5 = " Agla page: page=" + (l + 2) + ".";
                                            } else {
                                                str5 = str;
                                            }
                                            if (u) {
                                                String str10 = "PDF '" + str8 + "' ka page " + i3 + " (kul " + pageCount + ") is result ke saath tumhe DIKH raha hai — padh kar batao." + str5;
                                                jSONObject2 = new JSONObject();
                                                jSONObject2.put("success", true);
                                                jSONObject2.put("message", str10);
                                            } else {
                                                jSONObject2 = new JSONObject();
                                                jSONObject2.put("success", false);
                                                jSONObject2.put("message", "PDF '" + str8 + "' mil gayi (" + pageCount + " pages), par ise main page ki tasveer ke roop me hi dikha sakti hoon aur tumhara abhi ka model tasveer nahi dekh sakta — isliye padh nahi paayi. Andaza mat lagao; user ko batao ki image wala model chahiye.");
                                            }
                                            JSONObject jSONObject4 = jSONObject2;
                                            try {
                                                pdfRenderer.close();
                                            } catch (Throwable unused3) {
                                            }
                                            try {
                                                parcelFileDescriptor.close();
                                            } catch (Throwable unused4) {
                                                return jSONObject4;
                                            }
                                        } finally {
                                            createBitmap.recycle();
                                        }
                                    } finally {
                                    }
                                } catch (Throwable th8) {
                                    try {
                                        pdfRenderer.close();
                                    } catch (Throwable unused5) {
                                    }
                                    try {
                                        parcelFileDescriptor.close();
                                        throw th8;
                                    } catch (Throwable unused6) {
                                        throw th8;
                                    }
                                }
                            } catch (Throwable unused7) {
                                return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", str8, "' sahi PDF nahi lag rahi — khul nahi paayi."), false);
                            }
                        } catch (SecurityException unused8) {
                            try {
                                parcelFileDescriptor.close();
                            } catch (Throwable unused9) {
                            }
                            return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("PDF '", str8, "' pe password laga hai — ise khol nahi sakti."), false);
                        } catch (Exception unused10) {
                            parcelFileDescriptor.close();
                            return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", str8, "' sahi PDF nahi lag rahi — khul nahi paayi."), false);
                        }
                    }
                    openFileDescriptor = uri != null ? context.getContentResolver().openFileDescriptor(uri, "r") : r42;
                    if (openFileDescriptor instanceof RK1) {
                    }
                    parcelFileDescriptor = (ParcelFileDescriptor) openFileDescriptor;
                    if (parcelFileDescriptor != null) {
                    }
                }
            }
            return wb.p(c1476Oe2, cs);
        }
        inputStream = null;
        if (V61.c(obj2)) {
            if (AbstractC2396Xa2.u(obj2, "content://", false)) {
                C4242g71 e = c4493h71.e(obj2);
                if (e == null || (str3 = e.a) == null) {
                    str3 = "file";
                }
                obj = new C1440Nv2(new C1476Oe2(str3, Uri.parse(obj2), inputStream, (e == null || (str4 = e.d) == null) ? "*/*" : str4, 19));
            } else {
                String e2 = V61.e(obj2);
                if (e2 == null) {
                    JSONObject s3 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", obj2, "' phone ke internal storage ka path nahi hai — main sirf /sdcard (internal storage) ke andar ki files khol sakti hoon."), false);
                    if (!AbstractC2396Xa2.p("needs_input")) {
                        s3.put("_reason", "needs_input");
                    }
                    c1336Mv2 = new C1336Mv2(s3);
                    obj = c1336Mv2;
                } else {
                    File file2 = new File(e2);
                    str = "";
                    C4242g71 e3 = c4493h71.e(e2);
                    try {
                        rk1 = Boolean.valueOf(file2.isFile() && file2.canRead());
                    } catch (Throwable th9) {
                        rk1 = new RK1(th9);
                    }
                    Object obj3 = Boolean.FALSE;
                    if (rk1 instanceof RK1) {
                        rk1 = obj3;
                    }
                    boolean booleanValue = ((Boolean) rk1).booleanValue();
                    if (e3 != null || booleanValue) {
                        if (e3 == null || (name = e3.a) == null) {
                            name = file2.getName();
                        }
                        String str11 = name;
                        Uri uri2 = e3 != null ? e3.b : null;
                        File file3 = booleanValue ? file2 : null;
                        if (e3 != null && (str2 = e3.d) != null) {
                            if (!(!str2.equals("*/*"))) {
                                str2 = null;
                            }
                            if (str2 != null) {
                                d = str2;
                                c1440Nv2 = new C1440Nv2(new C1476Oe2(str11, uri2, file3, d, 19));
                            }
                        }
                        d = V61.d(str11);
                        c1440Nv2 = new C1440Nv2(new C1476Oe2(str11, uri2, file3, d, 19));
                    } else {
                        if (!V61.c.contains(V61.a(e2))) {
                            String d2 = V61.d(e2);
                            if (!AbstractC2396Xa2.u(d2, "video/", false) && !AbstractC2396Xa2.u(d2, "audio/", false)) {
                                z = false;
                                if (!z && !c4493h71.d()) {
                                    concat = "Gallery/files ki permission OFF hai — Settings > Permissions me 'Gallery & files' allow karo.";
                                } else if (z) {
                                    try {
                                        context.getPackageManager().getPackageInfo("com.termux", 0);
                                        rk12 = Boolean.TRUE;
                                    } catch (Throwable th10) {
                                        rk12 = new RK1(th10);
                                    }
                                    Object obj4 = Boolean.FALSE;
                                    if (rk12 instanceof RK1) {
                                        rk12 = obj4;
                                    }
                                    concat = "Ya to file wahan nahi hai, ya Android is app ko photo/video/audio ke alawa doosri files seedhe kholne nahi deta.".concat(((Boolean) rk12).booleanValue() ? " Termux se padh lo: termux_read_file." : str);
                                } else {
                                    concat = "Us path pe aisi koi file nahi mili — naam aur folder dobara check karo.";
                                }
                                JSONObject s4 = AbstractC8195vw.s("success", "message", AbstractC3830eU.k("'", e2, "' khul nahi paayi. ", concat), false);
                                if (!AbstractC2396Xa2.p("not_found")) {
                                    s4.put("_reason", "not_found");
                                }
                                c1440Nv2 = new C1336Mv2(s4);
                            }
                        }
                        z = true;
                        if (!z) {
                        }
                        if (z) {
                        }
                        JSONObject s42 = AbstractC8195vw.s("success", "message", AbstractC3830eU.k("'", e2, "' khul nahi paayi. ", concat), false);
                        if (!AbstractC2396Xa2.p("not_found")) {
                        }
                        c1440Nv2 = new C1336Mv2(s42);
                    }
                    obj = c1440Nv2;
                }
            }
        } else if (c4493h71.d()) {
            C4242g71 c2 = c4493h71.c(obj2, EnumC3991f71.S);
            if (c2 == null) {
                JSONObject s5 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", obj2, "' naam ki koi file gallery ya storage me nahi mili. Poora path do (jaise /sdcard/Maya/photo.jpg), ya find_files se naam dekh lo."), false);
                if (!AbstractC2396Xa2.p("not_found")) {
                    s5.put("_reason", "not_found");
                }
                c1336Mv2 = new C1336Mv2(s5);
                obj = c1336Mv2;
            } else {
                obj = new C1440Nv2(new C1476Oe2(c2.a, c2.b, inputStream, c2.d, 19));
            }
        } else {
            obj = new C1336Mv2(o());
        }
        if (!(obj instanceof C1440Nv2)) {
        }
        str = "";
        if (!(obj instanceof C1440Nv2)) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final JSONObject f(WB wb, String str, int i) {
        JSONObject optJSONObject;
        JSONObject optJSONObject2;
        JSONObject optJSONObject3;
        wb.getClass();
        int l = BU2.l(i, 1, 15);
        String u = wb.u(AbstractC2396Xa2.p(str) ? (String) wb.d : str);
        if (u == null) {
            return wb.n(str);
        }
        JSONArray optJSONArray = wb.l("channels", "part=contentDetails&id=".concat(u)).optJSONArray("items");
        H30 h30 = null;
        String optString = (optJSONArray == null || (optJSONObject = optJSONArray.optJSONObject(0)) == null || (optJSONObject2 = optJSONObject.optJSONObject("contentDetails")) == null || (optJSONObject3 = optJSONObject2.optJSONObject("relatedPlaylists")) == null) ? null : optJSONObject3.optString("uploads");
        if (optString == null) {
            return AbstractC8195vw.s("success", "message", "Channel ke uploads nahi mile.", false);
        }
        JSONArray optJSONArray2 = wb.l("playlistItems", AT0.d(l, "part=contentDetails&maxResults=", "&playlistId=", optString)).optJSONArray("items");
        if (optJSONArray2 != null) {
            C9204zy0 v = BU2.v(0, optJSONArray2.length());
            ArrayList arrayList = new ArrayList();
            C8954yy0 it = v.iterator();
            while (it.P) {
                JSONObject optJSONObject4 = optJSONArray2.getJSONObject(it.a()).optJSONObject("contentDetails");
                String optString2 = optJSONObject4 != null ? optJSONObject4.optString("videoId") : null;
                if (optString2 != null) {
                    arrayList.add(optString2);
                }
            }
            h30 = arrayList;
        }
        if (h30 == null) {
            h30 = H30.N;
        }
        H30 h302 = h30;
        if (h302.isEmpty()) {
            return AbstractC8195vw.s("success", "message", "Is channel pe abhi koi video nahi hai.", true);
        }
        JSONArray optJSONArray3 = wb.l("videos", "part=snippet,statistics&id=".concat(SK.R(h302, ",", null, null, null, 62))).optJSONArray("items");
        return optJSONArray3 == null ? AbstractC8195vw.s("success", "message", "Video stats nahi mili.", false) : AbstractC8195vw.s("success", "message", AT0.d(optJSONArray3.length(), "Recent ", " videos:\n", SK.R(BU2.v(0, optJSONArray3.length()), "\n", null, null, new C0121Bd2(optJSONArray3, 13), 30)), true);
    }

    public static final JSONObject g(WB wb, String str) {
        wb.getClass();
        String obj = AbstractC1564Pa2.s0(str).toString();
        C3577dT0 a = YV2.a(Pattern.compile("(?:v=|youtu\\.be/|/shorts/|/embed/)([\\w-]{11})").matcher(obj), 0, obj);
        if (a != null) {
            obj = (String) ((C3076bT0) a.a()).get(1);
        } else if (!Pattern.compile("[\\w-]{11}").matcher(obj).matches()) {
            obj = null;
        }
        if (obj == null) {
            return AbstractC8195vw.s("success", "message", "Video ID samajh nahi aayi — URL ya ID do.", false);
        }
        JSONArray optJSONArray = wb.l("videos", "part=snippet,statistics&id=".concat(obj)).optJSONArray("items");
        JSONObject optJSONObject = optJSONArray != null ? optJSONArray.optJSONObject(0) : null;
        if (optJSONObject == null) {
            return AbstractC8195vw.s("success", "message", "Us video ki detail nahi mili.", false);
        }
        JSONObject optJSONObject2 = optJSONObject.optJSONObject("statistics");
        if (optJSONObject2 == null) {
            optJSONObject2 = new JSONObject();
        }
        return AbstractC8195vw.s("success", "message", AbstractC5894mj.k(optJSONObject2.optString("likeCount", "0"), "\nComments: ", optJSONObject2.optString("commentCount", "0"), AbstractC8195vw.o("Video: ", optJSONObject.getJSONObject("snippet").optString("title"), "\nViews: ", optJSONObject2.optString("viewCount", "0"), "\nLikes: ")), true);
    }

    public static String m(C0993Jn2 c0993Jn2) {
        C0161Bn2 c0161Bn2 = C0161Bn2.a;
        boolean a = c0993Jn2.a();
        SharedPreferences sharedPreferences = c0993Jn2.b;
        return a ? "Band karne ke liye phone ke paas aakar bolo \"touch guard band karo\" - sirf tumhari awaaz se hoga, phone unlock karne se bhi nahi. God Mode khud sirf Settings / Advanced / Touch Guard se off hota hai." : sharedPreferences.getBoolean("voice_check", true) && C0993Jn2.h() ? "Band karne ke liye bolo \"touch guard band karo\" - main tumhari awaaz pehchan lungi; ya phone unlock karke bolo." : sharedPreferences.getBoolean("open_disarm", false) ? "Band karne ke liye koi bhi bol sakta hai \"touch guard band karo\" - ye setting tumne khud on ki hai." : "Band karne ke liye phone unlock karo aur bolo \"touch guard band karo\".";
    }

    public static JSONObject o() {
        JSONObject s = AbstractC8195vw.s("success", "message", "Gallery/files ki permission OFF hai — Settings > Permissions me 'Gallery & files' allow kar do, phir main file dekh paungi.", false);
        if (!AbstractC2396Xa2.p("needs_permission")) {
            s.put("_reason", "needs_permission");
        }
        return s;
    }

    public static String y(String str, L20 l20) {
        String obj = AbstractC1564Pa2.s0(l20.f).toString();
        if (obj.length() == 0) {
            return AbstractC1564Pa2.s0(str).toString();
        }
        String obj2 = AbstractC1564Pa2.s0(str).toString();
        return AbstractC1564Pa2.x(obj2, obj, false) ? obj2 : AbstractC3830eU.j(obj2, "\n\n", obj);
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List a() {
        switch (this.a) {
            case 0:
                return this.b;
            case 1:
                return this.b;
            case 2:
                return this.b;
            case 3:
                return this.b;
            case 4:
                return this.b;
            default:
                return this.b;
        }
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List b() {
        switch (this.a) {
            case 0:
                return TK.m(C0573Fm2.a("find_tool"), C0573Fm2.a("run_tool"));
            case 1:
                return TK.m(C0573Fm2.a("write_email"), C0573Fm2.a("send_email"), C0573Fm2.a("find_email_address"), C0573Fm2.a("email_status"));
            case 2:
                return TK.m(C0573Fm2.a("set_touch_guard"), C0573Fm2.a("get_touch_guard_status"), C0573Fm2.a("touch_guard_report"));
            case 3:
                return Collections.singletonList(C0573Fm2.a("look_at_file"));
            case 4:
                return TK.m(C0573Fm2.a("add_to_watchlist"), C0573Fm2.a("remove_from_watchlist"), C0573Fm2.a("get_watchlist"), C0573Fm2.a("set_price_alert"), C0573Fm2.a("list_price_alerts"), C0573Fm2.a("cancel_price_alert"), C0573Fm2.a("add_holding"), C0573Fm2.a("remove_holding"), C0573Fm2.a("get_portfolio"));
            default:
                return TK.m(C0573Fm2.a("youtube_channel_stats"), C0573Fm2.a("youtube_recent_videos"), C0573Fm2.a("youtube_video_stats"));
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:246:0x04c1. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:213:0x045e  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0467  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0639  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0648  */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v56, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.util.List, java.lang.Iterable] */
    @Override // defpackage.InterfaceC6659pm2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(String str, JSONObject jSONObject, CS cs) {
        ?? arrayList;
        UB ub;
        String j;
        boolean z;
        H30 h30;
        String i;
        Object rk1;
        List g;
        boolean z2;
        H30 h302 = H30.N;
        Object obj = this.e;
        Object obj2 = this.c;
        Object obj3 = this.d;
        switch (this.a) {
            case 0:
                if (!TX2.b(str, "find_tool")) {
                    if (!TX2.b(str, "run_tool")) {
                        return AbstractC8195vw.s("success", "message", AbstractC5894mj.s("Unknown tool: ", str), false);
                    }
                    List list = C0157Bm2.n;
                    JSONObject s = AbstractC8195vw.s("success", "message", AbstractC7316sP2.i(jSONObject), false);
                    if (AbstractC2396Xa2.p("needs_input")) {
                        return s;
                    }
                    s.put("_reason", "needs_input");
                    return s;
                }
                String optString = jSONObject.optString("query");
                String optString2 = jSONObject.optString("user_words");
                if (AbstractC2396Xa2.p(optString) && AbstractC2396Xa2.p(optString2)) {
                    return AbstractC8195vw.s("success", "message", "query khaali hai — English me batao kya karna hai.", false);
                }
                List m = TK.m(optString, optString2);
                ArrayList arrayList2 = new ArrayList();
                for (Object obj4 : m) {
                    if (!AbstractC2396Xa2.p((String) obj4)) {
                        arrayList2.add(obj4);
                    }
                }
                String R = SK.R(arrayList2, " ", null, null, null, 62);
                InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) obj2;
                C7408sm2 b = C8408wm2.b((C8408wm2) interfaceC0439Ef0.a(), R);
                AtomicInteger atomicInteger = AbstractC8766yD0.a;
                List list2 = b.a;
                int size = list2.size();
                AbstractC8766yD0.f.incrementAndGet();
                AbstractC8766yD0.c("find_tool", "hits=" + size + " q=" + AbstractC1564Pa2.p0(60, R));
                boolean z3 = b.b;
                if (z3 && (!list2.isEmpty())) {
                    AbstractC8766yD0.c("find_tool_fuzzy", "q=".concat(AbstractC1564Pa2.p0(60, R)));
                }
                String str2 = "run_tool(tool=\"run_agent_task\", args_json='{\"task\": \"<user ka poora kaam>\"}')";
                InterfaceC0439Ef0 interfaceC0439Ef02 = (InterfaceC0439Ef0) obj;
                InterfaceC0439Ef0 interfaceC0439Ef03 = (InterfaceC0439Ef0) obj3;
                if (list2.isEmpty()) {
                    C8408wm2 c8408wm2 = (C8408wm2) interfaceC0439Ef0.a();
                    c8408wm2.getClass();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Object obj5 : c8408wm2.a) {
                        Set set = AbstractC8658xm2.a;
                        String a = AbstractC8658xm2.a(((C7158rm2) obj5).a);
                        Object obj6 = linkedHashMap.get(a);
                        if (obj6 == null) {
                            obj6 = new ArrayList();
                            linkedHashMap.put(a, obj6);
                        }
                        ((List) obj6).add(obj5);
                    }
                    TreeMap treeMap = new TreeMap(linkedHashMap);
                    ArrayList arrayList3 = new ArrayList(treeMap.size());
                    Iterator it = treeMap.entrySet().iterator();
                    while (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        String str3 = (String) entry.getKey();
                        List list3 = (List) entry.getValue();
                        arrayList3.add(AbstractC3637di0.l(str3, list3.size(), " (", "): ", SK.R(SK.l0(list3, 3), ", ", null, null, C3893ej2.e0, 30)));
                        it = it;
                        str2 = str2;
                    }
                    String str4 = str2;
                    String R2 = SK.R(arrayList3, "\n", null, null, null, 62);
                    boolean contains = ((Set) interfaceC0439Ef03.a()).contains("run_agent_task");
                    boolean booleanValue = ((Boolean) interfaceC0439Ef02.a()).booleanValue();
                    return AbstractC8195vw.s("success", "message", AbstractC5894mj.k(booleanValue ? "KHUD karo, isi baat-cheet me, screen ke tools se ek ke baad ek (open_app, read_screen_elements -> tap_element, ya screen dekh ke tap_coordinates, type_text, wait) - background agent sirf tab jab user khud bole" : contains ? "run_agent_task(task=\"<user ka poora kaam>\")" : str4, booleanValue ? "" : " - ye screen pe khud kar deta hai (user ne ye kaam maanga hai, isliye ye allowed hai)", "; (2) jaankari chahiye (train status, rate, score) to search_web; (3) upar ki koi family saaf fit ho to usi ke shabd se find_tool ek baar aur; (4) kaam sach me phone ke bahar ka hai (bank se paise, police complaint) to sach bolo aur jo kar sakti ho wo batao. User ko 'tool' shabd ya \"mere paas iske liye tool nahi hai\" KABHI mat bolo.", AbstractC8195vw.o("'", R, "' se koi tool match nahi hua - sirf shabd alag hain, kaam ho sakta hai. Maya ke tool families:\n", R2, "\n\nAb: (1) kaam phone pe hota hai (koi setting, kisi app me dabana/likhna, install, upload) to ABHI ")), false);
                }
                Set set2 = (Set) interfaceC0439Ef03.a();
                C8408wm2 c8408wm22 = (C8408wm2) interfaceC0439Ef0.a();
                c8408wm22.getClass();
                Map map = C8408wm2.b;
                C4275gF2 g2 = C3180bt0.g(C3180bt0.t(R), C3180bt0.b(R));
                if (((Set) g2.O).isEmpty() && ((Set) g2.P).isEmpty()) {
                    arrayList = h302;
                } else {
                    ArrayList c = c8408wm22.c(c8408wm22.a.size(), new C8158vm2(c8408wm22, g2, 0));
                    ArrayList arrayList4 = new ArrayList();
                    Iterator it2 = c.iterator();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        if (((C7658tm2) next).c) {
                            arrayList4.add(next);
                        }
                    }
                    List<C7658tm2> l0 = SK.l0(arrayList4, 6);
                    arrayList = new ArrayList(UK.t(l0, 10));
                    for (C7658tm2 c7658tm2 : l0) {
                        arrayList.add(new C1727Qp1(c7658tm2.a, Integer.valueOf(c7658tm2.b)));
                    }
                }
                C7158rm2 c7158rm2 = (C7158rm2) SK.K(list2);
                C1727Qp1 c1727Qp1 = (C1727Qp1) SK.M(arrayList);
                if (z3 || !set2.contains(c7158rm2.a) || c1727Qp1 == null || !TX2.b(((C7158rm2) c1727Qp1.N).a, c7158rm2.a)) {
                    ub = new UB(list2, false);
                } else {
                    List F = SK.F(arrayList, 1);
                    ArrayList arrayList5 = new ArrayList();
                    Iterator it3 = F.iterator();
                    while (it3.hasNext()) {
                        Object next2 = it3.next();
                        Iterator it4 = it3;
                        if (((Number) ((C1727Qp1) next2).O).intValue() * 100 >= ((Number) c1727Qp1.O).intValue() * 75) {
                            arrayList5.add(next2);
                        }
                        it3 = it4;
                    }
                    List l02 = SK.l0(arrayList5, 2);
                    ArrayList arrayList6 = new ArrayList(UK.t(l02, 10));
                    Iterator it5 = l02.iterator();
                    while (it5.hasNext()) {
                        arrayList6.add((C7158rm2) ((C1727Qp1) it5.next()).N);
                    }
                    ub = new UB(SK.d0(arrayList6, Collections.singletonList(c7158rm2)), true);
                }
                C3893ej2 c3893ej2 = C3893ej2.h0;
                List list4 = ub.b;
                ArrayList arrayList7 = new ArrayList(UK.t(list4, 10));
                Iterator it6 = list4.iterator();
                while (it6.hasNext()) {
                    arrayList7.add(((C7158rm2) it6.next()).a);
                }
                ArrayList arrayList8 = new ArrayList();
                Iterator it7 = arrayList7.iterator();
                while (it7.hasNext()) {
                    Object next3 = it7.next();
                    Iterator it8 = it7;
                    if (!set2.contains((String) next3)) {
                        arrayList8.add(next3);
                    }
                    it7 = it8;
                }
                c3893ej2.l(arrayList8);
                boolean contains2 = set2.contains("run_agent_task");
                boolean booleanValue2 = ((Boolean) interfaceC0439Ef02.a()).booleanValue();
                I i2 = new I(this, 14);
                C7158rm2 c7158rm22 = (C7158rm2) SK.K(list4);
                String str5 = c7158rm22.a;
                boolean z4 = !z3 && set2.contains(str5);
                String str6 = booleanValue2 ? "KHUD karo, isi baat-cheet me, screen ke tools se ek ke baad ek (open_app, read_screen_elements -> tap_element, ya screen dekh ke tap_coordinates, type_text, wait) - background agent sirf tab jab user khud bole" : contains2 ? "run_agent_task(task=\"<user ka poora kaam>\")" : "run_tool(tool=\"run_agent_task\", args_json='{\"task\": \"<user ka poora kaam>\"}')";
                String k = z3 ? AbstractC3830eU.k("Pakka match nahi, ye MILTE-JULTE hain. Jo user ke kaam se mile use ABHI run_tool se chala do (PEHLE SE HAI wale seedha). Koi fit na ho: phone pe hone wala kaam -> ", str6, booleanValue2 ? "" : " (user ne ye kaam maanga hai, isliye ye allowed hai)", "; jaankari -> search_web. User ko 'tool nahi hai' KABHI mat bolo:") : z4 ? AbstractC2628Zg2.l(str5, " tumhare paas PEHLE SE hai: run_tool ya find_tool ki zaroorat nahi. ABHI SEEDHA ", str5, " call karo (parameters neeche hain) aur user ka kaam kar do. Pehle 'kar sakti hu' mat bolo, aur 'nahi kar sakti' ya 'iska tool nahi hai' KABHI nahi:") : AbstractC6454oy.g(AbstractC8195vw.o("Mil gaya. Sabse sahi ", str5, " hai: user ka kaam ABHI kar do - ", AbstractC1815Rl1.g("run_tool(tool=\"", str5, "\", args_json=...) se chalao (seedha naam se nahi)"), ". Pehle 'kar sakti hu' mat bolo, aur 'iska tool nahi, par X khol sakti hu' KABHI nahi. Neeche wale bhi run_tool se, PEHLE SE HAI wale seedha. Koi bhi fit na ho to "), str6, ":");
                if (ub.a) {
                    List F2 = SK.F(list4, 1);
                    j = F2.isEmpty() ? k + "\n" + i2.l(c7158rm22) : k + "\n" + i2.l(c7158rm22) + "\nAgar ye user ka kaam nahi karta, tab inme se (PEHLE SE HAI wale seedha, baaki run_tool se):\n" + SK.R(F2, "\n", null, null, new VB(i2, set2, 0), 30);
                } else {
                    j = AbstractC3830eU.j(k, "\n", SK.R(ub.b, "\n", null, null, new VB(i2, set2, 1), 30));
                }
                return AbstractC8195vw.s("success", "message", j, true);
            case 1:
                switch (str.hashCode()) {
                    case 228096501:
                        z = false;
                        if (str.equals("email_status")) {
                            L20 a2 = ((N20) obj3).a();
                            boolean b2 = a2.b();
                            String str7 = a2.a;
                            if (b2) {
                                return AbstractC8195vw.s("success", "message", AbstractC5894mj.m(AbstractC8195vw.o("Haan — main khud email bhej sakti hoon, ", str7, " se (", a2.c(), ":"), a2.d(), ")."), true);
                            }
                            K20 d = AbstractC5313kO2.d(str7);
                            String str8 = d != null ? d.c : null;
                            String str9 = str8 == null ? "" : str8;
                            if (AbstractC2396Xa2.p(str9)) {
                                str9 = "Gmail me 2-Step Verification on karke App password banao.";
                            }
                            return AbstractC8195vw.s("success", "message", "Abhi main khud email nahi bhej sakti — Settings → Email me address aur app password add karna hoga. " + ((Object) str9) + " Tab tak main mail app khol ke poora likha hua de dungi, send tum dabaoge.", true);
                        }
                        return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), z);
                    case 295633483:
                        if (str.equals("find_email_address")) {
                            String k2 = AbstractC8195vw.k("name", jSONObject);
                            if (k2.length() == 0) {
                                return AbstractC8195vw.s("success", "message", "Kiska email address dhoondhna hai?", false);
                            }
                            Context context = (Context) obj2;
                            if (RQ2.b(context, "android.permission.READ_CONTACTS") != 0) {
                                return AbstractC8195vw.s("success", "message", "Contacts ki permission OFF hai — Settings > Permissions me allow kar do, phir naam se email address dhoondh lungi.", false);
                            }
                            String obj7 = AbstractC1564Pa2.s0(k2).toString();
                            if (obj7.length() != 0 && RQ2.b(context, "android.permission.READ_CONTACTS") == 0) {
                                ArrayList arrayList9 = new ArrayList();
                                try {
                                    Cursor query = context.getContentResolver().query(ContactsContract.CommonDataKinds.Email.CONTENT_URI, new String[]{"data4", "data1", "data2"}, null, null, null);
                                    if (query != null) {
                                        while (query.moveToNext()) {
                                            try {
                                                String string = query.getString(0);
                                                String obj8 = string != null ? AbstractC1564Pa2.s0(string).toString() : null;
                                                if (obj8 == null) {
                                                    obj8 = "";
                                                }
                                                String string2 = query.getString(1);
                                                String obj9 = string2 != null ? AbstractC1564Pa2.s0(string2).toString() : null;
                                                if (obj9 == null) {
                                                    obj9 = "";
                                                }
                                                if (obj9.length() != 0) {
                                                    DateTimeFormatter dateTimeFormatter = V91.a;
                                                    if (V91.d(obj9)) {
                                                        float e = J03.e(obj8, obj9, obj7);
                                                        if (e >= 0.72f) {
                                                            if (obj8.length() == 0) {
                                                                obj8 = obj9;
                                                            }
                                                            int i3 = query.getInt(2);
                                                            arrayList9.add(new C1727Qp1(new QQ(obj8, obj9, i3 != 1 ? i3 != 2 ? "" : "work" : "home"), Float.valueOf(e)));
                                                        }
                                                    }
                                                }
                                            } finally {
                                            }
                                        }
                                        PZ2.s(query, null);
                                    }
                                    List k0 = SK.k0(arrayList9, new C6108na(24));
                                    ArrayList arrayList10 = new ArrayList(UK.t(k0, 10));
                                    Iterator it9 = k0.iterator();
                                    while (it9.hasNext()) {
                                        arrayList10.add((QQ) ((C1727Qp1) it9.next()).N);
                                    }
                                    HashSet hashSet = new HashSet();
                                    ArrayList arrayList11 = new ArrayList();
                                    Iterator it10 = arrayList10.iterator();
                                    while (it10.hasNext()) {
                                        Object next4 = it10.next();
                                        if (hashSet.add(((QQ) next4).b.toLowerCase(Locale.ROOT))) {
                                            arrayList11.add(next4);
                                        }
                                    }
                                    h30 = SK.l0(arrayList11, 5);
                                } catch (Exception e2) {
                                    e2.getMessage();
                                }
                                if (!h30.isEmpty()) {
                                    return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Contacts me '", k2, "' ka koi email address nahi mila. User se address poochh lo."), false);
                                }
                                if (h30.size() == 1) {
                                    return AbstractC8195vw.s("success", "message", AbstractC3830eU.j(((QQ) h30.get(0)).a, ": ", ((QQ) h30.get(0)).b), true);
                                }
                                int size2 = h30.size();
                                String R3 = SK.R(h30, "\n", null, null, C4718i10.Q, 30);
                                StringBuilder q = AbstractC5894mj.q("'", size2, k2, "' ke ", " address mile — user se poochho kaunsa:\n");
                                q.append(R3);
                                return AbstractC8195vw.s("success", "message", q.toString(), true);
                            }
                            h30 = h302;
                            if (!h30.isEmpty()) {
                            }
                        }
                        z = false;
                        return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), z);
                    case 814528549:
                        if (str.equals("send_email")) {
                            return v(jSONObject, cs);
                        }
                        z = false;
                        return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), z);
                    case 1741775676:
                        if (str.equals("write_email")) {
                            return z(jSONObject, cs);
                        }
                        z = false;
                        return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), z);
                    default:
                        z = false;
                        return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), z);
                }
            case 2:
                int hashCode = str.hashCode();
                C0779Hm0 c0779Hm0 = C0993Jn2.c;
                Context context2 = (Context) obj;
                if (hashCode != -524858040) {
                    if (hashCode != -520230642) {
                        if (hashCode == 1127595861 && str.equals("get_touch_guard_status")) {
                            C0993Jn2 j2 = c0779Hm0.j(context2);
                            SharedPreferences sharedPreferences = j2.b;
                            if (!sharedPreferences.getBoolean("master", false)) {
                                return AbstractC8195vw.s("success", "message", "Touch Guard matlab: tum phone rakh ke jao, aur koi usko haath lagaye to main uski front camera se photo loon, tumhe awaaz de kar bataun, usko warning doon aur siren bajaun. Abhi ye Settings me on nahi hai: Settings / Advanced / Touch Guard me \"Touch Guard chalu karo\" switch on karo, phir \"touch guard on karo\" bolna kaafi hai. God Mode Touch Guard ka sabse sakht level hai, mujhe \"sab control\" dene wali koi cheez nahi: isme phone ka password jaanne wala bhi guard band nahi kar sakta, sirf tumhari awaaz se band hota hai.", true);
                            }
                            if (!j2.b()) {
                                return AbstractC8195vw.s("success", "message", "Touch guard abhi OFF hai — phone pe koi nazar nahi hai. Shuru karna ho to bolo \"touch guard on karo\".".concat(j2.a() ? " God Mode ki setting on hai, to agla arm God Mode me hoga." : sharedPreferences.getBoolean("god_mode", false) ? " God Mode ki setting on hai par tumhari awaaz save nahi hai, isliye agla arm normal hoga." : ""), true);
                            }
                            long f = BU2.f((System.currentTimeMillis() - sharedPreferences.getLong("armed_at", 0L)) / 60000, 0L);
                            boolean a3 = j2.a();
                            String concat = (a3 ? "GOD MODE on hai. " : "").concat(m(j2));
                            String i4 = a3 ? " Har touch pe turant photo, warning aur 7 second siren." : j2.g() ? " Stealth mode on hai — siren nahi bajega." : AbstractC5894mj.i(" Siren ", j2.f(), " second ka hai.");
                            StringBuilder m2 = AbstractC8195vw.m("Touch guard ON hai, ", f, " minute se. ", concat);
                            m2.append(i4);
                            return AbstractC8195vw.s("success", "message", m2.toString(), true);
                        }
                    } else if (str.equals("touch_guard_report")) {
                        return t(AbstractC8195vw.k("period", jSONObject).toLowerCase(Locale.ROOT), cs);
                    }
                } else if (str.equals("set_touch_guard")) {
                    boolean optBoolean = jSONObject.optBoolean("on", true);
                    Boolean valueOf = jSONObject.has("god_mode") ? Boolean.valueOf(jSONObject.optBoolean("god_mode")) : null;
                    C0993Jn2 j3 = c0779Hm0.j(context2);
                    SharedPreferences sharedPreferences2 = j3.b;
                    if (!sharedPreferences2.getBoolean("master", false)) {
                        JSONObject s2 = AbstractC8195vw.s("success", "message", "Touch Guard matlab: tum phone rakh ke jao, aur koi usko haath lagaye to main uski front camera se photo loon, tumhe awaaz de kar bataun, usko warning doon aur siren bajaun. Ye abhi Settings me on nahi hai, isliye bolne se chalu nahi hua. Ek baar Settings / Advanced / Touch Guard me jaake \"Touch Guard chalu karo\" switch on karo - uske baad hamesha bas \"touch guard on karo\" aur \"touch guard band karo\" bolna kaafi hai.", false);
                        if (AbstractC2396Xa2.p("needs_input")) {
                            return s2;
                        }
                        s2.put("_reason", "needs_input");
                        return s2;
                    }
                    Boolean bool = Boolean.FALSE;
                    if (TX2.b(valueOf, bool) && sharedPreferences2.getBoolean("god_mode", false) && optBoolean) {
                        JSONObject s3 = AbstractC8195vw.s("success", "message", "God Mode bolne se band nahi hota - ye jaan-boojh ke aisa hai, taaki koi aur tumhari awaaz ki nakal karke guard kamzor na kar sake. Off karna ho to Settings / Advanced / Touch Guard me God Mode ka switch off karo. Sirf guard band karna ho to bolo \"touch guard band karo\".", false);
                        if (AbstractC2396Xa2.p("blocked_by_policy")) {
                            return s3;
                        }
                        s3.put("_reason", "blocked_by_policy");
                        return s3;
                    }
                    if (TX2.b(valueOf, Boolean.TRUE) && !sharedPreferences2.getBoolean("god_mode", false)) {
                        C0161Bn2 c0161Bn2 = C0161Bn2.a;
                        if (!C0993Jn2.h()) {
                            JSONObject s4 = AbstractC8195vw.s("success", "message", "God Mode Touch Guard ka sabse sakht level hai, mujhe \"sab control\" dene wali koi cheez nahi: isme phone ka password jaanne wala bhi guard band nahi kar sakta, sirf tumhari awaaz se band hota hai. Isliye pehle tumhari awaaz save honi chahiye: bolo \"meri awaaz save karlo\" (ya Settings / Advanced / Voice Guardian me save karo), phir \"god mode on karo\" bolna.", false);
                            if (AbstractC2396Xa2.p("needs_input")) {
                                return s4;
                            }
                            s4.put("_reason", "needs_input");
                            return s4;
                        }
                        AbstractC4244g8.p(sharedPreferences2, "god_mode", true);
                    }
                    if (!optBoolean) {
                        return k(j3, TX2.b(valueOf, bool) && sharedPreferences2.getBoolean("god_mode", false), cs);
                    }
                    if (j3.b()) {
                        return AbstractC8195vw.s("success", "message", "Touch guard pehle se on hai — main phone pe nazar rakhe hoon.".concat(j3.a() ? " God mode bhi on hai." : ""), true);
                    }
                    j3.e(true);
                    ((InterfaceC0439Ef0) obj2).a();
                    EP2.a(context2);
                    int f2 = j3.f();
                    if (j3.a()) {
                        C0161Bn2 c0161Bn22 = C0161Bn2.a;
                        i = AbstractC5894mj.i("GOD MODE on hai — koi bhi chhuega to turant uski ", BU2.l(sharedPreferences2.getInt("photos", 3), 0, 6), " photo lungi, warning dungi, aur 7 second siren bajega. Phone ka password kisi ko pata bhi ho to bhi band nahi hoga — sirf tumhari awaaz se hoga.");
                    } else {
                        i = j3.g() ? "Stealth mode on hai, to siren nahi bajega — chupke se photo lekar record kar lungi aur wapas aane pe bata dungi." : f2 <= 0 ? "Siren band hai, to sirf warning bolungi aur photo le lungi." : AbstractC5894mj.i("Koi chhuega to pehle uski photo lungi, phir tumhe awaaz de kar bataungi, usko warning dungi, aur phir ", f2, " second siren bajega.");
                    }
                    String str10 = i;
                    C5040jJ0 c5040jJ0 = new C5040jJ0();
                    if (RQ2.b(context2, "android.permission.CAMERA") != 0) {
                        c5040jJ0.add("camera permission nahi hai, to chor ki photo nahi le paungi — Permissions me 'Camera' allow kar do.");
                    }
                    C3707e c3707e = C3707e.a;
                    if (C3707e.l(context2) != EnumC6462p.N) {
                        c5040jJ0.add("accessibility off hai, to trip ke baad phone dobara lock nahi kar paungi.");
                    }
                    if (sharedPreferences2.getBoolean("alert_contacts", false)) {
                        try {
                            g = C3354ca0.e.l(context2).g();
                        } catch (Throwable th) {
                            rk1 = new RK1(th);
                        }
                        if (!g.isEmpty()) {
                            Iterator it11 = g.iterator();
                            while (it11.hasNext()) {
                                if (((V90) it11.next()).f) {
                                    z2 = true;
                                    rk1 = Boolean.valueOf(z2);
                                    Object obj10 = Boolean.FALSE;
                                    if (rk1 instanceof RK1) {
                                        rk1 = obj10;
                                    }
                                    if (!((Boolean) rk1).booleanValue()) {
                                        c5040jJ0.add("SOS contact me kisi ka number nahi hai, to alert message kisi ko nahi jayega.");
                                    }
                                }
                            }
                        }
                        z2 = false;
                        rk1 = Boolean.valueOf(z2);
                        Object obj102 = Boolean.FALSE;
                        if (rk1 instanceof RK1) {
                        }
                        if (!((Boolean) rk1).booleanValue()) {
                        }
                    }
                    C5040jJ0 e3 = AbstractC4716i03.e(c5040jJ0);
                    return AbstractC8195vw.s("success", "message", AT0.i("Touch guard ON. 12 second ka time hai — phone rakh do, uske baad main watch shuru kar dungi. ", str10, e3.isEmpty() ? "" : " Dhyan do: ".concat(SK.R(e3, " ", null, null, null, 62)), " ", m(j3)), true);
                }
                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
            case 3:
                return TX2.b(str, "look_at_file") ? KX2.h(AbstractC7349sY.b, new C1544Ov2(this, jSONObject, null), cs) : AbstractC8195vw.s("success", "message", AbstractC5894mj.s("Unknown tool: ", str), false);
            case 4:
                switch (str.hashCode()) {
                    case -1883904731:
                        if (str.equals("add_holding")) {
                            return h(jSONObject.optString("symbol"), jSONObject.optDouble("quantity", Double.NaN), jSONObject.optDouble("buy_price", Double.NaN), cs);
                        }
                        break;
                    case -675784525:
                        if (str.equals("remove_from_watchlist")) {
                            return s(jSONObject.optString("symbol"), cs);
                        }
                        break;
                    case -675259767:
                        if (str.equals("set_price_alert")) {
                            return w(jSONObject.optString("symbol"), jSONObject.optDouble("price", Double.NaN), jSONObject.optString("direction"), jSONObject.optString("note"), cs);
                        }
                        break;
                    case -243884025:
                        if (str.equals("add_to_watchlist")) {
                            return i(jSONObject.optString("symbol"), jSONObject.optString("note"), cs);
                        }
                        break;
                    case 234900548:
                        if (str.equals("get_watchlist")) {
                            return x(cs);
                        }
                        break;
                    case 1111606350:
                        if (str.equals("list_price_alerts")) {
                            IQ0 iq0 = (IQ0) obj3;
                            ArrayList d2 = iq0.d();
                            iq0.e();
                            Iterable iterable = (Iterable) iq0.g.getValue();
                            ArrayList arrayList12 = new ArrayList();
                            for (Object obj11 : iterable) {
                                if (!((C7013rC1) obj11).b()) {
                                    arrayList12.add(obj11);
                                }
                            }
                            ArrayList d0 = SK.d0(arrayList12, d2);
                            if (d0.isEmpty()) {
                                return AbstractC8195vw.s("success", "message", "Koi price alert set nahi hai.", true);
                            }
                            ArrayList arrayList13 = new ArrayList();
                            Iterator it12 = d0.iterator();
                            while (it12.hasNext()) {
                                Object next5 = it12.next();
                                if (((C7013rC1) next5).b()) {
                                    arrayList13.add(next5);
                                }
                            }
                            ArrayList arrayList14 = new ArrayList();
                            Iterator it13 = d0.iterator();
                            while (it13.hasNext()) {
                                Object next6 = it13.next();
                                if (!((C7013rC1) next6).b()) {
                                    arrayList14.add(next6);
                                }
                            }
                            StringBuilder sb = new StringBuilder();
                            if (!arrayList13.isEmpty()) {
                                sb.append("Armed alerts:\n");
                                Iterator it14 = arrayList13.iterator();
                                while (it14.hasNext()) {
                                    C7013rC1 c7013rC1 = (C7013rC1) it14.next();
                                    sb.append("- ");
                                    sb.append(c7013rC1.a());
                                    sb.append('\n');
                                }
                            }
                            if (!arrayList14.isEmpty()) {
                                sb.append("Pehle fire ho chuke:\n");
                                for (C7013rC1 c7013rC12 : SK.l0(arrayList14, 5)) {
                                    sb.append("- ");
                                    sb.append(c7013rC12.a());
                                    sb.append('\n');
                                }
                            }
                            return AbstractC8195vw.s("success", "message", AbstractC4244g8.l(sb), true);
                        }
                        break;
                    case 1197893793:
                        if (str.equals("cancel_price_alert")) {
                            return j(jSONObject.optString("symbol"), cs);
                        }
                        break;
                    case 1636621215:
                        if (str.equals("get_portfolio")) {
                            return q(cs);
                        }
                        break;
                    case 1790890504:
                        if (str.equals("remove_holding")) {
                            return r(jSONObject.optString("symbol"), cs);
                        }
                        break;
                }
                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
            default:
                return KX2.h(AbstractC7349sY.b, new C8280wG2(this, str, jSONObject, null), cs);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object h(String str, double d, double d2, CS cs) {
        C6007nA2 c6007nA2;
        int i;
        WB wb;
        String str2;
        double d3;
        double d4;
        String str3;
        WB wb2;
        C8660xn0 b;
        String str4;
        String str5 = str;
        double d5 = d;
        double d6 = d2;
        if (cs instanceof C6007nA2) {
            c6007nA2 = (C6007nA2) cs;
            int i2 = c6007nA2.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c6007nA2.W = i2 - Integer.MIN_VALUE;
                Object obj = c6007nA2.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c6007nA2.W;
                if (i != 0) {
                    LX2.c(obj);
                    if (AbstractC2396Xa2.p(str)) {
                        return AbstractC8195vw.s("success", "message", "Kis stock ki holding add karni hai?", false);
                    }
                    if (Double.isNaN(d) || d5 <= 0.0d) {
                        return AbstractC8195vw.s("success", "message", "Kitne share hain, wo batao.", false);
                    }
                    if (Double.isNaN(d2) || d6 <= 0.0d) {
                        return AbstractC8195vw.s("success", "message", "Kis price pe liye the, wo batao.", false);
                    }
                    c6007nA2.Q = this;
                    c6007nA2.R = str5;
                    c6007nA2.S = d5;
                    c6007nA2.T = d6;
                    c6007nA2.W = 1;
                    obj = ((QP0) this.e).h(str5, c6007nA2);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    wb = this;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        double d7 = c6007nA2.T;
                        double d8 = c6007nA2.S;
                        str3 = c6007nA2.R;
                        wb2 = c6007nA2.Q;
                        LX2.c(obj);
                        d4 = d7;
                        d3 = d8;
                        U42 u42 = (U42) obj;
                        b = ((IQ0) wb2.d).b(str3, (u42 != null || (str4 = u42.b) == null) ? str3 : str4, d3, d4);
                        if (b != null) {
                            return AbstractC8195vw.s("success", "message", "Holding save nahi hui — quantity aur price check karo.", false);
                        }
                        double d9 = b.c;
                        double d10 = b.d;
                        double d11 = d9 * d10;
                        Double d12 = u42 != null ? new Double(u42.d * d9) : null;
                        StringBuilder g = AbstractC8232w42.g("Note kar liya: ", str3, " — ");
                        g.append(AbstractC7098rX2.d(d9));
                        g.append(" @ avg ");
                        g.append(AbstractC7098rX2.d(d10));
                        g.append('.');
                        if (d12 != null) {
                            double doubleValue = d12.doubleValue() - d11;
                            g.append(" Abhi value ");
                            g.append(AbstractC7098rX2.d(d12.doubleValue()));
                            g.append(", P&L ");
                            g.append(doubleValue >= 0.0d ? "+" : "");
                            g.append(AbstractC7098rX2.d(doubleValue));
                            g.append('.');
                        }
                        g.append(" (Ye sirf record hai — kuch kharida nahi gaya.)");
                        return AbstractC8195vw.s("success", "message", g.toString(), true);
                    }
                    double d13 = c6007nA2.T;
                    double d14 = c6007nA2.S;
                    String str6 = c6007nA2.R;
                    wb = c6007nA2.Q;
                    LX2.c(obj);
                    str5 = str6;
                    d5 = d14;
                    d6 = d13;
                }
                str2 = (String) obj;
                if (str2 != null) {
                    return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", str5, "' ka symbol nahi mila."), false);
                }
                QP0 qp0 = (QP0) wb.e;
                c6007nA2.Q = wb;
                c6007nA2.R = str2;
                c6007nA2.S = d5;
                c6007nA2.T = d6;
                c6007nA2.W = 2;
                Object g2 = qp0.g(str2, c6007nA2);
                if (g2 == enumC7579tT) {
                    return enumC7579tT;
                }
                d3 = d5;
                d4 = d6;
                str3 = str2;
                wb2 = wb;
                obj = g2;
                U42 u422 = (U42) obj;
                b = ((IQ0) wb2.d).b(str3, (u422 != null || (str4 = u422.b) == null) ? str3 : str4, d3, d4);
                if (b != null) {
                }
            }
        }
        c6007nA2 = new C6007nA2(this, cs);
        Object obj2 = c6007nA2.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c6007nA2.W;
        if (i != 0) {
        }
        str2 = (String) obj2;
        if (str2 != null) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0101, code lost:
    
        if (r12 == null) goto L58;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object i(String str, String str2, CS cs) {
        C6257oA2 c6257oA2;
        int i;
        WB wb;
        String str3;
        WB wb2;
        String str4;
        String str5;
        String str6;
        String str7;
        if (cs instanceof C6257oA2) {
            c6257oA2 = (C6257oA2) cs;
            int i2 = c6257oA2.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c6257oA2.V = i2 - Integer.MIN_VALUE;
                Object obj = c6257oA2.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c6257oA2.V;
                if (i != 0) {
                    LX2.c(obj);
                    if (AbstractC2396Xa2.p(str)) {
                        return AbstractC8195vw.s("success", "message", "Kis stock ko watchlist me daalna hai?", false);
                    }
                    c6257oA2.Q = this;
                    c6257oA2.R = str;
                    c6257oA2.S = str2;
                    c6257oA2.V = 1;
                    obj = ((QP0) this.e).h(str, c6257oA2);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    wb = this;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        str4 = c6257oA2.S;
                        str2 = c6257oA2.R;
                        wb2 = c6257oA2.Q;
                        LX2.c(obj);
                        U42 u42 = (U42) obj;
                        if (!((IQ0) wb2.d).f(str4)) {
                            return AbstractC8195vw.s("success", "message", str4.concat(" pehle se watchlist me hai."), true);
                        }
                        if (u42 == null || (str5 = u42.b) == null) {
                            str5 = str4;
                        }
                        if (!((IQ0) wb2.d).c(str4, str5, AbstractC1564Pa2.s0(str2).toString())) {
                            return AbstractC8195vw.s("success", "message", "Watchlist full hai (max 40) — pehle kuch hatao.", false);
                        }
                        if (u42 == null || (str6 = u42.b) == null) {
                            str6 = str4;
                        }
                        if (u42 != null) {
                            double d = u42.d;
                            str7 = AbstractC1815Rl1.g(" Abhi ", (Double.isNaN(d) || Double.isInfinite(d)) ? "?" : String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1)), " pe hai.");
                        }
                        str7 = "";
                        return AbstractC8195vw.s("success", "message", AbstractC3830eU.l(str4, " (", str6, ") watchlist me add ho gaya.", str7), true);
                    }
                    str2 = c6257oA2.S;
                    str = c6257oA2.R;
                    wb = c6257oA2.Q;
                    LX2.c(obj);
                }
                str3 = (String) obj;
                if (str3 != null) {
                    return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", str, "' ka symbol nahi mila — naam thoda alag try karo."), false);
                }
                QP0 qp0 = (QP0) wb.e;
                c6257oA2.Q = wb;
                c6257oA2.R = str2;
                c6257oA2.S = str3;
                c6257oA2.V = 2;
                Object g = qp0.g(str3, c6257oA2);
                if (g == enumC7579tT) {
                    return enumC7579tT;
                }
                wb2 = wb;
                obj = g;
                str4 = str3;
                U42 u422 = (U42) obj;
                if (!((IQ0) wb2.d).f(str4)) {
                }
            }
        }
        c6257oA2 = new C6257oA2(this, cs);
        Object obj2 = c6257oA2.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c6257oA2.V;
        if (i != 0) {
        }
        str3 = (String) obj2;
        if (str3 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object j(String str, CS cs) {
        C6507pA2 c6507pA2;
        int i;
        int j;
        WB wb;
        String str2;
        int i2;
        if (cs instanceof C6507pA2) {
            c6507pA2 = (C6507pA2) cs;
            int i3 = c6507pA2.V;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c6507pA2.V = i3 - Integer.MIN_VALUE;
                Object obj = c6507pA2.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c6507pA2.V;
                if (i != 0) {
                    LX2.c(obj);
                    if (AbstractC2396Xa2.p(str)) {
                        return AbstractC8195vw.s("success", "message", "Kis symbol ke alert hatane hain?", false);
                    }
                    j = ((IQ0) this.d).j(AbstractC1564Pa2.s0(str).toString().toUpperCase(Locale.ROOT));
                    if (j != 0) {
                        wb = this;
                        ((InterfaceC0439Ef0) wb.c).a();
                        return j > 0 ? AbstractC8195vw.s("success", "message", AbstractC8195vw.f(j, " alert hata diye."), true) : AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", str, "' pe koi alert nahi tha."), false);
                    }
                    c6507pA2.Q = this;
                    c6507pA2.R = str;
                    c6507pA2.S = j;
                    c6507pA2.V = 1;
                    Object h = ((QP0) this.e).h(str, c6507pA2);
                    if (h == enumC7579tT) {
                        return enumC7579tT;
                    }
                    str2 = str;
                    i2 = j;
                    obj = h;
                    wb = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i2 = c6507pA2.S;
                    str2 = c6507pA2.R;
                    wb = c6507pA2.Q;
                    LX2.c(obj);
                }
                String str3 = (String) obj;
                j = str3 == null ? ((IQ0) wb.d).j(str3) : i2;
                str = str2;
                ((InterfaceC0439Ef0) wb.c).a();
                if (j > 0) {
                }
            }
        }
        c6507pA2 = new C6507pA2(this, cs);
        Object obj2 = c6507pA2.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c6507pA2.V;
        if (i != 0) {
        }
        String str32 = (String) obj2;
        if (str32 == null) {
        }
        str = str2;
        ((InterfaceC0439Ef0) wb.c).a();
        if (j > 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object k(C0993Jn2 c0993Jn2, boolean z, CS cs) {
        C1097Kn2 c1097Kn2;
        int i;
        Object rk1;
        Object rk12;
        boolean z2;
        boolean z3;
        String str;
        String str2;
        C0573Fm2 c0573Fm2;
        int i2;
        C8162vn2 c8162vn2;
        if (cs instanceof C1097Kn2) {
            c1097Kn2 = (C1097Kn2) cs;
            int i3 = c1097Kn2.W;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c1097Kn2.W = i3 - Integer.MIN_VALUE;
                Object obj = c1097Kn2.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c1097Kn2.W;
                if (i != 0) {
                    LX2.c(obj);
                    if (!c0993Jn2.b()) {
                        C8162vn2 c8162vn22 = (C8162vn2) ((InterfaceC0439Ef0) this.d).a();
                        if (c8162vn22 != null) {
                            c8162vn22.j();
                        }
                        if (!z) {
                            return AbstractC8195vw.s("success", "message", "Touch guard already off hai. Dobara on karna ho to bolo \"touch guard on karo\".", true);
                        }
                        JSONObject s = AbstractC8195vw.s("success", "message", "Touch guard abhi chal hi nahi raha. God Mode ki setting on hai aur wo bolne se band nahi hoti - Settings / Advanced / Touch Guard me God Mode ka switch off karo.", false);
                        if (!AbstractC2396Xa2.p("blocked_by_policy")) {
                            s.put("_reason", "blocked_by_policy");
                        }
                        return s;
                    }
                    C0161Bn2 c0161Bn2 = C0161Bn2.a;
                    boolean c = WZ2.c((Context) this.e);
                    boolean e = WZ2.e((Context) this.e);
                    boolean z4 = c0993Jn2.b.getBoolean("voice_check", true);
                    boolean h = C0993Jn2.h();
                    try {
                        C2172Uw2 c2172Uw2 = C2172Uw2.a;
                        rk1 = Boolean.valueOf(TX2.b(C2172Uw2.t, "boss") && C2172Uw2.j().d);
                    } catch (Throwable th) {
                        rk1 = new RK1(th);
                    }
                    Object obj2 = Boolean.FALSE;
                    if (rk1 instanceof RK1) {
                        rk1 = obj2;
                    }
                    boolean booleanValue = ((Boolean) rk1).booleanValue();
                    try {
                        C2172Uw2 c2172Uw22 = C2172Uw2.a;
                        rk12 = Boolean.valueOf(C2172Uw2.j().d);
                    } catch (Throwable th2) {
                        rk12 = new RK1(th2);
                    }
                    Object obj3 = Boolean.FALSE;
                    if (rk12 instanceof RK1) {
                        rk12 = obj3;
                    }
                    boolean booleanValue2 = ((Boolean) rk12).booleanValue();
                    C8412wn2 c8412wn2 = c0993Jn2.a() ? !h ? new C8412wn2(8, "God mode on hai par meri awaaz-pehchan ab available nahi hai. Settings me jaake Touch Guard ka god mode band karo — wahin se hi khulega.", false, false) : booleanValue ? new C8412wn2(2, "Awaaz pehchan li — god mode wala touch guard band kar diya.", true, false) : booleanValue2 ? new C8412wn2(8, "God mode on hai. Ye boss ki awaaz nahi hai, aur god mode me password se bhi kuch nahi hota. Phone waapas rakh do.", false, true) : new C8412wn2(8, "God mode on hai — sirf boss ki awaaz se hi band hoga. Awaaz saaf nahi aayi, thoda paas aakar dobara bolo.", false, false) : (c || !e) ? (z4 && h) ? booleanValue ? new C8412wn2(2, "Awaaz pehchan li — touch guard band kar diya.", true, false) : booleanValue2 ? new C8412wn2(5, "Ye boss ki awaaz nahi hai. Touch guard band nahi hoga. Phone waapas rakh do.", false, true) : new C8412wn2(6, "Awaaz saaf sunayi nahi di. Thoda paas aakar dobara bolo — ya phone unlock karke bol do, main turant band kar dungi.", false, false) : c0993Jn2.b.getBoolean("open_disarm", false) ? new C8412wn2(4, "Touch guard band kar diya.", true, false) : new C8412wn2(7, "Phone lock hai aur meri awaaz-pehchan setup nahi hai, isliye sirf bol dene se main band nahi kar sakti. Phone unlock karke bolo — ek second ka kaam hai.", false, false) : new C8412wn2(1, "Touch guard band kar diya. Phone khula hai, to main samajh gayi ki tum hi ho.", true, false);
                    File file = W5.a;
                    W5.c("TOUCHGUARD disarm ".concat(AbstractC2628Zg2.C(c8412wn2.b)));
                    if (!c8412wn2.a) {
                        if (c8412wn2.d && (c8162vn2 = (C8162vn2) ((InterfaceC0439Ef0) this.d).a()) != null) {
                            c8162vn2.d(EnumC0057An2.S);
                        }
                        String str3 = c8412wn2.c;
                        String str4 = c8412wn2.d ? "blocked_by_policy" : "needs_input";
                        JSONObject s2 = AbstractC8195vw.s("success", "message", str3, false);
                        if (!AbstractC2396Xa2.p(str4)) {
                            s2.put("_reason", str4);
                        }
                        return s2;
                    }
                    z2 = false;
                    c0993Jn2.e(false);
                    C8162vn2 c8162vn23 = (C8162vn2) ((InterfaceC0439Ef0) this.d).a();
                    if (c8162vn23 != null) {
                        c8162vn23.j();
                    }
                    ((InterfaceC0439Ef0) this.c).a();
                    EP2.a((Context) this.e);
                    String str5 = z ? " God Mode ki setting agli baar ke liye on hi rahegi; use hatana ho to Settings / Advanced / Touch Guard me God Mode ka switch off karo." : "";
                    C0573Fm2 c0573Fm22 = C0573Fm2.a;
                    String str6 = c8412wn2.c;
                    c1097Kn2.Q = str5;
                    c1097Kn2.R = c0573Fm22;
                    c1097Kn2.S = str6;
                    z3 = true;
                    c1097Kn2.T = 1;
                    c1097Kn2.W = 1;
                    Object h2 = KX2.h(AbstractC7349sY.b, new C1304Mn2(c0993Jn2, null), c1097Kn2);
                    if (h2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    str = str6;
                    obj = h2;
                    str2 = str5;
                    c0573Fm2 = c0573Fm22;
                    i2 = 1;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i2 = c1097Kn2.T;
                    str = c1097Kn2.S;
                    c0573Fm2 = c1097Kn2.R;
                    str2 = c1097Kn2.Q;
                    LX2.c(obj);
                    z3 = true;
                    z2 = false;
                }
                if (i2 != 0) {
                    z2 = z3;
                }
                return C0573Fm2.c(c0573Fm2, z2, str + " " + obj + str2);
            }
        }
        c1097Kn2 = new C1097Kn2(this, cs);
        Object obj4 = c1097Kn2.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c1097Kn2.W;
        if (i != 0) {
        }
        if (i2 != 0) {
        }
        return C0573Fm2.c(c0573Fm2, z2, str + " " + obj4 + str2);
    }

    public JSONObject l(String str, String str2) {
        StringBuilder o = AbstractC8195vw.o("https://www.googleapis.com/youtube/v3/", str, "?", str2, "&key=");
        o.append((String) this.c);
        String sb = o.toString();
        OJ1 oj1 = new OJ1();
        oj1.f(sb);
        oj1.b();
        JK1 f = ((C0868Ii1) this.e).b(oj1.a()).f();
        try {
            YE1 ye1 = f.T;
            String y = ye1 != null ? ye1.y() : null;
            if (y == null) {
                y = "";
            }
            JSONObject jSONObject = AbstractC2396Xa2.p(y) ^ true ? new JSONObject(y) : new JSONObject();
            if (f.c()) {
                PZ2.s(f, null);
                return jSONObject;
            }
            JSONObject optJSONObject = jSONObject.optJSONObject("error");
            String optString = optJSONObject != null ? optJSONObject.optString("message") : null;
            String str3 = optString != null ? optString : "";
            int i = f.Q;
            if (i == 403) {
                throw new Exception("YouTube API key kaam nahi kar rahi — YouTube Data API v3 enable hai ya key sahi hai check karo. (" + str3 + ")");
            }
            throw new Exception("YouTube API error " + i + ". " + str3);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                PZ2.s(f, th);
                throw th2;
            }
        }
    }

    public JSONObject n(String str) {
        return (AbstractC2396Xa2.p(str) && AbstractC2396Xa2.p((String) this.d)) ? AbstractC8195vw.s("success", "message", "Kaunsa channel? Settings > Advanced me apna channel save kar do, ya naam batao.", false) : AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", str, "' jaisa koi channel nahi mila."), false);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00fd A[Catch: all -> 0x0102, TryCatch #1 {all -> 0x0102, blocks: (B:13:0x00bd, B:16:0x00c3, B:18:0x00fd, B:23:0x0114, B:28:0x013c, B:29:0x0167, B:33:0x00b7), top: B:32:0x00b7 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0114 A[Catch: all -> 0x0102, TRY_ENTER, TryCatch #1 {all -> 0x0102, blocks: (B:13:0x00bd, B:16:0x00c3, B:18:0x00fd, B:23:0x0114, B:28:0x013c, B:29:0x0167, B:33:0x00b7), top: B:32:0x00b7 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object p(C1476Oe2 c1476Oe2, CS cs) {
        C1648Pv2 c1648Pv2;
        int i;
        Bitmap o;
        Bitmap bitmap;
        Throwable th;
        WB wb;
        C1476Oe2 c1476Oe22;
        byte[] bArr;
        Object rk1;
        boolean u;
        String concat;
        JSONObject jSONObject;
        if (cs instanceof C1648Pv2) {
            c1648Pv2 = (C1648Pv2) cs;
            int i2 = c1648Pv2.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c1648Pv2.W = i2 - Integer.MIN_VALUE;
                Object obj = c1648Pv2.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c1648Pv2.W;
                if (i != 0) {
                    LX2.c(obj);
                    Uri uri = (Uri) c1476Oe2.P;
                    if (uri == null) {
                        File file = (File) c1476Oe2.Q;
                        uri = file != null ? Uri.fromFile(file) : null;
                    }
                    String str = (String) c1476Oe2.O;
                    if (uri == null) {
                        return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", str, "' khul nahi paayi."), false);
                    }
                    o = C8356wZ2.o((Context) this.c, uri, 1280);
                    if (o == null) {
                        return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", str, "' ek photo hai par khul nahi paayi — format support nahi, ya file adhuri hai."), false);
                    }
                    try {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        o.compress(Bitmap.CompressFormat.JPEG, 85, byteArrayOutputStream);
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        try {
                            WW0 ww0 = (WW0) this.d;
                            c1648Pv2.Q = this;
                            c1648Pv2.R = c1476Oe2;
                            c1648Pv2.S = o;
                            c1648Pv2.T = byteArray;
                            c1648Pv2.W = 1;
                            Object d = ww0.d(o, c1648Pv2);
                            if (d == enumC7579tT) {
                                return enumC7579tT;
                            }
                            bitmap = o;
                            obj = d;
                            wb = this;
                            c1476Oe22 = c1476Oe2;
                            bArr = byteArray;
                        } catch (Throwable th2) {
                            bitmap = o;
                            th = th2;
                            wb = this;
                            c1476Oe22 = c1476Oe2;
                            bArr = byteArray;
                            rk1 = new RK1(th);
                            if (rk1 instanceof RK1) {
                            }
                            String str2 = (String) rk1;
                            u = ((WW0) wb.d).u(String.format("[FILE] Ye '%s' hai — look_at_file se kholi gayi photo, abhi tumhe dikh rahi hai. Ise dekh kar user ke sawaal ka jawab do.", Arrays.copyOf(new Object[]{(String) c1476Oe22.O}, 1)), bArr);
                            String str3 = bitmap.getWidth() + "x" + bitmap.getHeight();
                            if (str2 != null) {
                            }
                            if (concat == null) {
                            }
                            String str4 = (String) c1476Oe22.O;
                            if (!u) {
                            }
                            bitmap.recycle();
                            return jSONObject;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        o.recycle();
                        throw th;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    bArr = c1648Pv2.T;
                    bitmap = c1648Pv2.S;
                    c1476Oe22 = c1648Pv2.R;
                    wb = c1648Pv2.Q;
                    try {
                        LX2.c(obj);
                    } catch (Throwable th4) {
                        th = th4;
                        try {
                            rk1 = new RK1(th);
                            if (rk1 instanceof RK1) {
                            }
                            String str22 = (String) rk1;
                            u = ((WW0) wb.d).u(String.format("[FILE] Ye '%s' hai — look_at_file se kholi gayi photo, abhi tumhe dikh rahi hai. Ise dekh kar user ke sawaal ka jawab do.", Arrays.copyOf(new Object[]{(String) c1476Oe22.O}, 1)), bArr);
                            String str32 = bitmap.getWidth() + "x" + bitmap.getHeight();
                            if (str22 != null) {
                            }
                            if (concat == null) {
                            }
                            String str42 = (String) c1476Oe22.O;
                            if (!u) {
                            }
                            bitmap.recycle();
                            return jSONObject;
                        } catch (Throwable th5) {
                            th = th5;
                            o = bitmap;
                            o.recycle();
                            throw th;
                        }
                    }
                }
                rk1 = (String) obj;
                if (rk1 instanceof RK1) {
                    rk1 = null;
                }
                String str222 = (String) rk1;
                u = ((WW0) wb.d).u(String.format("[FILE] Ye '%s' hai — look_at_file se kholi gayi photo, abhi tumhe dikh rahi hai. Ise dekh kar user ke sawaal ka jawab do.", Arrays.copyOf(new Object[]{(String) c1476Oe22.O}, 1)), bArr);
                String str322 = bitmap.getWidth() + "x" + bitmap.getHeight();
                concat = str222 != null ? " ".concat(str222) : null;
                if (concat == null) {
                    concat = "";
                }
                String str422 = (String) c1476Oe22.O;
                if (!u) {
                    jSONObject = new JSONObject();
                    jSONObject.put("success", true);
                    jSONObject.put("message", "Photo '" + str422 + "' (" + str322 + ") khol di — wo is result ke saath tumhe DIKH rahi hai. Use dekh kar user ko batao." + concat);
                } else if (str222 != null) {
                    jSONObject = new JSONObject();
                    jSONObject.put("success", true);
                    jSONObject.put("message", "Photo '" + str422 + "' (" + str322 + ") mil gayi, par tumhara abhi ka model tasveer DEKH nahi sakta — isliye sirf chehre pehchane gaye hain." + concat + " Photo me aur kya hai, ye andaza mat lagao; user ko seedha batao ki dekhne ke liye image wala model chahiye.");
                } else {
                    jSONObject = new JSONObject();
                    jSONObject.put("success", false);
                    jSONObject.put("message", "Photo '" + str422 + "' (" + str322 + ") mil gayi, par tumhara abhi ka model tasveer DEKH nahi sakta. Usme kya hai ye andaza mat lagao; user ko seedha batao ki dekhne ke liye image wala model chahiye (Settings → Voice engine).");
                }
                bitmap.recycle();
                return jSONObject;
            }
        }
        c1648Pv2 = new C1648Pv2(this, cs);
        Object obj2 = c1648Pv2.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c1648Pv2.W;
        if (i != 0) {
        }
        rk1 = (String) obj2;
        if (rk1 instanceof RK1) {
        }
        String str2222 = (String) rk1;
        u = ((WW0) wb.d).u(String.format("[FILE] Ye '%s' hai — look_at_file se kholi gayi photo, abhi tumhe dikh rahi hai. Ise dekh kar user ke sawaal ka jawab do.", Arrays.copyOf(new Object[]{(String) c1476Oe22.O}, 1)), bArr);
        String str3222 = bitmap.getWidth() + "x" + bitmap.getHeight();
        if (str2222 != null) {
        }
        if (concat == null) {
        }
        String str4222 = (String) c1476Oe22.O;
        if (!u) {
        }
        bitmap.recycle();
        return jSONObject;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object q(CS cs) {
        C6757qA2 c6757qA2;
        int i;
        List<C8660xn0> list;
        Iterator it;
        Double d;
        List list2;
        List list3;
        String sb;
        ArrayList arrayList;
        if (cs instanceof C6757qA2) {
            c6757qA2 = (C6757qA2) cs;
            int i2 = c6757qA2.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c6757qA2.T = i2 - Integer.MIN_VALUE;
                Object obj = c6757qA2.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c6757qA2.T;
                String str = "message";
                String str2 = "success";
                if (i != 0) {
                    LX2.c(obj);
                    IQ0 iq0 = (IQ0) this.d;
                    iq0.e();
                    List list4 = (List) iq0.e.getValue();
                    if (list4.isEmpty()) {
                        return AbstractC8195vw.s("success", "message", "Koi holding record nahi hai. Bolo — 'Reliance 10 share 1400 pe liye the', main note kar lungi.", true);
                    }
                    ArrayList arrayList2 = new ArrayList(UK.t(list4, 10));
                    Iterator it2 = list4.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(((C8660xn0) it2.next()).a);
                    }
                    c6757qA2.Q = list4;
                    c6757qA2.T = 1;
                    Object b = ((QP0) this.e).b(arrayList2, c6757qA2);
                    if (b == enumC7579tT) {
                        return enumC7579tT;
                    }
                    list = list4;
                    obj = b;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    list = c6757qA2.Q;
                    LX2.c(obj);
                }
                Map map = (Map) obj;
                ArrayList arrayList3 = new ArrayList(UK.t(list, 10));
                for (C8660xn0 c8660xn0 : list) {
                    String str3 = c8660xn0.a;
                    U42 u42 = (U42) map.get(str3);
                    arrayList3.add(new C3506dB1(str3, c8660xn0.c, c8660xn0.d, u42 != null ? new Double(u42.d) : null));
                }
                C3756eB1 p = C6035nH2.p(arrayList3);
                ArrayList arrayList4 = new ArrayList(UK.t(list, 10));
                it = list.iterator();
                while (it.hasNext()) {
                    C8660xn0 c8660xn02 = (C8660xn0) it.next();
                    double d2 = c8660xn02.c;
                    double d3 = c8660xn02.d;
                    double d4 = d2 * d3;
                    String str4 = c8660xn02.a;
                    Map map2 = map;
                    U42 u422 = (U42) map.get(str4);
                    Iterator it3 = it;
                    String str5 = str;
                    String str6 = str2;
                    double d5 = c8660xn02.c;
                    if (u422 == null) {
                        String str7 = "?";
                        String format = (Double.isNaN(d5) || Double.isInfinite(d5)) ? "?" : String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d5)}, 1));
                        if (!Double.isNaN(d3) && !Double.isInfinite(d3)) {
                            str7 = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d3)}, 1));
                        }
                        StringBuilder h = AbstractC8232w42.h(str4, ": ", format, " @ ", str7);
                        h.append(" — live price nahi mila, isliye total me nahi joda");
                        sb = h.toString();
                        list3 = list;
                        arrayList = arrayList4;
                    } else {
                        double d6 = u422.d;
                        ArrayList arrayList5 = arrayList4;
                        list3 = list;
                        double d7 = d5 * d6;
                        double d8 = d7 - d4;
                        Double b2 = AbstractC7098rX2.b(d4, d7);
                        StringBuilder i3 = AbstractC1815Rl1.i(str4, ": ");
                        i3.append(AbstractC7098rX2.d(d5));
                        i3.append(" @ avg ");
                        i3.append(AbstractC7098rX2.d(d3));
                        i3.append(" → LTP ");
                        i3.append(AbstractC7098rX2.d(d6));
                        i3.append(", P&L ");
                        i3.append(d8 >= 0.0d ? "+" : "");
                        i3.append(AbstractC7098rX2.d(d8));
                        if (b2 != null) {
                            double doubleValue = b2.doubleValue();
                            String str8 = doubleValue >= 0.0d ? "+" : "";
                            i3.append(" (" + str8 + AbstractC7098rX2.d(doubleValue) + "%)");
                        }
                        sb = i3.toString();
                        arrayList = arrayList5;
                    }
                    arrayList.add(sb);
                    arrayList4 = arrayList;
                    it = it3;
                    str = str5;
                    str2 = str6;
                    list = list3;
                    map = map2;
                }
                String str9 = str;
                String str10 = str2;
                double d9 = p.b;
                double d10 = p.a;
                double d11 = d9 - d10;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(AbstractC6454oy.e(list.size(), p.d.size(), "Portfolio (", " positions, ", " ka live price aaya):\n"));
                sb2.append(SK.R(arrayList4, "\n", null, null, null, 62));
                sb2.append("\nJinke price aaye unka: invested ");
                sb2.append(AbstractC7098rX2.d(d10));
                sb2.append(", ab value ");
                sb2.append(AbstractC7098rX2.d(d9));
                sb2.append(", P&L ");
                sb2.append(d11 < 0.0d ? "+" : "");
                sb2.append(AbstractC7098rX2.d(d11));
                d = p.c;
                if (d != null) {
                    double doubleValue2 = d.doubleValue();
                    String str11 = doubleValue2 >= 0.0d ? "+" : "";
                    sb2.append(" (" + str11 + AbstractC7098rX2.d(doubleValue2) + "%)");
                }
                list2 = p.e;
                if (!list2.isEmpty()) {
                    sb2.append(AbstractC8195vw.i("\n", list2.size(), " positions ka price nahi mila (", SK.R(SK.l0(list2, 6), ", ", null, null, null, 62), ") - "));
                    sb2.append("unka invested ");
                    sb2.append(AbstractC7098rX2.d(p.f));
                    sb2.append(" hai, par value aur P&L me unhe joda hi nahi - wo 'flat' nahi hain, unka bhav pata nahi chala.");
                }
                sb2.append("\n(Sirf information — investment advice nahi; market me risk hota hai.)");
                return AbstractC8195vw.s(str10, str9, sb2.toString(), true);
            }
        }
        c6757qA2 = new C6757qA2(this, cs);
        Object obj2 = c6757qA2.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c6757qA2.T;
        String str12 = "message";
        String str22 = "success";
        if (i != 0) {
        }
        Map map3 = (Map) obj2;
        ArrayList arrayList32 = new ArrayList(UK.t(list, 10));
        while (r4.hasNext()) {
        }
        C3756eB1 p2 = C6035nH2.p(arrayList32);
        ArrayList arrayList42 = new ArrayList(UK.t(list, 10));
        it = list.iterator();
        while (it.hasNext()) {
        }
        String str92 = str12;
        String str102 = str22;
        double d92 = p2.b;
        double d102 = p2.a;
        double d112 = d92 - d102;
        StringBuilder sb22 = new StringBuilder();
        sb22.append(AbstractC6454oy.e(list.size(), p2.d.size(), "Portfolio (", " positions, ", " ka live price aaya):\n"));
        sb22.append(SK.R(arrayList42, "\n", null, null, null, 62));
        sb22.append("\nJinke price aaye unka: invested ");
        sb22.append(AbstractC7098rX2.d(d102));
        sb22.append(", ab value ");
        sb22.append(AbstractC7098rX2.d(d92));
        sb22.append(", P&L ");
        sb22.append(d112 < 0.0d ? "+" : "");
        sb22.append(AbstractC7098rX2.d(d112));
        d = p2.c;
        if (d != null) {
        }
        list2 = p2.e;
        if (!list2.isEmpty()) {
        }
        sb22.append("\n(Sirf information — investment advice nahi; market me risk hota hai.)");
        return AbstractC8195vw.s(str102, str92, sb22.toString(), true);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object r(String str, CS cs) {
        C7006rA2 c7006rA2;
        int i;
        WB wb;
        if (cs instanceof C7006rA2) {
            c7006rA2 = (C7006rA2) cs;
            int i2 = c7006rA2.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c7006rA2.U = i2 - Integer.MIN_VALUE;
                Object obj = c7006rA2.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c7006rA2.U;
                if (i != 0) {
                    LX2.c(obj);
                    if (AbstractC2396Xa2.p(str)) {
                        return AbstractC8195vw.s("success", "message", "Kis holding ko hatana hai?", false);
                    }
                    String obj2 = AbstractC1564Pa2.s0(str).toString();
                    Locale locale = Locale.ROOT;
                    if (((IQ0) this.d).k(obj2.toUpperCase(locale))) {
                        return AbstractC8195vw.s("success", "message", AbstractC1564Pa2.s0(str).toString().toUpperCase(locale).concat(" ki holding hata di."), true);
                    }
                    c7006rA2.Q = this;
                    c7006rA2.R = str;
                    c7006rA2.U = 1;
                    obj = ((QP0) this.e).h(str, c7006rA2);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    wb = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = c7006rA2.R;
                    wb = c7006rA2.Q;
                    LX2.c(obj);
                }
                String str2 = (String) obj;
                return (str2 == null && ((IQ0) wb.d).k(str2)) ? AbstractC8195vw.s("success", "message", str2.concat(" ki holding hata di."), true) : AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", str, "' ki koi holding record nahi thi."), false);
            }
        }
        c7006rA2 = new C7006rA2(this, cs);
        Object obj3 = c7006rA2.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c7006rA2.U;
        if (i != 0) {
        }
        String str22 = (String) obj3;
        if (str22 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object s(String str, CS cs) {
        C7256sA2 c7256sA2;
        int i;
        WB wb;
        if (cs instanceof C7256sA2) {
            c7256sA2 = (C7256sA2) cs;
            int i2 = c7256sA2.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c7256sA2.U = i2 - Integer.MIN_VALUE;
                Object obj = c7256sA2.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c7256sA2.U;
                if (i != 0) {
                    LX2.c(obj);
                    if (AbstractC2396Xa2.p(str)) {
                        return AbstractC8195vw.s("success", "message", "Kis symbol ko hatana hai?", false);
                    }
                    String upperCase = AbstractC1564Pa2.s0(str).toString().toUpperCase(Locale.ROOT);
                    if (((IQ0) this.d).l(upperCase)) {
                        return AbstractC8195vw.s("success", "message", upperCase.concat(" watchlist se hata diya."), true);
                    }
                    c7256sA2.Q = this;
                    c7256sA2.R = str;
                    c7256sA2.U = 1;
                    obj = ((QP0) this.e).h(str, c7256sA2);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    wb = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = c7256sA2.R;
                    wb = c7256sA2.Q;
                    LX2.c(obj);
                }
                String str2 = (String) obj;
                return (str2 == null && ((IQ0) wb.d).l(str2)) ? AbstractC8195vw.s("success", "message", str2.concat(" watchlist se hata diya."), true) : AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", str, "' watchlist me nahi mila."), false);
            }
        }
        c7256sA2 = new C7256sA2(this, cs);
        Object obj2 = c7256sA2.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c7256sA2.U;
        if (i != 0) {
        }
        String str22 = (String) obj2;
        if (str22 == null) {
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:13:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0116 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object t(String str, CS cs) {
        C1201Ln2 c1201Ln2;
        int i;
        Long l;
        int i2;
        C0573Fm2 c0573Fm2;
        String str2;
        int i3;
        C0573Fm2 c0573Fm22;
        if (cs instanceof C1201Ln2) {
            c1201Ln2 = (C1201Ln2) cs;
            int i4 = c1201Ln2.U;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c1201Ln2.U = i4 - Integer.MIN_VALUE;
                C1201Ln2 c1201Ln22 = c1201Ln2;
                Object obj = c1201Ln22.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c1201Ln22.U;
                if (i == 0) {
                    if (i == 1) {
                        i2 = c1201Ln22.R;
                        c0573Fm2 = c1201Ln22.Q;
                        LX2.c(obj);
                        return C0573Fm2.c(c0573Fm2, i2 != 0, (String) obj);
                    }
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i3 = c1201Ln22.R;
                    c0573Fm22 = c1201Ln22.Q;
                    LX2.c(obj);
                    return C0573Fm2.c(c0573Fm22, i3 != 0, (String) obj);
                }
                LX2.c(obj);
                C0993Jn2 j = C0993Jn2.c.j((Context) this.e);
                C0161Bn2 c0161Bn2 = C0161Bn2.a;
                String obj2 = AbstractC1564Pa2.s0(str).toString();
                Locale locale = Locale.ROOT;
                String lowerCase = obj2.toLowerCase(locale);
                switch (lowerCase.hashCode()) {
                    case 96673:
                        if (lowerCase.equals("all")) {
                            l = Long.MAX_VALUE;
                            break;
                        }
                        l = null;
                        break;
                    case 3645428:
                        if (lowerCase.equals("week")) {
                            l = 604800000L;
                            break;
                        }
                        l = null;
                        break;
                    case 104080000:
                        if (lowerCase.equals("month")) {
                            l = 2592000000L;
                            break;
                        }
                        l = null;
                        break;
                    case 110534465:
                        if (lowerCase.equals("today")) {
                            l = 86400000L;
                            break;
                        }
                        l = null;
                        break;
                    default:
                        l = null;
                        break;
                }
                C0573Fm2 c0573Fm23 = C0573Fm2.a;
                if (l == null) {
                    c1201Ln22.Q = c0573Fm23;
                    c1201Ln22.R = 1;
                    c1201Ln22.U = 1;
                    obj = KX2.h(AbstractC7349sY.b, new C1304Mn2(j, null), c1201Ln22);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    i2 = 1;
                    c0573Fm2 = c0573Fm23;
                    return C0573Fm2.c(c0573Fm2, i2 != 0, (String) obj);
                }
                long longValue = l.longValue();
                String lowerCase2 = AbstractC1564Pa2.s0(str).toString().toLowerCase(locale);
                int hashCode = lowerCase2.hashCode();
                if (hashCode == 3645428) {
                    if (lowerCase2.equals("week")) {
                        str2 = "Pichhle 7 din me";
                        String str3 = str2;
                        c1201Ln22.Q = c0573Fm23;
                        c1201Ln22.R = 1;
                        c1201Ln22.U = 2;
                        obj = KX2.h(AbstractC7349sY.b, new C1408Nn2(longValue, j, this, str3, null), c1201Ln22);
                        if (obj != enumC7579tT) {
                        }
                    }
                    str2 = "Ab tak";
                    String str32 = str2;
                    c1201Ln22.Q = c0573Fm23;
                    c1201Ln22.R = 1;
                    c1201Ln22.U = 2;
                    obj = KX2.h(AbstractC7349sY.b, new C1408Nn2(longValue, j, this, str32, null), c1201Ln22);
                    if (obj != enumC7579tT) {
                    }
                } else if (hashCode != 104080000) {
                    if (hashCode == 110534465 && lowerCase2.equals("today")) {
                        str2 = "Aaj";
                        String str322 = str2;
                        c1201Ln22.Q = c0573Fm23;
                        c1201Ln22.R = 1;
                        c1201Ln22.U = 2;
                        obj = KX2.h(AbstractC7349sY.b, new C1408Nn2(longValue, j, this, str322, null), c1201Ln22);
                        if (obj != enumC7579tT) {
                            return enumC7579tT;
                        }
                        i3 = 1;
                        c0573Fm22 = c0573Fm23;
                    }
                    str2 = "Ab tak";
                    String str3222 = str2;
                    c1201Ln22.Q = c0573Fm23;
                    c1201Ln22.R = 1;
                    c1201Ln22.U = 2;
                    obj = KX2.h(AbstractC7349sY.b, new C1408Nn2(longValue, j, this, str3222, null), c1201Ln22);
                    if (obj != enumC7579tT) {
                    }
                } else {
                    if (lowerCase2.equals("month")) {
                        str2 = "Pichhle 30 din me";
                        String str32222 = str2;
                        c1201Ln22.Q = c0573Fm23;
                        c1201Ln22.R = 1;
                        c1201Ln22.U = 2;
                        obj = KX2.h(AbstractC7349sY.b, new C1408Nn2(longValue, j, this, str32222, null), c1201Ln22);
                        if (obj != enumC7579tT) {
                        }
                    }
                    str2 = "Ab tak";
                    String str322222 = str2;
                    c1201Ln22.Q = c0573Fm23;
                    c1201Ln22.R = 1;
                    c1201Ln22.U = 2;
                    obj = KX2.h(AbstractC7349sY.b, new C1408Nn2(longValue, j, this, str322222, null), c1201Ln22);
                    if (obj != enumC7579tT) {
                    }
                }
                return C0573Fm2.c(c0573Fm22, i3 != 0, (String) obj);
            }
        }
        c1201Ln2 = new C1201Ln2(this, cs);
        C1201Ln2 c1201Ln222 = c1201Ln2;
        Object obj3 = c1201Ln222.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c1201Ln222.U;
        if (i == 0) {
        }
    }

    public String u(String str) {
        Object obj;
        String str2;
        JSONObject optJSONObject;
        JSONObject optJSONObject2;
        String optString;
        JSONObject optJSONObject3;
        String optString2;
        String obj2 = AbstractC1564Pa2.s0(str).toString();
        if (AbstractC2396Xa2.p(obj2)) {
            return null;
        }
        if (AbstractC2396Xa2.u(obj2, "UC", false) && obj2.length() == 24) {
            return obj2;
        }
        C3577dT0 a = YV2.a(Pattern.compile("youtube\\.com/channel/(UC[\\w-]+)").matcher(obj2), 0, obj2);
        if (a != null) {
            return (String) ((C3076bT0) a.a()).get(1);
        }
        C3577dT0 a2 = YV2.a(Pattern.compile("youtube\\.com/@([\\w.-]+)").matcher(obj2), 0, obj2);
        if (a2 != null) {
            obj = "@" + ((C3076bT0) a2.a()).get(1);
        } else {
            obj = obj2;
        }
        C3577dT0 a3 = YV2.a(Pattern.compile("youtube\\.com/(?:c|user)/([\\w.-]+)").matcher(obj2), 0, obj2);
        if (a3 != null) {
            obj = ((C3076bT0) a3.a()).get(1);
        }
        String str3 = (String) obj;
        if (AbstractC2396Xa2.u(str3, "@", false)) {
            str2 = str3;
        } else {
            str2 = "@" + obj;
        }
        JSONArray optJSONArray = l("channels", "part=id&forHandle=".concat(URLEncoder.encode(str2, "UTF-8"))).optJSONArray("items");
        if (optJSONArray != null && (optJSONObject3 = optJSONArray.optJSONObject(0)) != null && (optString2 = optJSONObject3.optString("id")) != null) {
            if (!(!AbstractC2396Xa2.p(optString2))) {
                optString2 = null;
            }
            if (optString2 != null) {
                return optString2;
            }
        }
        JSONArray optJSONArray2 = l("search", "part=snippet&type=channel&maxResults=1&q=".concat(URLEncoder.encode(str3, "UTF-8"))).optJSONArray("items");
        if (optJSONArray2 == null || (optJSONObject = optJSONArray2.optJSONObject(0)) == null || (optJSONObject2 = optJSONObject.optJSONObject("id")) == null || (optString = optJSONObject2.optString("channelId")) == null || !(!AbstractC2396Xa2.p(optString))) {
            return null;
        }
        return optString;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object v(JSONObject jSONObject, CS cs) {
        W20 w20;
        Object obj;
        int i;
        String k;
        List a;
        String str;
        String str2;
        String j;
        String str3;
        String str4;
        List list;
        L20 l20;
        String str5;
        String str6;
        String str7;
        List list2;
        List list3;
        AbstractC4478h32 abstractC4478h32;
        if (cs instanceof W20) {
            w20 = (W20) cs;
            int i2 = w20.Z;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                w20.Z = i2 - Integer.MIN_VALUE;
                obj = w20.X;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = w20.Z;
                if (i != 0) {
                    String h = AT0.h(obj, jSONObject, "to");
                    k = AbstractC8195vw.k("subject", jSONObject);
                    String optString = jSONObject.optString("body");
                    if (h.length() == 0) {
                        return AbstractC8195vw.s("success", "message", "Kisko email bhejni hai — address ya naam batao (naam ho to `find_email_address` chalao).", false);
                    }
                    if (AbstractC2396Xa2.p(optString)) {
                        return AbstractC8195vw.s("success", "message", "Email ka body khaali hai — kya likhna hai?", false);
                    }
                    DateTimeFormatter dateTimeFormatter = V91.a;
                    List a2 = V91.a(h);
                    if (a2.isEmpty()) {
                        return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", h, "' theek email address nahi lag raha. Naam diya hai to `find_email_address` se address nikal lo, warna user se poochho."), false);
                    }
                    a = V91.a(jSONObject.optString("cc"));
                    str = "";
                    L20 a3 = ((N20) this.d).a();
                    String y = y(optString, a3);
                    if (!a3.b()) {
                        Intent intent = new Intent("android.intent.action.SENDTO", Uri.parse("mailto:".concat(SK.R(a2, ",", null, null, null, 62))));
                        intent.putExtra("android.intent.extra.EMAIL", (String[]) a2.toArray(new String[0]));
                        if (!a.isEmpty()) {
                            intent.putExtra("android.intent.extra.CC", (String[]) a.toArray(new String[0]));
                        }
                        intent.putExtra("android.intent.extra.SUBJECT", k);
                        intent.putExtra("android.intent.extra.TEXT", y);
                        intent.addFlags(268435456);
                        try {
                            ((Context) this.c).startActivity(intent);
                            String str8 = "MAIL_APP_OPENED — maine email KHUD NAHI bheji. Mail app khol diya hai poora bhara hua (" + SK.R(a2, ", ", null, null, null, 62) + ", subject: \"" + k + "\") — user ko saaf bolo ki bas send dabana hai. Agar wo chahte hain ki main khud bheju, to Settings → Email me apna address aur app password add karna padega (ek baar ka kaam).";
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("success", true);
                            jSONObject2.put("message", str8);
                            return jSONObject2;
                        } catch (Exception unused) {
                            return AbstractC8195vw.s("success", "message", "Is phone me koi email app nahi mila, aur Settings → Email me account bhi nahi juda — isliye email nahi bhej payi.", false);
                        }
                    }
                    str2 = " ko";
                    boolean optBoolean = jSONObject.optBoolean("confirmed", false);
                    j = AbstractC3830eU.j(k, "\n", y);
                    if (a.isEmpty()) {
                        str3 = ", subject: \"";
                    } else {
                        str3 = ", subject: \"";
                        h = AbstractC3830eU.j(h, " cc:", SK.R(a, ",", null, null, null, 62));
                    }
                    if (!optBoolean || !JT1.b(h, j)) {
                        JT1 jt1 = JT1.a;
                        boolean a4 = JT1.a(h, j);
                        JT1.e(jt1, h, j);
                        String R = SK.R(a2, ", ", null, null, null, 62);
                        String g = a.isEmpty() ^ true ? AbstractC1815Rl1.g(" (cc: ", SK.R(a, ", ", null, null, null, 62), ")") : str;
                        if (AbstractC2396Xa2.p(k)) {
                            k = "(koi subject nahi)";
                        }
                        String str9 = a.isEmpty() ^ true ? " (cc bhi batao)" : str;
                        String str10 = a4 ? " (User ne abhi haan nahi boli — unka jawab aane tak ruko, khud confirmed=true mat bhejo.)" : optBoolean ? " (Pehli hi call me confirmed=true tha, isliye rok diya.)" : str;
                        StringBuilder o = AbstractC8195vw.o("CONFIRM_REQUIRED — email abhi bheji NAHI hai. ", R, str2, g, " ye jayega:\nSubject: ");
                        o.append((Object) k);
                        o.append("\n\n");
                        o.append(y);
                        o.append("\n\nUser ko subject aur matlab batao");
                        JSONObject s = AbstractC8195vw.s("success", "message", AbstractC5894mj.k(str9, " aur poochho \"bhej dun?\". Saaf 'haan' ke baad `send_email` dobara — same subject aur body, confirmed=true.", str10, o), true);
                        if (!AbstractC2396Xa2.p("needs_input")) {
                            s.put("_reason", "needs_input");
                        }
                        return s;
                    }
                    ConcurrentHashMap concurrentHashMap = NT1.a;
                    w20.Q = k;
                    w20.R = a2;
                    w20.S = a;
                    w20.T = a3;
                    w20.U = y;
                    w20.V = j;
                    w20.W = h;
                    w20.Z = 1;
                    Boolean e = NT1.e(w20);
                    if (e == enumC7579tT) {
                        return enumC7579tT;
                    }
                    str4 = y;
                    list = a2;
                    l20 = a3;
                    String str11 = h;
                    obj = e;
                    str5 = str11;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        str5 = w20.U;
                        str6 = (String) w20.T;
                        List list4 = w20.S;
                        List list5 = w20.R;
                        str7 = w20.Q;
                        LX2.c(obj);
                        list3 = list4;
                        str2 = " ko";
                        str3 = ", subject: \"";
                        list2 = list5;
                        str = "";
                        abstractC4478h32 = (AbstractC4478h32) obj;
                        if (abstractC4478h32 instanceof C4227g32) {
                            if (!(abstractC4478h32 instanceof C3976f32)) {
                                throw new RuntimeException();
                            }
                            JT1.e(JT1.a, str5, str6);
                            C3976f32 c3976f32 = (C3976f32) abstractC4478h32;
                            boolean z = c3976f32.b;
                            String str12 = c3976f32.a;
                            return AbstractC8195vw.s("success", "message", z ? AbstractC5894mj.s("Email nahi gayi: ", str12) : AbstractC1815Rl1.g("Email nahi gayi (", str12, "). Dobara try karun, ya mail app me khol dun taaki tum khud send kar do?"), false);
                        }
                        String R2 = SK.R(list2, ", ", null, null, null, 62);
                        String g2 = list3.isEmpty() ^ true ? AbstractC1815Rl1.g(" (cc: ", SK.R(list3, ", ", null, null, null, 62), ")") : str;
                        if (AbstractC2396Xa2.p(str7)) {
                            str7 = "—";
                        }
                        StringBuilder o2 = AbstractC8195vw.o("Email bhej di ✅ ", R2, str2, g2, str3);
                        o2.append((Object) str7);
                        o2.append("\".");
                        return AbstractC8195vw.s("success", "message", o2.toString(), true);
                    }
                    String str13 = w20.W;
                    String str14 = w20.V;
                    String str15 = w20.U;
                    l20 = (L20) w20.T;
                    a = w20.S;
                    List list6 = w20.R;
                    String str16 = w20.Q;
                    LX2.c(obj);
                    j = str14;
                    str2 = " ko";
                    str4 = str15;
                    str = "";
                    list = list6;
                    k = str16;
                    str3 = ", subject: \"";
                    str5 = str13;
                }
                if (((Boolean) obj).booleanValue()) {
                    return AbstractC8195vw.s("success", "message", "User ke kehne pe rok diya — email bheji NAHI gayi.", false);
                }
                C2258Vs0 c2258Vs0 = new C2258Vs0(l20, 19);
                w20.Q = k;
                w20.R = list;
                w20.S = a;
                w20.T = j;
                w20.U = str5;
                w20.V = null;
                w20.W = null;
                w20.Z = 2;
                obj = KX2.h(AbstractC7349sY.b, new C4729i32(list, c2258Vs0, a, k, str4, null), w20);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
                str6 = j;
                str7 = k;
                list2 = list;
                list3 = a;
                abstractC4478h32 = (AbstractC4478h32) obj;
                if (abstractC4478h32 instanceof C4227g32) {
                }
            }
        }
        w20 = new W20(this, cs);
        obj = w20.X;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = w20.Z;
        if (i != 0) {
        }
        if (((Boolean) obj).booleanValue()) {
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x00ea, code lost:
    
        if (r7.equals("under") == false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x013c, code lost:
    
        r7 = java.lang.Boolean.FALSE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x012e, code lost:
    
        r20 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x01b3, code lost:
    
        if (r4 == null) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00f3, code lost:
    
        if (r7.equals("cross") == false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x012c, code lost:
    
        r7 = java.lang.Boolean.TRUE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00fc, code lost:
    
        if (r7.equals("below") == false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0105, code lost:
    
        if (r7.equals("above") == false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x010e, code lost:
    
        if (r7.equals("upar") == false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0117, code lost:
    
        if (r7.equals("over") == false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0120, code lost:
    
        if (r7.equals("down") == false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0129, code lost:
    
        if (r7.equals("up") == false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0137, code lost:
    
        if (r7.equals("neeche") == false) goto L68;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object w(String str, double d, String str2, String str3, CS cs) {
        C7506tA2 c7506tA2;
        int i;
        String str4;
        WB wb;
        String str5;
        double d2;
        String str6;
        Object obj;
        String str7;
        String str8;
        String str9;
        String str10;
        WB wb2;
        String lowerCase;
        Boolean bool;
        C7013rC1 a;
        String str11;
        String str12;
        if (cs instanceof C7506tA2) {
            c7506tA2 = (C7506tA2) cs;
            int i2 = c7506tA2.X;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c7506tA2.X = i2 - Integer.MIN_VALUE;
                Object obj2 = c7506tA2.V;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c7506tA2.X;
                if (i != 0) {
                    LX2.c(obj2);
                    if (AbstractC2396Xa2.p(str)) {
                        return AbstractC8195vw.s("success", "message", "Kis stock pe alert lagana hai?", false);
                    }
                    if (Double.isNaN(d) || d <= 0.0d) {
                        return AbstractC8195vw.s("success", "message", "Kis price pe batana hai, wo bolo.", false);
                    }
                    c7506tA2.Q = this;
                    c7506tA2.R = str;
                    str4 = str2;
                    c7506tA2.S = str4;
                    c7506tA2.T = str3;
                    c7506tA2.U = d;
                    c7506tA2.X = 1;
                    Object h = ((QP0) this.e).h(str, c7506tA2);
                    if (h == enumC7579tT) {
                        return enumC7579tT;
                    }
                    wb = this;
                    str5 = str;
                    d2 = d;
                    str6 = str3;
                    obj = h;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        d2 = c7506tA2.U;
                        str9 = c7506tA2.T;
                        str8 = c7506tA2.S;
                        str10 = c7506tA2.R;
                        wb2 = c7506tA2.Q;
                        LX2.c(obj2);
                        U42 u42 = (U42) obj2;
                        lowerCase = AbstractC1564Pa2.s0(str10).toString().toLowerCase(Locale.ROOT);
                        switch (lowerCase.hashCode()) {
                            case -1049377710:
                                break;
                            case 3739:
                                break;
                            case 3089570:
                                break;
                            case 3423444:
                                break;
                            case 3596300:
                                break;
                            case 92611485:
                                break;
                            case 93621297:
                                break;
                            case 94935104:
                                break;
                            case 111428312:
                                break;
                            default:
                                bool = null;
                                break;
                        }
                        a = IQ0.a((IQ0) wb2.d, str9, (u42 != null || (str12 = u42.b) == null) ? str9 : str12, d2, bool, u42 == null ? new Double(u42.d) : null, AbstractC1564Pa2.s0(str8).toString(), 64);
                        if (a != null) {
                            return AbstractC8195vw.s("success", "message", "Alert set nahi hua — ya price galat hai, ya 30 alerts already armed hain.", false);
                        }
                        ((InterfaceC0439Ef0) wb2.c).a();
                        String str13 = "?";
                        if (u42 != null) {
                            double d3 = u42.d;
                            str11 = AbstractC1815Rl1.g(" Abhi ", (Double.isNaN(d3) || Double.isInfinite(d3)) ? "?" : String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d3)}, 1)), " pe hai.");
                        }
                        str11 = "";
                        String str14 = RP0.f(str9) ? "" : " Market band hai, isliye khulne ke baad se watch karungi.";
                        String str15 = a.d ? "≥" : "≤";
                        if (!Double.isNaN(d2) && !Double.isInfinite(d2)) {
                            str13 = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d2)}, 1));
                        }
                        return AbstractC8195vw.s("success", "message", AbstractC5894mj.n(AbstractC8195vw.o("Alert lag gaya: ", str9, " ", str15, " "), str13, ".", str11, str14), true);
                    }
                    d2 = c7506tA2.U;
                    str6 = c7506tA2.T;
                    String str16 = c7506tA2.S;
                    str5 = c7506tA2.R;
                    wb = c7506tA2.Q;
                    LX2.c(obj2);
                    obj = obj2;
                    str4 = str16;
                }
                str7 = (String) obj;
                if (str7 != null) {
                    return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", str5, "' ka symbol nahi mila."), false);
                }
                QP0 qp0 = (QP0) wb.e;
                c7506tA2.Q = wb;
                c7506tA2.R = str4;
                c7506tA2.S = str6;
                c7506tA2.T = str7;
                c7506tA2.U = d2;
                c7506tA2.X = 2;
                Object g = qp0.g(str7, c7506tA2);
                if (g == enumC7579tT) {
                    return enumC7579tT;
                }
                str8 = str6;
                str9 = str7;
                str10 = str4;
                obj2 = g;
                wb2 = wb;
                U42 u422 = (U42) obj2;
                lowerCase = AbstractC1564Pa2.s0(str10).toString().toLowerCase(Locale.ROOT);
                switch (lowerCase.hashCode()) {
                    case -1049377710:
                        break;
                    case 3739:
                        break;
                    case 3089570:
                        break;
                    case 3423444:
                        break;
                    case 3596300:
                        break;
                    case 92611485:
                        break;
                    case 93621297:
                        break;
                    case 94935104:
                        break;
                    case 111428312:
                        break;
                }
                a = IQ0.a((IQ0) wb2.d, str9, (u422 != null || (str12 = u422.b) == null) ? str9 : str12, d2, bool, u422 == null ? new Double(u422.d) : null, AbstractC1564Pa2.s0(str8).toString(), 64);
                if (a != null) {
                }
            }
        }
        c7506tA2 = new C7506tA2(this, cs);
        Object obj22 = c7506tA2.V;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c7506tA2.X;
        if (i != 0) {
        }
        str7 = (String) obj;
        if (str7 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0178 A[EDGE_INSN: B:41:0x0178->B:42:0x0178 BREAK  A[LOOP:0: B:11:0x009e->B:17:0x0170], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0198 A[LOOP:1: B:43:0x0192->B:45:0x0198, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01cd A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object x(CS cs) {
        C7756uA2 c7756uA2;
        int i;
        List list;
        WB wb;
        ArrayList arrayList;
        Iterator it;
        Iterator it2;
        Iterator it3;
        U42 u42;
        String d;
        C1727Qp1 c1727Qp1;
        if (cs instanceof C7756uA2) {
            c7756uA2 = (C7756uA2) cs;
            int i2 = c7756uA2.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c7756uA2.U = i2 - Integer.MIN_VALUE;
                Object obj = c7756uA2.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c7756uA2.U;
                if (i != 0) {
                    LX2.c(obj);
                    IQ0 iq0 = (IQ0) this.d;
                    iq0.e();
                    List list2 = (List) iq0.c.getValue();
                    if (list2.isEmpty()) {
                        return AbstractC8195vw.s("success", "message", "Watchlist khali hai. Koi stock add karne ko bolo — 'Reliance ko watchlist me daal do'.", true);
                    }
                    ArrayList arrayList2 = new ArrayList(UK.t(list2, 10));
                    Iterator it4 = list2.iterator();
                    while (it4.hasNext()) {
                        arrayList2.add(((C4757iA2) it4.next()).a);
                    }
                    c7756uA2.Q = this;
                    c7756uA2.R = list2;
                    c7756uA2.U = 1;
                    Object b = ((QP0) this.e).b(arrayList2, c7756uA2);
                    if (b == enumC7579tT) {
                        return enumC7579tT;
                    }
                    list = list2;
                    obj = b;
                    wb = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    list = c7756uA2.R;
                    wb = c7756uA2.Q;
                    LX2.c(obj);
                }
                Map map = (Map) obj;
                arrayList = new ArrayList(UK.t(list, 10));
                it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        break;
                    }
                    C4757iA2 c4757iA2 = (C4757iA2) it.next();
                    U42 u422 = (U42) map.get(c4757iA2.a);
                    String str = c4757iA2.a;
                    if (u422 == null) {
                        c1727Qp1 = new C1727Qp1(AbstractC5894mj.j(str, ": price nahi mila"), new Double(0.0d));
                    } else {
                        Double a = u422.a();
                        double doubleValue = a != null ? a.doubleValue() : 0.0d;
                        StringBuilder i3 = AbstractC1815Rl1.i(str, " (");
                        i3.append(u422.b);
                        i3.append("): ");
                        double d2 = u422.d;
                        String str2 = "?";
                        i3.append((Double.isNaN(d2) || Double.isInfinite(d2)) ? "?" : String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d2)}, 1)));
                        i3.append(" ");
                        i3.append(doubleValue >= 0.0d ? "+" : "");
                        if (!Double.isNaN(doubleValue) && !Double.isInfinite(doubleValue)) {
                            str2 = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(doubleValue)}, 1));
                        }
                        i3.append(str2);
                        i3.append('%');
                        String str3 = c4757iA2.d;
                        if (!AbstractC2396Xa2.p(str3)) {
                            i3.append(" — ");
                            i3.append(str3);
                        }
                        c1727Qp1 = new C1727Qp1(i3.toString(), new Double(Math.abs(doubleValue)));
                    }
                    arrayList.add(c1727Qp1);
                }
                List k0 = SK.k0(arrayList, new Z52(20));
                ArrayList arrayList3 = new ArrayList(UK.t(k0, 10));
                it2 = k0.iterator();
                while (it2.hasNext()) {
                    arrayList3.add((String) ((C1727Qp1) it2.next()).N);
                }
                int size = ((IQ0) wb.d).d().size();
                it3 = list.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        u42 = null;
                        break;
                    }
                    u42 = (U42) map.get(((C4757iA2) it3.next()).a);
                    if (u42 != null) {
                        break;
                    }
                }
                int size2 = list.size();
                if (u42 != null) {
                    ZoneId zoneId = RP0.a;
                    String str4 = ((C4757iA2) SK.K(list)).a;
                    long currentTimeMillis = System.currentTimeMillis();
                    int e = RP0.e(str4);
                    if (e == 3) {
                        d = "crypto — trades 24/7";
                    } else {
                        d = AbstractC2628Zg2.e(e).concat(RP0.c(currentTimeMillis, str4) ? " open" : " closed");
                    }
                } else {
                    ZoneId zoneId2 = RP0.a;
                    d = RP0.d(u42.a, u42.i);
                }
                return AbstractC8195vw.s("success", "message", AbstractC5894mj.k(SK.R(arrayList3, "\n", null, null, null, 62), size > 0 ? AbstractC5894mj.i("\n", size, " price alert armed hain.") : "", "\n(Sirf information — investment advice nahi; market me risk hota hai.)", AbstractC8195vw.l("Watchlist (", size2, ") — ", d, ":\n")), true);
            }
        }
        c7756uA2 = new C7756uA2(this, cs);
        Object obj2 = c7756uA2.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c7756uA2.U;
        if (i != 0) {
        }
        Map map2 = (Map) obj2;
        arrayList = new ArrayList(UK.t(list, 10));
        it = list.iterator();
        while (true) {
            if (it.hasNext()) {
            }
            arrayList.add(c1727Qp1);
        }
        List k02 = SK.k0(arrayList, new Z52(20));
        ArrayList arrayList32 = new ArrayList(UK.t(k02, 10));
        it2 = k02.iterator();
        while (it2.hasNext()) {
        }
        int size3 = ((IQ0) wb.d).d().size();
        it3 = list.iterator();
        while (true) {
            if (it3.hasNext()) {
            }
        }
        int size22 = list.size();
        if (u42 != null) {
        }
        return AbstractC8195vw.s("success", "message", AbstractC5894mj.k(SK.R(arrayList32, "\n", null, null, null, 62), size3 > 0 ? AbstractC5894mj.i("\n", size3, " price alert armed hain.") : "", "\n(Sirf information — investment advice nahi; market me risk hota hai.)", AbstractC8195vw.l("Watchlist (", size22, ") — ", d, ":\n")), true);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x016a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object z(JSONObject jSONObject, CS cs) {
        X20 x20;
        int i;
        String h;
        int i2;
        String c;
        String c2;
        Object B;
        WB wb;
        String str;
        L20 l20;
        MO mo;
        if (cs instanceof X20) {
            x20 = (X20) cs;
            int i3 = x20.W;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                x20.W = i3 - Integer.MIN_VALUE;
                Object obj = x20.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = x20.W;
                if (i != 0) {
                    h = AT0.h(obj, jSONObject, "to");
                    String k = AbstractC8195vw.k("about", jSONObject);
                    if (k.length() == 0) {
                        return AbstractC8195vw.s("success", "message", "Email kis baare me likhni hai — wo bata do.", false);
                    }
                    L20 a = ((N20) this.d).a();
                    String optString = jSONObject.optString("tone");
                    String optString2 = jSONObject.optString("length");
                    String a2 = a.a();
                    String optString3 = jSONObject.optString("language");
                    x20.Q = this;
                    x20.R = h;
                    x20.S = k;
                    x20.T = a;
                    x20.W = 1;
                    CP cp = (CP) this.e;
                    cp.getClass();
                    C6909qm2 c6909qm2 = C6909qm2.a;
                    String E = CP.E(optString);
                    if (E != null) {
                        C1727Qp1 c1727Qp1 = new C1727Qp1("tone", E);
                        String lowerCase = AbstractC1564Pa2.s0(optString2).toString().toLowerCase(Locale.ROOT);
                        if (lowerCase.equals("long")) {
                            i2 = 0;
                            c = C6909qm2.c("draftLengthLong", new C1727Qp1[0]);
                        } else {
                            i2 = 0;
                            c = lowerCase.equals("medium") ? C6909qm2.c("draftLengthMedium", new C1727Qp1[0]) : C6909qm2.c("draftLengthShort", new C1727Qp1[0]);
                        }
                        if (c != null) {
                            C1727Qp1 c1727Qp12 = new C1727Qp1("length", c);
                            if (!AbstractC2396Xa2.p(a2) || (a2 = C6909qm2.c("draftSenderUnknown", new C1727Qp1[i2])) != null) {
                                C1727Qp1 c1727Qp13 = new C1727Qp1("sender", a2);
                                String y = CP.y(optString3);
                                if (y != null) {
                                    C1727Qp1 c1727Qp14 = new C1727Qp1("language", y);
                                    String str2 = a.f;
                                    String c3 = AbstractC2396Xa2.p(str2) ? C6909qm2.c("draftSignOff", new C1727Qp1[0]) : C6909qm2.c("draftSignature", new C1727Qp1("signature", str2));
                                    if (c3 != null && (c2 = C6909qm2.c("draftEmailSystem", c1727Qp1, c1727Qp12, c1727Qp13, c1727Qp14, new C1727Qp1("signOff", c3))) != null) {
                                        B = cp.B("email", AbstractC1668Qa2.h(c2), "Recipient: " + ((Object) (AbstractC2396Xa2.p(h) ? "unknown" : h)) + "\nWhat the email must say: " + k, x20);
                                        if (B != enumC7579tT) {
                                            return enumC7579tT;
                                        }
                                        wb = this;
                                        str = k;
                                        l20 = a;
                                        obj = B;
                                    }
                                }
                            }
                        }
                    }
                    B = null;
                    if (B != enumC7579tT) {
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l20 = x20.T;
                    str = x20.S;
                    h = x20.R;
                    wb = x20.Q;
                    LX2.c(obj);
                }
                mo = (MO) obj;
                if (mo != null) {
                    return AbstractC8195vw.s("success", "message", "Helper model se draft nahi aaya (rate-limit ya koi key nahi). Koi baat nahi — tum khud email likh do aur `send_email` me subject + body bhej do.", false);
                }
                String str3 = mo.a;
                if (AbstractC2396Xa2.p(str3)) {
                    str3 = AbstractC1564Pa2.p0(60, str);
                }
                wb.getClass();
                String y2 = y(mo.b, l20);
                if (h.length() > 0) {
                    JT1.e(JT1.a, h, str3 + "\n" + y2);
                }
                if (h.length() == 0) {
                    h = "(address abhi nahi hai)";
                }
                return AbstractC8195vw.s("success", "message", AbstractC6454oy.g(AbstractC8195vw.o("DRAFT_READY (bheji NAHI hai) — ", h, " ke liye:\nSubject: ", str3, "\n\n"), y2, "\n\nUser ko subject aur matlab chhote me batao (poora mail shabd-ba-shabd mat padho). 'haan/bhej do' ke baad `send_email` call karo isi subject aur body ke saath, confirmed=true. Badlav chahiye to `write_email` dobara."), true);
            }
        }
        x20 = new X20(this, cs);
        Object obj2 = x20.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = x20.W;
        if (i != 0) {
        }
        mo = (MO) obj2;
        if (mo != null) {
        }
    }

    public WB(String str, String str2) {
        this.a = 5;
        this.c = str;
        this.d = str2;
        C0764Hi1 c0764Hi1 = new C0764Hi1();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c0764Hi1.b(15L, timeUnit);
        this.e = AbstractC8195vw.d(c0764Hi1, 20L, timeUnit, c0764Hi1);
        this.b = TK.m("youtube_channel_stats", "youtube_recent_videos", "youtube_video_stats");
    }

    public WB(Context context, LW0 lw0) {
        this.a = 4;
        this.c = lw0;
        this.d = IQ0.k.j(context);
        this.e = new Object();
        this.b = TK.m("add_to_watchlist", "remove_from_watchlist", "get_watchlist", "set_price_alert", "list_price_alerts", "cancel_price_alert", "add_holding", "remove_holding", "get_portfolio");
    }

    public WB(Context context, LW0 lw0, G21 g21) {
        this.a = 2;
        this.e = context;
        this.c = lw0;
        this.d = g21;
        this.b = TK.m("set_touch_guard", "get_touch_guard_status", "touch_guard_report");
    }

    public WB(Context context, WW0 ww0) {
        this.a = 3;
        this.c = context;
        this.d = ww0;
        this.e = new C4493h71(context);
        this.b = Collections.singletonList("look_at_file");
    }

    public WB(Context context, C9114zb2 c9114zb2) {
        this.a = 1;
        this.c = context;
        this.d = N20.b.u(context);
        this.e = new CP(c9114zb2, 24);
        this.b = TK.m("write_email", "send_email", "find_email_address", "email_status");
    }
}
