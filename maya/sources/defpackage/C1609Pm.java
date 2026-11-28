package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.io.File;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: Pm, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1609Pm {
    public static final ConcurrentHashMap a = new ConcurrentHashMap();
    public static final ConcurrentHashMap.KeySetView b = ConcurrentHashMap.newKeySet();
    public static final C0021Ae2 c = new C0021Ae2(C7711u.r0);

    public static final C4109fb a(File file) {
        Object rk1;
        if (!file.isFile() || file.length() < 64) {
            return null;
        }
        try {
            Bitmap decodeFile = BitmapFactory.decodeFile(file.getPath());
            rk1 = decodeFile != null ? new C4109fb(decodeFile) : null;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        return (C4109fb) (rk1 instanceof RK1 ? null : rk1);
    }
}
