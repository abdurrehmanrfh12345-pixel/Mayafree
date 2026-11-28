package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import java.io.File;
import java.util.ArrayList;

/* renamed from: ed0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC3867ed0 {
    public static final Uri a = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;

    public static File a(String str) {
        return new File(Environment.getExternalStorageDirectory(), AbstractC1564Pa2.v0(str, '/'));
    }

    public static ArrayList b(Context context, String str) {
        C4275gF2 c4275gF2;
        ArrayList arrayList = new ArrayList();
        if (Build.VERSION.SDK_INT >= 29) {
            c4275gF2 = new C4275gF2(7, "relative_path = ?", new String[]{str});
        } else {
            int i = 7;
            c4275gF2 = new C4275gF2(i, "_data LIKE ?", new String[]{AbstractC5894mj.j(a(str).getAbsolutePath(), "/%")});
        }
        try {
            Cursor query = context.getContentResolver().query(a, new String[]{"_id"}, (String) c4275gF2.O, (String[]) c4275gF2.P, "date_added DESC");
            if (query != null) {
                while (query.moveToNext()) {
                    try {
                        arrayList.add(Long.valueOf(query.getLong(0)));
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            PZ2.s(query, th);
                            throw th2;
                        }
                    }
                }
                PZ2.s(query, null);
            }
        } catch (Throwable unused) {
        }
        return arrayList;
    }
}
