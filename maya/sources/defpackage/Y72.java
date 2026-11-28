package defpackage;

import android.content.Context;
import java.io.File;
import java.io.FileOutputStream;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class Y72 {
    public final long a = 16777216;
    public final File b;

    public Y72(Context context) {
        File file = new File(context.getCacheDir(), "speech");
        file.mkdirs();
        this.b = file;
    }

    public static String b(String str, String str2, String str3) {
        return AbstractC1564Pa2.p0(32, AbstractC6140ni.y(MessageDigest.getInstance("SHA-256").digest(AbstractC3830eU.l(str2, "|", str3, "|", str).getBytes(GC.a)), "", null, null, RU1.n0, 30)).concat(".pcm");
    }

    public final C3495d82 a(String str, String str2, String str3) {
        File file = new File(this.b, b(str, str2, str3));
        C3495d82 c3495d82 = null;
        if (file.isFile() && file.length() > 4) {
            try {
                byte[] i = AbstractC1250Ma0.i(file);
                int i2 = (i[0] & 255) | ((i[1] & 255) << 8) | ((i[2] & 255) << 16) | ((i[3] & 255) << 24);
                if (8000 > i2 || i2 >= 48001) {
                    file.delete();
                } else {
                    file.setLastModified(System.currentTimeMillis());
                    c3495d82 = new C3495d82(AbstractC6140ni.m(i, 4, i.length), i2);
                }
            } catch (Exception unused) {
            }
        }
        return c3495d82;
    }

    public final void c(String str, String str2, String str3, C3495d82 c3495d82) {
        File file = this.b;
        File file2 = new File(file, b(str, str2, str3));
        File file3 = new File(file, AbstractC5894mj.j(file2.getName(), ".tmp"));
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file3);
            try {
                try {
                    int i = c3495d82.b;
                    fileOutputStream.write(new byte[]{(byte) (i & 255), (byte) ((i >> 8) & 255), (byte) ((i >> 16) & 255), (byte) ((i >> 24) & 255)});
                    fileOutputStream.write(c3495d82.a);
                    fileOutputStream.flush();
                    fileOutputStream.getFD().sync();
                    PZ2.s(fileOutputStream, null);
                    if (!file3.renameTo(file2)) {
                        file3.delete();
                    }
                } finally {
                }
            } catch (Throwable unused) {
            }
        } catch (Exception unused2) {
            file3.delete();
        }
        File[] listFiles = file.listFiles();
        if (listFiles != null) {
            ArrayList arrayList = new ArrayList();
            for (File file4 : listFiles) {
                if (file4.isFile() && !AbstractC2396Xa2.m(file4.getName(), ".tmp", false)) {
                    arrayList.add(file4);
                }
            }
            Iterator it = arrayList.iterator();
            long j = 0;
            while (it.hasNext()) {
                j += ((File) it.next()).length();
            }
            long j2 = this.a;
            if (j <= j2) {
                return;
            }
            for (File file5 : SK.k0(arrayList, new Z52(2))) {
                if (j <= j2) {
                    return;
                }
                j -= file5.length();
                file5.delete();
            }
        }
    }
}
