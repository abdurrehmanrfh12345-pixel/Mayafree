package defpackage;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;
import com.getmaya.android.R;
import java.io.File;
import java.io.OutputStream;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: Is, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0906Is {
    public static final CopyOnWriteArrayList a = new CopyOnWriteArrayList();
    public static final ConcurrentHashMap b = new ConcurrentHashMap();
    public static final Handler c = new Handler(Looper.getMainLooper());

    public static void a(C0802Hs c0802Hs) {
        CopyOnWriteArrayList copyOnWriteArrayList = a;
        copyOnWriteArrayList.add(c0802Hs);
        while (copyOnWriteArrayList.size() > 10) {
            copyOnWriteArrayList.remove(0);
        }
    }

    public static void b(Context context, C0802Hs c0802Hs, boolean z) {
        c0802Hs.c = Boolean.valueOf(z);
        File file = W5.a;
        AT0.l("WEB download saved=", z);
        d(z ? R.string.toolsui_browser_download_done : R.string.toolsui_browser_download_failed, context, c0802Hs.a);
    }

    public static boolean c(Context context, String str, String str2, byte[] bArr) {
        String str3;
        Uri uri;
        try {
            if (!(Build.VERSION.SDK_INT >= 29)) {
                File externalFilesDir = context.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS);
                if (externalFilesDir == null) {
                    return false;
                }
                externalFilesDir.mkdirs();
                File file = new File(externalFilesDir, str);
                int i = 1;
                while (file.exists()) {
                    String n0 = AbstractC1564Pa2.n0(str, '.', str);
                    String j0 = AbstractC1564Pa2.j0(str, '.', "");
                    if (j0.length() == 0) {
                        str3 = "";
                    } else {
                        str3 = "." + j0;
                    }
                    i++;
                    file = new File(externalFilesDir, n0 + " (" + i + ")" + ((Object) str3));
                }
                AbstractC1250Ma0.n(file, bArr);
                return true;
            }
            ContentResolver contentResolver = context.getContentResolver();
            ContentValues contentValues = new ContentValues();
            contentValues.put("_display_name", str);
            contentValues.put("mime_type", str2);
            contentValues.put("relative_path", Environment.DIRECTORY_DOWNLOADS + "/");
            contentValues.put("is_pending", (Integer) 1);
            uri = MediaStore.Downloads.EXTERNAL_CONTENT_URI;
            Uri insert = contentResolver.insert(uri, contentValues);
            if (insert == null) {
                return false;
            }
            OutputStream openOutputStream = contentResolver.openOutputStream(insert);
            if (openOutputStream == null) {
                contentResolver.delete(insert, null, null);
                return false;
            }
            try {
                openOutputStream.write(bArr);
                PZ2.s(openOutputStream, null);
                contentValues.clear();
                contentValues.put("is_pending", (Integer) 0);
                contentResolver.update(insert, contentValues, null, null);
                return true;
            } finally {
            }
        } catch (Exception e) {
            File file2 = W5.a;
            W5.c("WEB download write failed: ".concat(e.getClass().getSimpleName()));
            return false;
        }
    }

    public static void d(int i, Context context, String str) {
        c.post(new RunnableC0594Fs(context, i, str, 0));
    }
}
