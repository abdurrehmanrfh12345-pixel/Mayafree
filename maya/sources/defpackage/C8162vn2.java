package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.res.AssetFileDescriptor;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.Build;
import android.os.PowerManager;
import com.getmaya.android.R;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: vn2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8162vn2 {
    public final Context a;
    public final InterfaceC7329sT b;
    public final C5843mW0 c;
    public volatile boolean e;
    public volatile int f;
    public volatile boolean g;
    public volatile MediaPlayer h;
    public volatile F82 i;
    public volatile F82 j;
    public volatile Integer k;
    public volatile boolean n;
    public final C0021Ae2 d = new C0021Ae2(new C5776mF1(this, 28));
    public final C5680ls l = new C5680ls(this, 3);
    public final C7162rn2 m = new C7162rn2(this);

    public C8162vn2(Context context, InterfaceC7329sT interfaceC7329sT, C5843mW0 c5843mW0) {
        this.a = context;
        this.b = interfaceC7329sT;
        this.c = c5843mW0;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x002a. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0484 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:156:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:163:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:164:0x010b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:175:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x045c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0403  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
    /* JADX WARN: Type inference failed for: r0v15, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r12v10, types: [android.media.AudioManager] */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v16, types: [android.hardware.camera2.CameraManager] */
    /* JADX WARN: Type inference failed for: r12v31 */
    /* JADX WARN: Type inference failed for: r12v32 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v4, types: [CS, lT] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r1v2, types: [vn2] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(C8162vn2 c8162vn2, EnumC0057An2 enumC0057An2, long j, CS cs) {
        C6663pn2 c6663pn2;
        boolean a;
        long j2;
        boolean z;
        Object rk1;
        ?? r0;
        Object c;
        C8162vn2 c8162vn22;
        EnumC0057An2 enumC0057An22;
        long j3;
        boolean z2;
        int i;
        C4912in2 c4912in2;
        int i2;
        int i3;
        int i4;
        EnumC8912yn2 enumC8912yn2;
        EnumC8912yn2 enumC8912yn22;
        List list;
        int i5;
        C6663pn2 c6663pn22;
        Throwable th;
        int i6;
        C4912in2 c4912in22;
        int i7;
        C8162vn2 c8162vn23;
        EnumC0057An2 enumC0057An23;
        long j4;
        List list2;
        EnumC8912yn2 enumC8912yn23;
        int i8;
        C8162vn2 c8162vn24;
        EnumC0057An2 enumC0057An24;
        EnumC7579tT enumC7579tT;
        C6663pn2 c6663pn23;
        EnumC7579tT enumC7579tT2;
        int i9;
        EnumC0057An2 enumC0057An25;
        C4912in2 c4912in23;
        Throwable th2;
        int i10;
        int i11;
        ?? r13;
        Object rk12;
        Object h;
        int i12;
        EnumC0057An2 enumC0057An26;
        List list3;
        long j5;
        C8162vn2 c8162vn25;
        EnumC8912yn2 enumC8912yn24;
        C8162vn2 c8162vn26 = c8162vn2;
        EnumC0057An2 enumC0057An27 = enumC0057An2;
        c8162vn2.getClass();
        if (cs instanceof C6663pn2) {
            c6663pn2 = (C6663pn2) cs;
            int i13 = c6663pn2.c0;
            if ((i13 & Integer.MIN_VALUE) != 0) {
                c6663pn2.c0 = i13 - Integer.MIN_VALUE;
                Object obj = c6663pn2.a0;
                EnumC7579tT enumC7579tT3 = EnumC7579tT.N;
                switch (c6663pn2.c0) {
                    case 0:
                        LX2.c(obj);
                        a = c8162vn2.e().a();
                        File file = W5.a;
                        W5.c("TOUCHGUARD trip " + enumC0057An27.N + " god=" + a);
                        if (c8162vn2.e().b.getBoolean("relock", true)) {
                            c6663pn2.Q = c8162vn26;
                            c6663pn2.R = enumC0057An27;
                            j2 = j;
                            c6663pn2.V = j2;
                            c6663pn2.W = a;
                            c6663pn2.c0 = 1;
                            if (c8162vn26.h(c6663pn2) == enumC7579tT3) {
                                return enumC7579tT3;
                            }
                        } else {
                            j2 = j;
                        }
                        z = a;
                        EnumC0057An2 enumC0057An28 = enumC0057An27;
                        ?? r1 = c8162vn26;
                        if (!z) {
                            try {
                                rk1 = Boolean.valueOf(C7996v80.b.F(r1.a).a.getBoolean("touch_guard_face", false));
                            } catch (Throwable th3) {
                                rk1 = new RK1(th3);
                            }
                            Boolean bool = Boolean.FALSE;
                            boolean z3 = rk1 instanceof RK1;
                            Object obj2 = rk1;
                            if (z3) {
                                obj2 = bool;
                            }
                            if (((Boolean) obj2).booleanValue()) {
                                r0 = 1;
                                c6663pn2.Q = r1;
                                c6663pn2.R = enumC0057An28;
                                c6663pn2.V = j2;
                                c6663pn2.W = z;
                                c6663pn2.X = r0;
                                c6663pn2.c0 = 2;
                                c = r1.c(r0, c6663pn2);
                                if (c == enumC7579tT3) {
                                    return enumC7579tT3;
                                }
                                c8162vn22 = r1;
                                enumC0057An22 = enumC0057An28;
                                j3 = j2;
                                z2 = z;
                                obj = c;
                                i = r0;
                                c4912in2 = (C4912in2) obj;
                                if (!c4912in2.e) {
                                    c6663pn2.Q = null;
                                    c6663pn2.R = null;
                                    c6663pn2.c0 = 3;
                                    if (c8162vn22.i(c4912in2, c6663pn2) == enumC7579tT3) {
                                        return enumC7579tT3;
                                    }
                                    return C0589Fq2.a;
                                }
                                C0993Jn2 e = c8162vn22.e();
                                C0161Bn2 c0161Bn2 = C0161Bn2.a;
                                SharedPreferences sharedPreferences = e.b;
                                int i14 = sharedPreferences.getInt("strike", 0);
                                C6663pn2 c6663pn24 = c6663pn2;
                                long j6 = e.b.getLong("last_trip", 0L);
                                i2 = (j6 <= 0 || j3 - j6 > 600000) ? 1 : i14 + 1;
                                sharedPreferences.edit().putInt("strike", i2).putLong("last_trip", j3).putInt("since_armed", e.b.getInt("since_armed", 0) + 1).apply();
                                C0161Bn2 c0161Bn22 = C0161Bn2.a;
                                boolean g = c8162vn22.e().g();
                                boolean z4 = c8162vn22.e().b.getBoolean("warn_first", true);
                                boolean z5 = c8162vn22.e().b.getBoolean("alert_contacts", false);
                                EnumC8912yn2 enumC8912yn25 = EnumC8912yn2.P;
                                EnumC8912yn2 enumC8912yn26 = EnumC8912yn2.Q;
                                if (z2) {
                                    enumC8912yn22 = (i2 < 3 || !z5) ? enumC8912yn25 : enumC8912yn26;
                                } else {
                                    if (!g) {
                                        if (z4) {
                                            i4 = i2;
                                            i3 = 1;
                                        } else {
                                            i3 = 1;
                                            i4 = i2 + 1;
                                        }
                                        enumC8912yn2 = i4 <= i3 ? EnumC8912yn2.O : (i4 < 3 || !z5) ? enumC8912yn25 : enumC8912yn26;
                                        File file2 = W5.a;
                                        W5.c("TOUCHGUARD strike=" + i2 + " stage=" + enumC8912yn2 + " faces=" + c4912in2.b.size() + "+" + c4912in2.c);
                                        list = c4912in2.a;
                                        String f = C0161Bn2.f(c4912in2.c, c4912in2.b);
                                        i5 = (enumC8912yn2 != enumC8912yn25 || enumC8912yn2 == enumC8912yn26) ? 1 : 0;
                                        if (enumC8912yn2 != EnumC8912yn2.N) {
                                            EnumC0057An2 enumC0057An29 = enumC0057An22;
                                            boolean z6 = i5 == true ? 1 : 0;
                                            c6663pn22 = c6663pn24;
                                            th = null;
                                            i6 = 4;
                                            C8162vn2 c8162vn27 = c8162vn22;
                                            c4912in22 = c4912in2;
                                            i7 = i;
                                            c8162vn23 = c8162vn27;
                                            enumC0057An23 = enumC0057An29;
                                            j4 = j3;
                                            if (i5 != 0) {
                                            }
                                            enumC7579tT = enumC7579tT3;
                                            if (enumC8912yn2 == EnumC8912yn2.Q) {
                                            }
                                            if (i7 != 0) {
                                            }
                                            c6663pn23 = c6663pn22;
                                            enumC7579tT2 = enumC7579tT;
                                            i9 = i2;
                                            enumC0057An25 = enumC0057An23;
                                            c4912in23 = c4912in22;
                                            LV lv = AbstractC7349sY.b;
                                            C6913qn2 c6913qn2 = new C6913qn2(c8162vn23, null);
                                            c6663pn23.Q = c8162vn23;
                                            c6663pn23.R = enumC0057An25;
                                            c6663pn23.S = c4912in23;
                                            c6663pn23.T = enumC8912yn2;
                                            c6663pn23.U = list;
                                            c6663pn23.V = j4;
                                            c6663pn23.X = i9;
                                            c6663pn23.c0 = 6;
                                            h = KX2.h(lv, c6913qn2, c6663pn23);
                                            if (h != enumC7579tT2) {
                                            }
                                            return enumC7579tT2;
                                        }
                                        int size = list.size();
                                        c6663pn24.Q = c8162vn22;
                                        c6663pn24.R = enumC0057An22;
                                        c6663pn24.S = c4912in2;
                                        c6663pn24.T = enumC8912yn2;
                                        c6663pn24.U = list;
                                        c6663pn24.V = j3;
                                        c6663pn24.X = i;
                                        c6663pn24.Y = i2;
                                        c6663pn24.Z = i5 == true ? 1 : 0;
                                        c6663pn24.c0 = 4;
                                        c6663pn22 = c6663pn24;
                                        EnumC0057An2 enumC0057An210 = enumC0057An22;
                                        i6 = 4;
                                        C8162vn2 c8162vn28 = c8162vn22;
                                        boolean z7 = i5 == true ? 1 : 0;
                                        int i15 = i5 == true ? 1 : 0;
                                        boolean z8 = z2;
                                        long j7 = j3;
                                        th = null;
                                        if (c8162vn22.b(enumC0057An22, i2, size, enumC8912yn2, z7, z8, f, c6663pn22) == enumC7579tT3) {
                                            return enumC7579tT3;
                                        }
                                        c4912in22 = c4912in2;
                                        i7 = i;
                                        list2 = list;
                                        enumC8912yn23 = enumC8912yn2;
                                        i8 = i15;
                                        c8162vn24 = c8162vn28;
                                        enumC0057An24 = enumC0057An210;
                                        j4 = j7;
                                        i5 = i8;
                                        list = list2;
                                        enumC8912yn2 = enumC8912yn23;
                                        c8162vn23 = c8162vn24;
                                        enumC0057An23 = enumC0057An24;
                                        if (i5 != 0) {
                                            C0993Jn2 e2 = c8162vn23.e();
                                            int f2 = e2.a() ? 7 : e2.f();
                                            if (f2 > 0) {
                                                c8162vn23.j();
                                                c8162vn23.n = true;
                                                Object systemService = c8162vn23.a.getSystemService("audio");
                                                ?? r12 = systemService instanceof AudioManager ? (AudioManager) systemService : th;
                                                if (r12 != 0) {
                                                    try {
                                                        c8162vn23.k = Integer.valueOf(r12.getStreamVolume(i6));
                                                        r12.setStreamVolume(i6, r12.getStreamMaxVolume(i6), 0);
                                                    } catch (Exception unused) {
                                                    }
                                                }
                                                MediaPlayer mediaPlayer = new MediaPlayer();
                                                AssetFileDescriptor openRawResourceFd = c8162vn23.a.getResources().openRawResourceFd(R.raw.siren);
                                                try {
                                                    mediaPlayer.setDataSource(openRawResourceFd.getFileDescriptor(), openRawResourceFd.getStartOffset(), openRawResourceFd.getLength());
                                                    PZ2.s(openRawResourceFd, th);
                                                    mediaPlayer.setAudioAttributes(new AudioAttributes.Builder().setUsage(i6).setContentType(i6).build());
                                                    mediaPlayer.setLooping(true);
                                                    mediaPlayer.setOnPreparedListener(new M62(mediaPlayer, 1));
                                                    mediaPlayer.prepareAsync();
                                                    c8162vn23.h = mediaPlayer;
                                                    if (c8162vn23.e().b.getBoolean("torch", true)) {
                                                        Object systemService2 = c8162vn23.a.getSystemService("camera");
                                                        ?? r122 = systemService2 instanceof CameraManager ? (CameraManager) systemService2 : th;
                                                        if (r122 != 0) {
                                                            try {
                                                                String[] cameraIdList = r122.getCameraIdList();
                                                                int length = cameraIdList.length;
                                                                int i16 = 0;
                                                                while (true) {
                                                                    if (i16 < length) {
                                                                        String str = cameraIdList[i16];
                                                                        String[] strArr = cameraIdList;
                                                                        if (TX2.b(r122.getCameraCharacteristics(str).get(CameraCharacteristics.FLASH_INFO_AVAILABLE), Boolean.TRUE)) {
                                                                            rk12 = str;
                                                                        } else {
                                                                            i16++;
                                                                            cameraIdList = strArr;
                                                                        }
                                                                    } else {
                                                                        rk12 = null;
                                                                    }
                                                                }
                                                            } catch (Throwable th4) {
                                                                rk12 = new RK1(th4);
                                                            }
                                                            if (rk12 instanceof RK1) {
                                                                rk12 = null;
                                                            }
                                                            String str2 = (String) rk12;
                                                            if (str2 != null) {
                                                                c8162vn23.n = true;
                                                                InterfaceC7329sT interfaceC7329sT = c8162vn23.b;
                                                                r13 = 0;
                                                                C7912un2 c7912un2 = new C7912un2(r122, str2, null);
                                                                enumC7579tT = enumC7579tT3;
                                                                i10 = 3;
                                                                i11 = 0;
                                                                c8162vn23.j = KX2.d(interfaceC7329sT, null, 0, c7912un2, 3);
                                                                c8162vn23.i = KX2.d(c8162vn23.b, r13, i11, new C7662tn2(f2, c8162vn23, r13), i10);
                                                                if (enumC8912yn2 == EnumC8912yn2.Q) {
                                                                }
                                                                if (i7 != 0) {
                                                                }
                                                                c6663pn23 = c6663pn22;
                                                                enumC7579tT2 = enumC7579tT;
                                                                i9 = i2;
                                                                enumC0057An25 = enumC0057An23;
                                                                c4912in23 = c4912in22;
                                                                LV lv2 = AbstractC7349sY.b;
                                                                C6913qn2 c6913qn22 = new C6913qn2(c8162vn23, null);
                                                                c6663pn23.Q = c8162vn23;
                                                                c6663pn23.R = enumC0057An25;
                                                                c6663pn23.S = c4912in23;
                                                                c6663pn23.T = enumC8912yn2;
                                                                c6663pn23.U = list;
                                                                c6663pn23.V = j4;
                                                                c6663pn23.X = i9;
                                                                c6663pn23.c0 = 6;
                                                                h = KX2.h(lv2, c6913qn22, c6663pn23);
                                                                if (h != enumC7579tT2) {
                                                                }
                                                                return enumC7579tT2;
                                                            }
                                                            enumC7579tT = enumC7579tT3;
                                                            i10 = 3;
                                                            th2 = null;
                                                            i11 = 0;
                                                            r13 = th2;
                                                            c8162vn23.i = KX2.d(c8162vn23.b, r13, i11, new C7662tn2(f2, c8162vn23, r13), i10);
                                                            if (enumC8912yn2 == EnumC8912yn2.Q) {
                                                                c8162vn23.getClass();
                                                                KX2.d(c8162vn23.b, AbstractC7349sY.b, 0, new C5162jn2(c8162vn23, null), 2);
                                                            }
                                                            if (i7 != 0 && (!c4912in22.a.isEmpty())) {
                                                                c6663pn23 = c6663pn22;
                                                                c6663pn23.Q = c8162vn23;
                                                                c6663pn23.R = enumC0057An23;
                                                                c6663pn23.S = enumC8912yn2;
                                                                c6663pn23.T = list;
                                                                c6663pn23.U = null;
                                                                c6663pn23.V = j4;
                                                                c6663pn23.X = i2;
                                                                c6663pn23.c0 = 5;
                                                                obj = c8162vn23.f(c4912in22, c6663pn23);
                                                                enumC7579tT2 = enumC7579tT;
                                                                if (obj != enumC7579tT2) {
                                                                    i9 = i2;
                                                                    EnumC0057An2 enumC0057An211 = enumC0057An23;
                                                                    c4912in23 = (C4912in2) obj;
                                                                    enumC0057An25 = enumC0057An211;
                                                                    LV lv22 = AbstractC7349sY.b;
                                                                    C6913qn2 c6913qn222 = new C6913qn2(c8162vn23, null);
                                                                    c6663pn23.Q = c8162vn23;
                                                                    c6663pn23.R = enumC0057An25;
                                                                    c6663pn23.S = c4912in23;
                                                                    c6663pn23.T = enumC8912yn2;
                                                                    c6663pn23.U = list;
                                                                    c6663pn23.V = j4;
                                                                    c6663pn23.X = i9;
                                                                    c6663pn23.c0 = 6;
                                                                    h = KX2.h(lv22, c6913qn222, c6663pn23);
                                                                    if (h != enumC7579tT2) {
                                                                    }
                                                                }
                                                                return enumC7579tT2;
                                                            }
                                                            c6663pn23 = c6663pn22;
                                                            enumC7579tT2 = enumC7579tT;
                                                            i9 = i2;
                                                            enumC0057An25 = enumC0057An23;
                                                            c4912in23 = c4912in22;
                                                            LV lv222 = AbstractC7349sY.b;
                                                            C6913qn2 c6913qn2222 = new C6913qn2(c8162vn23, null);
                                                            c6663pn23.Q = c8162vn23;
                                                            c6663pn23.R = enumC0057An25;
                                                            c6663pn23.S = c4912in23;
                                                            c6663pn23.T = enumC8912yn2;
                                                            c6663pn23.U = list;
                                                            c6663pn23.V = j4;
                                                            c6663pn23.X = i9;
                                                            c6663pn23.c0 = 6;
                                                            h = KX2.h(lv222, c6913qn2222, c6663pn23);
                                                            if (h != enumC7579tT2) {
                                                                i12 = i9;
                                                                enumC0057An26 = enumC0057An25;
                                                                list3 = list;
                                                                j5 = j4;
                                                                c8162vn25 = c8162vn23;
                                                                enumC8912yn24 = enumC8912yn2;
                                                                obj = h;
                                                                C0993Jn2 e3 = c8162vn25.e();
                                                                C0889In2 c0889In2 = new C0889In2(j5, enumC0057An26, i12, enumC8912yn24, list3, (String) obj, SK.E(c4912in23.b), c4912in23.c);
                                                                synchronized (C0993Jn2.d) {
                                                                    try {
                                                                        ArrayList arrayList = new ArrayList(e3.c());
                                                                        arrayList.add(0, c0889In2);
                                                                        while (arrayList.size() > 60) {
                                                                            arrayList.remove(arrayList.size() - 1);
                                                                        }
                                                                        e3.i(arrayList);
                                                                    } catch (Throwable th5) {
                                                                        throw th5;
                                                                    }
                                                                }
                                                                return C0589Fq2.a;
                                                            }
                                                            return enumC7579tT2;
                                                        }
                                                    }
                                                    th2 = th;
                                                    enumC7579tT = enumC7579tT3;
                                                    i10 = 3;
                                                    i11 = 0;
                                                    r13 = th2;
                                                    c8162vn23.i = KX2.d(c8162vn23.b, r13, i11, new C7662tn2(f2, c8162vn23, r13), i10);
                                                    if (enumC8912yn2 == EnumC8912yn2.Q) {
                                                    }
                                                    if (i7 != 0) {
                                                    }
                                                    c6663pn23 = c6663pn22;
                                                    enumC7579tT2 = enumC7579tT;
                                                    i9 = i2;
                                                    enumC0057An25 = enumC0057An23;
                                                    c4912in23 = c4912in22;
                                                    LV lv2222 = AbstractC7349sY.b;
                                                    C6913qn2 c6913qn22222 = new C6913qn2(c8162vn23, null);
                                                    c6663pn23.Q = c8162vn23;
                                                    c6663pn23.R = enumC0057An25;
                                                    c6663pn23.S = c4912in23;
                                                    c6663pn23.T = enumC8912yn2;
                                                    c6663pn23.U = list;
                                                    c6663pn23.V = j4;
                                                    c6663pn23.X = i9;
                                                    c6663pn23.c0 = 6;
                                                    h = KX2.h(lv2222, c6913qn22222, c6663pn23);
                                                    if (h != enumC7579tT2) {
                                                    }
                                                    return enumC7579tT2;
                                                } finally {
                                                }
                                            }
                                        }
                                        enumC7579tT = enumC7579tT3;
                                        if (enumC8912yn2 == EnumC8912yn2.Q) {
                                        }
                                        if (i7 != 0) {
                                        }
                                        c6663pn23 = c6663pn22;
                                        enumC7579tT2 = enumC7579tT;
                                        i9 = i2;
                                        enumC0057An25 = enumC0057An23;
                                        c4912in23 = c4912in22;
                                        LV lv22222 = AbstractC7349sY.b;
                                        C6913qn2 c6913qn222222 = new C6913qn2(c8162vn23, null);
                                        c6663pn23.Q = c8162vn23;
                                        c6663pn23.R = enumC0057An25;
                                        c6663pn23.S = c4912in23;
                                        c6663pn23.T = enumC8912yn2;
                                        c6663pn23.U = list;
                                        c6663pn23.V = j4;
                                        c6663pn23.X = i9;
                                        c6663pn23.c0 = 6;
                                        h = KX2.h(lv22222, c6913qn222222, c6663pn23);
                                        if (h != enumC7579tT2) {
                                        }
                                        return enumC7579tT2;
                                    }
                                    enumC8912yn22 = EnumC8912yn2.N;
                                }
                                enumC8912yn2 = enumC8912yn22;
                                File file22 = W5.a;
                                W5.c("TOUCHGUARD strike=" + i2 + " stage=" + enumC8912yn2 + " faces=" + c4912in2.b.size() + "+" + c4912in2.c);
                                list = c4912in2.a;
                                String f3 = C0161Bn2.f(c4912in2.c, c4912in2.b);
                                if (enumC8912yn2 != enumC8912yn25) {
                                }
                                if (enumC8912yn2 != EnumC8912yn2.N) {
                                }
                            }
                        }
                        r0 = 0;
                        c6663pn2.Q = r1;
                        c6663pn2.R = enumC0057An28;
                        c6663pn2.V = j2;
                        c6663pn2.W = z;
                        c6663pn2.X = r0;
                        c6663pn2.c0 = 2;
                        c = r1.c(r0, c6663pn2);
                        if (c == enumC7579tT3) {
                        }
                        break;
                    case 1:
                        boolean z9 = c6663pn2.W;
                        j2 = c6663pn2.V;
                        enumC0057An27 = c6663pn2.R;
                        C8162vn2 c8162vn29 = c6663pn2.Q;
                        LX2.c(obj);
                        a = z9;
                        c8162vn26 = c8162vn29;
                        z = a;
                        EnumC0057An2 enumC0057An282 = enumC0057An27;
                        ?? r14 = c8162vn26;
                        if (!z) {
                        }
                        r0 = 0;
                        c6663pn2.Q = r14;
                        c6663pn2.R = enumC0057An282;
                        c6663pn2.V = j2;
                        c6663pn2.W = z;
                        c6663pn2.X = r0;
                        c6663pn2.c0 = 2;
                        c = r14.c(r0, c6663pn2);
                        if (c == enumC7579tT3) {
                        }
                        break;
                    case 2:
                        int i17 = c6663pn2.X;
                        z2 = c6663pn2.W;
                        long j8 = c6663pn2.V;
                        EnumC0057An2 enumC0057An212 = c6663pn2.R;
                        C8162vn2 c8162vn210 = c6663pn2.Q;
                        LX2.c(obj);
                        j3 = j8;
                        enumC0057An22 = enumC0057An212;
                        c8162vn22 = c8162vn210;
                        i = i17;
                        c4912in2 = (C4912in2) obj;
                        if (!c4912in2.e) {
                        }
                        break;
                    case 3:
                        LX2.c(obj);
                        return C0589Fq2.a;
                    case 4:
                        i8 = c6663pn2.Z;
                        int i18 = c6663pn2.Y;
                        i7 = c6663pn2.X;
                        j4 = c6663pn2.V;
                        list2 = c6663pn2.U;
                        enumC8912yn23 = (EnumC8912yn2) c6663pn2.T;
                        c4912in22 = (C4912in2) c6663pn2.S;
                        enumC0057An24 = c6663pn2.R;
                        c8162vn24 = c6663pn2.Q;
                        LX2.c(obj);
                        i2 = i18;
                        c6663pn22 = c6663pn2;
                        th = null;
                        i6 = 4;
                        i5 = i8;
                        list = list2;
                        enumC8912yn2 = enumC8912yn23;
                        c8162vn23 = c8162vn24;
                        enumC0057An23 = enumC0057An24;
                        if (i5 != 0) {
                        }
                        enumC7579tT = enumC7579tT3;
                        if (enumC8912yn2 == EnumC8912yn2.Q) {
                        }
                        if (i7 != 0) {
                        }
                        c6663pn23 = c6663pn22;
                        enumC7579tT2 = enumC7579tT;
                        i9 = i2;
                        enumC0057An25 = enumC0057An23;
                        c4912in23 = c4912in22;
                        LV lv222222 = AbstractC7349sY.b;
                        C6913qn2 c6913qn2222222 = new C6913qn2(c8162vn23, null);
                        c6663pn23.Q = c8162vn23;
                        c6663pn23.R = enumC0057An25;
                        c6663pn23.S = c4912in23;
                        c6663pn23.T = enumC8912yn2;
                        c6663pn23.U = list;
                        c6663pn23.V = j4;
                        c6663pn23.X = i9;
                        c6663pn23.c0 = 6;
                        h = KX2.h(lv222222, c6913qn2222222, c6663pn23);
                        if (h != enumC7579tT2) {
                        }
                        return enumC7579tT2;
                    case 5:
                        i9 = c6663pn2.X;
                        long j9 = c6663pn2.V;
                        List list4 = (List) c6663pn2.T;
                        EnumC8912yn2 enumC8912yn27 = (EnumC8912yn2) c6663pn2.S;
                        enumC0057An23 = c6663pn2.R;
                        c8162vn23 = c6663pn2.Q;
                        LX2.c(obj);
                        enumC8912yn2 = enumC8912yn27;
                        j4 = j9;
                        enumC7579tT2 = enumC7579tT3;
                        C6663pn2 c6663pn25 = c6663pn2;
                        list = list4;
                        c6663pn23 = c6663pn25;
                        EnumC0057An2 enumC0057An2112 = enumC0057An23;
                        c4912in23 = (C4912in2) obj;
                        enumC0057An25 = enumC0057An2112;
                        LV lv2222222 = AbstractC7349sY.b;
                        C6913qn2 c6913qn22222222 = new C6913qn2(c8162vn23, null);
                        c6663pn23.Q = c8162vn23;
                        c6663pn23.R = enumC0057An25;
                        c6663pn23.S = c4912in23;
                        c6663pn23.T = enumC8912yn2;
                        c6663pn23.U = list;
                        c6663pn23.V = j4;
                        c6663pn23.X = i9;
                        c6663pn23.c0 = 6;
                        h = KX2.h(lv2222222, c6913qn22222222, c6663pn23);
                        if (h != enumC7579tT2) {
                        }
                        return enumC7579tT2;
                    case 6:
                        int i19 = c6663pn2.X;
                        long j10 = c6663pn2.V;
                        List list5 = c6663pn2.U;
                        EnumC8912yn2 enumC8912yn28 = (EnumC8912yn2) c6663pn2.T;
                        c4912in23 = (C4912in2) c6663pn2.S;
                        EnumC0057An2 enumC0057An213 = c6663pn2.R;
                        c8162vn25 = c6663pn2.Q;
                        LX2.c(obj);
                        i12 = i19;
                        list3 = list5;
                        j5 = j10;
                        enumC8912yn24 = enumC8912yn28;
                        enumC0057An26 = enumC0057An213;
                        C0993Jn2 e32 = c8162vn25.e();
                        C0889In2 c0889In22 = new C0889In2(j5, enumC0057An26, i12, enumC8912yn24, list3, (String) obj, SK.E(c4912in23.b), c4912in23.c);
                        synchronized (C0993Jn2.d) {
                        }
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        c6663pn2 = new C6663pn2(c8162vn26, cs);
        Object obj3 = c6663pn2.a0;
        EnumC7579tT enumC7579tT32 = EnumC7579tT.N;
        switch (c6663pn2.c0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0154 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0153 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0105 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00d7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(EnumC0057An2 enumC0057An2, int i, int i2, EnumC8912yn2 enumC8912yn2, boolean z, boolean z2, String str, CS cs) {
        C5413kn2 c5413kn2;
        int i3;
        boolean z3;
        boolean z4;
        Throwable th;
        C8162vn2 c8162vn2;
        C8162vn2 c8162vn22;
        Object rk1;
        boolean z5;
        boolean z6;
        Object rk12;
        Context context;
        W82 b;
        boolean z7;
        String str2;
        String d;
        String k;
        if (cs instanceof C5413kn2) {
            c5413kn2 = (C5413kn2) cs;
            int i4 = c5413kn2.W;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c5413kn2.W = i4 - Integer.MIN_VALUE;
                Object obj = c5413kn2.U;
                Object obj2 = EnumC7579tT.N;
                i3 = c5413kn2.W;
                C3841eW2 c3841eW2 = C3841eW2.f0;
                Object obj3 = C0589Fq2.a;
                if (i3 != 0) {
                    LX2.c(obj);
                    C5843mW0 c5843mW0 = this.c;
                    if (c5843mW0.a.O != null) {
                        try {
                            C0161Bn2 c0161Bn2 = C0161Bn2.a;
                            try {
                                String c = C0161Bn2.c(enumC0057An2, i, i2, enumC8912yn2, z2, str);
                                c5413kn2.Q = this;
                                z3 = z;
                                try {
                                    c5413kn2.S = z3;
                                    z4 = z2;
                                    try {
                                        c5413kn2.T = z4;
                                        c5413kn2.W = 1;
                                        if (c5843mW0.h(c, c5413kn2) == obj2) {
                                            return obj2;
                                        }
                                        c8162vn2 = this;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        th = th;
                                        c8162vn2 = this;
                                        rk1 = new RK1(th);
                                        if (!(rk1 instanceof RK1)) {
                                        }
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    z4 = z2;
                                    th = th;
                                    c8162vn2 = this;
                                    rk1 = new RK1(th);
                                    if (!(rk1 instanceof RK1)) {
                                    }
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                z3 = z;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            z3 = z;
                        }
                    } else {
                        z3 = z;
                        z4 = z2;
                        c8162vn22 = this;
                        try {
                            C5843mW0 c5843mW02 = c8162vn22.c;
                            c5413kn2.Q = c8162vn22;
                            c5413kn2.S = z3;
                            c5413kn2.T = z4;
                            c5413kn2.W = 2;
                            obj = c5843mW02.c(c5413kn2);
                        } catch (Throwable th6) {
                            th = th6;
                            z5 = z3;
                            z6 = z4;
                            rk12 = new RK1(th);
                            if (rk12 instanceof RK1) {
                            }
                            String str3 = (String) rk12;
                            context = c8162vn22.a;
                            b = Y82.b(str3);
                            c5413kn2.Q = c8162vn22;
                            c5413kn2.R = str3;
                            c5413kn2.S = z5;
                            c5413kn2.T = z6;
                            c5413kn2.W = 3;
                            if (c3841eW2.J(context, b, c5413kn2) != obj2) {
                            }
                        }
                        if (obj != obj2) {
                            return obj2;
                        }
                        z5 = z3;
                        z6 = z4;
                        rk12 = (String) obj;
                        if (rk12 instanceof RK1) {
                        }
                        String str32 = (String) rk12;
                        context = c8162vn22.a;
                        b = Y82.b(str32);
                        c5413kn2.Q = c8162vn22;
                        c5413kn2.R = str32;
                        c5413kn2.S = z5;
                        c5413kn2.T = z6;
                        c5413kn2.W = 3;
                        if (c3841eW2.J(context, b, c5413kn2) != obj2) {
                        }
                    }
                } else if (i3 == 1) {
                    boolean z8 = c5413kn2.T;
                    z3 = c5413kn2.S;
                    C8162vn2 c8162vn23 = c5413kn2.Q;
                    try {
                        LX2.c(obj);
                        c8162vn2 = c8162vn23;
                        z4 = z8;
                    } catch (Throwable th7) {
                        th = th7;
                        c8162vn2 = c8162vn23;
                        z4 = z8;
                        rk1 = new RK1(th);
                        if (!(rk1 instanceof RK1)) {
                        }
                    }
                } else {
                    if (i3 != 2) {
                        if (i3 != 3) {
                            if (i3 == 4) {
                                LX2.c(obj);
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        z6 = c5413kn2.T;
                        z7 = c5413kn2.S;
                        str2 = c5413kn2.R;
                        c8162vn22 = c5413kn2.Q;
                        LX2.c(obj);
                        Context context2 = c8162vn22.a;
                        C8502x92 c8502x92 = Y82.a;
                        C0161Bn2 c0161Bn22 = C0161Bn2.a;
                        d = C0161Bn2.d(str2);
                        if (AbstractC2396Xa2.p(d)) {
                            d = "iske owner";
                        }
                        if (z6) {
                            k = AbstractC3830eU.k("Ye phone ", d, " ka hai. Tumhari photo le li gayi hai. Phone waapas rakh do.", z7 ? " Ab siren bajega." : " Dobara haath lagaya to siren bajega.");
                        } else {
                            k = AT0.i("Ye phone ", d, " ka hai aur god mode on hai. Tumhari photo le li gayi hai. Password se bhi ye band nahi hoga - sirf ", d, " ki awaaz se hoga. Phone waapas rakh do.");
                        }
                        W82 a = Y82.a(k, AbstractC1564Pa2.s0(str2).toString(), "iske owner", new X82(z6, z7));
                        c5413kn2.Q = null;
                        c5413kn2.R = null;
                        c5413kn2.W = 4;
                        return c3841eW2.J(context2, a, c5413kn2) != obj2 ? obj2 : obj3;
                    }
                    z6 = c5413kn2.T;
                    z5 = c5413kn2.S;
                    c8162vn22 = c5413kn2.Q;
                    try {
                        LX2.c(obj);
                        rk12 = (String) obj;
                    } catch (Throwable th8) {
                        th = th8;
                        rk12 = new RK1(th);
                        if (rk12 instanceof RK1) {
                        }
                        String str322 = (String) rk12;
                        context = c8162vn22.a;
                        b = Y82.b(str322);
                        c5413kn2.Q = c8162vn22;
                        c5413kn2.R = str322;
                        c5413kn2.S = z5;
                        c5413kn2.T = z6;
                        c5413kn2.W = 3;
                        if (c3841eW2.J(context, b, c5413kn2) != obj2) {
                        }
                    }
                    if (rk12 instanceof RK1) {
                        rk12 = "";
                    }
                    String str3222 = (String) rk12;
                    context = c8162vn22.a;
                    b = Y82.b(str3222);
                    c5413kn2.Q = c8162vn22;
                    c5413kn2.R = str3222;
                    c5413kn2.S = z5;
                    c5413kn2.T = z6;
                    c5413kn2.W = 3;
                    if (c3841eW2.J(context, b, c5413kn2) != obj2) {
                        return obj2;
                    }
                    z7 = z5;
                    str2 = str3222;
                    Context context22 = c8162vn22.a;
                    C8502x92 c8502x922 = Y82.a;
                    C0161Bn2 c0161Bn222 = C0161Bn2.a;
                    d = C0161Bn2.d(str2);
                    if (AbstractC2396Xa2.p(d)) {
                    }
                    if (z6) {
                    }
                    W82 a2 = Y82.a(k, AbstractC1564Pa2.s0(str2).toString(), "iske owner", new X82(z6, z7));
                    c5413kn2.Q = null;
                    c5413kn2.R = null;
                    c5413kn2.W = 4;
                    if (c3841eW2.J(context22, a2, c5413kn2) != obj2) {
                    }
                }
                rk1 = obj3;
                if (!(rk1 instanceof RK1)) {
                    return obj3;
                }
                c8162vn22 = c8162vn2;
                C5843mW0 c5843mW022 = c8162vn22.c;
                c5413kn2.Q = c8162vn22;
                c5413kn2.S = z3;
                c5413kn2.T = z4;
                c5413kn2.W = 2;
                obj = c5843mW022.c(c5413kn2);
                if (obj != obj2) {
                }
            }
        }
        c5413kn2 = new C5413kn2(this, cs);
        Object obj4 = c5413kn2.U;
        Object obj22 = EnumC7579tT.N;
        i3 = c5413kn2.W;
        C3841eW2 c3841eW22 = C3841eW2.f0;
        Object obj32 = C0589Fq2.a;
        if (i3 != 0) {
        }
        rk1 = obj32;
        if (!(rk1 instanceof RK1)) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(15:32|33|34|35|(1:37)|38|39|40|(1:42)|43|(2:47|(14:49|50|51|(1:53)|15|16|17|18|(0)|21|(0)(0)|24|25|(0)(0)))|45|46|25|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x012c, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x011e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /* JADX WARN: Type inference failed for: r13v16, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r13v18, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v13, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v18, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r14v19 */
    /* JADX WARN: Type inference failed for: r14v20 */
    /* JADX WARN: Type inference failed for: r14v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v16 */
    /* JADX WARN: Type inference failed for: r15v19, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r15v20 */
    /* JADX WARN: Type inference failed for: r15v21 */
    /* JADX WARN: Type inference failed for: r15v4, types: [java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x01e3 -> B:25:0x01ee). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x016c -> B:15:0x016f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(boolean z, CS cs) {
        C5663ln2 c5663ln2;
        int i;
        C8162vn2 c8162vn2;
        int i2;
        ArrayList arrayList;
        int i3;
        int i4;
        int i5;
        ArrayList arrayList2;
        boolean z2;
        ?? r15;
        List list;
        boolean z3;
        int i6;
        int i7;
        int i8;
        C8162vn2 c8162vn22;
        Object obj;
        Object rk1;
        List list2;
        boolean z4;
        int i9;
        ArrayList arrayList3;
        Object rk12;
        String str;
        int i10;
        int i11;
        ArrayList arrayList4;
        int i12 = 1;
        if (cs instanceof C5663ln2) {
            c5663ln2 = (C5663ln2) cs;
            int i13 = c5663ln2.a0;
            if ((i13 & Integer.MIN_VALUE) != 0) {
                c5663ln2.a0 = i13 - Integer.MIN_VALUE;
                Object obj2 = c5663ln2.Y;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c5663ln2.a0;
                int i14 = 2;
                if (i != 0) {
                    LX2.c(obj2);
                    H30 h30 = H30.N;
                    C4912in2 c4912in2 = new C4912in2(h30, h30, 0, 0, false);
                    C0993Jn2 e = e();
                    C0161Bn2 c0161Bn2 = C0161Bn2.a;
                    int l = BU2.l(e.b.getInt("photos", 3), 0, 6);
                    if (l <= 0) {
                        return c4912in2;
                    }
                    if (RQ2.b(this.a, "android.permission.CAMERA") != 0) {
                        W5.c("TOUCHGUARD no camera permission — no intruder photos");
                        return c4912in2;
                    }
                    ArrayList arrayList5 = new ArrayList();
                    c8162vn2 = this;
                    i2 = l;
                    arrayList = new ArrayList();
                    i3 = 0;
                    i4 = 0;
                    i5 = 0;
                    arrayList2 = arrayList5;
                    z2 = z;
                    if (i3 >= i2) {
                    }
                } else if (i == 1) {
                    i3 = c5663ln2.X;
                    i9 = c5663ln2.W;
                    int i15 = c5663ln2.V;
                    i2 = c5663ln2.U;
                    z4 = c5663ln2.T;
                    ?? r13 = c5663ln2.S;
                    list2 = c5663ln2.R;
                    c8162vn2 = c5663ln2.Q;
                    LX2.c(obj2);
                    arrayList4 = r13;
                    i4 = i15;
                    arrayList3 = arrayList4;
                    C5843mW0 c5843mW0 = c8162vn2.c;
                    c5663ln2.Q = c8162vn2;
                    c5663ln2.R = list2;
                    c5663ln2.S = arrayList3;
                    c5663ln2.T = z4;
                    c5663ln2.U = i2;
                    c5663ln2.V = i4;
                    c5663ln2.W = i9;
                    c5663ln2.X = i3;
                    c5663ln2.a0 = i14;
                    obj2 = c5843mW0.a(c5663ln2);
                    if (obj2 == enumC7579tT) {
                    }
                    rk12 = (String) obj2;
                    i8 = i9;
                    c8162vn22 = c8162vn2;
                    r15 = list2;
                    list = arrayList3;
                    boolean z5 = z4;
                    i6 = i2;
                    i7 = i4;
                    z3 = z5;
                    if (rk12 instanceof RK1) {
                    }
                    str = (String) rk12;
                    if (str != null) {
                    }
                    i10 = i14;
                    z2 = z3;
                    i11 = 1;
                    i4 = i7;
                    i2 = i6;
                    arrayList = list;
                    i5 = i8;
                    c8162vn2 = c8162vn22;
                    arrayList2 = r15;
                    i3 += i11;
                    i14 = i10;
                    i12 = i11;
                    if (i3 >= i2) {
                    }
                } else if (i == 2) {
                    i3 = c5663ln2.X;
                    i9 = c5663ln2.W;
                    int i16 = c5663ln2.V;
                    i2 = c5663ln2.U;
                    z4 = c5663ln2.T;
                    ?? r132 = c5663ln2.S;
                    list2 = c5663ln2.R;
                    c8162vn2 = c5663ln2.Q;
                    try {
                        LX2.c(obj2);
                        arrayList3 = r132;
                        i4 = i16;
                    } catch (Throwable th) {
                        Throwable th2 = th;
                        arrayList3 = r132;
                        i4 = i16;
                        rk12 = new RK1(th2);
                        i8 = i9;
                        c8162vn22 = c8162vn2;
                        r15 = list2;
                        list = arrayList3;
                        boolean z52 = z4;
                        i6 = i2;
                        i7 = i4;
                        z3 = z52;
                        if (rk12 instanceof RK1) {
                        }
                        str = (String) rk12;
                        if (str != null) {
                        }
                        i10 = i14;
                        z2 = z3;
                        i11 = 1;
                        i4 = i7;
                        i2 = i6;
                        arrayList = list;
                        i5 = i8;
                        c8162vn2 = c8162vn22;
                        arrayList2 = r15;
                        i3 += i11;
                        i14 = i10;
                        i12 = i11;
                        if (i3 >= i2) {
                        }
                    }
                    rk12 = (String) obj2;
                    i8 = i9;
                    c8162vn22 = c8162vn2;
                    r15 = list2;
                    list = arrayList3;
                    boolean z522 = z4;
                    i6 = i2;
                    i7 = i4;
                    z3 = z522;
                    if (rk12 instanceof RK1) {
                    }
                    str = (String) rk12;
                    if (str != null) {
                    }
                    i10 = i14;
                    z2 = z3;
                    i11 = 1;
                    i4 = i7;
                    i2 = i6;
                    arrayList = list;
                    i5 = i8;
                    c8162vn2 = c8162vn22;
                    arrayList2 = r15;
                    i3 += i11;
                    i14 = i10;
                    i12 = i11;
                    if (i3 >= i2) {
                    }
                } else {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i3 = c5663ln2.X;
                    i8 = c5663ln2.W;
                    i7 = c5663ln2.V;
                    i6 = c5663ln2.U;
                    z3 = c5663ln2.T;
                    list = c5663ln2.S;
                    r15 = c5663ln2.R;
                    c8162vn22 = c5663ln2.Q;
                    try {
                        LX2.c(obj2);
                        obj = null;
                        list = list;
                        r15 = r15;
                    } catch (Throwable th3) {
                        obj = null;
                        rk1 = new RK1(th3);
                    }
                    try {
                    } catch (Throwable th4) {
                        rk1 = new RK1(th4);
                    }
                    rk1 = (C4662hn2) obj2;
                    ArrayList arrayList6 = r15;
                    if (rk1 instanceof RK1) {
                        rk1 = obj;
                    }
                    C4662hn2 c4662hn2 = (C4662hn2) rk1;
                    if (c4662hn2 != null) {
                        c8162vn2 = c8162vn22;
                        z2 = z3;
                        arrayList2 = arrayList6;
                        i10 = 2;
                        i11 = 1;
                        i4 = i7;
                        i2 = i6;
                        arrayList = list;
                    } else {
                        YK.w(c4662hn2.b, list);
                        int max = Math.max(i7, c4662hn2.c);
                        if (c4662hn2.a) {
                            i8++;
                        }
                        C0161Bn2 c0161Bn22 = C0161Bn2.a;
                        i10 = 2;
                        if (z3) {
                            if (i8 >= (i6 >= 2 ? 2 : 1)) {
                                File file = W5.a;
                                W5.c("TOUCHGUARD owner face " + i8 + "/" + arrayList6.size());
                                return new C4912in2(arrayList6, list, max, i8, true);
                            }
                        }
                        c8162vn2 = c8162vn22;
                        i2 = i6;
                        z2 = z3;
                        arrayList = list;
                        arrayList2 = arrayList6;
                        i4 = max;
                        i11 = 1;
                    }
                    i5 = i8;
                    i3 += i11;
                    i14 = i10;
                    i12 = i11;
                    if (i3 >= i2) {
                        ArrayList arrayList7 = arrayList2;
                        File file2 = W5.a;
                        StringBuilder p = AbstractC5894mj.p(arrayList7.size(), i2, "TOUCHGUARD captured ", "/", " photo(s) owner=");
                        p.append(i5);
                        W5.c(p.toString());
                        return new C4912in2(arrayList7, arrayList, i4, i5, false);
                    }
                    if (i3 > 0) {
                        c5663ln2.Q = c8162vn2;
                        c5663ln2.R = arrayList2;
                        c5663ln2.S = arrayList;
                        c5663ln2.T = z2;
                        c5663ln2.U = i2;
                        c5663ln2.V = i4;
                        c5663ln2.W = i5;
                        c5663ln2.X = i3;
                        c5663ln2.a0 = i12;
                        ArrayList arrayList8 = arrayList2;
                        if (AbstractC4040fJ2.d(1000L, c5663ln2) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        i9 = i5;
                        list2 = arrayList8;
                        ArrayList arrayList9 = arrayList;
                        z4 = z2;
                        arrayList4 = arrayList9;
                        arrayList3 = arrayList4;
                        C5843mW0 c5843mW02 = c8162vn2.c;
                        c5663ln2.Q = c8162vn2;
                        c5663ln2.R = list2;
                        c5663ln2.S = arrayList3;
                        c5663ln2.T = z4;
                        c5663ln2.U = i2;
                        c5663ln2.V = i4;
                        c5663ln2.W = i9;
                        c5663ln2.X = i3;
                        c5663ln2.a0 = i14;
                        obj2 = c5843mW02.a(c5663ln2);
                        if (obj2 == enumC7579tT) {
                            return enumC7579tT;
                        }
                        rk12 = (String) obj2;
                        i8 = i9;
                        c8162vn22 = c8162vn2;
                        r15 = list2;
                        list = arrayList3;
                        boolean z5222 = z4;
                        i6 = i2;
                        i7 = i4;
                        z3 = z5222;
                        if (rk12 instanceof RK1) {
                            rk12 = null;
                        }
                        str = (String) rk12;
                        if (str != null) {
                            r15.add(str);
                            if (z3) {
                                C5843mW0 c5843mW03 = c8162vn22.c;
                                c5663ln2.Q = c8162vn22;
                                c5663ln2.R = r15;
                                c5663ln2.S = list;
                                c5663ln2.T = z3;
                                c5663ln2.U = i6;
                                c5663ln2.V = i7;
                                c5663ln2.W = i8;
                                c5663ln2.X = i3;
                                c5663ln2.a0 = 3;
                                c5843mW03.getClass();
                                obj = null;
                                obj2 = KX2.h(AbstractC7349sY.a, new S21(null, c5843mW03.a, str), c5663ln2);
                                list = list;
                                r15 = r15;
                                if (obj2 == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                rk1 = (C4662hn2) obj2;
                                ArrayList arrayList62 = r15;
                                if (rk1 instanceof RK1) {
                                }
                                C4662hn2 c4662hn22 = (C4662hn2) rk1;
                                if (c4662hn22 != null) {
                                }
                                i5 = i8;
                                i3 += i11;
                                i14 = i10;
                                i12 = i11;
                                if (i3 >= i2) {
                                }
                            }
                        }
                        i10 = i14;
                        z2 = z3;
                        i11 = 1;
                        i4 = i7;
                        i2 = i6;
                        arrayList = list;
                        i5 = i8;
                        c8162vn2 = c8162vn22;
                        arrayList2 = r15;
                        i3 += i11;
                        i14 = i10;
                        i12 = i11;
                        if (i3 >= i2) {
                        }
                    } else {
                        ArrayList arrayList10 = arrayList2;
                        arrayList3 = arrayList;
                        i9 = i5;
                        list2 = arrayList10;
                        z4 = z2;
                        C5843mW0 c5843mW022 = c8162vn2.c;
                        c5663ln2.Q = c8162vn2;
                        c5663ln2.R = list2;
                        c5663ln2.S = arrayList3;
                        c5663ln2.T = z4;
                        c5663ln2.U = i2;
                        c5663ln2.V = i4;
                        c5663ln2.W = i9;
                        c5663ln2.X = i3;
                        c5663ln2.a0 = i14;
                        obj2 = c5843mW022.a(c5663ln2);
                        if (obj2 == enumC7579tT) {
                        }
                        rk12 = (String) obj2;
                        i8 = i9;
                        c8162vn22 = c8162vn2;
                        r15 = list2;
                        list = arrayList3;
                        boolean z52222 = z4;
                        i6 = i2;
                        i7 = i4;
                        z3 = z52222;
                        if (rk12 instanceof RK1) {
                        }
                        str = (String) rk12;
                        if (str != null) {
                        }
                        i10 = i14;
                        z2 = z3;
                        i11 = 1;
                        i4 = i7;
                        i2 = i6;
                        arrayList = list;
                        i5 = i8;
                        c8162vn2 = c8162vn22;
                        arrayList2 = r15;
                        i3 += i11;
                        i14 = i10;
                        i12 = i11;
                        if (i3 >= i2) {
                        }
                    }
                }
            }
        }
        c5663ln2 = new C5663ln2(this, cs);
        Object obj22 = c5663ln2.Y;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c5663ln2.a0;
        int i142 = 2;
        if (i != 0) {
        }
    }

    public final void d(EnumC0057An2 enumC0057An2) {
        if (e().b() && !this.g) {
            long currentTimeMillis = System.currentTimeMillis();
            C0161Bn2 c0161Bn2 = C0161Bn2.a;
            long j = e().b.getLong("armed_at", 0L);
            long j2 = e().b.getLong("last_trip", 0L);
            long j3 = e().a() ? 10000L : 20000L;
            if (j > 0 && currentTimeMillis - j >= 12000) {
                if (j2 <= 0 || currentTimeMillis - j2 >= j3) {
                    this.g = true;
                    KX2.d(this.b, null, 0, new C5913mn2(this, enumC0057An2, currentTimeMillis, null), 3);
                }
            }
        }
    }

    public final C0993Jn2 e() {
        return C0993Jn2.c.j(this.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x007c -> B:12:0x0082). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(C4912in2 c4912in2, CS cs) {
        C6163nn2 c6163nn2;
        int i;
        Iterator it;
        ArrayList arrayList;
        int i2;
        C8162vn2 c8162vn2;
        Object rk1;
        if (cs instanceof C6163nn2) {
            c6163nn2 = (C6163nn2) cs;
            int i3 = c6163nn2.X;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c6163nn2.X = i3 - Integer.MIN_VALUE;
                Object obj = c6163nn2.V;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c6163nn2.X;
                if (i != 0) {
                    LX2.c(obj);
                    ArrayList arrayList2 = new ArrayList();
                    it = c4912in2.a.iterator();
                    arrayList = arrayList2;
                    i2 = 0;
                    c8162vn2 = this;
                    if (it.hasNext()) {
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i4 = c6163nn2.U;
                    it = c6163nn2.T;
                    ?? r5 = c6163nn2.S;
                    C4912in2 c4912in22 = c6163nn2.R;
                    C8162vn2 c8162vn22 = c6163nn2.Q;
                    try {
                        LX2.c(obj);
                        r5 = r5;
                    } catch (Throwable th) {
                        rk1 = new RK1(th);
                    }
                    rk1 = (C4662hn2) obj;
                    i2 = i4;
                    c4912in2 = c4912in22;
                    if (rk1 instanceof RK1) {
                        rk1 = null;
                    }
                    C4662hn2 c4662hn2 = (C4662hn2) rk1;
                    if (c4662hn2 != null) {
                        YK.w(c4662hn2.b, r5);
                        i2 = Math.max(i2, c4662hn2.c);
                    }
                    c8162vn2 = c8162vn22;
                    arrayList = r5;
                    if (it.hasNext()) {
                        String str = (String) it.next();
                        try {
                        } catch (Throwable th2) {
                            c4912in22 = c4912in2;
                            i4 = i2;
                            ArrayList arrayList3 = arrayList;
                            c8162vn22 = c8162vn2;
                            r5 = arrayList3;
                            rk1 = new RK1(th2);
                        }
                        C5843mW0 c5843mW0 = c8162vn2.c;
                        c6163nn2.Q = c8162vn2;
                        c6163nn2.R = c4912in2;
                        c6163nn2.S = arrayList;
                        c6163nn2.T = it;
                        c6163nn2.U = i2;
                        c6163nn2.X = 1;
                        c5843mW0.getClass();
                        Object h = KX2.h(AbstractC7349sY.a, new S21(null, c5843mW0.a, str), c6163nn2);
                        if (h == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c4912in22 = c4912in2;
                        i4 = i2;
                        ArrayList arrayList4 = arrayList;
                        c8162vn22 = c8162vn2;
                        obj = h;
                        r5 = arrayList4;
                        rk1 = (C4662hn2) obj;
                        i2 = i4;
                        c4912in2 = c4912in22;
                        if (rk1 instanceof RK1) {
                        }
                        C4662hn2 c4662hn22 = (C4662hn2) rk1;
                        if (c4662hn22 != null) {
                        }
                        c8162vn2 = c8162vn22;
                        arrayList = r5;
                        if (it.hasNext()) {
                            return new C4912in2(c4912in2.a, arrayList, i2, c4912in2.d, c4912in2.e);
                        }
                    }
                }
            }
        }
        c6163nn2 = new C6163nn2(this, cs);
        Object obj2 = c6163nn2.V;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c6163nn2.X;
        if (i != 0) {
        }
    }

    public final void g() {
        Object rk1;
        boolean b = e().b();
        if (b && !this.e) {
            try {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.intent.action.SCREEN_ON");
                intentFilter.addAction("android.intent.action.ACTION_POWER_DISCONNECTED");
                intentFilter.addAction("android.intent.action.USER_PRESENT");
                rk1 = Build.VERSION.SDK_INT >= 33 ? this.a.registerReceiver(this.l, intentFilter, 4) : this.a.registerReceiver(this.l, intentFilter);
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            SK1.a(rk1);
            SensorManager sensorManager = (SensorManager) this.d.getValue();
            Sensor defaultSensor = sensorManager != null ? sensorManager.getDefaultSensor(1) : null;
            if (defaultSensor == null) {
                W5.c("TOUCHGUARD no accelerometer — screen/charger signals only");
            } else {
                SensorManager sensorManager2 = (SensorManager) this.d.getValue();
                if (sensorManager2 != null) {
                    sensorManager2.registerListener(this.m, defaultSensor, 3);
                }
            }
            this.f = 0;
            this.e = true;
            File file = W5.a;
            AbstractC8195vw.v("TOUCHGUARD armed (sensitivity=", e().d().N, ")");
        }
        if (!b && this.e) {
            k();
        }
        if (!b) {
            j();
        }
        EP2.a(this.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0051, code lost:
    
        if (r6.isInteractive() == true) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(CS cs) {
        C6413on2 c6413on2;
        Object obj;
        int i;
        MayaAccessibilityService mayaAccessibilityService;
        if (cs instanceof C6413on2) {
            c6413on2 = (C6413on2) cs;
            int i2 = c6413on2.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c6413on2.S = i2 - Integer.MIN_VALUE;
                obj = c6413on2.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c6413on2.S;
                C0589Fq2 c0589Fq2 = C0589Fq2.a;
                if (i != 0) {
                    LX2.c(obj);
                    if (Build.VERSION.SDK_INT < 28) {
                        return c0589Fq2;
                    }
                    try {
                        Object systemService = this.a.getSystemService("power");
                        PowerManager powerManager = systemService instanceof PowerManager ? (PowerManager) systemService : null;
                        if (powerManager != null) {
                        }
                        return c0589Fq2;
                    } catch (Exception unused) {
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                mayaAccessibilityService = (MayaAccessibilityService) obj;
                if (mayaAccessibilityService == null) {
                    W5.c("TOUCHGUARD could not re-lock — accessibility unavailable");
                    return c0589Fq2;
                }
                try {
                    mayaAccessibilityService.performGlobalAction(8);
                } catch (Throwable unused2) {
                }
                return c0589Fq2;
            }
        }
        c6413on2 = new C6413on2(this, cs);
        obj = c6413on2.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c6413on2.S;
        C0589Fq2 c0589Fq22 = C0589Fq2.a;
        if (i != 0) {
        }
        mayaAccessibilityService = (MayaAccessibilityService) obj;
        if (mayaAccessibilityService == null) {
        }
        C3707e c3707e = C3707e.a;
        c6413on2.getClass();
        c6413on2.S = 1;
        obj = C3707e.a.a(2500L, c6413on2);
        if (obj == enumC7579tT2) {
            return enumC7579tT2;
        }
        mayaAccessibilityService = (MayaAccessibilityService) obj;
        if (mayaAccessibilityService == null) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(6:1|(2:3|(4:5|6|7|(1:(1:(1:(1:(2:13|14)(2:16|17))(11:18|19|20|21|(1:23)|24|(1:26)(1:33)|27|(1:29)|30|(1:32)(1:14)))(17:35|36|37|38|39|(1:41)|42|(1:44)|20|21|(0)|24|(0)(0)|27|(0)|30|(0)(0)))(6:48|49|50|51|52|(5:54|55|56|(1:58)|(1:60)(4:61|51|52|(2:65|(1:67)(2:68|(3:71|72|(1:74)(15:75|38|39|(0)|42|(0)|20|21|(0)|24|(0)(0)|27|(0)|30|(0)(0)))(12:70|42|(0)|20|21|(0)|24|(0)(0)|27|(0)|30|(0)(0))))(0)))(0)))(3:81|52|(0)(0))))|84|6|7|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0043, code lost:
    
        r15 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0108, code lost:
    
        r15 = new defpackage.RK1(r15);
        r14 = r14;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x017e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x017d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00f4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0104 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /* JADX WARN: Type inference failed for: r14v1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(C4912in2 c4912in2, CS cs) {
        C7412sn2 c7412sn2;
        int i;
        Object rk1;
        W82 s;
        Iterator it;
        C8162vn2 c8162vn2;
        Throwable th;
        C8162vn2 c8162vn22;
        C8162vn2 c8162vn23;
        C8162vn2 c8162vn24;
        Object rk12;
        C8162vn2 c8162vn25;
        if (cs instanceof C7412sn2) {
            c7412sn2 = (C7412sn2) cs;
            int i2 = c7412sn2.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c7412sn2.U = i2 - Integer.MIN_VALUE;
                Object obj = c7412sn2.S;
                Object obj2 = EnumC7579tT.N;
                i = c7412sn2.U;
                Object obj3 = C0589Fq2.a;
                if (i != 0) {
                    LX2.c(obj);
                    File file = W5.a;
                    W5.c("TOUCHGUARD disarm " + AbstractC2628Zg2.C(3) + " hits=" + c4912in2.d);
                    e().e(false);
                    j();
                    g();
                    it = c4912in2.a.iterator();
                    c8162vn2 = this;
                    if (it.hasNext()) {
                    }
                } else if (i == 1) {
                    it = c7412sn2.R;
                    C8162vn2 c8162vn26 = c7412sn2.Q;
                    try {
                        LX2.c(obj);
                    } catch (Throwable unused) {
                    }
                    c8162vn2 = c8162vn26;
                    if (it.hasNext()) {
                        String str = (String) it.next();
                        try {
                        } catch (Throwable unused2) {
                            c8162vn26 = c8162vn2;
                        }
                        C5843mW0 c5843mW0 = c8162vn2.c;
                        c7412sn2.Q = c8162vn2;
                        c7412sn2.R = it;
                        c7412sn2.U = 1;
                        c5843mW0.getClass();
                        Object h = KX2.h(AbstractC7349sY.b, new R21(null, c5843mW0.a, str), c7412sn2);
                        if (h != obj2) {
                            h = obj3;
                        }
                        if (h == obj2) {
                            return obj2;
                        }
                        c8162vn26 = c8162vn2;
                        c8162vn2 = c8162vn26;
                        if (it.hasNext()) {
                            if (c8162vn2.e().g()) {
                                return obj3;
                            }
                            C5843mW0 c5843mW02 = c8162vn2.c;
                            if (c5843mW02.a.O != null) {
                                try {
                                    C0161Bn2 c0161Bn2 = C0161Bn2.a;
                                    c7412sn2.Q = c8162vn2;
                                    c7412sn2.R = null;
                                    c7412sn2.U = 2;
                                } catch (Throwable th2) {
                                    C8162vn2 c8162vn27 = c8162vn2;
                                    th = th2;
                                    c8162vn22 = c8162vn27;
                                    rk12 = new RK1(th);
                                    c8162vn25 = c8162vn22;
                                    c8162vn24 = c8162vn25;
                                    if (!(rk12 instanceof RK1)) {
                                    }
                                    C5843mW0 c5843mW03 = c8162vn24.c;
                                    c7412sn2.Q = c8162vn24;
                                    c7412sn2.R = null;
                                    c7412sn2.U = 3;
                                    obj = c5843mW03.c(c7412sn2);
                                    c4912in2 = c8162vn24;
                                    if (obj == obj2) {
                                    }
                                    rk1 = (String) obj;
                                    C8162vn2 c8162vn28 = c4912in2;
                                    if (rk1 instanceof RK1) {
                                    }
                                    String str2 = (String) rk1;
                                    C3841eW2 c3841eW2 = C3841eW2.f0;
                                    Context context = c8162vn28.a;
                                    C8502x92 c8502x92 = Y82.a;
                                    C0161Bn2 c0161Bn22 = C0161Bn2.a;
                                    String d = C0161Bn2.d(str2);
                                    if (!AbstractC2396Xa2.p(d)) {
                                    }
                                    String obj4 = AbstractC1564Pa2.s0(str2).toString();
                                    C8252w92 c8252w92 = W82.c;
                                    Y82.a.getClass();
                                    s = L03.s(r4, Collections.singletonList(new C1955Su1(C8502x92.F, Collections.singletonMap("name", new C4720i12(obj4)))));
                                    if (!s.a()) {
                                    }
                                    c7412sn2.Q = null;
                                    c7412sn2.R = null;
                                    c7412sn2.U = 4;
                                    if (c3841eW2.J(context, s, c7412sn2) != obj2) {
                                    }
                                }
                                if (c5843mW02.h("[SYSTEM EVENT - TOUCH GUARD] Phone uthane wale ka chehra front camera se pehchana gaya — ye boss khud hain. Touch guard band kar diya gaya, koi siren nahi baja aur koi photo nahi rakhi gayi. Boss ko ek chhoti line me bata do ki guard band ho gaya. Koi tool mat chalao.", c7412sn2) == obj2) {
                                    return obj2;
                                }
                                c8162vn23 = c8162vn2;
                                rk12 = obj3;
                                c8162vn25 = c8162vn23;
                                c8162vn24 = c8162vn25;
                                if (!(rk12 instanceof RK1)) {
                                }
                                C5843mW0 c5843mW032 = c8162vn24.c;
                                c7412sn2.Q = c8162vn24;
                                c7412sn2.R = null;
                                c7412sn2.U = 3;
                                obj = c5843mW032.c(c7412sn2);
                                c4912in2 = c8162vn24;
                                if (obj == obj2) {
                                }
                                rk1 = (String) obj;
                                C8162vn2 c8162vn282 = c4912in2;
                                if (rk1 instanceof RK1) {
                                }
                                String str22 = (String) rk1;
                                C3841eW2 c3841eW22 = C3841eW2.f0;
                                Context context2 = c8162vn282.a;
                                C8502x92 c8502x922 = Y82.a;
                                C0161Bn2 c0161Bn222 = C0161Bn2.a;
                                String d2 = C0161Bn2.d(str22);
                                if (!AbstractC2396Xa2.p(d2)) {
                                }
                                String obj42 = AbstractC1564Pa2.s0(str22).toString();
                                C8252w92 c8252w922 = W82.c;
                                Y82.a.getClass();
                                s = L03.s(r4, Collections.singletonList(new C1955Su1(C8502x92.F, Collections.singletonMap("name", new C4720i12(obj42)))));
                                if (!s.a()) {
                                }
                                c7412sn2.Q = null;
                                c7412sn2.R = null;
                                c7412sn2.U = 4;
                                if (c3841eW22.J(context2, s, c7412sn2) != obj2) {
                                }
                            } else {
                                c8162vn24 = c8162vn2;
                                C5843mW0 c5843mW0322 = c8162vn24.c;
                                c7412sn2.Q = c8162vn24;
                                c7412sn2.R = null;
                                c7412sn2.U = 3;
                                obj = c5843mW0322.c(c7412sn2);
                                c4912in2 = c8162vn24;
                                if (obj == obj2) {
                                }
                                rk1 = (String) obj;
                                C8162vn2 c8162vn2822 = c4912in2;
                                if (rk1 instanceof RK1) {
                                }
                                String str222 = (String) rk1;
                                C3841eW2 c3841eW222 = C3841eW2.f0;
                                Context context22 = c8162vn2822.a;
                                C8502x92 c8502x9222 = Y82.a;
                                C0161Bn2 c0161Bn2222 = C0161Bn2.a;
                                String d22 = C0161Bn2.d(str222);
                                if (!AbstractC2396Xa2.p(d22)) {
                                }
                                String obj422 = AbstractC1564Pa2.s0(str222).toString();
                                C8252w92 c8252w9222 = W82.c;
                                Y82.a.getClass();
                                s = L03.s(r4, Collections.singletonList(new C1955Su1(C8502x92.F, Collections.singletonMap("name", new C4720i12(obj422)))));
                                if (!s.a()) {
                                }
                                c7412sn2.Q = null;
                                c7412sn2.R = null;
                                c7412sn2.U = 4;
                                if (c3841eW222.J(context22, s, c7412sn2) != obj2) {
                                }
                            }
                        }
                    }
                } else {
                    if (i != 2) {
                        if (i != 3) {
                            if (i == 4) {
                                LX2.c(obj);
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C8162vn2 c8162vn29 = c7412sn2.Q;
                        LX2.c(obj);
                        c4912in2 = c8162vn29;
                        rk1 = (String) obj;
                        C8162vn2 c8162vn28222 = c4912in2;
                        if (rk1 instanceof RK1) {
                            rk1 = "";
                        }
                        String str2222 = (String) rk1;
                        C3841eW2 c3841eW2222 = C3841eW2.f0;
                        Context context222 = c8162vn28222.a;
                        C8502x92 c8502x92222 = Y82.a;
                        C0161Bn2 c0161Bn22222 = C0161Bn2.a;
                        String d222 = C0161Bn2.d(str2222);
                        String concat = !AbstractC2396Xa2.p(d222) ? "Tumhe pehchan liya. Touch guard band kar diya." : d222.concat(", tumhe pehchan liya. Touch guard band kar diya.");
                        String obj4222 = AbstractC1564Pa2.s0(str2222).toString();
                        C8252w92 c8252w92222 = W82.c;
                        Y82.a.getClass();
                        s = L03.s(concat, Collections.singletonList(new C1955Su1(C8502x92.F, Collections.singletonMap("name", new C4720i12(obj4222)))));
                        if (!s.a()) {
                            s = L03.s(concat, Collections.singletonList(new C1955Su1(C8502x92.E)));
                        }
                        c7412sn2.Q = null;
                        c7412sn2.R = null;
                        c7412sn2.U = 4;
                        return c3841eW2222.J(context222, s, c7412sn2) != obj2 ? obj2 : obj3;
                    }
                    c8162vn22 = c7412sn2.Q;
                    try {
                        LX2.c(obj);
                        c8162vn23 = c8162vn22;
                        rk12 = obj3;
                        c8162vn25 = c8162vn23;
                    } catch (Throwable th3) {
                        th = th3;
                        rk12 = new RK1(th);
                        c8162vn25 = c8162vn22;
                        c8162vn24 = c8162vn25;
                        if (!(rk12 instanceof RK1)) {
                        }
                        C5843mW0 c5843mW03222 = c8162vn24.c;
                        c7412sn2.Q = c8162vn24;
                        c7412sn2.R = null;
                        c7412sn2.U = 3;
                        obj = c5843mW03222.c(c7412sn2);
                        c4912in2 = c8162vn24;
                        if (obj == obj2) {
                        }
                        rk1 = (String) obj;
                        C8162vn2 c8162vn282222 = c4912in2;
                        if (rk1 instanceof RK1) {
                        }
                        String str22222 = (String) rk1;
                        C3841eW2 c3841eW22222 = C3841eW2.f0;
                        Context context2222 = c8162vn282222.a;
                        C8502x92 c8502x922222 = Y82.a;
                        C0161Bn2 c0161Bn222222 = C0161Bn2.a;
                        String d2222 = C0161Bn2.d(str22222);
                        if (!AbstractC2396Xa2.p(d2222)) {
                        }
                        String obj42222 = AbstractC1564Pa2.s0(str22222).toString();
                        C8252w92 c8252w922222 = W82.c;
                        Y82.a.getClass();
                        s = L03.s(concat, Collections.singletonList(new C1955Su1(C8502x92.F, Collections.singletonMap("name", new C4720i12(obj42222)))));
                        if (!s.a()) {
                        }
                        c7412sn2.Q = null;
                        c7412sn2.R = null;
                        c7412sn2.U = 4;
                        if (c3841eW22222.J(context2222, s, c7412sn2) != obj2) {
                        }
                    }
                    c8162vn24 = c8162vn25;
                    if (!(rk12 instanceof RK1)) {
                        return obj3;
                    }
                    C5843mW0 c5843mW032222 = c8162vn24.c;
                    c7412sn2.Q = c8162vn24;
                    c7412sn2.R = null;
                    c7412sn2.U = 3;
                    obj = c5843mW032222.c(c7412sn2);
                    c4912in2 = c8162vn24;
                    if (obj == obj2) {
                        return obj2;
                    }
                    rk1 = (String) obj;
                    C8162vn2 c8162vn2822222 = c4912in2;
                    if (rk1 instanceof RK1) {
                    }
                    String str222222 = (String) rk1;
                    C3841eW2 c3841eW222222 = C3841eW2.f0;
                    Context context22222 = c8162vn2822222.a;
                    C8502x92 c8502x9222222 = Y82.a;
                    C0161Bn2 c0161Bn2222222 = C0161Bn2.a;
                    String d22222 = C0161Bn2.d(str222222);
                    if (!AbstractC2396Xa2.p(d22222)) {
                    }
                    String obj422222 = AbstractC1564Pa2.s0(str222222).toString();
                    C8252w92 c8252w9222222 = W82.c;
                    Y82.a.getClass();
                    s = L03.s(concat, Collections.singletonList(new C1955Su1(C8502x92.F, Collections.singletonMap("name", new C4720i12(obj422222)))));
                    if (!s.a()) {
                    }
                    c7412sn2.Q = null;
                    c7412sn2.R = null;
                    c7412sn2.U = 4;
                    if (c3841eW222222.J(context22222, s, c7412sn2) != obj2) {
                    }
                }
            }
        }
        c7412sn2 = new C7412sn2(this, cs);
        Object obj5 = c7412sn2.S;
        Object obj22 = EnumC7579tT.N;
        i = c7412sn2.U;
        Object obj32 = C0589Fq2.a;
        if (i != 0) {
        }
    }

    public final void j() {
        String[] cameraIdList;
        if (this.n) {
            this.n = false;
            F82 f82 = this.i;
            String str = null;
            if (f82 != null) {
                f82.g(null);
            }
            this.i = null;
            F82 f822 = this.j;
            if (f822 != null) {
                f822.g(null);
            }
            this.j = null;
            try {
                MediaPlayer mediaPlayer = this.h;
                if (mediaPlayer != null) {
                    if (mediaPlayer.isPlaying()) {
                        mediaPlayer.stop();
                    }
                    mediaPlayer.release();
                }
            } catch (Throwable unused) {
            }
            this.h = null;
            Integer num = this.k;
            if (num != null) {
                int intValue = num.intValue();
                this.k = null;
                try {
                    Object systemService = this.a.getSystemService("audio");
                    AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
                    if (audioManager != null) {
                        audioManager.setStreamVolume(4, intValue, 0);
                    }
                } catch (Throwable unused2) {
                }
            }
            try {
                Object systemService2 = this.a.getSystemService("camera");
                CameraManager cameraManager = systemService2 instanceof CameraManager ? (CameraManager) systemService2 : null;
                if (cameraManager == null || (cameraIdList = cameraManager.getCameraIdList()) == null) {
                    return;
                }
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
            } catch (Throwable unused3) {
            }
        }
    }

    public final void k() {
        try {
            this.a.unregisterReceiver(this.l);
        } catch (Throwable unused) {
        }
        try {
            SensorManager sensorManager = (SensorManager) this.d.getValue();
            if (sensorManager != null) {
                sensorManager.unregisterListener(this.m);
            }
        } catch (Throwable unused2) {
        }
        this.e = false;
        this.f = 0;
        W5.c("TOUCHGUARD disarmed");
    }
}
