package defpackage;

import android.content.Context;

/* renamed from: Mu1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1331Mu1 {
    public static final M92 a = AbstractC8066vP2.b(null);
    public static final M92 b = AbstractC8066vP2.b(null);

    public static void a(Context context, String str) {
        M92 m92 = a;
        m92.getClass();
        m92.j(null, str);
        b.i(null);
        context.getApplicationContext().getSharedPreferences("maya_face_photos", 0).edit().putString("person", str).remove("album").apply();
    }

    public static void b(Context context, String str, String str2) {
        M92 m92 = a;
        m92.getClass();
        m92.j(null, str);
        M92 m922 = b;
        m922.getClass();
        m922.j(null, str2);
        context.getApplicationContext().getSharedPreferences("maya_face_photos", 0).edit().putString("person", str).putString("album", str2).apply();
    }
}
