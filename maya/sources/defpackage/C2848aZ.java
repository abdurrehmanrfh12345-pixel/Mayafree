package defpackage;

import android.content.Context;
import android.net.Uri;
import androidx.core.content.FileProvider;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* renamed from: aZ, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2848aZ {
    public static final HashSet b = new HashSet();
    public final Context a;

    public C2848aZ(Context context) {
        this.a = context;
    }

    public static String a(File file, InterfaceC0543Ff0 interfaceC0543Ff0) {
        StringBuilder sb = new StringBuilder();
        try {
            ZipInputStream zipInputStream = new ZipInputStream(new BufferedInputStream(new FileInputStream(file), 8192));
            try {
                for (ZipEntry nextEntry = zipInputStream.getNextEntry(); nextEntry != null; nextEntry = zipInputStream.getNextEntry()) {
                    if (!nextEntry.isDirectory() && ((Boolean) interfaceC0543Ff0.l(nextEntry.getName())).booleanValue()) {
                        sb.append(i(new String(TX2.g(zipInputStream), GC.a)));
                        sb.append('\n');
                    }
                    zipInputStream.closeEntry();
                }
                PZ2.s(zipInputStream, null);
                String l = AbstractC4244g8.l(sb);
                if (l.length() == 0) {
                    l = null;
                }
                if (l != null) {
                    return AbstractC1564Pa2.p0(8000, l);
                }
                return null;
            } finally {
            }
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0056 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0053 A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String d(File file) {
        String lowerCase = AbstractC1250Ma0.g(file).toLowerCase(Locale.ROOT);
        switch (lowerCase.hashCode()) {
            case 98822:
                return !lowerCase.equals("csv") ? "*/*" : "text/plain";
            case 110834:
                if (lowerCase.equals("pdf")) {
                    return "application/pdf";
                }
                break;
            case 115312:
                if (!lowerCase.equals("txt")) {
                }
                break;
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

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0053, code lost:
    
        if (r0.equals("txt") == false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x006a, code lost:
    
        return defpackage.AbstractC1564Pa2.p0(8000, defpackage.AbstractC1250Ma0.k(r3));
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005c, code lost:
    
        if (r0.equals("csv") == false) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String e(File file) {
        String lowerCase = AbstractC1250Ma0.g(file).toLowerCase(Locale.ROOT);
        switch (lowerCase.hashCode()) {
            case 98822:
                break;
            case 115312:
                break;
            case 3088960:
                if (lowerCase.equals("docx")) {
                    return a(file, new C1457Oa(9, Collections.singletonList("word/document.xml")));
                }
                return null;
            case 3447940:
                if (lowerCase.equals("pptx")) {
                    return a(file, BR.i0);
                }
                return null;
            case 3682393:
                if (lowerCase.equals("xlsx")) {
                    return a(file, BR.j0);
                }
                return null;
            default:
                return null;
        }
    }

    public static void f(File file) {
        HashSet hashSet = b;
        synchronized (hashSet) {
            hashSet.remove(file.getAbsolutePath());
        }
    }

    public static String h(String str) {
        String t0 = AbstractC1564Pa2.t0(AbstractC1815Rl1.l("[^\\p{L}\\p{N}\\p{M}]+", AbstractC1564Pa2.s0(str).toString().toLowerCase(Locale.ROOT), "-"), '-');
        return t0.length() == 0 ? "document" : t0;
    }

    public static String i(String str) {
        return AbstractC1564Pa2.s0(Pattern.compile("\n{3,}").matcher(AbstractC1815Rl1.l("[ \\t]+\n", AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC1815Rl1.l("<[^>]+>", AbstractC1815Rl1.l("</c>|</is>", AbstractC1815Rl1.l("</a:p>|</w:p>|</a:r>", str, "\n"), "\t"), ""), "&amp;", "&", false), "&lt;", "<", false), "&gt;", ">", false), "&quot;", "\"", false), "\n")).replaceAll("\n\n")).toString();
    }

    public static void l(File file, InterfaceC0543Ff0 interfaceC0543Ff0) {
        boolean exists;
        File parentFile = file.getParentFile();
        StringBuilder n = AbstractC8195vw.n(".", file.getName(), ".", System.nanoTime());
        n.append(".tmp");
        File file2 = new File(parentFile, n.toString());
        try {
            interfaceC0543Ff0.l(file2);
            FileOutputStream fileOutputStream = new FileOutputStream(file2, true);
            try {
                fileOutputStream.getFD().sync();
                PZ2.s(fileOutputStream, null);
                if (file2.renameTo(file)) {
                    if (exists) {
                        return;
                    } else {
                        return;
                    }
                }
                throw new IOException("rename to " + file.getName() + " failed");
            } finally {
            }
        } finally {
            if (file2.exists()) {
                file2.delete();
            }
        }
    }

    public final File b(String str, String str2) {
        File g = g();
        return new File(g, NJ2.e(h(str), str2, new ZY(g, 0)));
    }

    public final File c(String str) {
        Object obj;
        Object next;
        List<File> k = k();
        if (k.isEmpty()) {
            return null;
        }
        Iterator it = k.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (AbstractC2396Xa2.o(((File) obj).getName(), str)) {
                break;
            }
        }
        File file = (File) obj;
        if (file != null) {
            return file;
        }
        ArrayList arrayList = new ArrayList(UK.t(k, 10));
        for (File file2 : k) {
            arrayList.add(new C1727Qp1(file2, Float.valueOf(AbstractC8824yR2.m(str, AbstractC1564Pa2.o0(file2.getName(), ".")))));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next2 = it2.next();
            if (((Number) ((C1727Qp1) next2).O).floatValue() >= 0.55f) {
                arrayList2.add(next2);
            }
        }
        Iterator it3 = arrayList2.iterator();
        if (it3.hasNext()) {
            next = it3.next();
            if (it3.hasNext()) {
                float floatValue = ((Number) ((C1727Qp1) next).O).floatValue();
                do {
                    Object next3 = it3.next();
                    float floatValue2 = ((Number) ((C1727Qp1) next3).O).floatValue();
                    if (Float.compare(floatValue, floatValue2) < 0) {
                        next = next3;
                        floatValue = floatValue2;
                    }
                } while (it3.hasNext());
            }
        } else {
            next = null;
        }
        C1727Qp1 c1727Qp1 = (C1727Qp1) next;
        if (c1727Qp1 != null) {
            return (File) c1727Qp1.N;
        }
        return null;
    }

    public final File g() {
        File file = new File(this.a.getExternalFilesDir(null), "documents");
        file.mkdirs();
        return file;
    }

    public final Uri j(File file) {
        Context context = this.a;
        return FileProvider.d(context, context.getPackageName() + ".fileprovider", file);
    }

    public final List k() {
        File[] listFiles = g().listFiles(new C8293wK(3));
        return listFiles != null ? AbstractC6140ni.K(listFiles) : H30.N;
    }
}
