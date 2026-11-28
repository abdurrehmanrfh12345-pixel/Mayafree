package defpackage;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.location.Location;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.telephony.TelephonyManager;
import com.getmaya.android.R;

/* loaded from: classes.dex */
public final class X62 {
    public final Context a;
    public final LL0 b;
    public volatile F82 d;
    public volatile F82 e;
    public volatile MediaPlayer f;
    public volatile F82 g;
    public volatile F82 i;
    public volatile boolean j;
    public final AS c = AbstractC5815mP0.a(AbstractC6588pV.c(AbstractC5565lP0.a(), AbstractC7349sY.a));
    public volatile int h = -1;

    public X62(Context context, LL0 ll0) {
        this.a = context;
        this.b = ll0;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(X62 x62, String str, CS cs) {
        Q62 q62;
        int i;
        String obj;
        String str2;
        String str3;
        x62.getClass();
        if (cs instanceof Q62) {
            q62 = (Q62) cs;
            int i2 = q62.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                q62.U = i2 - Integer.MIN_VALUE;
                Object obj2 = q62.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = q62.U;
                if (i != 0) {
                    LX2.c(obj2);
                    obj = AbstractC1564Pa2.s0(str).toString();
                    if (obj.length() == 0) {
                        obj = "Main";
                    }
                    Location k = x62.b.k();
                    if (k == null) {
                        str2 = "📍 Location abhi nahi mil paayi (GPS off ho sakta hai).";
                        StringBuilder sb = new StringBuilder("🆘 SOS EMERGENCY 🆘\n");
                        sb.append(obj + " ko turant help chahiye / needs urgent help.\n");
                        sb.append(str2);
                        sb.append("\nPlease call or reach immediately.\n— sent automatically by Maya");
                        return sb.toString();
                    }
                    String str4 = "https://maps.google.com/?q=" + k.getLatitude() + "," + k.getLongitude();
                    LV lv = AbstractC7349sY.b;
                    R62 r62 = new R62(x62, null);
                    q62.Q = obj;
                    q62.R = str4;
                    q62.U = 1;
                    Object h = KX2.h(lv, r62, q62);
                    if (h == enumC7579tT) {
                        return enumC7579tT;
                    }
                    obj2 = h;
                    str3 = str4;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str3 = q62.R;
                    obj = q62.Q;
                    LX2.c(obj2);
                }
                String str5 = (String) obj2;
                str2 = (str5 != null || AbstractC2396Xa2.p(str5)) ? AbstractC5894mj.s("📍 Location: ", str3) : AT0.i("📍 Location: ", str3, " (", str5, ")");
                StringBuilder sb2 = new StringBuilder("🆘 SOS EMERGENCY 🆘\n");
                sb2.append(obj + " ko turant help chahiye / needs urgent help.\n");
                sb2.append(str2);
                sb2.append("\nPlease call or reach immediately.\n— sent automatically by Maya");
                return sb2.toString();
            }
        }
        q62 = new Q62(x62, cs);
        Object obj22 = q62.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = q62.U;
        if (i != 0) {
        }
        String str52 = (String) obj22;
        if (str52 != null) {
        }
        StringBuilder sb22 = new StringBuilder("🆘 SOS EMERGENCY 🆘\n");
        sb22.append(obj + " ko turant help chahiye / needs urgent help.\n");
        sb22.append(str2);
        sb22.append("\nPlease call or reach immediately.\n— sent automatically by Maya");
        return sb22.toString();
    }

