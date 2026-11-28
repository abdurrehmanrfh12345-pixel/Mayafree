package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.StringWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: Ma0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC1250Ma0 extends YP2 {
    public static void d(File file, String str) {
        byte[] bytes = str.getBytes(GC.a);
        FileOutputStream fileOutputStream = new FileOutputStream(file, true);
        try {
            fileOutputStream.write(bytes);
            PZ2.s(fileOutputStream, null);
        } finally {
        }
    }

    public static void e(File file, File file2, boolean z) {
        if (!file.exists()) {
            throw new OK(file, null, "The source file doesn't exist.");
        }
        if (file2.exists()) {
            if (!z) {
                throw new OK(file, file2, "The destination file already exists.");
            }
            if (!file2.delete()) {
                throw new OK(file, file2, "Tried to overwrite the destination, but failed to delete it.");
            }
        }
        if (file.isDirectory()) {
            if (!file2.mkdirs()) {
                throw new OK(file, file2, "Failed to create target directory.");
            }
            return;
        }
        File parentFile = file2.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                byte[] bArr = new byte[8192];
                for (int read = fileInputStream.read(bArr); read >= 0; read = fileInputStream.read(bArr)) {
                    fileOutputStream.write(bArr, 0, read);
                }
                PZ2.s(fileOutputStream, null);
                PZ2.s(fileInputStream, null);
            } finally {
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                PZ2.s(fileInputStream, th);
                throw th2;
            }
        }
    }

    public static boolean f(File file) {
        C0003Aa0 c0003Aa0 = new C0003Aa0(m(file, 2));
        while (true) {
            boolean z = true;
            while (c0003Aa0.hasNext()) {
                File file2 = (File) c0003Aa0.next();
                if (file2.delete() || !file2.exists()) {
                    if (z) {
                        break;
                    }
                }
                z = false;
            }
            return z;
        }
    }

    public static String g(File file) {
        return AbstractC1564Pa2.j0(file.getName(), '.', "");
    }

    public static final C7358sa0 h(C7358sa0 c7358sa0) {
        List<File> list = c7358sa0.b;
        ArrayList arrayList = new ArrayList(list.size());
        for (File file : list) {
            String name = file.getName();
            if (!TX2.b(name, ".")) {
                if (!TX2.b(name, "..")) {
                    arrayList.add(file);
                } else if (arrayList.isEmpty() || TX2.b(((File) SK.S(arrayList)).getName(), "..")) {
                    arrayList.add(file);
                } else {
                    arrayList.remove(arrayList.size() - 1);
                }
            }
        }
        return new C7358sa0(c7358sa0.a, arrayList);
    }

    /* JADX WARN: Type inference failed for: r6v3, types: [java.io.OutputStream, java.io.ByteArrayOutputStream, C60] */
    public static byte[] i(File file) {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            long length = file.length();
            if (length > 2147483647L) {
                throw new OutOfMemoryError("File " + file + " is too big (" + length + " bytes) to fit in memory.");
            }
            int i = (int) length;
            byte[] bArr = new byte[i];
            int i2 = i;
            int i3 = 0;
            while (i2 > 0) {
                int read = fileInputStream.read(bArr, i3, i2);
                if (read < 0) {
                    break;
                }
                i2 -= read;
                i3 += read;
            }
            if (i2 > 0) {
                bArr = Arrays.copyOf(bArr, i3);
            } else {
                int read2 = fileInputStream.read();
                if (read2 != -1) {
                    ?? byteArrayOutputStream = new ByteArrayOutputStream(8193);
                    byteArrayOutputStream.write(read2);
                    TX2.d(fileInputStream, byteArrayOutputStream);
                    int size = byteArrayOutputStream.size() + i;
                    if (size < 0) {
                        throw new OutOfMemoryError("File " + file + " is too big to fit in memory.");
                    }
                    byte[] c = byteArrayOutputStream.c();
                    bArr = Arrays.copyOf(bArr, size);
                    System.arraycopy(c, 0, bArr, i, byteArrayOutputStream.size());
                }
            }
            PZ2.s(fileInputStream, null);
            return bArr;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                PZ2.s(fileInputStream, th);
                throw th2;
            }
        }
    }

    public static ArrayList j(File file) {
        Charset charset = GC.a;
        ArrayList arrayList = new ArrayList();
        PO2.b(new BufferedReader(new InputStreamReader(new FileInputStream(file), charset)), new C1354Na0(arrayList, 0));
        return arrayList;
    }

    public static String k(File file) {
        InputStreamReader inputStreamReader = new InputStreamReader(new FileInputStream(file), GC.a);
        try {
            StringWriter stringWriter = new StringWriter();
            char[] cArr = new char[8192];
            for (int read = inputStreamReader.read(cArr); read >= 0; read = inputStreamReader.read(cArr)) {
                stringWriter.write(cArr, 0, read);
            }
            String stringWriter2 = stringWriter.toString();
            PZ2.s(inputStreamReader, null);
            return stringWriter2;
        } finally {
        }
    }

    public static File l(File file, File file2) {
        C7358sa0 h = h(YP2.c(file));
        C7358sa0 h2 = h(YP2.c(file2));
        String str = null;
        if (TX2.b(h.a, h2.a)) {
            List list = h2.b;
            int size = list.size();
            List list2 = h.b;
            int size2 = list2.size();
            int min = Math.min(size2, size);
            int i = 0;
            while (i < min && TX2.b(list2.get(i), list.get(i))) {
                i++;
            }
            StringBuilder sb = new StringBuilder();
            int i2 = size - 1;
            if (i <= i2) {
                while (!TX2.b(((File) list.get(i2)).getName(), "..")) {
                    sb.append("..");
                    if (i2 != i) {
                        sb.append(File.separatorChar);
                    }
                    if (i2 != i) {
                        i2--;
                    }
                }
            }
            if (i < size2) {
                if (i < size) {
                    sb.append(File.separatorChar);
                }
                SK.Q(SK.F(list2, i), sb, File.separator, null, 124);
            }
            str = sb.toString();
        }
        if (str != null) {
            return new File(str);
        }
        throw new IllegalArgumentException("this and base files have different roots: " + file + " and " + file2 + '.');
    }

    public static final C0211Ca0 m(File file, int i) {
        return new C0211Ca0(file, i, null, null, null, Reader.READ_DONE);
    }

    public static void n(File file, byte[] bArr) {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            fileOutputStream.write(bArr);
            PZ2.s(fileOutputStream, null);
        } finally {
        }
    }

    public static void o(File file, String str) {
        n(file, str.getBytes(GC.a));
    }
}
