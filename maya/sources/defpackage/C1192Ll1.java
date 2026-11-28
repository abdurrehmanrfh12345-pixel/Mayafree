package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: Ll1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1192Ll1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public String R;
    public Object S;
    public Object T;
    public Object U;
    public JSONObject V;
    public long W;
    public int X;
    public int Y;
    public int Z;
    public final /* synthetic */ AbstractC1399Nl1 a0;
    public final /* synthetic */ Context b0;
    public final /* synthetic */ InterfaceC0439Ef0 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1192Ll1(AbstractC1399Nl1 abstractC1399Nl1, Context context, InterfaceC0439Ef0 interfaceC0439Ef0, CS cs) {
        super(2, cs);
        this.a0 = abstractC1399Nl1;
        this.b0 = context;
        this.c0 = interfaceC0439Ef0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1192Ll1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C1192Ll1(this.a0, this.b0, this.c0, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x02e7 A[Catch: CancellationException -> 0x0062, all -> 0x01f7, TryCatch #9 {CancellationException -> 0x0062, all -> 0x01f7, blocks: (B:16:0x02e7, B:18:0x02fd, B:22:0x0312, B:70:0x01de, B:75:0x017e, B:79:0x01fa, B:124:0x024f, B:125:0x0273, B:127:0x0277, B:129:0x0283, B:130:0x028c, B:132:0x0292, B:134:0x02a7, B:139:0x02ba, B:142:0x02be, B:143:0x02c4, B:145:0x02ca, B:147:0x02d7), top: B:2:0x001a }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0397 A[Catch: all -> 0x03d8, CancellationException -> 0x0471, TryCatch #10 {CancellationException -> 0x0471, all -> 0x03d8, blocks: (B:13:0x0375, B:14:0x037e, B:29:0x0397, B:30:0x03bc, B:32:0x03c0, B:34:0x03da, B:35:0x03e0, B:37:0x03e6, B:40:0x03f2, B:45:0x03fb), top: B:12:0x0375 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0477  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0447 A[Catch: all -> 0x044e, TryCatch #8 {all -> 0x044e, blocks: (B:56:0x0435, B:58:0x0447, B:59:0x0451, B:50:0x0471, B:53:0x0478), top: B:2:0x001a }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0450  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0176 A[Catch: all -> 0x005a, CancellationException -> 0x0060, TRY_LEAVE, TryCatch #1 {CancellationException -> 0x0060, blocks: (B:7:0x003a, B:68:0x007f, B:71:0x0170, B:73:0x0176, B:83:0x0099, B:85:0x00d0, B:87:0x00da, B:89:0x00ee, B:90:0x00f2, B:92:0x00f6, B:94:0x0102, B:95:0x010b, B:97:0x0111, B:99:0x0126, B:101:0x0135, B:107:0x013b, B:111:0x014a, B:112:0x0150, B:114:0x0156, B:117:0x0163, B:118:0x0165), top: B:2:0x001a }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01fa A[Catch: CancellationException -> 0x0062, all -> 0x01f7, TRY_LEAVE, TryCatch #9 {CancellationException -> 0x0062, all -> 0x01f7, blocks: (B:16:0x02e7, B:18:0x02fd, B:22:0x0312, B:70:0x01de, B:75:0x017e, B:79:0x01fa, B:124:0x024f, B:125:0x0273, B:127:0x0277, B:129:0x0283, B:130:0x028c, B:132:0x0292, B:134:0x02a7, B:139:0x02ba, B:142:0x02be, B:143:0x02c4, B:145:0x02ca, B:147:0x02d7), top: B:2:0x001a }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0306 -> B:14:0x037e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0368 -> B:9:0x036e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:72:0x01d8 -> B:64:0x01de). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        AbstractC1399Nl1 abstractC1399Nl1;
        C0589Fq2 c0589Fq2;
        int i;
        String str;
        InterfaceC0439Ef0 interfaceC0439Ef0;
        String str2;
        String str3;
        String str4;
        JSONArray jSONArray;
        int length;
        File file;
        long j;
        int i2;
        String str5;
        Collection collection;
        Iterator it;
        File file2;
        long j2;
        String str6;
        int i3;
        C1192Ll1 c1192Ll1 = this;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i4 = c1192Ll1.Z;
        InterfaceC0439Ef0 interfaceC0439Ef02 = c1192Ll1.c0;
        C0589Fq2 c0589Fq22 = C0589Fq2.a;
        Context context = c1192Ll1.b0;
        AbstractC1399Nl1 abstractC1399Nl12 = c1192Ll1.a0;
        String str7 = ".ok";
        String str8 = " model ";
        String str9 = "sha256";
        String str10 = "bytes";
        String str11 = "name";
        try {
            try {
                try {
                    try {
                    } catch (CancellationException unused) {
                        c0589Fq2 = c0589Fq22;
                        abstractC1399Nl1 = abstractC1399Nl12;
                        i = abstractC1399Nl1.j - 1;
                        if (i < 0) {
                            i = 0;
                        }
                        abstractC1399Nl1.j = i;
                        File file3 = W5.a;
                        W5.c(abstractC1399Nl1.d + " model fetch paused at " + abstractC1399Nl1.l + " of " + abstractC1399Nl1.m);
                        abstractC1399Nl1.i.set(false);
                        return c0589Fq2;
                    }
                } catch (Throwable th) {
                    th = th;
                }
            } finally {
                "bytes".i.set(false);
            }
        } catch (CancellationException unused2) {
            abstractC1399Nl1 = abstractC1399Nl12;
            i = abstractC1399Nl1.j - 1;
            if (i < 0) {
            }
            abstractC1399Nl1.j = i;
            File file32 = W5.a;
            W5.c(abstractC1399Nl1.d + " model fetch paused at " + abstractC1399Nl1.l + " of " + abstractC1399Nl1.m);
            abstractC1399Nl1.i.set(false);
            return c0589Fq2;
        } catch (Throwable th2) {
            th = th2;
            abstractC1399Nl1 = abstractC1399Nl12;
            File file4 = W5.a;
            String str12 = abstractC1399Nl1.d;
            String simpleName = th.getClass().getSimpleName();
            String message = th.getMessage();
            if (message == null) {
            }
            W5.c(str12 + " model fetch failed: " + simpleName + " " + (message == null ? AbstractC1564Pa2.p0(80, message) : null));
            abstractC1399Nl1.i.set(false);
            return c0589Fq2;
        }
        if (i4 == 0) {
            LX2.c(obj);
            JSONObject jSONObject = new JSONObject(AbstractC1399Nl1.b(abstractC1399Nl12, abstractC1399Nl12.a + "manifest.json"));
            String string = jSONObject.getString("version");
            JSONArray jSONArray2 = jSONObject.getJSONArray("files");
            File c = abstractC1399Nl12.c(context);
            c.mkdirs();
            if (abstractC1399Nl12.g(context) && TX2.b(abstractC1399Nl12.f(context), string)) {
                C9204zy0 v = BU2.v(0, jSONArray2.length());
                ArrayList arrayList = new ArrayList(UK.t(v, 10));
                try {
                    C8954yy0 it2 = v.iterator();
                    while (it2.P) {
                        arrayList.add(jSONArray2.getJSONObject(it2.a()));
                    }
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        Object next = it3.next();
                        JSONObject jSONObject2 = (JSONObject) next;
                        String str13 = string;
                        if (abstractC1399Nl12.e.contains(jSONObject2.getString("name")) && !new File(c, jSONObject2.getString("name")).isFile()) {
                            arrayList2.add(next);
                        }
                        string = str13;
                    }
                    String str14 = string;
                    if (arrayList2.isEmpty()) {
                        abstractC1399Nl12.i.set(false);
                        return c0589Fq22;
                    }
                    Iterator it4 = arrayList2.iterator();
                    long j3 = 0;
                    while (it4.hasNext()) {
                        j3 += ((JSONObject) it4.next()).optLong("bytes");
                    }
                    abstractC1399Nl12.m = j3;
                    collection = arrayList2;
                    it = arrayList2.iterator();
                    file2 = c;
                    j2 = 0;
                    str6 = str14;
                    if (it.hasNext()) {
                    }
                } catch (Throwable th3) {
                    th = th3;
                    c0589Fq2 = c0589Fq22;
                    abstractC1399Nl1 = abstractC1399Nl12;
                    File file42 = W5.a;
                    String str122 = abstractC1399Nl1.d;
                    String simpleName2 = th.getClass().getSimpleName();
                    String message2 = th.getMessage();
                    W5.c(str122 + " model fetch failed: " + simpleName2 + " " + (message2 == null ? AbstractC1564Pa2.p0(80, message2) : null));
                    abstractC1399Nl1.i.set(false);
                    return c0589Fq2;
                }
            } else {
                str = "name";
                interfaceC0439Ef0 = interfaceC0439Ef02;
                c0589Fq2 = c0589Fq22;
                str2 = "bytes";
                str3 = "sha256";
                str4 = " model ";
                new File(abstractC1399Nl12.c(context), ".ok").delete();
                C9204zy0 v2 = BU2.v(0, jSONArray2.length());
                ArrayList arrayList3 = new ArrayList(UK.t(v2, 10));
                C8954yy0 it5 = v2.iterator();
                while (it5.P) {
                    arrayList3.add(jSONArray2.getJSONObject(it5.a()));
                }
                ArrayList arrayList4 = new ArrayList();
                Iterator it6 = arrayList3.iterator();
                while (it6.hasNext()) {
                    Object next2 = it6.next();
                    JSONObject jSONObject3 = (JSONObject) next2;
                    Iterator it7 = it6;
                    if (!abstractC1399Nl12.f.contains(jSONObject3.getString(str)) && !abstractC1399Nl12.e.contains(jSONObject3.getString(str))) {
                        it6 = it7;
                    }
                    arrayList4.add(next2);
                    it6 = it7;
                }
                Iterator it8 = arrayList4.iterator();
                long j4 = 0;
                while (it8.hasNext()) {
                    j4 += ((JSONObject) it8.next()).optLong(str2);
                }
                abstractC1399Nl12.m = j4;
                jSONArray = jSONArray2;
                length = jSONArray2.length();
                file = c;
                j = 0;
                i2 = 0;
                str5 = string;
                if (i2 >= length) {
                }
            }
        } else if (i4 == 1) {
            long j5 = c1192Ll1.W;
            JSONObject jSONObject4 = c1192Ll1.V;
            Iterator it9 = (Iterator) c1192Ll1.U;
            Collection collection2 = (List) c1192Ll1.T;
            File file5 = (File) c1192Ll1.S;
            String str15 = c1192Ll1.R;
            LX2.c(obj);
            InterfaceC0439Ef0 interfaceC0439Ef03 = interfaceC0439Ef02;
            C0589Fq2 c0589Fq23 = c0589Fq22;
            File file6 = file5;
            String str16 = str15;
            String str17 = " model ";
            String str18 = "name";
            String str19 = "bytes";
            String str20 = "sha256";
            it = it9;
            collection = collection2;
            long optLong = jSONObject4.optLong(str19) + j5;
            abstractC1399Nl12.l = optLong;
            str10 = str19;
            str9 = str20;
            str6 = str16;
            file2 = file6;
            c0589Fq22 = c0589Fq23;
            interfaceC0439Ef02 = interfaceC0439Ef03;
            str8 = str17;
            str11 = str18;
            j2 = optLong;
            if (it.hasNext()) {
                JSONObject jSONObject5 = (JSONObject) it.next();
                c0589Fq23 = c0589Fq22;
                String string2 = jSONObject5.getString(str11);
                abstractC1399Nl12.n = j2;
                abstractC1399Nl12.l = j2;
                String str21 = str11;
                AbstractC1399Nl1 abstractC1399Nl13 = c1192Ll1.a0;
                interfaceC0439Ef03 = interfaceC0439Ef02;
                str17 = str8;
                String str22 = abstractC1399Nl13.a + string2;
                File file7 = new File(file2, string2);
                long optLong2 = jSONObject5.optLong(str10);
                String optString = jSONObject5.optString(str9);
                c1192Ll1.R = str6;
                c1192Ll1.S = file2;
                c1192Ll1.T = collection;
                c1192Ll1.U = it;
                c1192Ll1.V = jSONObject5;
                c1192Ll1.W = j2;
                file6 = file2;
                c1192Ll1.Z = 1;
                long j6 = j2;
                str18 = str21;
                str19 = str10;
                str16 = str6;
                Collection collection3 = collection;
                str20 = str9;
                if (AbstractC1399Nl1.a(abstractC1399Nl13, str22, file7, optLong2, optString, this) == enumC7579tT) {
                    return enumC7579tT;
                }
                collection = collection3;
                jSONObject4 = jSONObject5;
                j5 = j6;
                long optLong3 = jSONObject4.optLong(str19) + j5;
                abstractC1399Nl12.l = optLong3;
                str10 = str19;
                str9 = str20;
                str6 = str16;
                file2 = file6;
                c0589Fq22 = c0589Fq23;
                interfaceC0439Ef02 = interfaceC0439Ef03;
                str8 = str17;
                str11 = str18;
                j2 = optLong3;
                if (it.hasNext()) {
                    C0589Fq2 c0589Fq24 = c0589Fq22;
                    File file8 = W5.a;
                    W5.c(abstractC1399Nl12.d + str8 + str6 + " optional added: " + SK.R(collection, ",", null, null, C0644Ge1.l0, 30));
                    interfaceC0439Ef02.a();
                    abstractC1399Nl12.i.set(false);
                    return c0589Fq24;
                }
            }
        } else {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i5 = c1192Ll1.Y;
            int i6 = c1192Ll1.X;
            long j7 = c1192Ll1.W;
            JSONObject jSONObject6 = (JSONObject) c1192Ll1.U;
            File file9 = (File) c1192Ll1.T;
            JSONArray jSONArray3 = (JSONArray) c1192Ll1.S;
            String str23 = c1192Ll1.R;
            LX2.c(obj);
            interfaceC0439Ef0 = interfaceC0439Ef02;
            c0589Fq2 = c0589Fq22;
            AbstractC1399Nl1 abstractC1399Nl14 = abstractC1399Nl12;
            String str24 = " model ";
            length = i5;
            str2 = "bytes";
            str3 = "sha256";
            String str25 = ".ok";
            JSONObject jSONObject7 = jSONObject6;
            File file10 = file9;
            Context context2 = context;
            String str26 = "name";
            JSONArray jSONArray4 = jSONArray3;
            try {
                try {
                    abstractC1399Nl1.l = r5;
                    i3 = 1;
                    str5 = str23;
                    jSONArray = jSONArray4;
                    j = r5;
                    c1192Ll1 = this;
                    abstractC1399Nl12 = abstractC1399Nl1;
                    i2 = i6 + i3;
                    file = file10;
                    str7 = str25;
                    context = context2;
                    str = str26;
                    str4 = str24;
                } catch (CancellationException unused3) {
                    i = abstractC1399Nl1.j - 1;
                    if (i < 0) {
                    }
                    abstractC1399Nl1.j = i;
                    File file322 = W5.a;
                    W5.c(abstractC1399Nl1.d + " model fetch paused at " + abstractC1399Nl1.l + " of " + abstractC1399Nl1.m);
                    abstractC1399Nl1.i.set(false);
                    return c0589Fq2;
                } catch (Throwable th4) {
                    th = th4;
                    File file422 = W5.a;
                    String str1222 = abstractC1399Nl1.d;
                    String simpleName22 = th.getClass().getSimpleName();
                    String message22 = th.getMessage();
                    if (message22 == null) {
                    }
                    W5.c(str1222 + " model fetch failed: " + simpleName22 + " " + (message22 == null ? AbstractC1564Pa2.p0(80, message22) : null));
                    abstractC1399Nl1.i.set(false);
                    return c0589Fq2;
                }
                long optLong4 = j7 + jSONObject7.optLong(str2);
                abstractC1399Nl1 = abstractC1399Nl14;
            } catch (CancellationException unused4) {
                abstractC1399Nl1 = abstractC1399Nl14;
                i = abstractC1399Nl1.j - 1;
                if (i < 0) {
                }
                abstractC1399Nl1.j = i;
                File file3222 = W5.a;
                W5.c(abstractC1399Nl1.d + " model fetch paused at " + abstractC1399Nl1.l + " of " + abstractC1399Nl1.m);
                abstractC1399Nl1.i.set(false);
                return c0589Fq2;
            } catch (Throwable th5) {
                th = th5;
                abstractC1399Nl1 = abstractC1399Nl14;
                File file4222 = W5.a;
                String str12222 = abstractC1399Nl1.d;
                String simpleName222 = th.getClass().getSimpleName();
                String message222 = th.getMessage();
                if (message222 == null) {
                }
                W5.c(str12222 + " model fetch failed: " + simpleName222 + " " + (message222 == null ? AbstractC1564Pa2.p0(80, message222) : null));
                abstractC1399Nl1.i.set(false);
                return c0589Fq2;
            }
            if (i2 >= length) {
                str25 = str7;
                jSONObject7 = jSONArray.getJSONObject(i2);
                String str27 = str4;
                String string3 = jSONObject7.getString(str);
                context2 = context;
                if (!abstractC1399Nl12.f.contains(string3) && !abstractC1399Nl12.e.contains(string3)) {
                    str26 = str;
                    str24 = str27;
                    i3 = 1;
                    file10 = file;
                    i6 = i2;
                    abstractC1399Nl1 = abstractC1399Nl12;
                    c1192Ll1 = this;
                    abstractC1399Nl12 = abstractC1399Nl1;
                    i2 = i6 + i3;
                    file = file10;
                    str7 = str25;
                    context = context2;
                    str = str26;
                    str4 = str24;
                    if (i2 >= length) {
                        JSONArray jSONArray5 = jSONArray;
                        String str28 = str4;
                        Context context3 = context;
                        abstractC1399Nl1 = abstractC1399Nl12;
                        String str29 = str7;
                        String str30 = str;
                        File file11 = file;
                        String str31 = str5;
                        C9204zy0 v3 = BU2.v(0, jSONArray5.length());
                        ArrayList arrayList5 = new ArrayList(UK.t(v3, 10));
                        C8954yy0 it10 = v3.iterator();
                        while (it10.P) {
                            JSONArray jSONArray6 = jSONArray5;
                            String str32 = str30;
                            arrayList5.add(jSONArray6.getJSONObject(it10.a()).getString(str32));
                            str30 = str32;
                            jSONArray5 = jSONArray6;
                        }
                        for (String str33 : abstractC1399Nl1.e) {
                            if (!arrayList5.contains(str33)) {
                                new File(file11, str33).delete();
                            }
                        }
                        AbstractC1250Ma0.o(new File(abstractC1399Nl1.c(context3), str29), str31);
                        File file12 = W5.a;
                        W5.c(abstractC1399Nl1.d + str28 + str31 + " installed");
                        interfaceC0439Ef0.a();
                        abstractC1399Nl1.i.set(false);
                        return c0589Fq2;
                    }
                }
                abstractC1399Nl12.n = j;
                abstractC1399Nl12.l = j;
                AbstractC1399Nl1 abstractC1399Nl15 = c1192Ll1.a0;
                str26 = str;
                abstractC1399Nl14 = abstractC1399Nl12;
                String str34 = abstractC1399Nl15.a + string3;
                File file13 = new File(file, string3);
                long optLong5 = jSONObject7.optLong(str2);
                String optString2 = jSONObject7.optString(str3);
                c1192Ll1.R = str5;
                c1192Ll1.S = jSONArray;
                c1192Ll1.T = file;
                c1192Ll1.U = jSONObject7;
                c1192Ll1.W = j;
                c1192Ll1.X = i2;
                c1192Ll1.Y = length;
                c1192Ll1.Z = 2;
                long j8 = j;
                int i7 = i2;
                file10 = file;
                String str35 = str5;
                JSONArray jSONArray7 = jSONArray;
                str24 = str27;
                if (AbstractC1399Nl1.a(abstractC1399Nl15, str34, file13, optLong5, optString2, this) == enumC7579tT) {
                    return enumC7579tT;
                }
                jSONArray4 = jSONArray7;
                i6 = i7;
                str23 = str35;
                j7 = j8;
                long optLong42 = j7 + jSONObject7.optLong(str2);
                abstractC1399Nl1 = abstractC1399Nl14;
                abstractC1399Nl1.l = optLong42;
                i3 = 1;
                str5 = str23;
                jSONArray = jSONArray4;
                j = optLong42;
                c1192Ll1 = this;
                abstractC1399Nl12 = abstractC1399Nl1;
                i2 = i6 + i3;
                file = file10;
                str7 = str25;
                context = context2;
                str = str26;
                str4 = str24;
                if (i2 >= length) {
                }
            }
        }
    }
}
