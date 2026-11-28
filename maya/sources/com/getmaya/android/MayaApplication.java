package com.getmaya.android;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.security.crypto.MasterKey;
import defpackage.AbstractC0169Bp2;
import defpackage.AbstractC1177Lh2;
import defpackage.AbstractC1564Pa2;
import defpackage.AbstractC1675Qc1;
import defpackage.AbstractC3098bY2;
import defpackage.AbstractC3312cP2;
import defpackage.AbstractC3541dK0;
import defpackage.AbstractC4088fV2;
import defpackage.AbstractC4126ff0;
import defpackage.AbstractC5565lP0;
import defpackage.AbstractC5815mP0;
import defpackage.AbstractC6588pV;
import defpackage.AbstractC7215s02;
import defpackage.AbstractC7349sY;
import defpackage.AbstractC8066vP2;
import defpackage.C0030Ah;
import defpackage.C0723Gy0;
import defpackage.C1727Qp1;
import defpackage.C2210Vg0;
import defpackage.C2700Zy2;
import defpackage.C3290cK0;
import defpackage.C5088jV0;
import defpackage.C5339kV0;
import defpackage.C6175nq2;
import defpackage.C6425oq2;
import defpackage.C6887qh0;
import defpackage.C7450sx0;
import defpackage.C7613tb1;
import defpackage.C7863ub1;
import defpackage.C8113vb1;
import defpackage.C8363wb1;
import defpackage.ET;
import defpackage.GA1;
import defpackage.HT;
import defpackage.IW1;
import defpackage.KN2;
import defpackage.KX2;
import defpackage.LV;
import defpackage.RK1;
import defpackage.SJ0;
import defpackage.TX2;
import defpackage.VT2;
import defpackage.W5;
import java.io.File;
import java.lang.Thread;
import java.util.Set;
import kotlin.Metadata;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/getmaya/android/MayaApplication;", "Landroid/app/Application;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class MayaApplication extends Application {
    public static volatile Context N;

    /* JADX WARN: Can't wrap try/catch for region: R(61:1|(1:3)|(2:4|5)|6|(4:7|8|(1:10)(2:200|32)|11)|(3:12|13|(1:15)(3:194|(1:196)|197))|(2:16|17)|18|(5:19|20|21|(1:23)(1:190)|24)|(52:184|(2:186|(1:188))(1:189)|27|(1:29)|30|(50:35|(1:182)|39|(1:(3:153|(1:155)(1:157)|156)(2:158|(2:172|(3:174|(2:176|(1:178)(1:180))(1:181)|179))(3:164|(2:166|(1:168)(1:170))(1:171)|169)))(3:43|(1:45)(1:151)|46)|47|48|49|50|(2:145|(1:147)(1:148))(1:53)|54|55|(1:59)|60|61|62|(1:142)|65|(1:67)|69|70|(1:137)|73|74|75|76|77|78|79|(1:81)|82|(1:84)(1:127)|85|86|87|88|89|90|(1:92)|93|(2:95|96)|97|376|102|103|105|106|108|109|110|111)|183|(1:37)|182|39|(1:41)|(0)(0)|47|48|49|50|(0)|145|(0)(0)|54|55|(2:57|59)|60|61|62|(1:64)(2:139|142)|65|(0)|69|70|(1:72)(2:134|137)|73|74|75|76|77|78|79|(0)|82|(0)(0)|85|86|87|88|89|90|(0)|93|(0)|97|376)|26|27|(0)|30|(47:32|35|(0)|182|39|(0)|(0)(0)|47|48|49|50|(0)|145|(0)(0)|54|55|(0)|60|61|62|(0)(0)|65|(0)|69|70|(0)(0)|73|74|75|76|77|78|79|(0)|82|(0)(0)|85|86|87|88|89|90|(0)|93|(0)|97|376)|183|(0)|182|39|(0)|(0)(0)|47|48|49|50|(0)|145|(0)(0)|54|55|(0)|60|61|62|(0)(0)|65|(0)|69|70|(0)(0)|73|74|75|76|77|78|79|(0)|82|(0)(0)|85|86|87|88|89|90|(0)|93|(0)|97|376) */
    /* JADX WARN: Can't wrap try/catch for region: R(67:1|(1:3)|4|5|6|(4:7|8|(1:10)(2:200|32)|11)|(3:12|13|(1:15)(3:194|(1:196)|197))|16|17|18|19|20|21|(1:23)(1:190)|24|(52:184|(2:186|(1:188))(1:189)|27|(1:29)|30|(50:35|(1:182)|39|(1:(3:153|(1:155)(1:157)|156)(2:158|(2:172|(3:174|(2:176|(1:178)(1:180))(1:181)|179))(3:164|(2:166|(1:168)(1:170))(1:171)|169)))(3:43|(1:45)(1:151)|46)|47|48|49|50|(2:145|(1:147)(1:148))(1:53)|54|55|(1:59)|60|61|62|(1:142)|65|(1:67)|69|70|(1:137)|73|74|75|76|77|78|79|(1:81)|82|(1:84)(1:127)|85|86|87|88|89|90|(1:92)|93|(2:95|96)|97|376|102|103|105|106|108|109|110|111)|183|(1:37)|182|39|(1:41)|(0)(0)|47|48|49|50|(0)|145|(0)(0)|54|55|(2:57|59)|60|61|62|(1:64)(2:139|142)|65|(0)|69|70|(1:72)(2:134|137)|73|74|75|76|77|78|79|(0)|82|(0)(0)|85|86|87|88|89|90|(0)|93|(0)|97|376)|26|27|(0)|30|(47:32|35|(0)|182|39|(0)|(0)(0)|47|48|49|50|(0)|145|(0)(0)|54|55|(0)|60|61|62|(0)(0)|65|(0)|69|70|(0)(0)|73|74|75|76|77|78|79|(0)|82|(0)(0)|85|86|87|88|89|90|(0)|93|(0)|97|376)|183|(0)|182|39|(0)|(0)(0)|47|48|49|50|(0)|145|(0)(0)|54|55|(0)|60|61|62|(0)(0)|65|(0)|69|70|(0)(0)|73|74|75|76|77|78|79|(0)|82|(0)(0)|85|86|87|88|89|90|(0)|93|(0)|97|376) */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0344, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x0345, code lost:
    
        r4 = new defpackage.RK1(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x030b, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x030c, code lost:
    
        r0 = new defpackage.RK1(r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:127:0x031d A[Catch: all -> 0x032f, TRY_LEAVE, TryCatch #14 {all -> 0x032f, blocks: (B:76:0x02f7, B:79:0x0312, B:82:0x0318, B:127:0x031d, B:131:0x030c, B:78:0x02f9), top: B:75:0x02f7, inners: #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02de A[Catch: all -> 0x02eb, TryCatch #10 {all -> 0x02eb, blocks: (B:70:0x02cd, B:73:0x02e8, B:134:0x02de), top: B:69:0x02cd }] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02b9 A[Catch: all -> 0x02cd, TryCatch #11 {all -> 0x02cd, blocks: (B:62:0x02aa, B:65:0x02c3, B:67:0x02c9, B:139:0x02b9), top: B:61:0x02aa }] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x024e A[Catch: all -> 0x028d, TRY_LEAVE, TryCatch #12 {all -> 0x028d, blocks: (B:50:0x0210, B:53:0x0230, B:145:0x0239, B:148:0x024e), top: B:49:0x0210 }] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0165 A[Catch: all -> 0x020a, TryCatch #7 {all -> 0x020a, blocks: (B:20:0x0095, B:27:0x00e0, B:29:0x00f6, B:30:0x0115, B:32:0x0119, B:37:0x0126, B:41:0x0134, B:43:0x0138, B:46:0x0147, B:47:0x0207, B:153:0x0165, B:156:0x0171, B:160:0x018c, B:162:0x0190, B:164:0x0194, B:169:0x01a7, B:172:0x01d1, B:174:0x01d5, B:179:0x01e8, B:183:0x0120, B:184:0x00d4, B:186:0x00d8, B:189:0x00de, B:190:0x00b9), top: B:19:0x0095 }] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00f6 A[Catch: all -> 0x020a, TryCatch #7 {all -> 0x020a, blocks: (B:20:0x0095, B:27:0x00e0, B:29:0x00f6, B:30:0x0115, B:32:0x0119, B:37:0x0126, B:41:0x0134, B:43:0x0138, B:46:0x0147, B:47:0x0207, B:153:0x0165, B:156:0x0171, B:160:0x018c, B:162:0x0190, B:164:0x0194, B:169:0x01a7, B:172:0x01d1, B:174:0x01d5, B:179:0x01e8, B:183:0x0120, B:184:0x00d4, B:186:0x00d8, B:189:0x00de, B:190:0x00b9), top: B:19:0x0095 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0126 A[Catch: all -> 0x020a, TryCatch #7 {all -> 0x020a, blocks: (B:20:0x0095, B:27:0x00e0, B:29:0x00f6, B:30:0x0115, B:32:0x0119, B:37:0x0126, B:41:0x0134, B:43:0x0138, B:46:0x0147, B:47:0x0207, B:153:0x0165, B:156:0x0171, B:160:0x018c, B:162:0x0190, B:164:0x0194, B:169:0x01a7, B:172:0x01d1, B:174:0x01d5, B:179:0x01e8, B:183:0x0120, B:184:0x00d4, B:186:0x00d8, B:189:0x00de, B:190:0x00b9), top: B:19:0x0095 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0134 A[Catch: all -> 0x020a, TRY_ENTER, TryCatch #7 {all -> 0x020a, blocks: (B:20:0x0095, B:27:0x00e0, B:29:0x00f6, B:30:0x0115, B:32:0x0119, B:37:0x0126, B:41:0x0134, B:43:0x0138, B:46:0x0147, B:47:0x0207, B:153:0x0165, B:156:0x0171, B:160:0x018c, B:162:0x0190, B:164:0x0194, B:169:0x01a7, B:172:0x01d1, B:174:0x01d5, B:179:0x01e8, B:183:0x0120, B:184:0x00d4, B:186:0x00d8, B:189:0x00de, B:190:0x00b9), top: B:19:0x0095 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x022e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x02b8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x02c9 A[Catch: all -> 0x02cd, TRY_LEAVE, TryCatch #11 {all -> 0x02cd, blocks: (B:62:0x02aa, B:65:0x02c3, B:67:0x02c9, B:139:0x02b9), top: B:61:0x02aa }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x02dd A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0355 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0377 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // android.app.Application
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onCreate() {
        String d;
        Object rk1;
        String str;
        SJ0 sj0;
        Object rk12;
        String str2;
        IW1 d2;
        String str3;
        String E;
        IW1 d3;
        String str4;
        String E2;
        SharedPreferences sharedPreferences;
        long currentTimeMillis;
        long j;
        HT a;
        SharedPreferences sharedPreferences2;
        long currentTimeMillis2;
        C7863ub1 c7863ub1;
        String str5;
        String str6;
        long j2;
        C8113vb1 c;
        C7613tb1 c7613tb1;
        ET a2;
        String str7;
        super.onCreate();
        N = getApplicationContext();
        if (!AbstractC8066vP2.c) {
            AbstractC8066vP2.c = true;
            final Context applicationContext = getApplicationContext();
            final Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
            Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: cn1
                @Override // java.lang.Thread.UncaughtExceptionHandler
                public final void uncaughtException(Thread thread, Throwable th) {
                    try {
                        AbstractC8066vP2.d(applicationContext, thread.getName(), th);
                    } catch (Throwable unused) {
                    }
                    Thread.UncaughtExceptionHandler uncaughtExceptionHandler = defaultUncaughtExceptionHandler;
                    if (uncaughtExceptionHandler != null) {
                        uncaughtExceptionHandler.uncaughtException(thread, th);
                    }
                }
            });
        }
        try {
            W5.b(this);
        } catch (Throwable unused) {
        }
        try {
            Object obj = C6425oq2.a;
            if (!C6425oq2.b) {
                synchronized (C6425oq2.a) {
                    C6425oq2.d(this);
                }
            }
            KX2.d(AbstractC5815mP0.a(AbstractC6588pV.c(AbstractC5565lP0.a(), AbstractC7349sY.b)), null, 0, new C6175nq2(this, null), 3);
        } catch (Throwable unused2) {
        }
        try {
            Context applicationContext2 = getApplicationContext();
            SharedPreferences sharedPreferences3 = applicationContext2.getSharedPreferences("maya_wake_comeback", 0);
            if (!sharedPreferences3.getBoolean("done_5_2_35", false)) {
                boolean z = AbstractC4088fV2.c(applicationContext2).b;
                if (!z) {
                    AbstractC4088fV2.g(applicationContext2, "keep_wake_word", true);
                }
                KX2.d(AbstractC5815mP0.a(AbstractC7349sY.b), null, 0, new C2700Zy2(applicationContext2, sharedPreferences3, z, null), 3);
            }
        } catch (Exception unused3) {
        }
        try {
            C0030Ah.N.a(this);
        } catch (Throwable unused4) {
        }
        C8363wb1 c8363wb1 = C8363wb1.a;
        try {
            C8363wb1.h = getApplicationContext();
            sharedPreferences2 = getApplicationContext().getSharedPreferences("maya_model_runtime", 0);
            currentTimeMillis2 = System.currentTimeMillis();
            if (sharedPreferences2.contains("stage")) {
                str5 = "MODELS guard — holding stage ";
                str6 = "MODELS guard — stage ";
                c7863ub1 = new C7863ub1(sharedPreferences2.getLong("handled", 0L), sharedPreferences2.getInt("stage", 0), sharedPreferences2.getInt("generation", 0));
            } else {
                str5 = "MODELS guard — holding stage ";
                str6 = "MODELS guard — stage ";
                c7863ub1 = null;
            }
        } catch (Throwable unused5) {
        }
        if (c7863ub1 != null) {
            if (c7863ub1.c == 2) {
                j2 = c7863ub1.b;
            } else if (c7863ub1.a > 0) {
                j2 = currentTimeMillis2;
            }
            c = KN2.c(c7863ub1, C8363wb1.b(j2, this), currentTimeMillis2);
            C8363wb1.b = c.a.a;
            if (!TX2.b(c7863ub1, c.a)) {
                sharedPreferences2.edit().putInt("stage", c.a.a).putLong("handled", c.a.b).putInt("generation", c.a.c).apply();
            }
            c7613tb1 = c.b;
            if (c7613tb1 == null && C8363wb1.b <= 0) {
                a2 = null;
                if (a2 != null || (str7 = a2.a()) == null) {
                    str7 = "not reported";
                }
                String str8 = "?";
                if (c7613tb1 == null && C8363wb1.b >= 2) {
                    C8363wb1.c = true;
                    File file = W5.a;
                    String str9 = c7613tb1.c;
                    if (str9.length() != 0) {
                        str8 = str9;
                    }
                    W5.c("MODELS guard — stage 2 (off): the model runtime crashed again on the careful rung, thread " + ((Object) str8) + "; cores online " + str7 + ". Wake word and every on-device model are off on this phone");
                } else if (c7613tb1 == null) {
                    File file2 = W5.a;
                    String str10 = c7613tb1.c;
                    if (str10.length() != 0) {
                        str8 = str10;
                    }
                    W5.c("MODELS guard — stage 1 (careful): the last native crash was in the model runtime, thread " + ((Object) str8) + "; cores online " + str7);
                } else if (c7863ub1 != null && c7863ub1.c != 2 && C8363wb1.b > 0) {
                    File file3 = W5.a;
                    int i = C8363wb1.b;
                    int i2 = C8363wb1.b;
                    String str11 = i2 != 0 ? i2 != 1 ? "off" : "careful" : "normal";
                    W5.c(str6 + i + " (" + str11 + "): carried over from stage " + c7863ub1.a + " of the earlier ladder; cores online " + str7);
                } else if (C8363wb1.b > 0) {
                    File file4 = W5.a;
                    int i3 = C8363wb1.b;
                    int i4 = C8363wb1.b;
                    W5.c(str5 + i3 + " (" + (i4 != 0 ? i4 != 1 ? "off" : "careful" : "normal") + "); cores online " + str7);
                }
                C8363wb1.g();
                sharedPreferences = getApplicationContext().getSharedPreferences("maya_safe_start", 0);
                currentTimeMillis = System.currentTimeMillis();
                j = sharedPreferences.getLong("until", 0L);
                int i5 = sharedPreferences.getInt("version", 0);
                if (j > currentTimeMillis || i5 != 256) {
                    a = AbstractC1675Qc1.a(AbstractC3098bY2.b(this), currentTimeMillis, sharedPreferences.getLong("ignore_before", 0L));
                    if (!a.a) {
                        AbstractC3098bY2.a = true;
                        AbstractC3098bY2.b = true;
                        sharedPreferences.edit().putLong("until", currentTimeMillis + 43200000).putInt("version", MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE).apply();
                        File file5 = W5.a;
                        long j3 = 1000;
                        W5.c("SAFE start — 3 native crashes in " + (a.b / j3) + "s, the last " + (a.c / j3) + "s ago: wake word, 3D character and wallpaper player off for 12h");
                    }
                } else {
                    AbstractC3098bY2.a = true;
                    W5.c("SAFE start — light mode still held (wake word, 3D character and wallpaper player off)");
                }
                int[] iArr = C0723Gy0.a;
                d = C0723Gy0.d(this);
                if (d != null && !d.equalsIgnoreCase((String) C0723Gy0.b.getValue())) {
                    C0723Gy0.c = true;
                }
                C0723Gy0.b(this);
                d3 = IW1.g.d(this);
                str4 = "";
                if (d3.v() && (E2 = d3.E("prompt_bundle_json")) != null) {
                    str4 = E2;
                }
                if (str4.length() > 0) {
                    VT2.b(str4);
                }
                String str12 = AbstractC7215s02.a;
                d2 = IW1.g.d(this);
                str3 = "";
                if (d2.v() && (E = d2.E("skill_bundle_json")) != null) {
                    str3 = E;
                }
                AbstractC7215s02.a(str3);
                AbstractC3312cP2.h("tool-bundle", new C7450sx0(this, 10));
                Set set = AbstractC4126ff0.a;
                rk12 = getApplicationContext().getSharedPreferences("maya_free_tools", 0).getString("names", null);
                if (rk12 instanceof RK1) {
                    rk12 = null;
                }
                str2 = (String) rk12;
                if (str2 == null) {
                    AbstractC4126ff0.b = AbstractC4126ff0.b(AbstractC1564Pa2.d0(str2, new char[]{','}, 0, 6));
                }
                C3290cK0 c3290cK0 = AbstractC3541dK0.a;
                rk1 = getApplicationContext().getSharedPreferences("maya_live_remote", 0).getString("config", null);
                if (rk1 instanceof RK1) {
                    rk1 = null;
                }
                str = (String) rk1;
                if (str != null) {
                    try {
                        AbstractC3541dK0.a = AbstractC3541dK0.c(new JSONObject(str));
                    } catch (Throwable unused6) {
                    }
                }
                C1727Qp1 b = AbstractC3541dK0.b(this);
                long longValue = ((Number) b.N).longValue();
                long longValue2 = ((Number) b.O).longValue();
                sj0 = SJ0.j;
                synchronized (sj0) {
                    sj0.b = longValue;
                    sj0.c = longValue2;
                }
                try {
                    C2210Vg0 c2210Vg0 = C6887qh0.a;
                    C6887qh0.d(this);
                } catch (Throwable unused7) {
                }
                try {
                    AbstractC0169Bp2.c(this);
                } catch (Throwable unused8) {
                }
                try {
                    AbstractC1177Lh2.b(this);
                } catch (Throwable unused9) {
                }
                LV lv = AbstractC7349sY.b;
                KX2.d(AbstractC5815mP0.a(lv), null, 0, new C5088jV0(this, null), 3);
                KX2.d(AbstractC5815mP0.a(lv), null, 0, new C5339kV0(this, null), 3);
                return;
            }
            a2 = C8363wb1.a();
            if (a2 != null) {
            }
            str7 = "not reported";
            String str82 = "?";
            if (c7613tb1 == null) {
            }
            if (c7613tb1 == null) {
            }
            C8363wb1.g();
            sharedPreferences = getApplicationContext().getSharedPreferences("maya_safe_start", 0);
            currentTimeMillis = System.currentTimeMillis();
            j = sharedPreferences.getLong("until", 0L);
            int i52 = sharedPreferences.getInt("version", 0);
            if (j > currentTimeMillis) {
            }
            a = AbstractC1675Qc1.a(AbstractC3098bY2.b(this), currentTimeMillis, sharedPreferences.getLong("ignore_before", 0L));
            if (!a.a) {
            }
            int[] iArr2 = C0723Gy0.a;
            d = C0723Gy0.d(this);
            if (d != null) {
                C0723Gy0.c = true;
            }
            C0723Gy0.b(this);
            d3 = IW1.g.d(this);
            str4 = "";
            if (d3.v()) {
                str4 = E2;
            }
            if (str4.length() > 0) {
            }
            String str122 = AbstractC7215s02.a;
            d2 = IW1.g.d(this);
            str3 = "";
            if (d2.v()) {
                str3 = E;
            }
            AbstractC7215s02.a(str3);
            AbstractC3312cP2.h("tool-bundle", new C7450sx0(this, 10));
            Set set2 = AbstractC4126ff0.a;
            rk12 = getApplicationContext().getSharedPreferences("maya_free_tools", 0).getString("names", null);
            if (rk12 instanceof RK1) {
            }
            str2 = (String) rk12;
            if (str2 == null) {
            }
            C3290cK0 c3290cK02 = AbstractC3541dK0.a;
            rk1 = getApplicationContext().getSharedPreferences("maya_live_remote", 0).getString("config", null);
            if (rk1 instanceof RK1) {
            }
            str = (String) rk1;
            if (str != null) {
            }
            C1727Qp1 b2 = AbstractC3541dK0.b(this);
            long longValue3 = ((Number) b2.N).longValue();
            long longValue22 = ((Number) b2.O).longValue();
            sj0 = SJ0.j;
            synchronized (sj0) {
            }
        }
        j2 = 0;
        c = KN2.c(c7863ub1, C8363wb1.b(j2, this), currentTimeMillis2);
        C8363wb1.b = c.a.a;
        if (!TX2.b(c7863ub1, c.a)) {
        }
        c7613tb1 = c.b;
        if (c7613tb1 == null) {
            a2 = null;
            if (a2 != null) {
            }
            str7 = "not reported";
            String str822 = "?";
            if (c7613tb1 == null) {
            }
            if (c7613tb1 == null) {
            }
            C8363wb1.g();
            sharedPreferences = getApplicationContext().getSharedPreferences("maya_safe_start", 0);
            currentTimeMillis = System.currentTimeMillis();
            j = sharedPreferences.getLong("until", 0L);
            int i522 = sharedPreferences.getInt("version", 0);
            if (j > currentTimeMillis) {
            }
            a = AbstractC1675Qc1.a(AbstractC3098bY2.b(this), currentTimeMillis, sharedPreferences.getLong("ignore_before", 0L));
            if (!a.a) {
            }
            int[] iArr22 = C0723Gy0.a;
            d = C0723Gy0.d(this);
            if (d != null) {
            }
            C0723Gy0.b(this);
            d3 = IW1.g.d(this);
            str4 = "";
            if (d3.v()) {
            }
            if (str4.length() > 0) {
            }
            String str1222 = AbstractC7215s02.a;
            d2 = IW1.g.d(this);
            str3 = "";
            if (d2.v()) {
            }
            AbstractC7215s02.a(str3);
            AbstractC3312cP2.h("tool-bundle", new C7450sx0(this, 10));
            Set set22 = AbstractC4126ff0.a;
            rk12 = getApplicationContext().getSharedPreferences("maya_free_tools", 0).getString("names", null);
            if (rk12 instanceof RK1) {
            }
            str2 = (String) rk12;
            if (str2 == null) {
            }
            C3290cK0 c3290cK022 = AbstractC3541dK0.a;
            rk1 = getApplicationContext().getSharedPreferences("maya_live_remote", 0).getString("config", null);
            if (rk1 instanceof RK1) {
            }
            str = (String) rk1;
            if (str != null) {
            }
            C1727Qp1 b22 = AbstractC3541dK0.b(this);
            long longValue32 = ((Number) b22.N).longValue();
            long longValue222 = ((Number) b22.O).longValue();
            sj0 = SJ0.j;
            synchronized (sj0) {
            }
        }
        a2 = C8363wb1.a();
        if (a2 != null) {
        }
        str7 = "not reported";
        String str8222 = "?";
        if (c7613tb1 == null) {
        }
        if (c7613tb1 == null) {
        }
        C8363wb1.g();
        sharedPreferences = getApplicationContext().getSharedPreferences("maya_safe_start", 0);
        currentTimeMillis = System.currentTimeMillis();
        j = sharedPreferences.getLong("until", 0L);
        int i5222 = sharedPreferences.getInt("version", 0);
        if (j > currentTimeMillis) {
        }
        a = AbstractC1675Qc1.a(AbstractC3098bY2.b(this), currentTimeMillis, sharedPreferences.getLong("ignore_before", 0L));
        if (!a.a) {
        }
        int[] iArr222 = C0723Gy0.a;
        d = C0723Gy0.d(this);
        if (d != null) {
        }
        C0723Gy0.b(this);
        d3 = IW1.g.d(this);
        str4 = "";
        if (d3.v()) {
        }
        if (str4.length() > 0) {
        }
        String str12222 = AbstractC7215s02.a;
        d2 = IW1.g.d(this);
        str3 = "";
        if (d2.v()) {
        }
        AbstractC7215s02.a(str3);
        AbstractC3312cP2.h("tool-bundle", new C7450sx0(this, 10));
        Set set222 = AbstractC4126ff0.a;
        rk12 = getApplicationContext().getSharedPreferences("maya_free_tools", 0).getString("names", null);
        if (rk12 instanceof RK1) {
        }
        str2 = (String) rk12;
        if (str2 == null) {
        }
        C3290cK0 c3290cK0222 = AbstractC3541dK0.a;
        rk1 = getApplicationContext().getSharedPreferences("maya_live_remote", 0).getString("config", null);
        if (rk1 instanceof RK1) {
        }
        str = (String) rk1;
        if (str != null) {
        }
        C1727Qp1 b222 = AbstractC3541dK0.b(this);
        long longValue322 = ((Number) b222.N).longValue();
        long longValue2222 = ((Number) b222.O).longValue();
        sj0 = SJ0.j;
        synchronized (sj0) {
        }
    }

    @Override // android.app.Application, android.content.ComponentCallbacks
    public final void onLowMemory() {
        super.onLowMemory();
        try {
            GA1 ga1 = GA1.a;
            GA1.h("low-memory");
        } catch (Throwable unused) {
        }
    }

    @Override // android.app.Application, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        super.onTrimMemory(i);
        if (i == 10 || i == 15 || i >= 40) {
            try {
                GA1 ga1 = GA1.a;
                GA1.h("level=" + i);
            } catch (Throwable unused) {
            }
        }
        if (i < 15) {
            return;
        }
        try {
            File file = W5.a;
            W5.c("MEM trim level=" + i + " — avatar GL released");
        } catch (Throwable unused2) {
        }
    }
}
