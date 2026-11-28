package defpackage;

import android.media.MediaCodecInfo;
import android.os.Build;
import java.util.HashMap;
import java.util.Locale;

/* renamed from: bO1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3057bO1 {
    public static volatile boolean c;
    public static final C3057bO1 a = new Object();
    public static final C0021Ae2 b = new C0021Ae2(FL1.S);
    public static final HashMap d = new HashMap();

    public static boolean a(MediaCodecInfo mediaCodecInfo) {
        boolean isHardwareAccelerated;
        if (Build.VERSION.SDK_INT >= 29) {
            isHardwareAccelerated = mediaCodecInfo.isHardwareAccelerated();
            return isHardwareAccelerated;
        }
        String lowerCase = mediaCodecInfo.getName().toLowerCase(Locale.ROOT);
        return (AbstractC2396Xa2.u(lowerCase, "omx.google.", false) || AbstractC2396Xa2.u(lowerCase, "c2.android.", false)) ? false : true;
    }
}
