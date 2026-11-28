package defpackage;

import android.media.MediaCodecList;
import android.media.MediaFormat;
import android.os.Build;
import java.io.IOException;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class WP2 {
    public static final C2566Yr0 a = new Object();
    public static C1854Rv0 b;

    public static C1103Kp0 a(C0556Fi1 c0556Fi1, String str, String str2, byte[] bArr, String str3, Map map, int i) {
        String str4;
        if ((i & 4) != 0) {
            bArr = null;
        }
        if ((i & 8) != 0) {
            str3 = null;
        }
        if ((i & 16) != 0) {
            map = I30.N;
        }
        Boolean bool = Boolean.FALSE;
        InterfaceC0543Ff0 interfaceC0543Ff0 = (InterfaceC0543Ff0) c0556Fi1.Q;
        String str5 = (String) interfaceC0543Ff0.l(bool);
        if (str5 == null) {
            throw new IOException("not linked");
        }
        C1103Kp0 s = c0556Fi1.s(str, str2, bArr, str3, map, str5);
        return (s.a == 401 && (str4 = (String) interfaceC0543Ff0.l(Boolean.TRUE)) != null) ? c0556Fi1.s(str, str2, bArr, str3, map, str4) : s;
    }

    public static boolean b() {
        Object rk1;
        if (Build.VERSION.SDK_INT < 29) {
            return false;
        }
        try {
            MediaCodecList mediaCodecList = new MediaCodecList(0);
            MediaFormat createAudioFormat = MediaFormat.createAudioFormat("audio/opus", 24000, 1);
            createAudioFormat.setInteger("bitrate", 32000);
            createAudioFormat.setInteger("max-input-size", 65536);
            rk1 = Boolean.valueOf(mediaCodecList.findEncoderForFormat(createAudioFormat) != null);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Object obj = Boolean.FALSE;
        if (rk1 instanceof RK1) {
            rk1 = obj;
        }
        return ((Boolean) rk1).booleanValue();
    }
}
