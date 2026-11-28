package defpackage;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import org.json.JSONObject;

/* renamed from: sZ, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7353sZ extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ String S;
    public final /* synthetic */ C8103vZ T;
    public final /* synthetic */ JSONObject U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7353sZ(String str, C8103vZ c8103vZ, JSONObject jSONObject, CS cs) {
        super(2, cs);
        this.S = str;
        this.T = c8103vZ;
        this.U = jSONObject;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7353sZ) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C7353sZ(this.S, this.T, this.U, cs);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0093, code lost:
    
        if (r2.equals("document") == false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0102, code lost:
    
        r3 = "word";
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x009d, code lost:
    
        if (r2.equals("presentation") == false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x011f, code lost:
    
        r3 = "powerpoint";
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a5, code lost:
    
        if (r2.equals("powerpoint") == false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00af, code lost:
    
        if (r2.equals("sheet") == false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0134, code lost:
    
        r3 = "excel";
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00b7, code lost:
    
        if (r2.equals("excel") == false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00c1, code lost:
    
        if (r2.equals("xlsx") == false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00c9, code lost:
    
        if (r2.equals("word") == false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00d3, code lost:
    
        if (r2.equals("pptx") == false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00db, code lost:
    
        if (r2.equals("docx") == false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00e4, code lost:
    
        if (r2.equals("xls") == false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00ed, code lost:
    
        if (r2.equals("ppt") == false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00f6, code lost:
    
        if (r2.equals("pdf") == false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00ff, code lost:
    
        if (r2.equals("doc") == false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x010a, code lost:
    
        if (r2.equals("cv") == false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0128, code lost:
    
        r3 = "resume";
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0113, code lost:
    
        if (r2.equals("biodata") == false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x011c, code lost:
    
        if (r2.equals("slides") == false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0125, code lost:
    
        if (r2.equals("resume") == false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0130, code lost:
    
        if (r2.equals("spreadsheet") == false) goto L75;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:16:0x0044. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0756  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x071f  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0525 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0517 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:331:0x0616 A[LOOP:15: B:329:0x0610->B:331:0x0616, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x071c  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x074c  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0800 A[RETURN] */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r10v6, types: [java.util.List, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r2v57, types: [java.lang.Object] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        JSONObject s;
        ?? arrayList;
        C8103vZ c8103vZ;
        EnumC7579tT enumC7579tT;
        String str;
        C2848aZ c2848aZ;
        ArrayList arrayList2;
        String str2;
        AbstractC6104nZ abstractC6104nZ;
        Object xy;
        UY uy;
        Iterator it;
        int i;
        String str3;
        C2848aZ c2848aZ2;
        UY uy2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        String str4;
        C2848aZ c2848aZ3;
        UY uy3;
        ArrayList arrayList5;
        int i2;
        String str5;
        int i3;
        Object obj2;
        Object obj3;
        AbstractC6104nZ abstractC6104nZ2;
        AbstractC6104nZ abstractC6104nZ3;
        Object b;
        EnumC7579tT enumC7579tT2;
        JSONObject s2;
        String str6;
        Object b2;
        EnumC7579tT enumC7579tT3 = EnumC7579tT.N;
        int i4 = this.R;
        if (i4 == 0) {
            LX2.c(obj);
            String str7 = this.S;
            int hashCode = str7.hashCode();
            String str8 = "|";
            C8103vZ c8103vZ2 = this.T;
            JSONObject jSONObject = this.U;
            switch (hashCode) {
                case -1223471248:
                    if (str7.equals("open_document")) {
                        String string = jSONObject.getString("name");
                        File c = c8103vZ2.b.c(string);
                        s = c == null ? AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", string, "' naam ka document nahi mila."), false) : c8103vZ2.i(c, C8103vZ.h(c)) ? AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", c.getName(), "' khol diya."), true) : AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", c.getName(), "' open nahi ho paya."), false);
                        return s;
                    }
                    return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str7), false);
                case -381988777:
                    if (str7.equals("list_documents")) {
                        List k = c8103vZ2.b.k();
                        ArrayList arrayList6 = new ArrayList(UK.t(k, 10));
                        Iterator it2 = k.iterator();
                        while (it2.hasNext()) {
                            arrayList6.add(((File) it2.next()).getName());
                        }
                        List j0 = SK.j0(arrayList6);
                        s = j0.isEmpty() ? AbstractC8195vw.s("success", "message", "Abhi koi document nahi banaya.", true) : AbstractC8195vw.s("success", "message", "Documents:\n".concat(SK.R(j0, "\n", null, null, BR.p0, 30)), true);
                        return s;
                    }
                    return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str7), false);
                case 153787345:
                    if (str7.equals("update_document")) {
                        String optString = jSONObject.optString("name");
                        String optString2 = jSONObject.optString("instructions");
                        String optString3 = jSONObject.optString("content");
                        this.R = 2;
                        C2848aZ c2848aZ4 = c8103vZ2.b;
                        List<File> k0 = SK.k0(c2848aZ4.k(), new IT(8));
                        ArrayList arrayList7 = new ArrayList(UK.t(k0, 10));
                        for (File file : k0) {
                            arrayList7.add(new TY(file.lastModified(), file.getName()));
                            enumC7579tT3 = enumC7579tT3;
                        }
                        EnumC7579tT enumC7579tT4 = enumC7579tT3;
                        C6534pH1 c6534pH1 = YY.a;
                        boolean isEmpty = arrayList7.isEmpty();
                        UY uy4 = UY.b;
                        if (isEmpty) {
                            str = optString;
                            c2848aZ = c2848aZ4;
                            uy = uy4;
                            xy = uy;
                        } else {
                            List k02 = SK.k0(arrayList7, new IT(7));
                            String obj4 = AbstractC1564Pa2.s0(optString).toString();
                            if (obj4.length() > 0) {
                                String t0 = AbstractC1564Pa2.t0(AbstractC1815Rl1.l("[^\\p{L}\\p{N}\\p{M}]+", AbstractC1564Pa2.s0(AbstractC1564Pa2.n0(obj4, '.', obj4)).toString().toLowerCase(Locale.ROOT), "-"), '-');
                                String str9 = t0.length() != 0 ? t0 : "document";
                                Iterator it3 = k02.iterator();
                                while (true) {
                                    if (it3.hasNext()) {
                                        obj2 = it3.next();
                                        if (AbstractC2396Xa2.o(((TY) obj2).a, obj4)) {
                                        }
                                    } else {
                                        obj2 = null;
                                    }
                                }
                                TY ty = (TY) obj2;
                                if (ty != null) {
                                    xy = new WY(ty);
                                } else {
                                    Iterator it4 = k02.iterator();
                                    while (true) {
                                        if (it4.hasNext()) {
                                            obj3 = it4.next();
                                            String str10 = ((TY) obj3).a;
                                            if (AbstractC1564Pa2.n0(str10, '.', str10).equalsIgnoreCase(str9)) {
                                            }
                                        } else {
                                            obj3 = null;
                                        }
                                    }
                                    TY ty2 = (TY) obj3;
                                    if (ty2 != null) {
                                        xy = new WY(ty2);
                                    }
                                }
                                str = optString;
                                c2848aZ = c2848aZ4;
                                uy = uy4;
                            }
                            ArrayList a = YY.a(obj4);
                            ArrayList arrayList8 = new ArrayList();
                            Iterator it5 = a.iterator();
                            while (true) {
                                boolean hasNext = it5.hasNext();
                                Map map = YY.b;
                                if (!hasNext) {
                                    Set t02 = SK.t0(UK.u(arrayList8));
                                    if (t02.isEmpty()) {
                                        arrayList = k02;
                                    } else {
                                        arrayList = new ArrayList();
                                        for (Object obj5 : k02) {
                                            EnumC7579tT enumC7579tT5 = enumC7579tT4;
                                            C8103vZ c8103vZ3 = c8103vZ2;
                                            if (t02.contains(AbstractC1564Pa2.j0(((TY) obj5).a, '.', "").toLowerCase(Locale.ROOT))) {
                                                arrayList.add(obj5);
                                            }
                                            enumC7579tT4 = enumC7579tT5;
                                            c8103vZ2 = c8103vZ3;
                                        }
                                    }
                                    c8103vZ = c8103vZ2;
                                    enumC7579tT = enumC7579tT4;
                                    ArrayList arrayList9 = new ArrayList();
                                    Iterator it6 = a.iterator();
                                    while (it6.hasNext()) {
                                        Object next = it6.next();
                                        String str11 = (String) next;
                                        if (!YY.c.contains(str11) && !map.containsKey(str11)) {
                                            arrayList9.add(next);
                                        }
                                    }
                                    if (arrayList9.isEmpty()) {
                                        TY ty3 = (TY) SK.M(arrayList);
                                        if (ty3 != null) {
                                            xy = new WY(ty3);
                                        } else {
                                            ArrayList arrayList10 = new ArrayList(UK.t(k02, 10));
                                            Iterator it7 = k02.iterator();
                                            while (it7.hasNext()) {
                                                arrayList10.add(((TY) it7.next()).a);
                                            }
                                            xy = new VY(obj4, arrayList10);
                                        }
                                        str = optString;
                                        c2848aZ = c2848aZ4;
                                        uy = uy4;
                                        arrayList2 = arrayList7;
                                        str2 = "|";
                                        abstractC6104nZ = null;
                                        if (xy.equals(uy)) {
                                            abstractC6104nZ2 = C4101fZ.c;
                                        } else if (xy instanceof VY) {
                                            VY vy = (VY) xy;
                                            abstractC6104nZ2 = new C4854iZ(vy.b, (ArrayList) vy.c);
                                        } else if (xy instanceof XY) {
                                            XY xy2 = (XY) xy;
                                            abstractC6104nZ2 = new C3349cZ(xy2.b, (ArrayList) xy2.c);
                                        } else {
                                            if (!(xy instanceof WY)) {
                                                throw new RuntimeException();
                                            }
                                            abstractC6104nZ2 = abstractC6104nZ;
                                        }
                                        if (abstractC6104nZ2 != null) {
                                            b = C8103vZ.g(abstractC6104nZ2);
                                        } else {
                                            WY wy = (WY) xy;
                                            Iterator it8 = SK.k0(c2848aZ.k(), new IT(8)).iterator();
                                            while (true) {
                                                if (it8.hasNext()) {
                                                    ?? next2 = it8.next();
                                                    if (TX2.b(((File) next2).getName(), wy.b.a)) {
                                                        abstractC6104nZ3 = next2;
                                                    }
                                                } else {
                                                    abstractC6104nZ3 = abstractC6104nZ;
                                                }
                                            }
                                            File file2 = (File) abstractC6104nZ3;
                                            if (file2 != null) {
                                                String absolutePath = file2.getAbsolutePath();
                                                String lowerCase = AbstractC1564Pa2.s0(optString2).toString().toLowerCase(Locale.ROOT);
                                                String obj6 = AbstractC1564Pa2.s0(optString3).toString();
                                                String str12 = str2;
                                                StringBuilder o = AbstractC8195vw.o("update|", absolutePath, str12, lowerCase, str12);
                                                o.append(obj6);
                                                b = c8103vZ.e.b(o.toString(), new C7853uZ(c8103vZ, file2, optString2, optString3, null), this);
                                                enumC7579tT2 = enumC7579tT;
                                                if (b == enumC7579tT2) {
                                                    return enumC7579tT2;
                                                }
                                                return (JSONObject) b;
                                            }
                                            ArrayList arrayList11 = arrayList2;
                                            ArrayList arrayList12 = new ArrayList(UK.t(arrayList11, 10));
                                            Iterator it9 = arrayList11.iterator();
                                            while (it9.hasNext()) {
                                                arrayList12.add(((TY) it9.next()).a);
                                            }
                                            b = C8103vZ.g(new C4854iZ(str, arrayList12));
                                        }
                                        enumC7579tT2 = enumC7579tT;
                                        if (b == enumC7579tT2) {
                                        }
                                        return (JSONObject) b;
                                    }
                                    boolean isEmpty2 = arrayList.isEmpty();
                                    List list = arrayList;
                                    if (isEmpty2) {
                                        list = k02;
                                    }
                                    ArrayList arrayList13 = new ArrayList(UK.t(list, 10));
                                    Iterator it10 = list.iterator();
                                    while (true) {
                                        boolean hasNext2 = it10.hasNext();
                                        Map map2 = YY.d;
                                        if (hasNext2) {
                                            TY ty4 = (TY) it10.next();
                                            String str13 = ty4.a;
                                            Iterator it11 = it10;
                                            String str14 = str8;
                                            ArrayList a2 = YY.a(AbstractC1564Pa2.n0(str13, '.', str13).replace('-', ' '));
                                            if (arrayList9.isEmpty()) {
                                                str3 = optString;
                                                c2848aZ2 = c2848aZ4;
                                                uy2 = uy4;
                                                arrayList3 = arrayList7;
                                                i = 0;
                                            } else {
                                                Iterator it12 = arrayList9.iterator();
                                                i = 0;
                                                while (it12.hasNext()) {
                                                    Iterator it13 = it12;
                                                    String str15 = (String) it12.next();
                                                    if (!a2.isEmpty()) {
                                                        Iterator it14 = a2.iterator();
                                                        while (it14.hasNext()) {
                                                            arrayList4 = a2;
                                                            String str16 = (String) it14.next();
                                                            if (TX2.b(str15, str16)) {
                                                                str4 = optString;
                                                                c2848aZ3 = c2848aZ4;
                                                                uy3 = uy4;
                                                                arrayList5 = arrayList7;
                                                            } else {
                                                                str4 = optString;
                                                                String str17 = (String) map2.get(str15);
                                                                arrayList5 = arrayList7;
                                                                if ((str17 == null || !str17.equals(map2.get(str16))) && (str15.length() < 4 || str16.length() < 4 || !(AbstractC2396Xa2.u(str15, str16, false) || AbstractC2396Xa2.u(str16, str15, false)))) {
                                                                    if (str15.length() < 5 || str16.length() < 5 || Math.abs(str15.length() - str16.length()) > 1) {
                                                                        c2848aZ3 = c2848aZ4;
                                                                        uy3 = uy4;
                                                                        str5 = str15;
                                                                    } else {
                                                                        String str18 = str15.length() <= str16.length() ? str15 : str16;
                                                                        str5 = str15;
                                                                        if (str15.length() > str16.length()) {
                                                                            str16 = str5;
                                                                        }
                                                                        c2848aZ3 = c2848aZ4;
                                                                        int i5 = 0;
                                                                        int i6 = 0;
                                                                        int i7 = 0;
                                                                        while (i5 < str18.length() && i6 < str16.length()) {
                                                                            uy3 = uy4;
                                                                            if (str18.charAt(i5) != str16.charAt(i6)) {
                                                                                int i8 = i7 + 1;
                                                                                if (i8 > 1) {
                                                                                    break;
                                                                                }
                                                                                i7 = i8;
                                                                                if (str18.length() != str16.length()) {
                                                                                    i3 = 1;
                                                                                    i6 += i3;
                                                                                    uy4 = uy3;
                                                                                }
                                                                            }
                                                                            i3 = 1;
                                                                            i5++;
                                                                            i6 += i3;
                                                                            uy4 = uy3;
                                                                        }
                                                                        uy3 = uy4;
                                                                        i2 = 1;
                                                                        if ((str18.length() - i5) + (str16.length() - i6) + i7 <= 1) {
                                                                            i += i2;
                                                                            if (i >= 0) {
                                                                                TK.r();
                                                                                throw null;
                                                                            }
                                                                            it12 = it13;
                                                                            arrayList7 = arrayList5;
                                                                            a2 = arrayList4;
                                                                            optString = str4;
                                                                            c2848aZ4 = c2848aZ3;
                                                                            uy4 = uy3;
                                                                        }
                                                                    }
                                                                    arrayList7 = arrayList5;
                                                                    a2 = arrayList4;
                                                                    optString = str4;
                                                                    str15 = str5;
                                                                    c2848aZ4 = c2848aZ3;
                                                                    uy4 = uy3;
                                                                } else {
                                                                    c2848aZ3 = c2848aZ4;
                                                                    uy3 = uy4;
                                                                }
                                                            }
                                                            i2 = 1;
                                                            i += i2;
                                                            if (i >= 0) {
                                                            }
                                                        }
                                                    }
                                                    str4 = optString;
                                                    c2848aZ3 = c2848aZ4;
                                                    uy3 = uy4;
                                                    arrayList5 = arrayList7;
                                                    arrayList4 = a2;
                                                    it12 = it13;
                                                    arrayList7 = arrayList5;
                                                    a2 = arrayList4;
                                                    optString = str4;
                                                    c2848aZ4 = c2848aZ3;
                                                    uy4 = uy3;
                                                }
                                                str3 = optString;
                                                c2848aZ2 = c2848aZ4;
                                                uy2 = uy4;
                                                arrayList3 = arrayList7;
                                            }
                                            arrayList13.add(new C1727Qp1(ty4, Integer.valueOf(i)));
                                            it10 = it11;
                                            str8 = str14;
                                            arrayList7 = arrayList3;
                                            optString = str3;
                                            c2848aZ4 = c2848aZ2;
                                            uy4 = uy2;
                                        } else {
                                            str = optString;
                                            c2848aZ = c2848aZ4;
                                            UY uy5 = uy4;
                                            arrayList2 = arrayList7;
                                            str2 = str8;
                                            abstractC6104nZ = null;
                                            Iterator it15 = arrayList13.iterator();
                                            if (!it15.hasNext()) {
                                                throw new NoSuchElementException();
                                            }
                                            int intValue = ((Number) ((C1727Qp1) it15.next()).O).intValue();
                                            while (it15.hasNext()) {
                                                int intValue2 = ((Number) ((C1727Qp1) it15.next()).O).intValue();
                                                if (intValue < intValue2) {
                                                    intValue = intValue2;
                                                }
                                            }
                                            if (intValue == 0) {
                                                ArrayList arrayList14 = new ArrayList();
                                                for (Object obj7 : list) {
                                                    if (AbstractC1564Pa2.j0(((TY) obj7).a, '.', "").toLowerCase(Locale.ROOT).equals("docx")) {
                                                        arrayList14.add(obj7);
                                                    }
                                                }
                                                if (!arrayList9.isEmpty()) {
                                                    Iterator it16 = arrayList9.iterator();
                                                    while (it16.hasNext()) {
                                                        if (!map2.containsKey((String) it16.next())) {
                                                            ArrayList arrayList15 = new ArrayList(UK.t(k02, 10));
                                                            it = k02.iterator();
                                                            while (it.hasNext()) {
                                                                arrayList15.add(((TY) it.next()).a);
                                                            }
                                                            xy = new VY(obj4, arrayList15);
                                                        }
                                                    }
                                                }
                                                if (arrayList14.size() == 1) {
                                                    xy = new WY((TY) SK.K(arrayList14));
                                                }
                                                ArrayList arrayList152 = new ArrayList(UK.t(k02, 10));
                                                it = k02.iterator();
                                                while (it.hasNext()) {
                                                }
                                                xy = new VY(obj4, arrayList152);
                                            } else {
                                                ArrayList arrayList16 = new ArrayList();
                                                Iterator it17 = arrayList13.iterator();
                                                while (it17.hasNext()) {
                                                    Object next3 = it17.next();
                                                    if (((Number) ((C1727Qp1) next3).O).intValue() == intValue) {
                                                        arrayList16.add(next3);
                                                    }
                                                }
                                                ArrayList arrayList17 = new ArrayList(UK.t(arrayList16, 10));
                                                Iterator it18 = arrayList16.iterator();
                                                while (it18.hasNext()) {
                                                    arrayList17.add((TY) ((C1727Qp1) it18.next()).N);
                                                }
                                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                                Iterator it19 = arrayList17.iterator();
                                                while (it19.hasNext()) {
                                                    Object next4 = it19.next();
                                                    String str19 = ((TY) next4).a;
                                                    String n0 = AbstractC1564Pa2.n0(str19, '.', str19);
                                                    int P = AbstractC1564Pa2.P(n0, '-', 0, 6);
                                                    if (P > 0) {
                                                        String substring = n0.substring(P + 1);
                                                        if (substring.length() > 0 && substring.length() <= 3) {
                                                            int i9 = 0;
                                                            while (true) {
                                                                if (i9 >= substring.length()) {
                                                                    n0 = n0.substring(0, P);
                                                                } else if (Character.isDigit(substring.charAt(i9))) {
                                                                    i9++;
                                                                }
                                                            }
                                                        }
                                                    }
                                                    Object obj8 = linkedHashMap.get(n0);
                                                    if (obj8 == null) {
                                                        obj8 = new ArrayList();
                                                        linkedHashMap.put(n0, obj8);
                                                    }
                                                    ((List) obj8).add(next4);
                                                }
                                                if (linkedHashMap.size() == 1) {
                                                    xy = new WY((TY) SK.K(arrayList17));
                                                } else {
                                                    ArrayList arrayList18 = new ArrayList(UK.t(arrayList17, 10));
                                                    Iterator it20 = arrayList17.iterator();
                                                    while (it20.hasNext()) {
                                                        arrayList18.add(((TY) it20.next()).a);
                                                    }
                                                    xy = new XY(obj4, arrayList18);
                                                }
                                            }
                                            uy = uy5;
                                        }
                                    }
                                    if (xy.equals(uy)) {
                                    }
                                    if (abstractC6104nZ2 != null) {
                                    }
                                    enumC7579tT2 = enumC7579tT;
                                    if (b == enumC7579tT2) {
                                    }
                                    return (JSONObject) b;
                                }
                                Set set = (Set) map.get((String) it5.next());
                                if (set != null) {
                                    arrayList8.add(set);
                                }
                            }
                        }
                        c8103vZ = c8103vZ2;
                        arrayList2 = arrayList7;
                        str2 = "|";
                        enumC7579tT = enumC7579tT4;
                        abstractC6104nZ = null;
                        if (xy.equals(uy)) {
                        }
                        if (abstractC6104nZ2 != null) {
                        }
                        enumC7579tT2 = enumC7579tT;
                        if (b == enumC7579tT2) {
                        }
                        return (JSONObject) b;
                    }
                    return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str7), false);
                case 1334383012:
                    if (str7.equals("read_document")) {
                        String string2 = jSONObject.getString("name");
                        File c2 = c8103vZ2.b.c(string2);
                        if (c2 == null) {
                            s2 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", string2, "' naam ka document nahi mila."), false);
                            break;
                        } else {
                            String e = C2848aZ.e(c2);
                            if (e == null) {
                                s2 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", c2.getName(), "' ka text padh nahi paayi (PDF ho sakta hai — khol ke screen se padhti hoon)."), false);
                                break;
                            } else {
                                s2 = AbstractC8195vw.s("success", "message", AbstractC3830eU.k("'", c2.getName(), "' me ye likha hai:\n", e), true);
                                break;
                            }
                        }
                    }
                    return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str7), false);
                case 1778105598:
                    if (str7.equals("create_document")) {
                        String string3 = jSONObject.getString("kind");
                        String string4 = jSONObject.getString("title");
                        String optString4 = jSONObject.optString("content");
                        String optString5 = jSONObject.optString("description");
                        this.R = 1;
                        C6534pH1 c6534pH12 = C8103vZ.f;
                        c8103vZ2.getClass();
                        String lowerCase2 = AbstractC1564Pa2.s0(string3).toString().toLowerCase(Locale.ROOT);
                        switch (lowerCase2.hashCode()) {
                            case -2120983604:
                                break;
                            case -934426579:
                                break;
                            case -899647262:
                                break;
                            case -107304782:
                                break;
                            case 3187:
                                break;
                            case 99640:
                                break;
                            case 110834:
                                str6 = "pdf";
                                break;
                            case 111220:
                                break;
                            case 118783:
                                break;
                            case 3088960:
                                break;
                            case 3447940:
                                break;
                            case 3655434:
                                break;
                            case 3682393:
                                break;
                            case 96948919:
                                break;
                            case 109403487:
                                break;
                            case 456501163:
                                break;
                            case 696975130:
                                break;
                            case 861720859:
                                break;
                            default:
                                str6 = null;
                                break;
                        }
                        if (str6 == null) {
                            b2 = AbstractC8195vw.s("success", "message", "Kaunsa document? excel, word, resume, powerpoint ya pdf bolo.", false);
                        } else {
                            c8103vZ2.b.getClass();
                            b2 = c8103vZ2.e.b(AbstractC5894mj.k(AbstractC1564Pa2.s0(optString4).toString(), "|", AbstractC1564Pa2.s0(optString5).toString(), AbstractC8195vw.o("create|", str6, "|", C2848aZ.h(string4), "|")), new C6854qZ(c8103vZ2, str6, string4, optString4, optString5, null), this);
                        }
                        if (b2 == enumC7579tT3) {
                            return enumC7579tT3;
                        }
                        s2 = (JSONObject) b2;
                        break;
                    }
                    return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str7), false);
                default:
                    return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str7), false);
            }
        }
        if (i4 != 1) {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
            b = obj;
            return (JSONObject) b;
        }
        LX2.c(obj);
        b2 = obj;
        s2 = (JSONObject) b2;
        return s2;
    }
}
