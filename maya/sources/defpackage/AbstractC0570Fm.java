package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: Fm, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0570Fm {
    public static final ConcurrentHashMap a = new ConcurrentHashMap();

    public static void a(Context context, C6906qm c6906qm) {
        Iterator it = b(context, c6906qm).iterator();
        while (it.hasNext()) {
            File[] listFiles = ((File) it.next()).listFiles();
            if (listFiles != null) {
                for (File file : listFiles) {
                    if (AbstractC2396Xa2.m(file.getName(), ".mp4", false)) {
                        try {
                            file.delete();
                        } catch (Throwable unused) {
                        }
                    }
                }
            }
        }
        a.clear();
    }

    public static ArrayList b(Context context, C6906qm c6906qm) {
        File file = new File(context.getFilesDir(), "avatar_pack");
        String str = c6906qm.a;
        File file2 = new File(file, str);
        File externalFilesDir = context.getExternalFilesDir(null);
        return AbstractC6140ni.v(new File[]{file2, externalFilesDir != null ? new File(new File(externalFilesDir, "avatar_pack"), str) : null});
    }

    public static File c(Context context, C6906qm c6906qm, EnumC7155rm enumC7155rm) {
        StringBuilder sb = new StringBuilder();
        sb.append(c6906qm.a);
        sb.append("/");
        String str = enumC7155rm.N;
        sb.append(str);
        String sb2 = sb.toString();
        ConcurrentHashMap concurrentHashMap = a;
        File file = (File) concurrentHashMap.get(sb2);
        if (file != null) {
            if (file.isFile()) {
                return file;
            }
        }
        Iterator it = b(context, c6906qm).iterator();
        while (it.hasNext()) {
            File file2 = new File((File) it.next(), AbstractC5894mj.j(str, ".mp4"));
            if (file2.isFile() && file2.length() > 0) {
                concurrentHashMap.put(sb2, file2);
                return file2;
            }
        }
        return null;
    }

    public static LinkedHashSet d(Context context, C6906qm c6906qm) {
        File[] listFiles;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = b(context, c6906qm).iterator();
        while (it.hasNext()) {
            File file = (File) it.next();
            if (file.isDirectory() && (listFiles = file.listFiles()) != null) {
                for (File file2 : listFiles) {
                    if (file2.isFile() && file2.length() > 0 && AbstractC2396Xa2.m(file2.getName(), ".mp4", false)) {
                        String Z = AbstractC1564Pa2.Z(file2.getName(), ".mp4");
                        EnumC7155rm.R.getClass();
                        if (C0767Hj0.B(Z) != null) {
                            linkedHashSet.add(Z);
                        }
                    }
                }
            }
        }
        return linkedHashSet;
    }

    public static boolean e(Set set) {
        C0767Hj0 c0767Hj0 = EnumC7155rm.R;
        return set.contains("idle");
    }
}
