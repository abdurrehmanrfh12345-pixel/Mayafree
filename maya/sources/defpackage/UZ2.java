package defpackage;

import android.content.Context;
import android.content.UriPermission;
import android.net.Uri;
import android.provider.DocumentsContract;
import java.util.List;

/* loaded from: classes.dex */
public abstract class UZ2 {
    public static C1854Rv0 a;
    public static C1854Rv0 b;

    public static final C1854Rv0 a() {
        C1854Rv0 c1854Rv0 = a;
        if (c1854Rv0 != null) {
            return c1854Rv0;
        }
        C1750Qv0 c1750Qv0 = new C1750Qv0("Filled.Lock", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = AbstractC8936yt2.a;
        L62 l62 = new L62(ZK.b);
        C0622Fz c0622Fz = new C0622Fz(3, false);
        c0622Fz.l(18.0f, 8.0f);
        c0622Fz.i(-1.0f);
        c0622Fz.j(17.0f, 6.0f);
        c0622Fz.g(0.0f, -2.76f, -2.24f, -5.0f, -5.0f, -5.0f);
        c0622Fz.m(7.0f, 3.24f, 7.0f, 6.0f);
        c0622Fz.r(2.0f);
        c0622Fz.j(6.0f, 8.0f);
        c0622Fz.g(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        c0622Fz.r(10.0f);
        c0622Fz.g(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        c0622Fz.i(12.0f);
        c0622Fz.g(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        c0622Fz.j(20.0f, 10.0f);
        c0622Fz.g(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        c0622Fz.e();
        c0622Fz.l(12.0f, 17.0f);
        c0622Fz.g(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
        c0622Fz.n(0.9f, -2.0f, 2.0f, -2.0f);
        c0622Fz.n(2.0f, 0.9f, 2.0f, 2.0f);
        c0622Fz.n(-0.9f, 2.0f, -2.0f, 2.0f);
        IB0.j(c0622Fz, 15.1f, 8.0f, 8.9f, 8.0f);
        c0622Fz.j(8.9f, 6.0f);
        c0622Fz.g(0.0f, -1.71f, 1.39f, -3.1f, 3.1f, -3.1f);
        c0622Fz.g(1.71f, 0.0f, 3.1f, 1.39f, 3.1f, 3.1f);
        c0622Fz.r(2.0f);
        c0622Fz.e();
        C1750Qv0.a(c1750Qv0, c0622Fz.a, "", l62, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
        C1854Rv0 b2 = c1750Qv0.b();
        a = b2;
        return b2;
    }

    public static String b(Context context) {
        Object rk1;
        Uri c = c(context);
        if (c == null) {
            return "Documents/Maya Code";
        }
        try {
            rk1 = SJ2.d(context, DocumentsContract.buildDocumentUriUsingTree(c, DocumentsContract.getTreeDocumentId(c)), "_display_name");
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        String str = (String) rk1;
        if (str != null) {
            String str2 = AbstractC2396Xa2.p(str) ^ true ? str : null;
            if (str2 != null) {
                return str2;
            }
        }
        return "Chuna hua folder";
    }

    public static Uri c(Context context) {
        Object rk1;
        String string = context.getSharedPreferences("maya_code_export", 0).getString("export_tree_uri", null);
        if (string != null) {
            if (!(!AbstractC2396Xa2.p(string))) {
                string = null;
            }
            if (string != null) {
                try {
                    rk1 = Uri.parse(string);
                } catch (Throwable th) {
                    rk1 = new RK1(th);
                }
                if (rk1 instanceof RK1) {
                    rk1 = null;
                }
                Uri uri = (Uri) rk1;
                if (uri == null) {
                    return null;
                }
                List<UriPermission> persistedUriPermissions = context.getContentResolver().getPersistedUriPermissions();
                if (!persistedUriPermissions.isEmpty()) {
                    for (UriPermission uriPermission : persistedUriPermissions) {
                        if (TX2.b(uriPermission.getUri(), uri) && uriPermission.isWritePermission()) {
                            return uri;
                        }
                    }
                }
                context.getSharedPreferences("maya_code_export", 0).edit().remove("export_tree_uri").apply();
            }
        }
        return null;
    }
}
