package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.pdf.PdfDocument;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/* loaded from: classes.dex */
public abstract class EO2 {
    public static final C1357Nb a = new C1357Nb(1000);
    public static final C1357Nb b;

    static {
        new C1357Nb(1007);
        new C1357Nb(1008);
        b = new C1357Nb(1002);
    }

    public static final boolean a(int i, int i2) {
        return i == i2;
    }

    public static String b(String str) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (charAt != '\t' && charAt != '\n' && charAt != '\r' && (charAt < ' ' || charAt == 65534 || charAt == 65535)) {
                StringBuilder sb = new StringBuilder(str.length());
                int length2 = str.length();
                for (int i2 = 0; i2 < length2; i2++) {
                    char charAt2 = str.charAt(i2);
                    if (charAt2 == '\t' || charAt2 == '\n' || charAt2 == '\r' || (charAt2 >= ' ' && charAt2 != 65534 && charAt2 != 65535)) {
                        sb.append(charAt2);
                    }
                }
                str = sb.toString();
                return AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(str, "&", "&amp;", false), "<", "&lt;", false), ">", "&gt;", false), "\"", "&quot;", false);
            }
        }
        return AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(str, "&", "&amp;", false), "<", "&lt;", false), ">", "&gt;", false), "\"", "&quot;", false);
    }

    public static Set c() {
        try {
            Object invoke = Class.forName("android.text.EmojiConsistency").getMethod("getEmojiConsistencySet", null).invoke(null, null);
            if (invoke == null) {
                return Collections.emptySet();
            }
            Set set = (Set) invoke;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (!(it.next() instanceof int[])) {
                    return Collections.emptySet();
                }
            }
            return set;
        } catch (Throwable unused) {
            return Collections.emptySet();
        }
    }

    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.Object, SG1] */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.lang.Object, UG1] */
    /* JADX WARN: Type inference failed for: r14v0, types: [java.lang.Object, UG1] */
    /* JADX WARN: Type inference failed for: r15v0, types: [java.lang.Object, RG1] */
    public static void d(PdfDocument pdfDocument, File file, ArrayList arrayList) {
        float f;
        float f2;
        Paint paint;
        char c;
        ?? obj = new Object();
        boolean z = true;
        obj.N = 1;
        ?? obj2 = new Object();
        PdfDocument.Page startPage = pdfDocument.startPage(new PdfDocument.PageInfo.Builder(595, 842, obj.N).create());
        obj2.N = startPage;
        ?? obj3 = new Object();
        obj3.N = startPage.getCanvas();
        ?? obj4 = new Object();
        obj4.N = 48.0f;
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setColor(-15658735);
        float f3 = 595;
        float f4 = f3 - (2 * 48.0f);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            AbstractC7391si1 abstractC7391si1 = (AbstractC7391si1) it.next();
            if (abstractC7391si1 instanceof C7141ri1) {
                paint2.setTextSize(22.0f);
                paint2.setFakeBoldText(z);
                paint2.setTextAlign(Paint.Align.CENTER);
                for (String str : i(((C7141ri1) abstractC7391si1).a, paint2, f4)) {
                    f(obj4, pdfDocument, obj2, obj, obj3, 33.0f);
                    ((Canvas) obj3.N).drawText(str, f3 / 2.0f, obj4.N, paint2);
                    obj4.N += 33.0f;
                }
                paint2.setTextAlign(Paint.Align.LEFT);
                obj4.N += 8.0f;
                f = f4;
                f2 = f3;
                paint = paint2;
                c = 0;
            } else if (abstractC7391si1 instanceof C6392oi1) {
                C6392oi1 c6392oi1 = (C6392oi1) abstractC7391si1;
                c6392oi1.getClass();
                f = f4;
                f2 = f3;
                paint = paint2;
                c = 0;
                e(paint2, f4, obj4, obj3, pdfDocument, obj2, obj, c6392oi1.a, 15.0f, true);
                paint.setStrokeWidth(1.0f);
                Canvas canvas = (Canvas) obj3.N;
                float f5 = obj4.N - 4.5f;
                canvas.drawLine(48.0f, f5, f2 - 48.0f, f5, paint);
                obj4.N += 4.0f;
            } else {
                f = f4;
                f2 = f3;
                paint = paint2;
                c = 0;
                if (abstractC7391si1 instanceof C6642pi1) {
                    C6642pi1 c6642pi1 = (C6642pi1) abstractC7391si1;
                    StringBuilder i = AbstractC1815Rl1.i(c6642pi1.a, " :  ");
                    i.append(c6642pi1.b);
                    e(paint, f, obj4, obj3, pdfDocument, obj2, obj, i.toString(), 12.0f, false);
                } else if (abstractC7391si1 instanceof C6142ni1) {
                    e(paint, f, obj4, obj3, pdfDocument, obj2, obj, AbstractC5894mj.s("•  ", ((C6142ni1) abstractC7391si1).a), 12.0f, false);
                } else if (abstractC7391si1 instanceof C6892qi1) {
                    e(paint, f, obj4, obj3, pdfDocument, obj2, obj, ((C6892qi1) abstractC7391si1).a, 12.0f, false);
                }
            }
            paint2 = paint;
            f4 = f;
            f3 = f2;
            z = true;
        }
        pdfDocument.finishPage((PdfDocument.Page) obj2.N);
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            pdfDocument.writeTo(fileOutputStream);
            PZ2.s(fileOutputStream, null);
        } finally {
        }
    }

    public static final void e(Paint paint, float f, RG1 rg1, UG1 ug1, PdfDocument pdfDocument, UG1 ug12, SG1 sg1, String str, float f2, boolean z) {
        paint.setTextSize(f2);
        paint.setFakeBoldText(z);
        paint.setTextAlign(Paint.Align.LEFT);
        float f3 = 1.5f * f2;
        for (String str2 : i(str, paint, f)) {
            f(rg1, pdfDocument, ug12, sg1, ug1, f3);
            ((Canvas) ug1.N).drawText(str2, 48.0f, rg1.N, paint);
            rg1.N += f3;
        }
        rg1.N = (f2 * 0.4f) + rg1.N;
    }

    public static final void f(RG1 rg1, PdfDocument pdfDocument, UG1 ug1, SG1 sg1, UG1 ug12, float f) {
        if (rg1.N + f > 842 - 48.0f) {
            pdfDocument.finishPage((PdfDocument.Page) ug1.N);
            sg1.N++;
            PdfDocument.Page startPage = pdfDocument.startPage(new PdfDocument.PageInfo.Builder(595, 842, sg1.N).create());
            ug1.N = startPage;
            ug12.N = startPage.getCanvas();
            rg1.N = 48.0f;
        }
    }

    public static String g(String str) {
        return AbstractC1815Rl1.g("<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?><Relationships xmlns=\"http://schemas.openxmlformats.org/package/2006/relationships\"><Relationship Id=\"rId1\" Type=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships/officeDocument\" Target=\"", str, "\"/></Relationships>");
    }

    public static String h(int i) {
        return a(i, 1) ? "Clip" : a(i, 2) ? "Ellipsis" : a(i, 3) ? "Visible" : "Invalid";
    }

    public static List i(String str, Paint paint, float f) {
        if (AbstractC2396Xa2.p(str)) {
            return Collections.singletonList("");
        }
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        for (String str2 : new C6534pH1("\\s+").h(0, str)) {
            String str3 = sb.length() == 0 ? str2 : ((Object) sb) + " " + str2;
            if (paint.measureText(str3) <= f) {
                sb = new StringBuilder(str3);
            } else {
                if (sb.length() > 0) {
                    arrayList.add(sb.toString());
                }
                sb = new StringBuilder(str2);
            }
        }
        if (sb.length() > 0) {
            arrayList.add(sb.toString());
        }
        return arrayList;
    }

    public static void j(File file, ArrayList arrayList) {
        PdfDocument pdfDocument = new PdfDocument();
        try {
            d(pdfDocument, file, arrayList);
        } finally {
            pdfDocument.close();
        }
    }

    public static void k(File file, String str, List list) {
        int i;
        StringBuilder sb = new StringBuilder("<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?><worksheet xmlns=\"http://schemas.openxmlformats.org/spreadsheetml/2006/main\"><sheetData>");
        int i2 = 0;
        int i3 = 0;
        for (Object obj : list) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                TK.s();
                throw null;
            }
            sb.append("<row r=\"" + i4 + "\">");
            int i5 = i2;
            for (Object obj2 : (List) obj) {
                int i6 = i5 + 1;
                if (i5 < 0) {
                    TK.s();
                    throw null;
                }
                String str2 = (String) obj2;
                StringBuilder sb2 = new StringBuilder();
                while (i5 >= 0) {
                    sb2.insert(i2, (char) ((i5 % 26) + 65));
                    i5 = (i5 / 26) - 1;
                }
                String str3 = sb2.toString() + i4;
                String obj3 = AbstractC1564Pa2.s0(str2).toString();
                if (obj3.length() != 0) {
                    int i7 = obj3.charAt(i2) == '-' ? 1 : i2;
                    if (i7 < obj3.length()) {
                        int i8 = i2;
                        int i9 = i8;
                        int i10 = i9;
                        while (true) {
                            if (i7 < obj3.length()) {
                                char charAt = obj3.charAt(i7);
                                if (!Character.isDigit(charAt)) {
                                    if (charAt != '.' || (i10 = i10 + 1) > 1) {
                                        break;
                                    }
                                } else {
                                    i9++;
                                    if (i10 == 0) {
                                        i8++;
                                    }
                                }
                                i7++;
                            } else if (i9 != 0) {
                                i = 0;
                                if (obj3.charAt(0) == '-') {
                                    obj3 = obj3.substring(1);
                                }
                                if ((obj3.length() <= 1 || obj3.charAt(0) != '0' || obj3.charAt(1) == '.') && i8 <= 9) {
                                    sb.append(AT0.i("<c r=\"", str3, "\"><v>", AbstractC1564Pa2.s0(str2).toString(), "</v></c>"));
                                }
                            }
                        }
                        i = 0;
                        sb.append(AT0.i("<c r=\"", str3, "\" t=\"inlineStr\"><is><t xml:space=\"preserve\">", b(str2), "</t></is></c>"));
                        i5 = i6;
                        i2 = i;
                    }
                }
                i = i2;
                sb.append(AT0.i("<c r=\"", str3, "\" t=\"inlineStr\"><is><t xml:space=\"preserve\">", b(str2), "</t></is></c>"));
                i5 = i6;
                i2 = i;
            }
            sb.append("</row>");
            i3 = i4;
            i2 = i2;
        }
        sb.append("</sheetData></worksheet>");
        l(file, new C1727Qp1("[Content_Types].xml", "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?><Types xmlns=\"http://schemas.openxmlformats.org/package/2006/content-types\"><Default Extension=\"rels\" ContentType=\"application/vnd.openxmlformats-package.relationships+xml\"/><Default Extension=\"xml\" ContentType=\"application/xml\"/><Override PartName=\"/xl/workbook.xml\" ContentType=\"application/vnd.openxmlformats-officedocument.spreadsheetml.sheet.main+xml\"/><Override PartName=\"/xl/worksheets/sheet1.xml\" ContentType=\"application/vnd.openxmlformats-officedocument.spreadsheetml.worksheet+xml\"/></Types>"), new C1727Qp1("_rels/.rels", g("xl/workbook.xml")), new C1727Qp1("xl/workbook.xml", AbstractC1815Rl1.g("<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?><workbook xmlns=\"http://schemas.openxmlformats.org/spreadsheetml/2006/main\" xmlns:r=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships\"><sheets><sheet name=\"", b(AbstractC1564Pa2.p0(31, AbstractC2396Xa2.p(str) ? "Sheet1" : str)), "\" sheetId=\"1\" r:id=\"rId1\"/></sheets></workbook>")), new C1727Qp1("xl/_rels/workbook.xml.rels", "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?><Relationships xmlns=\"http://schemas.openxmlformats.org/package/2006/relationships\"><Relationship Id=\"rId1\" Type=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships/worksheet\" Target=\"worksheets/sheet1.xml\"/></Relationships>"), new C1727Qp1("xl/worksheets/sheet1.xml", sb.toString()));
    }

    public static void l(File file, C1727Qp1... c1727Qp1Arr) {
        ZipOutputStream zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(file)));
        try {
            for (C1727Qp1 c1727Qp1 : c1727Qp1Arr) {
                String str = (String) c1727Qp1.N;
                String str2 = (String) c1727Qp1.O;
                zipOutputStream.putNextEntry(new ZipEntry(str));
                zipOutputStream.write(str2.getBytes(GC.a));
                zipOutputStream.closeEntry();
            }
            PZ2.s(zipOutputStream, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                PZ2.s(zipOutputStream, th);
                throw th2;
            }
        }
    }
}
