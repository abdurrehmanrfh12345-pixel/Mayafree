package defpackage;

import android.content.Context;
import android.content.Intent;
import androidx.security.crypto.MasterKey;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import org.json.JSONObject;

/* renamed from: vZ, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8103vZ implements InterfaceC6659pm2 {
    public static final C6534pH1 f = new C6534pH1("^(.{2,40}?)\\s*:-?\\s+(.+)$");
    public static final Set g = AbstractC7835uU1.h("resume", "cv", "biodata");
    public static final ConcurrentHashMap h = new ConcurrentHashMap();
    public final Context a;
    public final C2848aZ b;
    public final C4526hF2 c;
    public final List d;
    public final C5534lH1 e;

    public C8103vZ(Context context, String str) {
        this.a = context;
        this.b = new C2848aZ(context);
        List e0 = AbstractC1564Pa2.e0("", new String[]{","});
        ArrayList arrayList = new ArrayList(UK.t(e0, 10));
        Iterator it = e0.iterator();
        while (it.hasNext()) {
            AbstractC8195vw.w((String) it.next(), arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (((String) next).length() > 0) {
                arrayList2.add(next);
            }
        }
        this.c = new C4526hF2(str, arrayList2);
        this.d = TK.m("create_document", "update_document", "open_document", "list_documents", "read_document");
        this.e = new C5534lH1(3);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x016f, code lost:
    
        if (r4.equals("word") == false) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0184, code lost:
    
        r11 = new defpackage.C1727Qp1("docx", "application/vnd.openxmlformats-officedocument.wordprocessingml.document");
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0178, code lost:
    
        if (r4.equals("resume") == false) goto L72;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /* JADX WARN: Type inference failed for: r15v2, types: [java.lang.Object, UG1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object d(C8103vZ c8103vZ, String str, String str2, String str3, String str4, CS cs) {
        C7103rZ c7103rZ;
        int i;
        String str5;
        String str6;
        String c;
        Object h2;
        C8103vZ c8103vZ2;
        UG1 ug1;
        UG1 ug12;
        UG1 ug13;
        C1727Qp1 c1727Qp1;
        File file;
        UG1 ug14;
        String str7;
        c8103vZ.getClass();
        if (cs instanceof C7103rZ) {
            c7103rZ = (C7103rZ) cs;
            int i2 = c7103rZ.X;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c7103rZ.X = i2 - Integer.MIN_VALUE;
                Object obj = c7103rZ.V;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c7103rZ.X;
                if (i != 0) {
                    LX2.c(obj);
                    ?? obj2 = new Object();
                    obj2.N = str3;
                    if (!AbstractC2396Xa2.p(str3) || !(!AbstractC2396Xa2.p(str4))) {
                        str5 = str;
                        str6 = str2;
                        ug12 = obj2;
                        ug13 = ug12;
                        if (AbstractC2396Xa2.p((CharSequence) ug13.N)) {
                            return AbstractC8195vw.s("success", "message", "Document me kya likhun? thoda content ya description do.", false);
                        }
                        c8103vZ.getClass();
                        switch (str5.hashCode()) {
                            case -934426579:
                                break;
                            case 3655434:
                                break;
                            case 96948919:
                                if (str5.equals("excel")) {
                                    c1727Qp1 = new C1727Qp1("xlsx", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
                                    break;
                                }
                                c1727Qp1 = new C1727Qp1("pdf", "application/pdf");
                                break;
                            case 456501163:
                                if (str5.equals("powerpoint")) {
                                    c1727Qp1 = new C1727Qp1("pptx", "application/vnd.openxmlformats-officedocument.presentationml.presentation");
                                    break;
                                }
                                c1727Qp1 = new C1727Qp1("pdf", "application/pdf");
                                break;
                            default:
                                c1727Qp1 = new C1727Qp1("pdf", "application/pdf");
                                break;
                        }
                        String str8 = (String) c1727Qp1.N;
                        String str9 = (String) c1727Qp1.O;
                        C2848aZ c2848aZ = c8103vZ.b;
                        String str10 = AbstractC2396Xa2.p(str6) ? "document" : str6;
                        c2848aZ.getClass();
                        HashSet hashSet = C2848aZ.b;
                        synchronized (hashSet) {
                            File g2 = c2848aZ.g();
                            file = new File(g2, NJ2.e(C2848aZ.h(str10), str8, new ZY(g2, 1)));
                            hashSet.add(file.getAbsolutePath());
                        }
                        try {
                            try {
                                C2848aZ c2848aZ2 = c8103vZ.b;
                                C5480l4 c5480l4 = new C5480l4(c8103vZ, str5, str6, ug13, 7);
                                c2848aZ2.getClass();
                                C2848aZ.l(file, c5480l4);
                                c8103vZ.b.getClass();
                                C2848aZ.f(file);
                                return AbstractC8195vw.s("success", "message", AbstractC3830eU.k("'", file.getName(), "' bana diya", c8103vZ.i(file, str9) ? " aur khol diya 📄" : "."), true);
                            } catch (Exception e) {
                                String str11 = "Document banane me dikkat: " + e.getMessage();
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("success", false);
                                jSONObject.put("message", str11);
                                c8103vZ.b.getClass();
                                C2848aZ.f(file);
                                return jSONObject;
                            }
                        } catch (Throwable th) {
                            c8103vZ.b.getClass();
                            C2848aZ.f(file);
                            throw th;
                        }
                    }
                    C4526hF2 c4526hF2 = c8103vZ.c;
                    c7103rZ.Q = c8103vZ;
                    c7103rZ.R = str;
                    c7103rZ.S = str2;
                    c7103rZ.T = obj2;
                    c7103rZ.U = obj2;
                    c7103rZ.X = 1;
                    c4526hF2.getClass();
                    int hashCode = str.hashCode();
                    if (hashCode == -934426579) {
                        if (str.equals("resume")) {
                            C6909qm2 c6909qm2 = C6909qm2.a;
                            c = C6909qm2.c("documentResume", new C1727Qp1("description", str4));
                            if (c == null) {
                            }
                            if (r14 != null) {
                            }
                            if (h2 != enumC7579tT) {
                            }
                        }
                        C6909qm2 c6909qm22 = C6909qm2.a;
                        c = C6909qm2.c("documentText", new C1727Qp1("title", str2), new C1727Qp1("description", str4));
                        if (c == null) {
                        }
                        if (r14 != null) {
                        }
                        if (h2 != enumC7579tT) {
                        }
                    } else if (hashCode != 96948919) {
                        if (hashCode == 456501163 && str.equals("powerpoint")) {
                            C6909qm2 c6909qm23 = C6909qm2.a;
                            c = C6909qm2.c("documentPowerpoint", new C1727Qp1("title", str2), new C1727Qp1("description", str4));
                            String h3 = c == null ? AbstractC1668Qa2.h(c) : null;
                            h2 = h3 != null ? null : KX2.h(AbstractC7349sY.b, new RY(c4526hF2, h3, null), c7103rZ);
                            if (h2 != enumC7579tT) {
                                return enumC7579tT;
                            }
                            c8103vZ2 = c8103vZ;
                            ug1 = obj2;
                            ug14 = obj2;
                        }
                        C6909qm2 c6909qm222 = C6909qm2.a;
                        c = C6909qm2.c("documentText", new C1727Qp1("title", str2), new C1727Qp1("description", str4));
                        if (c == null) {
                        }
                        if (h3 != null) {
                        }
                        if (h2 != enumC7579tT) {
                        }
                    } else {
                        if (str.equals("excel")) {
                            C6909qm2 c6909qm24 = C6909qm2.a;
                            c = C6909qm2.c("documentExcel", new C1727Qp1("title", str2), new C1727Qp1("description", str4));
                            if (c == null) {
                            }
                            if (h3 != null) {
                            }
                            if (h2 != enumC7579tT) {
                            }
                        }
                        C6909qm2 c6909qm2222 = C6909qm2.a;
                        c = C6909qm2.c("documentText", new C1727Qp1("title", str2), new C1727Qp1("description", str4));
                        if (c == null) {
                        }
                        if (h3 != null) {
                        }
                        if (h2 != enumC7579tT) {
                        }
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ug1 = c7103rZ.U;
                    UG1 ug15 = c7103rZ.T;
                    str2 = c7103rZ.S;
                    String str12 = c7103rZ.R;
                    c8103vZ2 = c7103rZ.Q;
                    LX2.c(obj);
                    ug14 = ug15;
                    str = str12;
                    h2 = obj;
                }
                str7 = (String) h2;
                if (str7 == null) {
                    str7 = "";
                }
                ug1.N = str7;
                str5 = str;
                str6 = str2;
                c8103vZ = c8103vZ2;
                ug12 = ug14;
                ug13 = ug12;
                if (AbstractC2396Xa2.p((CharSequence) ug13.N)) {
                }
            }
        }
        c7103rZ = new C7103rZ(c8103vZ, cs);
        Object obj3 = c7103rZ.V;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c7103rZ.X;
        if (i != 0) {
        }
        str7 = (String) h2;
        if (str7 == null) {
        }
        ug1.N = str7;
        str5 = str;
        str6 = str2;
        c8103vZ = c8103vZ2;
        ug12 = ug14;
        ug13 = ug12;
        if (AbstractC2396Xa2.p((CharSequence) ug13.N)) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0762  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0699  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x06a4  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x076d  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0678  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x07f8  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x096e  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0978 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0884  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002c  */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v8, types: [H30] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object e(C8103vZ c8103vZ, File file, String str, String str2, CS cs) {
        C7603tZ c7603tZ;
        int i;
        EnumC7579tT enumC7579tT;
        String str3;
        String R;
        String s;
        String obj;
        String str4;
        Object next;
        String str5;
        ?? r5;
        Iterator it;
        Iterator it2;
        String d;
        boolean equals;
        String str6;
        String str7;
        String str8;
        String obj2;
        boolean z;
        Object rk1;
        String obj3;
        ArrayList A;
        ArrayList A2;
        C3099bZ c3099bZ;
        QY qy;
        C8103vZ c8103vZ2 = c8103vZ;
        File file2 = file;
        c8103vZ.getClass();
        if (cs instanceof C7603tZ) {
            c7603tZ = (C7603tZ) cs;
            int i2 = c7603tZ.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c7603tZ.W = i2 - Integer.MIN_VALUE;
                C7603tZ c7603tZ2 = c7603tZ;
                Object obj4 = c7603tZ2.U;
                EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
                i = c7603tZ2.W;
                if (i != 0) {
                    LX2.c(obj4);
                    int g2 = QJ2.g(AbstractC1250Ma0.g(file));
                    int C = AbstractC8195vw.C(g2);
                    if (C == 4) {
                        return new C4603hZ(file.getName(), true);
                    }
                    if (C == 5) {
                        return new C4603hZ(file.getName(), false);
                    }
                    c8103vZ2.b.getClass();
                    int g3 = QJ2.g(AbstractC1250Ma0.g(file));
                    int C2 = AbstractC8195vw.C(g3);
                    if (C2 == 0 || C2 == 1 || C2 == 2) {
                        HashMap hashMap = new HashMap();
                        try {
                            try {
                                ZipInputStream zipInputStream = new ZipInputStream(new BufferedInputStream(new FileInputStream(file2), 8192));
                                try {
                                    ZipEntry nextEntry = zipInputStream.getNextEntry();
                                    while (nextEntry != null) {
                                        if (nextEntry.isDirectory()) {
                                            enumC7579tT = enumC7579tT2;
                                        } else {
                                            String name = nextEntry.getName();
                                            int C3 = AbstractC8195vw.C(g3);
                                            if (C3 != 0) {
                                                enumC7579tT = enumC7579tT2;
                                                if (C3 == 1 ? !(name.equals("xl/sharedStrings.xml") || (AbstractC2396Xa2.u(name, "xl/worksheets/", false) && AbstractC2396Xa2.m(name, ".xml", false))) : !(C3 == 2 && AbstractC2396Xa2.u(name, "ppt/slides/slide", false) && AbstractC2396Xa2.m(name, ".xml", false))) {
                                                    equals = false;
                                                }
                                                equals = true;
                                            } else {
                                                enumC7579tT = enumC7579tT2;
                                                equals = name.equals("word/document.xml");
                                            }
                                            if (equals) {
                                                try {
                                                    hashMap.put(nextEntry.getName(), new String(TX2.g(zipInputStream), GC.a));
                                                } catch (Throwable th) {
                                                    th = th;
                                                    Throwable th2 = th;
                                                    try {
                                                        throw th2;
                                                    } catch (Throwable th3) {
                                                        PZ2.s(zipInputStream, th2);
                                                        throw th3;
                                                    }
                                                }
                                            }
                                        }
                                        zipInputStream.closeEntry();
                                        nextEntry = zipInputStream.getNextEntry();
                                        enumC7579tT2 = enumC7579tT;
                                    }
                                    enumC7579tT = enumC7579tT2;
                                    PZ2.s(zipInputStream, null);
                                    int C4 = AbstractC8195vw.C(g3);
                                    int i3 = 10;
                                    if (C4 == 0) {
                                        String str9 = (String) hashMap.get("word/document.xml");
                                        if (str9 != null) {
                                            String i0 = AbstractC1564Pa2.i0(str9, "<w:body", str9);
                                            ArrayList arrayList = new ArrayList();
                                            Iterator it3 = QJ2.e(i0, "w:p").iterator();
                                            while (it3.hasNext()) {
                                                String str10 = (String) it3.next();
                                                ArrayList e = QJ2.e(str10, "w:r");
                                                ArrayList arrayList2 = new ArrayList(UK.t(e, 10));
                                                Iterator it4 = e.iterator();
                                                while (it4.hasNext()) {
                                                    String str11 = (String) it4.next();
                                                    arrayList2.add(new C1727Qp1(str11, QJ2.l(str11, "w:t")));
                                                }
                                                String R2 = SK.R(arrayList2, "", null, null, BR.o0, 30);
                                                if (!AbstractC2396Xa2.p(R2)) {
                                                    String str12 = (String) SK.M(QJ2.e(str10, "w:pPr"));
                                                    if (str12 == null) {
                                                        str12 = "";
                                                    }
                                                    String str13 = (String) SK.M(QJ2.e(str12, "w:pStyle"));
                                                    if (str13 == null) {
                                                        str13 = "";
                                                    }
                                                    String lowerCase = QJ2.c(str13, "w:val").toLowerCase(Locale.ROOT);
                                                    if (lowerCase.equals("title") || (AbstractC1564Pa2.x(str12, "w:val=\"center\"", false) && AbstractC1564Pa2.x(str10, "<w:sz w:val=\"40\"", false))) {
                                                        s = AbstractC5894mj.s("# ", AbstractC1564Pa2.s0(R2).toString());
                                                    } else if (AbstractC2396Xa2.u(lowerCase, "heading", false) || AbstractC1564Pa2.x(str12, "<w:pBdr", false)) {
                                                        s = AbstractC5894mj.s("## ", AbstractC1564Pa2.s0(R2).toString());
                                                    } else if (arrayList2.size() >= 2 && AbstractC1564Pa2.x((CharSequence) ((C1727Qp1) arrayList2.get(0)).N, "<w:b/>", false) && AbstractC2396Xa2.m(AbstractC1564Pa2.s0((String) ((C1727Qp1) arrayList2.get(0)).O).toString(), ":", false)) {
                                                        String obj5 = AbstractC1564Pa2.s0(AbstractC1564Pa2.Z(AbstractC1564Pa2.s0((String) ((C1727Qp1) arrayList2.get(0)).O).toString(), ":")).toString();
                                                        s = AbstractC1564Pa2.s0(SK.R(SK.F(arrayList2, 1), "", null, null, BR.n0, 30)).toString();
                                                        if (obj5.length() != 0) {
                                                            s = AbstractC3830eU.j(obj5, " : ", s);
                                                        }
                                                    } else {
                                                        s = AbstractC2396Xa2.u(AbstractC1564Pa2.w0(R2).toString(), "•", false) ? AbstractC5894mj.s("- ", AbstractC1564Pa2.s0(AbstractC1564Pa2.X("•", AbstractC1564Pa2.w0(R2).toString())).toString()) : AbstractC1564Pa2.s0(R2).toString();
                                                    }
                                                    arrayList.add(s);
                                                }
                                            }
                                            R = SK.R(arrayList, "\n", null, null, null, 62);
                                            if (R != null) {
                                            }
                                            str4 = null;
                                            str3 = str4;
                                        }
                                        R = null;
                                        if (R != null) {
                                        }
                                        str4 = null;
                                        str3 = str4;
                                    } else if (C4 != 1) {
                                        if (C4 == 2) {
                                            Set keySet = hashMap.keySet();
                                            ArrayList arrayList3 = new ArrayList();
                                            for (Object obj6 : keySet) {
                                                String str14 = (String) obj6;
                                                if (AbstractC2396Xa2.u(str14, "ppt/slides/slide", false) && AbstractC2396Xa2.m(str14, ".xml", false)) {
                                                    arrayList3.add(obj6);
                                                }
                                            }
                                            List k0 = SK.k0(arrayList3, new IT(9));
                                            if (!k0.isEmpty()) {
                                                ArrayList arrayList4 = new ArrayList();
                                                Iterator it5 = k0.iterator();
                                                while (it5.hasNext()) {
                                                    String str15 = (String) hashMap.get((String) it5.next());
                                                    if (str15 == null) {
                                                        str15 = "";
                                                    }
                                                    ArrayList e2 = QJ2.e(str15, "p:sp");
                                                    ArrayList arrayList5 = new ArrayList(UK.t(e2, i3));
                                                    Iterator it6 = e2.iterator();
                                                    while (it6.hasNext()) {
                                                        ArrayList e3 = QJ2.e((String) it6.next(), "a:p");
                                                        ArrayList arrayList6 = new ArrayList(UK.t(e3, i3));
                                                        Iterator it7 = e3.iterator();
                                                        while (it7.hasNext()) {
                                                            arrayList6.add(AbstractC1564Pa2.s0(QJ2.l((String) it7.next(), "a:t")).toString());
                                                        }
                                                        ArrayList arrayList7 = new ArrayList();
                                                        Iterator it8 = arrayList6.iterator();
                                                        while (it8.hasNext()) {
                                                            Object next2 = it8.next();
                                                            if (((String) next2).length() > 0) {
                                                                arrayList7.add(next2);
                                                            }
                                                        }
                                                        arrayList5.add(arrayList7);
                                                        i3 = 10;
                                                    }
                                                    ArrayList arrayList8 = new ArrayList();
                                                    Iterator it9 = arrayList5.iterator();
                                                    while (it9.hasNext()) {
                                                        Object next3 = it9.next();
                                                        if (!((List) next3).isEmpty()) {
                                                            arrayList8.add(next3);
                                                        }
                                                    }
                                                    if (!arrayList8.isEmpty()) {
                                                        ArrayList arrayList9 = new ArrayList();
                                                        arrayList9.add(SK.K((List) SK.K(arrayList8)));
                                                        Iterator it10 = SK.F((Iterable) SK.K(arrayList8), 1).iterator();
                                                        while (it10.hasNext()) {
                                                            arrayList9.add("- " + ((String) it10.next()));
                                                        }
                                                        Iterator it11 = UK.u(SK.F(arrayList8, 1)).iterator();
                                                        while (it11.hasNext()) {
                                                            arrayList9.add("- " + AbstractC1564Pa2.s0(AbstractC1564Pa2.X("•", (String) it11.next())).toString());
                                                        }
                                                        arrayList4.add(SK.R(arrayList9, "\n", null, null, null, 62));
                                                    }
                                                    i3 = 10;
                                                }
                                                R = SK.R(arrayList4, "\n---\n", null, null, null, 62);
                                                if (R != null && (obj = AbstractC1564Pa2.s0(R).toString()) != null && obj.length() != 0) {
                                                    str4 = obj;
                                                    str3 = str4;
                                                }
                                                str4 = null;
                                                str3 = str4;
                                            }
                                        }
                                        R = null;
                                        if (R != null) {
                                            str4 = obj;
                                            str3 = str4;
                                        }
                                        str4 = null;
                                        str3 = str4;
                                    } else {
                                        Set keySet2 = hashMap.keySet();
                                        ArrayList arrayList10 = new ArrayList();
                                        for (Object obj7 : keySet2) {
                                            String str16 = (String) obj7;
                                            if (AbstractC2396Xa2.u(str16, "xl/worksheets/", false) && AbstractC2396Xa2.m(str16, ".xml", false)) {
                                                arrayList10.add(obj7);
                                            }
                                        }
                                        Iterator it12 = arrayList10.iterator();
                                        if (it12.hasNext()) {
                                            next = it12.next();
                                            if (it12.hasNext()) {
                                                int k = QJ2.k((String) next);
                                                do {
                                                    Object next4 = it12.next();
                                                    int k2 = QJ2.k((String) next4);
                                                    if (k > k2) {
                                                        next = next4;
                                                        k = k2;
                                                    }
                                                } while (it12.hasNext());
                                            }
                                        } else {
                                            next = null;
                                        }
                                        String str17 = (String) next;
                                        if (str17 != null && (str5 = (String) hashMap.get(str17)) != null) {
                                            String str18 = (String) hashMap.get("xl/sharedStrings.xml");
                                            if (str18 != null) {
                                                ArrayList e4 = QJ2.e(str18, "si");
                                                r5 = new ArrayList(UK.t(e4, 10));
                                                Iterator it13 = e4.iterator();
                                                while (it13.hasNext()) {
                                                    r5.add(QJ2.l((String) it13.next(), "t"));
                                                }
                                            } else {
                                                r5 = 0;
                                            }
                                            if (r5 == 0) {
                                                r5 = H30.N;
                                            }
                                            ArrayList arrayList11 = new ArrayList();
                                            Iterator it14 = QJ2.e(str5, "row").iterator();
                                            while (it14.hasNext()) {
                                                String str19 = (String) it14.next();
                                                ArrayList arrayList12 = new ArrayList();
                                                Iterator it15 = QJ2.e(str19, "c").iterator();
                                                while (it15.hasNext()) {
                                                    String str20 = (String) it15.next();
                                                    String c = QJ2.c(str20, "r");
                                                    int length = c.length();
                                                    int i4 = 0;
                                                    int i5 = 0;
                                                    boolean z2 = false;
                                                    while (true) {
                                                        it = it14;
                                                        if (i4 >= length) {
                                                            it2 = it15;
                                                            break;
                                                        }
                                                        char charAt = c.charAt(i4);
                                                        it2 = it15;
                                                        if ('A' > charAt || charAt >= '[') {
                                                            break;
                                                        }
                                                        i5 = (i5 * 26) + (charAt - '@');
                                                        i4++;
                                                        z2 = true;
                                                        it15 = it2;
                                                        it14 = it;
                                                    }
                                                    Integer valueOf = z2 ? Integer.valueOf(i5 - 1) : null;
                                                    String c2 = QJ2.c(str20, "t");
                                                    if (c2.equals("inlineStr")) {
                                                        d = QJ2.l(str20, "t");
                                                    } else if (c2.equals("s")) {
                                                        String str21 = (String) SK.M(QJ2.e(str20, "v"));
                                                        if (str21 == null) {
                                                            str21 = "";
                                                        }
                                                        Integer k3 = AbstractC2292Wa2.k(10, AbstractC1564Pa2.s0(QJ2.f(str21)).toString());
                                                        d = (String) SK.N(k3 != null ? k3.intValue() : -1, r5);
                                                        if (d == null) {
                                                            d = "";
                                                        }
                                                    } else {
                                                        String str22 = (String) SK.M(QJ2.e(str20, "v"));
                                                        if (str22 == null) {
                                                            str22 = "";
                                                        }
                                                        d = QJ2.d(QJ2.f(str22));
                                                    }
                                                    if (valueOf != null) {
                                                        while (arrayList12.size() < valueOf.intValue()) {
                                                            arrayList12.add("");
                                                        }
                                                    }
                                                    arrayList12.add(d);
                                                    it15 = it2;
                                                    it14 = it;
                                                }
                                                Iterator it16 = it14;
                                                while ((!arrayList12.isEmpty()) && AbstractC2396Xa2.p((CharSequence) SK.S(arrayList12))) {
                                                    arrayList12.remove(arrayList12.size() - 1);
                                                }
                                                if (!arrayList12.isEmpty()) {
                                                    arrayList11.add(SK.R(arrayList12, " | ", null, null, BR.l0, 30));
                                                }
                                                it14 = it16;
                                            }
                                            R = SK.R(arrayList11, "\n", null, null, null, 62);
                                            if (R != null) {
                                            }
                                            str4 = null;
                                            str3 = str4;
                                        }
                                        R = null;
                                        if (R != null) {
                                        }
                                        str4 = null;
                                        str3 = str4;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    enumC7579tT = enumC7579tT2;
                                }
                            } catch (Exception unused) {
                                str3 = null;
                                if (str3 == null) {
                                }
                            }
                        } catch (Exception unused2) {
                            enumC7579tT = enumC7579tT2;
                            str3 = null;
                            if (str3 == null) {
                            }
                        }
                    } else {
                        if (C2 == 3) {
                            try {
                                rk1 = AbstractC1250Ma0.k(file);
                            } catch (Throwable th5) {
                                rk1 = new RK1(th5);
                            }
                            if (rk1 instanceof RK1) {
                                rk1 = null;
                            }
                            String str23 = (String) rk1;
                            if (str23 != null && (obj3 = AbstractC1564Pa2.s0(str23).toString()) != null) {
                                str4 = obj3.length() == 0 ? null : obj3;
                                enumC7579tT = enumC7579tT2;
                                str3 = str4;
                            }
                        }
                        enumC7579tT = enumC7579tT2;
                        str4 = null;
                        str3 = str4;
                    }
                    if (str3 == null) {
                        return new C5354kZ(file.getName());
                    }
                    int C5 = AbstractC8195vw.C(g2);
                    if (C5 == 1) {
                        str6 = "excel";
                    } else if (C5 == 2) {
                        str6 = "powerpoint";
                    } else if (C5 != 3) {
                        C6534pH1 c6534pH1 = YY.a;
                        ArrayList a = YY.a(AbstractC1564Pa2.o0(file.getName(), "."));
                        if (!a.isEmpty()) {
                            Iterator it17 = a.iterator();
                            while (it17.hasNext()) {
                                if (g.contains((String) it17.next())) {
                                    z = true;
                                    break;
                                }
                            }
                        }
                        z = false;
                        str6 = z ? "resume" : "word";
                    } else {
                        str6 = "text";
                    }
                    if (!AbstractC2396Xa2.p(str2)) {
                        str8 = str6;
                        obj2 = AbstractC1564Pa2.s0(str2).toString();
                        A = C8356wZ2.A(str3);
                        A2 = C8356wZ2.A(obj2);
                        if (A.size() * A2.size() <= 400000) {
                            LinkedHashMap linkedHashMap = new LinkedHashMap(VS2.n(new C3007bC(1, A)));
                            ArrayList arrayList13 = new ArrayList();
                            Iterator it18 = A2.iterator();
                            while (it18.hasNext()) {
                                String str24 = (String) it18.next();
                                Integer num = (Integer) linkedHashMap.get(str24);
                                int intValue = num != null ? num.intValue() : 0;
                                if (intValue > 0) {
                                    linkedHashMap.put(str24, Integer.valueOf(intValue - 1));
                                } else {
                                    arrayList13.add(str24);
                                }
                            }
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap(VS2.n(new C6354oZ(A2, 0)));
                            ArrayList arrayList14 = new ArrayList();
                            Iterator it19 = A.iterator();
                            while (it19.hasNext()) {
                                String str25 = (String) it19.next();
                                Integer num2 = (Integer) linkedHashMap2.get(str25);
                                int intValue2 = num2 != null ? num2.intValue() : 0;
                                if (intValue2 > 0) {
                                    linkedHashMap2.put(str25, Integer.valueOf(intValue2 - 1));
                                } else {
                                    arrayList14.add(str25);
                                }
                            }
                            c3099bZ = new C3099bZ(arrayList13, arrayList14);
                        } else {
                            int size = A.size() + 1;
                            int[][] iArr = new int[size];
                            for (int i6 = 0; i6 < size; i6++) {
                                iArr[i6] = new int[A2.size() + 1];
                            }
                            int size2 = A.size() - 1;
                            if (size2 >= 0) {
                                while (true) {
                                    int i7 = size2 - 1;
                                    int size3 = A2.size() - 1;
                                    if (size3 >= 0) {
                                        while (true) {
                                            int i8 = size3 - 1;
                                            iArr[size2][size3] = TX2.b(A.get(size2), A2.get(size3)) ? iArr[size2 + 1][size3 + 1] + 1 : Math.max(iArr[size2 + 1][size3], iArr[size2][size3 + 1]);
                                            if (i8 < 0) {
                                                break;
                                            }
                                            size3 = i8;
                                        }
                                    }
                                    if (i7 < 0) {
                                        break;
                                    }
                                    size2 = i7;
                                }
                            }
                            ArrayList arrayList15 = new ArrayList();
                            ArrayList arrayList16 = new ArrayList();
                            int i9 = 0;
                            int i10 = 0;
                            while (i9 < A.size() && i10 < A2.size()) {
                                if (TX2.b(A.get(i9), A2.get(i10))) {
                                    i9++;
                                    i10++;
                                } else {
                                    int i11 = i9 + 1;
                                    int i12 = i10 + 1;
                                    if (iArr[i11][i10] >= iArr[i9][i12]) {
                                        arrayList16.add(A.get(i9));
                                        i9 = i11;
                                    } else {
                                        arrayList15.add(A2.get(i10));
                                        i10 = i12;
                                    }
                                }
                            }
                            while (i9 < A.size()) {
                                arrayList16.add(A.get(i9));
                                i9++;
                            }
                            while (i10 < A2.size()) {
                                arrayList15.add(A2.get(i10));
                                i10++;
                            }
                            c3099bZ = new C3099bZ(arrayList15, arrayList16);
                        }
                        if (!(!c3099bZ.a.isEmpty() && c3099bZ.b.isEmpty())) {
                            return new C5103jZ(file2.getName());
                        }
                        try {
                            C2848aZ c2848aZ = c8103vZ2.b;
                            C5480l4 c5480l4 = new C5480l4(c8103vZ2, str8, file2, obj2, 8);
                            c2848aZ.getClass();
                            C2848aZ.l(file2, c5480l4);
                            return new C3600dZ(file2.getName(), c3099bZ, c8103vZ2.i(file2, h(file2)));
                        } catch (Exception e5) {
                            String name2 = file2.getName();
                            String message = e5.getMessage();
                            if (message == null) {
                                message = e5.getClass().getSimpleName();
                            }
                            return new C5604lZ(name2, message);
                        }
                    }
                    if (AbstractC2396Xa2.p(str)) {
                        return new C3850eZ(file.getName());
                    }
                    String name3 = file.getName();
                    String obj8 = AbstractC1564Pa2.s0(AbstractC1564Pa2.n0(name3, '.', name3).replace('-', ' ')).toString();
                    String obj9 = AbstractC1564Pa2.s0(str).toString();
                    c7603tZ2.Q = c8103vZ2;
                    c7603tZ2.R = file2;
                    c7603tZ2.S = str3;
                    c7603tZ2.T = str6;
                    c7603tZ2.W = 1;
                    Object M = c8103vZ2.c.M(str6, obj8, str3, obj9, c7603tZ2);
                    EnumC7579tT enumC7579tT3 = enumC7579tT;
                    if (M == enumC7579tT3) {
                        return enumC7579tT3;
                    }
                    str7 = str3;
                    obj4 = M;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    String str26 = c7603tZ2.T;
                    String str27 = c7603tZ2.S;
                    File file3 = c7603tZ2.R;
                    C8103vZ c8103vZ3 = c7603tZ2.Q;
                    LX2.c(obj4);
                    str6 = str26;
                    str7 = str27;
                    file2 = file3;
                    c8103vZ2 = c8103vZ3;
                }
                qy = (QY) obj4;
                if (!TX2.b(qy, OY.b)) {
                    return new C4352gZ(file2.getName());
                }
                if (TX2.b(qy, OY.a)) {
                    return new C5854mZ(file2.getName());
                }
                if (!(qy instanceof PY)) {
                    throw new RuntimeException();
                }
                List S = AbstractC1564Pa2.S(((PY) qy).a);
                ArrayList arrayList17 = new ArrayList();
                for (Object obj10 : S) {
                    if (!AbstractC2396Xa2.u(AbstractC1564Pa2.s0((String) obj10).toString(), "```", false)) {
                        arrayList17.add(obj10);
                    }
                }
                String obj11 = AbstractC1564Pa2.s0(SK.R(arrayList17, "\n", null, null, null, 62)).toString();
                if (AbstractC2396Xa2.p(obj11)) {
                    return new C5854mZ(file2.getName());
                }
                obj2 = obj11;
                str8 = str6;
                str3 = str7;
                A = C8356wZ2.A(str3);
                A2 = C8356wZ2.A(obj2);
                if (A.size() * A2.size() <= 400000) {
                }
                if (!(!c3099bZ.a.isEmpty() && c3099bZ.b.isEmpty())) {
                }
            }
        }
        c7603tZ = new C7603tZ(c8103vZ2, cs);
        C7603tZ c7603tZ22 = c7603tZ;
        Object obj42 = c7603tZ22.U;
        EnumC7579tT enumC7579tT22 = EnumC7579tT.N;
        i = c7603tZ22.W;
        if (i != 0) {
        }
        qy = (QY) obj42;
        if (!TX2.b(qy, OY.b)) {
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x031b, code lost:
    
        if (r10.equals("word") == false) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0356, code lost:
    
        r9 = j(r13, r12);
        r10 = new java.lang.StringBuilder();
        r9 = r9.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0367, code lost:
    
        if (r9.hasNext() == false) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0369, code lost:
    
        r12 = (defpackage.AbstractC7391si1) r9.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0373, code lost:
    
        if ((r12 instanceof defpackage.C7141ri1) == false) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0385, code lost:
    
        if ((r12 instanceof defpackage.C6392oi1) == false) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x039a, code lost:
    
        if ((r12 instanceof defpackage.C6642pi1) == false) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x03b8, code lost:
    
        if ((r12 instanceof defpackage.C6142ni1) == false) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x03ca, code lost:
    
        if ((r12 instanceof defpackage.C6892qi1) == false) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x03cc, code lost:
    
        defpackage.AbstractC1815Rl1.k("<w:p><w:r><w:t xml:space=\"preserve\">", defpackage.EO2.b(((defpackage.C6892qi1) r12).a), "</w:t></w:r></w:p>", r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x03ba, code lost:
    
        defpackage.AbstractC1815Rl1.k("<w:p><w:r><w:t xml:space=\"preserve\">•  ", defpackage.EO2.b(((defpackage.C6142ni1) r12).a), "</w:t></w:r></w:p>", r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x039c, code lost:
    
        r12 = (defpackage.C6642pi1) r12;
        r10.append(defpackage.AT0.i("<w:p><w:r><w:rPr><w:b/></w:rPr><w:t xml:space=\"preserve\">", defpackage.EO2.b(r12.a), " :  </w:t></w:r><w:r><w:t xml:space=\"preserve\">", defpackage.EO2.b(r12.b), "</w:t></w:r></w:p>"));
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x0387, code lost:
    
        r12 = (defpackage.C6392oi1) r12;
        r12.getClass();
        defpackage.AbstractC1815Rl1.k("<w:p><w:pPr><w:spacing w:before=\"160\" w:after=\"60\"/><w:pBdr><w:bottom w:val=\"single\" w:sz=\"6\" w:space=\"1\" w:color=\"888888\"/></w:pBdr></w:pPr><w:r><w:rPr><w:b/><w:sz w:val=\"30\"/></w:rPr><w:t xml:space=\"preserve\">", defpackage.EO2.b(r12.a), "</w:t></w:r></w:p>", r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x0375, code lost:
    
        defpackage.AbstractC1815Rl1.k("<w:p><w:pPr><w:jc w:val=\"center\"/><w:spacing w:after=\"120\"/></w:pPr><w:r><w:rPr><w:b/><w:sz w:val=\"40\"/></w:rPr><w:t xml:space=\"preserve\">", defpackage.EO2.b(((defpackage.C7141ri1) r12).a), "</w:t></w:r></w:p>", r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x03da, code lost:
    
        defpackage.EO2.l(r11, new defpackage.C1727Qp1("[Content_Types].xml", "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?><Types xmlns=\"http://schemas.openxmlformats.org/package/2006/content-types\"><Default Extension=\"rels\" ContentType=\"application/vnd.openxmlformats-package.relationships+xml\"/><Default Extension=\"xml\" ContentType=\"application/xml\"/><Override PartName=\"/word/document.xml\" ContentType=\"application/vnd.openxmlformats-officedocument.wordprocessingml.document.main+xml\"/></Types>"), new defpackage.C1727Qp1("_rels/.rels", defpackage.EO2.g("word/document.xml")), new defpackage.C1727Qp1("word/document.xml", defpackage.AbstractC1815Rl1.g("<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?><w:document xmlns:w=\"http://schemas.openxmlformats.org/wordprocessingml/2006/main\"><w:body>", r10.toString(), "<w:sectPr/></w:body></w:document>")));
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x0404, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x0336, code lost:
    
        if (r10.equals("resume") == false) goto L86;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x000b. Please report as an issue. */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void f(C8103vZ c8103vZ, String str, File file, String str2, String str3) {
        switch (str.hashCode()) {
            case -934426579:
                break;
            case 110834:
                if (str.equals("pdf")) {
                    EO2.j(file, j(str3, str2));
                    return;
                }
                AbstractC1250Ma0.o(file, AbstractC1564Pa2.u0(str3).toString() + "\n");
                return;
            case 3655434:
                break;
            case 96948919:
                if (str.equals("excel")) {
                    List S = AbstractC1564Pa2.S(str3);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : S) {
                        if (!AbstractC2396Xa2.p((String) obj)) {
                            arrayList.add(obj);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList(UK.t(arrayList, 10));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        List e0 = AbstractC1564Pa2.e0((String) it.next(), new String[]{"|", "\t"});
                        ArrayList arrayList3 = new ArrayList(UK.t(e0, 10));
                        Iterator it2 = e0.iterator();
                        while (it2.hasNext()) {
                            AbstractC8195vw.w((String) it2.next(), arrayList3);
                        }
                        arrayList2.add(arrayList3);
                    }
                    EO2.k(file, str2, arrayList2);
                    return;
                }
                AbstractC1250Ma0.o(file, AbstractC1564Pa2.u0(str3).toString() + "\n");
                return;
            case 456501163:
                if (str.equals("powerpoint")) {
                    ArrayList arrayList4 = new ArrayList();
                    Iterator it3 = new C6534pH1("(?m)^\\s*---\\s*$").h(0, str3).iterator();
                    while (it3.hasNext()) {
                        List S2 = AbstractC1564Pa2.S((String) it3.next());
                        ArrayList arrayList5 = new ArrayList(UK.t(S2, 10));
                        Iterator it4 = S2.iterator();
                        while (it4.hasNext()) {
                            AbstractC8195vw.w((String) it4.next(), arrayList5);
                        }
                        ArrayList arrayList6 = new ArrayList();
                        Iterator it5 = arrayList5.iterator();
                        while (it5.hasNext()) {
                            Object next = it5.next();
                            if (((String) next).length() > 0) {
                                arrayList6.add(next);
                            }
                        }
                        if (!arrayList6.isEmpty()) {
                            String obj2 = AbstractC1564Pa2.s0(AbstractC1564Pa2.X("# ", (String) SK.K(arrayList6))).toString();
                            List F = SK.F(arrayList6, 1);
                            ArrayList arrayList7 = new ArrayList(UK.t(F, 10));
                            Iterator it6 = F.iterator();
                            while (it6.hasNext()) {
                                arrayList7.add(AbstractC1564Pa2.s0(AbstractC1564Pa2.X("* ", AbstractC1564Pa2.X("- ", (String) it6.next()))).toString());
                            }
                            arrayList4.add(new C7641ti1(obj2, arrayList7));
                        }
                    }
                    boolean isEmpty = arrayList4.isEmpty();
                    Collection collection = arrayList4;
                    if (isEmpty) {
                        collection = Collections.singletonList(new C7641ti1("Presentation", H30.N));
                    }
                    ArrayList arrayList8 = new ArrayList();
                    StringBuilder sb = new StringBuilder("<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?><Types xmlns=\"http://schemas.openxmlformats.org/package/2006/content-types\"><Default Extension=\"rels\" ContentType=\"application/vnd.openxmlformats-package.relationships+xml\"/><Default Extension=\"xml\" ContentType=\"application/xml\"/><Override PartName=\"/ppt/presentation.xml\" ContentType=\"application/vnd.openxmlformats-officedocument.presentationml.presentation.main+xml\"/><Override PartName=\"/ppt/slideMasters/slideMaster1.xml\" ContentType=\"application/vnd.openxmlformats-officedocument.presentationml.slideMaster+xml\"/><Override PartName=\"/ppt/slideLayouts/slideLayout1.xml\" ContentType=\"application/vnd.openxmlformats-officedocument.presentationml.slideLayout+xml\"/><Override PartName=\"/ppt/theme/theme1.xml\" ContentType=\"application/vnd.openxmlformats-officedocument.theme+xml\"/>");
                    C8954yy0 it7 = TK.k(collection).iterator();
                    while (it7.P) {
                        AbstractC8232w42.m("<Override PartName=\"/ppt/slides/slide", it7.a() + 1, ".xml\" ContentType=\"application/vnd.openxmlformats-officedocument.presentationml.slide+xml\"/>", sb);
                    }
                    sb.append("</Types>");
                    arrayList8.add(new C1727Qp1("[Content_Types].xml", sb.toString()));
                    arrayList8.add(new C1727Qp1("_rels/.rels", EO2.g("ppt/presentation.xml")));
                    StringBuilder sb2 = new StringBuilder("<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?><p:presentation xmlns:a=\"http://schemas.openxmlformats.org/drawingml/2006/main\" xmlns:r=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships\" xmlns:p=\"http://schemas.openxmlformats.org/presentationml/2006/main\"><p:sldMasterIdLst><p:sldMasterId id=\"2147483648\" r:id=\"rId1\"/></p:sldMasterIdLst><p:sldIdLst>");
                    C8954yy0 it8 = TK.k(collection).iterator();
                    while (it8.P) {
                        int a = it8.a();
                        sb2.append(AbstractC6454oy.e(a + MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE, a + 2, "<p:sldId id=\"", "\" r:id=\"rId", "\"/>"));
                    }
                    sb2.append("</p:sldIdLst><p:sldSz cx=\"9144000\" cy=\"6858000\" type=\"screen4x3\"/><p:notesSz cx=\"6858000\" cy=\"9144000\"/></p:presentation>");
                    String sb3 = sb2.toString();
                    StringBuilder sb4 = new StringBuilder("<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?><Relationships xmlns=\"http://schemas.openxmlformats.org/package/2006/relationships\"><Relationship Id=\"rId1\" Type=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships/slideMaster\" Target=\"slideMasters/slideMaster1.xml\"/>");
                    C8954yy0 it9 = TK.k(collection).iterator();
                    while (it9.P) {
                        int a2 = it9.a();
                        sb4.append(AbstractC6454oy.e(a2 + 2, a2 + 1, "<Relationship Id=\"rId", "\" Type=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships/slide\" Target=\"slides/slide", ".xml\"/>"));
                    }
                    sb4.append("</Relationships>");
                    String sb5 = sb4.toString();
                    arrayList8.add(new C1727Qp1("ppt/presentation.xml", sb3));
                    arrayList8.add(new C1727Qp1("ppt/_rels/presentation.xml.rels", sb5));
                    arrayList8.add(new C1727Qp1("ppt/theme/theme1.xml", "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?><a:theme xmlns:a=\"http://schemas.openxmlformats.org/drawingml/2006/main\" name=\"Office\"><a:themeElements><a:clrScheme name=\"Office\"><a:dk1><a:sysClr val=\"windowText\" lastClr=\"000000\"/></a:dk1><a:lt1><a:sysClr val=\"window\" lastClr=\"FFFFFF\"/></a:lt1><a:dk2><a:srgbClr val=\"44546A\"/></a:dk2><a:lt2><a:srgbClr val=\"E7E6E6\"/></a:lt2><a:accent1><a:srgbClr val=\"4472C4\"/></a:accent1><a:accent2><a:srgbClr val=\"ED7D31\"/></a:accent2><a:accent3><a:srgbClr val=\"A5A5A5\"/></a:accent3><a:accent4><a:srgbClr val=\"FFC000\"/></a:accent4><a:accent5><a:srgbClr val=\"5B9BD5\"/></a:accent5><a:accent6><a:srgbClr val=\"70AD47\"/></a:accent6><a:hlink><a:srgbClr val=\"0563C1\"/></a:hlink><a:folHlink><a:srgbClr val=\"954F72\"/></a:folHlink></a:clrScheme><a:fontScheme name=\"Office\"><a:majorFont><a:latin typeface=\"Calibri Light\"/><a:ea typeface=\"\"/><a:cs typeface=\"\"/></a:majorFont><a:minorFont><a:latin typeface=\"Calibri\"/><a:ea typeface=\"\"/><a:cs typeface=\"\"/></a:minorFont></a:fontScheme><a:fmtScheme name=\"Office\"><a:fillStyleLst><a:solidFill><a:schemeClr val=\"phClr\"/></a:solidFill><a:solidFill><a:schemeClr val=\"phClr\"/></a:solidFill><a:solidFill><a:schemeClr val=\"phClr\"/></a:solidFill></a:fillStyleLst><a:lnStyleLst><a:ln w=\"6350\"><a:solidFill><a:schemeClr val=\"phClr\"/></a:solidFill></a:ln><a:ln w=\"12700\"><a:solidFill><a:schemeClr val=\"phClr\"/></a:solidFill></a:ln><a:ln w=\"19050\"><a:solidFill><a:schemeClr val=\"phClr\"/></a:solidFill></a:ln></a:lnStyleLst><a:effectStyleLst><a:effectStyle><a:effectLst/></a:effectStyle><a:effectStyle><a:effectLst/></a:effectStyle><a:effectStyle><a:effectLst/></a:effectStyle></a:effectStyleLst><a:bgFillStyleLst><a:solidFill><a:schemeClr val=\"phClr\"/></a:solidFill><a:solidFill><a:schemeClr val=\"phClr\"/></a:solidFill><a:solidFill><a:schemeClr val=\"phClr\"/></a:solidFill></a:bgFillStyleLst></a:fmtScheme></a:themeElements></a:theme>"));
                    arrayList8.add(new C1727Qp1("ppt/slideMasters/slideMaster1.xml", "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?><p:sldMaster xmlns:a=\"http://schemas.openxmlformats.org/drawingml/2006/main\" xmlns:r=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships\" xmlns:p=\"http://schemas.openxmlformats.org/presentationml/2006/main\"><p:cSld><p:spTree><p:nvGrpSpPr><p:cNvPr id=\"1\" name=\"\"/><p:cNvGrpSpPr/><p:nvPr/></p:nvGrpSpPr><p:grpSpPr/></p:spTree></p:cSld><p:clrMap bg1=\"lt1\" tx1=\"dk1\" bg2=\"lt2\" tx2=\"dk2\" accent1=\"accent1\" accent2=\"accent2\" accent3=\"accent3\" accent4=\"accent4\" accent5=\"accent5\" accent6=\"accent6\" hlink=\"hlink\" folHlink=\"folHlink\"/><p:sldLayoutIdLst><p:sldLayoutId id=\"2147483649\" r:id=\"rId1\"/></p:sldLayoutIdLst></p:sldMaster>"));
                    arrayList8.add(new C1727Qp1("ppt/slideMasters/_rels/slideMaster1.xml.rels", "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?><Relationships xmlns=\"http://schemas.openxmlformats.org/package/2006/relationships\"><Relationship Id=\"rId1\" Type=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships/slideLayout\" Target=\"../slideLayouts/slideLayout1.xml\"/><Relationship Id=\"rId2\" Type=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships/theme\" Target=\"../theme/theme1.xml\"/></Relationships>"));
                    arrayList8.add(new C1727Qp1("ppt/slideLayouts/slideLayout1.xml", "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?><p:sldLayout xmlns:a=\"http://schemas.openxmlformats.org/drawingml/2006/main\" xmlns:r=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships\" xmlns:p=\"http://schemas.openxmlformats.org/presentationml/2006/main\" type=\"blank\" preserve=\"1\"><p:cSld name=\"Blank\"><p:spTree><p:nvGrpSpPr><p:cNvPr id=\"1\" name=\"\"/><p:cNvGrpSpPr/><p:nvPr/></p:nvGrpSpPr><p:grpSpPr/></p:spTree></p:cSld><p:clrMapOvr><a:masterClrMapping/></p:clrMapOvr></p:sldLayout>"));
                    arrayList8.add(new C1727Qp1("ppt/slideLayouts/_rels/slideLayout1.xml.rels", "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?><Relationships xmlns=\"http://schemas.openxmlformats.org/package/2006/relationships\"><Relationship Id=\"rId1\" Type=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships/slideMaster\" Target=\"../slideMasters/slideMaster1.xml\"/></Relationships>"));
                    int i = 0;
                    for (Object obj3 : collection) {
                        int i2 = i + 1;
                        if (i < 0) {
                            TK.s();
                            throw null;
                        }
                        C7641ti1 c7641ti1 = (C7641ti1) obj3;
                        String i3 = AbstractC5894mj.i("ppt/slides/slide", i2, ".xml");
                        StringBuilder sb6 = new StringBuilder("<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?><p:sld xmlns:a=\"http://schemas.openxmlformats.org/drawingml/2006/main\" xmlns:r=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships\" xmlns:p=\"http://schemas.openxmlformats.org/presentationml/2006/main\"><p:cSld><p:spTree><p:nvGrpSpPr><p:cNvPr id=\"1\" name=\"\"/><p:cNvGrpSpPr/><p:nvPr/></p:nvGrpSpPr><p:grpSpPr/><p:sp><p:nvSpPr><p:cNvPr id=\"2\" name=\"Title\"/><p:cNvSpPr txBox=\"1\"/><p:nvPr/></p:nvSpPr><p:spPr><a:xfrm><a:off x=\"685800\" y=\"457200\"/><a:ext cx=\"7772400\" cy=\"1143000\"/></a:xfrm><a:prstGeom prst=\"rect\"><a:avLst/></a:prstGeom></p:spPr><p:txBody><a:bodyPr/><a:p><a:r><a:rPr lang=\"en-US\" sz=\"3200\" b=\"1\"/>");
                        sb6.append("<a:t>" + EO2.b(c7641ti1.a) + "</a:t></a:r></a:p></p:txBody></p:sp>");
                        sb6.append("<p:sp><p:nvSpPr><p:cNvPr id=\"3\" name=\"Content\"/><p:cNvSpPr txBox=\"1\"/><p:nvPr/></p:nvSpPr><p:spPr><a:xfrm><a:off x=\"685800\" y=\"1700200\"/><a:ext cx=\"7772400\" cy=\"4400000\"/></a:xfrm><a:prstGeom prst=\"rect\"><a:avLst/></a:prstGeom></p:spPr><p:txBody><a:bodyPr/>");
                        List<String> list = c7641ti1.b;
                        if (list.isEmpty()) {
                            sb6.append("<a:p/>");
                        } else {
                            for (String str4 : list) {
                                sb6.append("<a:p><a:pPr marL=\"285750\" indent=\"-285750\"><a:buFont typeface=\"Arial\"/><a:buChar char=\"•\"/></a:pPr>");
                                AbstractC1815Rl1.k("<a:r><a:rPr lang=\"en-US\" sz=\"1800\"/><a:t>", EO2.b(str4), "</a:t></a:r></a:p>", sb6);
                            }
                        }
                        sb6.append("</p:txBody></p:sp></p:spTree></p:cSld></p:sld>");
                        arrayList8.add(new C1727Qp1(i3, sb6.toString()));
                        arrayList8.add(new C1727Qp1("ppt/slides/_rels/slide" + i2 + ".xml.rels", "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?><Relationships xmlns=\"http://schemas.openxmlformats.org/package/2006/relationships\"><Relationship Id=\"rId1\" Type=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships/slideLayout\" Target=\"../slideLayouts/slideLayout1.xml\"/></Relationships>"));
                        i = i2;
                    }
                    C1727Qp1[] c1727Qp1Arr = (C1727Qp1[]) arrayList8.toArray(new C1727Qp1[0]);
                    EO2.l(file, (C1727Qp1[]) Arrays.copyOf(c1727Qp1Arr, c1727Qp1Arr.length));
                    return;
                }
                AbstractC1250Ma0.o(file, AbstractC1564Pa2.u0(str3).toString() + "\n");
                return;
            default:
                AbstractC1250Ma0.o(file, AbstractC1564Pa2.u0(str3).toString() + "\n");
                return;
        }
    }

    public static JSONObject g(AbstractC6104nZ abstractC6104nZ) {
        JSONObject s = AbstractC8195vw.s("success", "message", abstractC6104nZ.a(), abstractC6104nZ.a);
        String str = abstractC6104nZ.b;
        if (str != null && !AbstractC2396Xa2.p(str)) {
            s.put("_reason", str);
        }
        return s;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003e A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String h(File file) {
        String lowerCase = AbstractC1250Ma0.g(file).toLowerCase(Locale.ROOT);
        switch (lowerCase.hashCode()) {
            case 110834:
                return !lowerCase.equals("pdf") ? "*/*" : "application/pdf";
            case 3088960:
                if (lowerCase.equals("docx")) {
                    return "application/vnd.openxmlformats-officedocument.wordprocessingml.document";
                }
                break;
            case 3447940:
                if (lowerCase.equals("pptx")) {
                    return "application/vnd.openxmlformats-officedocument.presentationml.presentation";
                }
                break;
            case 3682393:
                if (lowerCase.equals("xlsx")) {
                    return "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet";
                }
                break;
        }
    }

    public static ArrayList j(String str, String str2) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        List S = AbstractC1564Pa2.S(str);
        if (!S.isEmpty()) {
            Iterator it = S.iterator();
            while (it.hasNext()) {
                if (AbstractC2396Xa2.u(AbstractC1564Pa2.s0((String) it.next()).toString(), "# ", false)) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        if ((!AbstractC2396Xa2.p(str2)) && !z) {
            arrayList.add(new C7141ri1(str2));
        }
        Iterator it2 = AbstractC1564Pa2.S(str).iterator();
        while (it2.hasNext()) {
            String obj = AbstractC1564Pa2.s0((String) it2.next()).toString();
            if (obj.length() != 0) {
                if (AbstractC2396Xa2.u(obj, "## ", false)) {
                    arrayList.add(new C6392oi1(AbstractC1564Pa2.s0(AbstractC1564Pa2.X("## ", obj)).toString()));
                } else if (AbstractC2396Xa2.u(obj, "# ", false)) {
                    arrayList.add(new C7141ri1(AbstractC1564Pa2.s0(AbstractC1564Pa2.X("# ", obj)).toString()));
                } else if (AbstractC2396Xa2.u(obj, "- ", false) || AbstractC2396Xa2.u(obj, "* ", false)) {
                    arrayList.add(new C6142ni1(AbstractC1564Pa2.s0(AbstractC1564Pa2.A(2, obj)).toString()));
                } else {
                    C3577dT0 d = f.d(obj);
                    if (d != null) {
                        arrayList.add(new C6642pi1(AbstractC1564Pa2.s0((String) ((C3076bT0) d.a()).get(1)).toString(), AbstractC1564Pa2.s0((String) ((C3076bT0) d.a()).get(2)).toString()));
                    } else {
                        arrayList.add(new C6892qi1(obj));
                    }
                }
            }
        }
        return arrayList;
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List a() {
        return this.d;
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List b() {
        return TK.m(C0573Fm2.a("create_document"), C0573Fm2.a("update_document"), C0573Fm2.a("open_document"), C0573Fm2.a("list_documents"), C0573Fm2.a("read_document"));
    }

    @Override // defpackage.InterfaceC6659pm2
    public final Object c(String str, JSONObject jSONObject, CS cs) {
        return KX2.h(AbstractC7349sY.b, new C7353sZ(str, this, jSONObject, null), cs);
    }

    public final boolean i(File file, String str) {
        try {
            Context context = this.a;
            C2848aZ c2848aZ = this.b;
            c2848aZ.getClass();
            context.startActivity(new Intent("android.intent.action.VIEW").setDataAndType(c2848aZ.j(file), str).addFlags(268435457));
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