    public static final void b(X62 x62) {
        Object rk1;
        x62.f();
        F82 f82 = x62.i;
        if (f82 != null) {
            f82.g(null);
        }
        x62.i = KX2.d(x62.c, null, 0, new U62(x62, null), 3);
        try {
            Object systemService = x62.a.getSystemService("audio");
            AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
            if (audioManager != null) {
                try {
                    rk1 = Integer.valueOf(audioManager.getStreamVolume(4));
                } catch (Throwable th) {
                    rk1 = new RK1(th);
                }
                if (rk1 instanceof RK1) {
                    rk1 = -1;
                }
                x62.h = ((Number) rk1).intValue();
                audioManager.setStreamVolume(4, audioManager.getStreamMaxVolume(4), 0);
            }
            MediaPlayer mediaPlayer = new MediaPlayer();
            AssetFileDescriptor openRawResourceFd = x62.a.getResources().openRawResourceFd(R.raw.siren);
            try {
                mediaPlayer.setDataSource(openRawResourceFd.getFileDescriptor(), openRawResourceFd.getStartOffset(), openRawResourceFd.getLength());
                PZ2.s(openRawResourceFd, null);
                mediaPlayer.setAudioStreamType(4);
                mediaPlayer.setLooping(true);
                mediaPlayer.setOnPreparedListener(new M62(mediaPlayer, 0));
                mediaPlayer.prepareAsync();
                x62.f = mediaPlayer;
            } finally {
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [android.hardware.camera2.CameraManager] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r6v0, types: [RK1] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.String] */
    public static final void c(X62 x62) {
        ?? rk1;
        x62.g();
        Object systemService = x62.a.getSystemService("camera");
        ?? r0 = systemService instanceof CameraManager ? (CameraManager) systemService : 0;
        if (r0 == 0) {
            return;
        }
        try {
            ?? cameraIdList = r0.getCameraIdList();
            int length = cameraIdList.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    rk1 = 0;
                    break;
                }
                rk1 = cameraIdList[i];
                if (TX2.b(r0.getCameraCharacteristics(rk1).get(CameraCharacteristics.FLASH_INFO_AVAILABLE), Boolean.TRUE)) {
                    break;
                } else {
                    i++;
                }
            }
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        boolean z = rk1 instanceof RK1;
        String str = rk1;
        if (z) {
            str = null;
        }
        String str2 = str;
        if (str2 == null) {
            return;
        }
        x62.g = KX2.d(x62.c, null, 0, new V62(r0, str2, null), 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00ad -> B:10:0x00b1). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object d(X62 x62, long j, CS cs) {
        W62 w62;
        int i;
        long j2;
        W62 w622;
        long j3;
        TelephonyManager telephonyManager;
        int i2;
        long j4;
        F82 f82;
        X62 x622 = x62;
        x62.getClass();
        if (cs instanceof W62) {
            w62 = (W62) cs;
            int i3 = w62.Y;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                w62.Y = i3 - Integer.MIN_VALUE;
                Object obj = w62.W;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = w62.Y;
                if (i != 0) {
                    LX2.c(obj);
                    Object systemService = x622.a.getSystemService("phone");
                    TelephonyManager telephonyManager2 = systemService instanceof TelephonyManager ? (TelephonyManager) systemService : null;
                    if (telephonyManager2 == null) {
                        return Boolean.TRUE;
                    }
                    j2 = 0;
                    w622 = w62;
                    j3 = 1000;
                    telephonyManager = telephonyManager2;
                    i2 = 0;
                    j4 = j;
                    if (j2 < j4) {
                    }
                    return Boolean.valueOf(i2 != 0);
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                long j5 = w62.U;
                long j6 = w62.T;
                int i4 = w62.V;
                long j7 = w62.S;
                TelephonyManager telephonyManager3 = w62.R;
                X62 x623 = w62.Q;
                LX2.c(obj);
                int i5 = i4;
                TelephonyManager telephonyManager4 = telephonyManager3;
                x622 = x623;
                w622 = w62;
                j4 = j7;
                j3 = j6;
                long j8 = j5 + j3;
                telephonyManager = telephonyManager4;
                i2 = i5;
                j2 = j8;
                if (j2 < j4 || (f82 = x622.e) == null || !f82.c()) {
                    return Boolean.valueOf(i2 != 0);
                }
                try {
                    int callState = telephonyManager.getCallState();
                    if (callState == 0) {
                        if (i2 != 0 && j2 >= 8000) {
                            return Boolean.TRUE;
                        }
                        if (i2 != 0) {
                            return Boolean.FALSE;
                        }
                    } else if (callState == 2) {
                        i2 = 1;
                    }
                    w622.Q = x622;
                    w622.R = telephonyManager;
                    w622.S = j4;
                    w622.V = i2;
                    w622.T = j3;
                    w622.U = j2;
                    w622.Y = 1;
                    if (AbstractC4040fJ2.d(j3, w622) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    long j9 = j2;
                    telephonyManager4 = telephonyManager;
                    i5 = i2;
                    j5 = j9;
                    long j82 = j5 + j3;
                    telephonyManager = telephonyManager4;
                    i2 = i5;
                    j2 = j82;
                    if (j2 < j4) {
                    }
                    return Boolean.valueOf(i2 != 0);
                } catch (SecurityException unused) {
                    return Boolean.TRUE;
                }
            }
        }
        w62 = new W62(x622, cs);
        Object obj2 = w62.W;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = w62.Y;
        if (i != 0) {
        }
    }

    public final synchronized boolean e() {
        boolean z;
        z = this.j;
        F82 f82 = this.d;
        if (f82 != null) {
            f82.g(null);
        }
        this.d = null;
        F82 f822 = this.e;
        if (f822 != null) {
            f822.g(null);
        }
        this.e = null;
        F82 f823 = this.i;
        if (f823 != null) {
            f823.g(null);
        }
        this.i = null;
        f();
        g();
        this.j = false;
        return z;
    }

    public final void f() {
        try {
            MediaPlayer mediaPlayer = this.f;
            if (mediaPlayer != null) {
                if (mediaPlayer.isPlaying()) {
                    mediaPlayer.stop();
                }
                mediaPlayer.release();
            }
        } catch (Throwable unused) {
        }
        this.f = null;
        int i = this.h;
        if (i >= 0) {
            this.h = -1;
            try {
                Object systemService = this.a.getSystemService("audio");
                AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
                if (audioManager != null) {
                    audioManager.setStreamVolume(4, i, 0);
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public final void g() {
        F82 f82 = this.g;
        String str = null;
        if (f82 != null) {
            f82.g(null);
        }
        this.g = null;
        Object systemService = this.a.getSystemService("camera");
        CameraManager cameraManager = systemService instanceof CameraManager ? (CameraManager) systemService : null;
        if (cameraManager == null) {
            return;
        }
        try {
            String[] cameraIdList = cameraManager.getCameraIdList();
            int length = cameraIdList.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                String str2 = cameraIdList[i];
                if (TX2.b(cameraManager.getCameraCharacteristics(str2).get(CameraCharacteristics.FLASH_INFO_AVAILABLE), Boolean.TRUE)) {
                    str = str2;
                    break;
                }
                i++;
            }
            if (str != null) {
                cameraManager.setTorchMode(str, false);
            }
        } catch (Throwable unused) {
        }
    }
}
