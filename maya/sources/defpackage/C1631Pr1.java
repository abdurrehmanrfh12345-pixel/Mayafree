package defpackage;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.ConnectivityManager;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.webkit.MimeTypeMap;
import androidx.core.content.FileProvider;
import com.getmaya.android.R;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;
import org.tensorflow.lite.nnapi.NnApiDelegate;

/* renamed from: Pr1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1631Pr1 {
    public static final C5435kt0 s = new C5435kt0(7);
    public static volatile C1631Pr1 t;
    public final Context a;
    public final AS b = AbstractC5815mP0.a(AbstractC6588pV.c(AbstractC5565lP0.a(), AbstractC7349sY.b));
    public final C4625he1 c = SN2.a();
    public final File d;
    public final File e;
    public final File f;
    public C6682ps1 g;
    public boolean h;
    public final M92 i;
    public final M92 j;
    public final ConcurrentHashMap k;
    public final ConcurrentHashMap.KeySetView l;
    public final ConcurrentHashMap.KeySetView m;
    public final ConcurrentHashMap n;
    public volatile long o;
    public volatile C6859qa0 p;
    public final AtomicBoolean q;
    public final C0021Ae2 r;

    public C1631Pr1(Context context) {
        this.a = context;
        this.d = new File(context.getFilesDir(), "pc_transfers.json");
        this.e = new File(context.getFilesDir(), "pc_inbox");
        this.f = new File(context.getFilesDir(), "pc_outbox");
        M92 b = AbstractC8066vP2.b(H30.N);
        this.i = b;
        this.j = b;
        this.k = new ConcurrentHashMap();
        this.l = ConcurrentHashMap.newKeySet();
        this.m = ConcurrentHashMap.newKeySet();
        this.n = new ConcurrentHashMap();
        this.q = new AtomicBoolean(false);
        this.r = new C0021Ae2(new C0904Ir1(this, 1));
    }

    public static boolean D(C1631Pr1 c1631Pr1, String str, String str2, boolean z, String str3, String str4, String str5, int i) {
        if ((i & 8) != 0) {
            str3 = "";
        }
        if ((i & 16) != 0) {
            str4 = "";
        }
        if ((i & 32) != 0) {
            str5 = "";
        }
        c1631Pr1.getClass();
        JSONObject put = new JSONObject().put("file_id", str2).put("ok", z);
        if (!AbstractC2396Xa2.p(str3)) {
            put.put("saved_as", str3);
        }
        if ((!AbstractC2396Xa2.p(str5)) && !AbstractC2396Xa2.u(str5, "content:", false) && !AbstractC2396Xa2.u(str5, "/", false)) {
            put.put("where", str5);
        }
        if (!AbstractC2396Xa2.p(str4)) {
            put.put("error", AbstractC1564Pa2.p0(300, str4));
        }
        JSONObject put2 = new JSONObject().put("type", "file.ack").put("payload", put);
        Long l = AbstractC2292Wa2.l(str);
        if (l != null) {
            put2.put("to_device", l.longValue());
        } else {
            put2.put("to_platform", "pc");
        }
        return C3534dI1.X.v(c1631Pr1.a).C(put2);
    }

    public static final C6432os1 a(C1631Pr1 c1631Pr1, C6682ps1 c6682ps1, String str, long j) {
        c1631Pr1.getClass();
        C6432os1 c6432os1 = (C6432os1) c6682ps1.a.get(str);
        if (c6432os1 == null || c6432os1.t || c1631Pr1.m.contains(str)) {
            return null;
        }
        c6682ps1.b(j, C0892Io1.a0, str);
        return (C6432os1) c6682ps1.a.get(str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:131:0x0891, code lost:
    
        if (r2.o(r18, r8, r9, r14) == r6) goto L443;
     */
    /* JADX WARN: Code restructure failed: missing block: B:276:0x095a, code lost:
    
        if (r4 == r1) goto L481;
     */
    /* JADX WARN: Code restructure failed: missing block: B:281:0x098b, code lost:
    
        if (r0 == r6) goto L443;
     */
    /* JADX WARN: Code restructure failed: missing block: B:283:0x09a2, code lost:
    
        if (r2.o(r5, r4, r0.c, r14) == r6) goto L443;
     */
    /* JADX WARN: Code restructure failed: missing block: B:287:0x09b9, code lost:
    
        if (r2.o(r5, r11, "unexpected", r14) == r6) goto L443;
     */
    /* JADX WARN: Code restructure failed: missing block: B:400:0x0272, code lost:
    
        r1 = r30;
        r0 = r0;
        r3 = r3;
        r5 = r5;
        r11 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:468:0x0269, code lost:
    
        r38 = r11;
        r3 = r12;
        r5 = r27;
        r36 = r28;
        r11 = r29;
        r0 = r0;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x003a. Please report as an issue. */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0896  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0849 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x093d  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0922  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0942  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x019f A[Catch: IOException -> 0x01a3, Ug1 -> 0x01be, TryCatch #33 {IOException -> 0x01a3, blocks: (B:28:0x0199, B:30:0x019f, B:31:0x01d9, B:532:0x01e3, B:534:0x01eb), top: B:27:0x0199 }] */
    /* JADX WARN: Removed duplicated region for block: B:351:0x04c7  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0218 A[Catch: IOException -> 0x021d, Ug1 -> 0x022a, TRY_LEAVE, TryCatch #61 {Ug1 -> 0x022a, IOException -> 0x021d, blocks: (B:36:0x020e, B:38:0x0218), top: B:35:0x020e }] */
    /* JADX WARN: Removed duplicated region for block: B:391:0x0495 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:489:0x025b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:527:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:531:0x01e3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:541:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:543:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:544:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:553:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:558:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:575:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0630  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x003d  */
    /* JADX WARN: Type inference failed for: r10v16, types: [na0] */
    /* JADX WARN: Type inference failed for: r10v18, types: [Rr1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v2, types: [Rr1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v0, types: [na0] */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r11v28 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v37 */
    /* JADX WARN: Type inference failed for: r11v38 */
    /* JADX WARN: Type inference failed for: r11v39 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v40 */
    /* JADX WARN: Type inference failed for: r11v42, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r11v48 */
    /* JADX WARN: Type inference failed for: r11v49 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v50 */
    /* JADX WARN: Type inference failed for: r11v51 */
    /* JADX WARN: Type inference failed for: r11v52 */
    /* JADX WARN: Type inference failed for: r11v53 */
    /* JADX WARN: Type inference failed for: r11v54 */
    /* JADX WARN: Type inference failed for: r11v55 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v62 */
    /* JADX WARN: Type inference failed for: r11v63 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v71 */
    /* JADX WARN: Type inference failed for: r11v74 */
    /* JADX WARN: Type inference failed for: r11v75 */
    /* JADX WARN: Type inference failed for: r11v79 */
    /* JADX WARN: Type inference failed for: r11v84 */
    /* JADX WARN: Type inference failed for: r12v0, types: [na0] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v11, types: [na0] */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v26 */
    /* JADX WARN: Type inference failed for: r12v28 */
    /* JADX WARN: Type inference failed for: r12v30 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v39 */
    /* JADX WARN: Type inference failed for: r1v51 */
    /* JADX WARN: Type inference failed for: r1v52 */
    /* JADX WARN: Type inference failed for: r1v53 */
    /* JADX WARN: Type inference failed for: r1v55 */
    /* JADX WARN: Type inference failed for: r1v70 */
    /* JADX WARN: Type inference failed for: r1v81 */
    /* JADX WARN: Type inference failed for: r1v82 */
    /* JADX WARN: Type inference failed for: r1v9, types: [os1] */
    /* JADX WARN: Type inference failed for: r1v93 */
    /* JADX WARN: Type inference failed for: r3v100 */
    /* JADX WARN: Type inference failed for: r3v102 */
    /* JADX WARN: Type inference failed for: r3v110 */
    /* JADX WARN: Type inference failed for: r3v58, types: [java.lang.Object, lM0] */
    /* JADX WARN: Type inference failed for: r3v79 */
    /* JADX WARN: Type inference failed for: r3v81 */
    /* JADX WARN: Type inference failed for: r3v83 */
    /* JADX WARN: Type inference failed for: r3v86 */
    /* JADX WARN: Type inference failed for: r3v91 */
    /* JADX WARN: Type inference failed for: r4v10, types: [long] */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v33 */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v41 */
    /* JADX WARN: Type inference failed for: r4v49 */
    /* JADX WARN: Type inference failed for: r4v50 */
    /* JADX WARN: Type inference failed for: r4v51 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v22, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v33 */
    /* JADX WARN: Type inference failed for: r5v34 */
    /* JADX WARN: Type inference failed for: r5v35 */
    /* JADX WARN: Type inference failed for: r5v44 */
    /* JADX WARN: Type inference failed for: r5v45 */
    /* JADX WARN: Type inference failed for: r5v54 */
    /* JADX WARN: Type inference failed for: r5v55 */
    /* JADX WARN: Type inference failed for: r5v56 */
    /* JADX WARN: Type inference failed for: r5v57 */
    /* JADX WARN: Type inference failed for: r5v65 */
    /* JADX WARN: Type inference failed for: r5v66 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v31 */
    /* JADX WARN: Type inference failed for: r8v32 */
    /* JADX WARN: Type inference failed for: r8v33 */
    /* JADX WARN: Type inference failed for: r8v37 */
    /* JADX WARN: Type inference failed for: r8v38 */
    /* JADX WARN: Type inference failed for: r8v40 */
    /* JADX WARN: Type inference failed for: r8v41 */
    /* JADX WARN: Type inference failed for: r8v45 */
    /* JADX WARN: Type inference failed for: r8v46 */
    /* JADX WARN: Type inference failed for: r8v47 */
    /* JADX WARN: Type inference failed for: r8v48 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(C1631Pr1 c1631Pr1, String str, CS cs) {
        C5678lr1 c5678lr1;
        int i;
        C6432os1 c6432os1;
        C6859qa0 c6859qa0;
        EnumC6109na0 enumC6109na0;
        EnumC6109na0 enumC6109na02;
        EnumC6109na0 enumC6109na03;
        EnumC6109na0 enumC6109na04;
        String str2;
        C1631Pr1 c1631Pr12;
        C7108ra0 c7108ra0;
        String str3;
        ?? r1;
        String str4;
        ?? file;
        Context context;
        C6178nr1 c6178nr1;
        String str5;
        String str6;
        C6432os1 c6432os12;
        String str7;
        String str8;
        String str9;
        File file2;
        String str10;
        Context context2;
        C5678lr1 c5678lr12;
        EnumC7579tT enumC7579tT;
        ?? r5;
        EnumC6109na0 enumC6109na05;
        AbstractC0061Ao2 c8666xo2;
        EnumC6109na0 enumC6109na06;
        EnumC6109na0 enumC6109na07;
        String str11;
        String str12;
        EnumC7579tT enumC7579tT2;
        EnumC6109na0 enumC6109na08;
        C6432os1 c6432os13;
        String str13;
        Context context3;
        C3924er1 c3924er1;
        EnumC6109na0 enumC6109na09;
        C3924er1 c3924er12;
        ?? r11;
        Object rk1;
        Object rk12;
        C1631Pr1 c1631Pr13;
        C3924er1 c3924er13;
        String str14;
        File externalFilesDir;
        String p;
        File file3;
        FileInputStream fileInputStream;
        Object rk13;
        Object rk14;
        EnumC6109na0 enumC6109na010;
        String substring;
        Uri uri;
        File parentFile;
        boolean exists;
        long j;
        long j2;
        RandomAccessFile randomAccessFile;
        Throwable th;
        long j3;
        String str15;
        ?? r4;
        String str16;
        AbstractC0061Ao2 abstractC0061Ao2;
        String str17;
        String str18;
        ?? r3;
        AbstractC0061Ao2 abstractC0061Ao22;
        long j4;
        ?? r10;
        int i2;
        byte[] bArr;
        C6178nr1 c6178nr12;
        ?? r8;
        long j5;
        int length;
        String str19;
        C7108ra0 c7108ra02;
        long min;
        C1727Qp1 c1727Qp1;
        String str20;
        long j6;
        EnumC6109na0 enumC6109na011;
        String str21;
        String str22;
        String str23;
        String str24;
        EnumC6109na0 enumC6109na012;
        EnumC6109na0 enumC6109na013;
        String str25;
        EnumC6109na0 enumC6109na014;
        EnumC6109na0 enumC6109na015;
        String str26;
        EnumC6109na0 enumC6109na016;
        EnumC6109na0 enumC6109na017;
        EnumC6109na0 enumC6109na018;
        String str27;
        AbstractC0061Ao2 abstractC0061Ao23;
        AbstractC0061Ao2 abstractC0061Ao24;
        String str28;
        EnumC6109na0 enumC6109na019;
        C6432os1 c6432os14;
        C6432os1 c6432os15;
        C1631Pr1 c1631Pr14 = c1631Pr1;
        String str29 = str;
        c1631Pr1.getClass();
        EnumC6109na0 enumC6109na020 = EnumC6109na0.d0;
        EnumC6109na0 enumC6109na021 = EnumC6109na0.Z;
        EnumC6109na0 enumC6109na022 = EnumC6109na0.X;
        ?? r112 = EnumC6109na0.Y;
        ?? r12 = EnumC6109na0.f0;
        EnumC6109na0 enumC6109na023 = EnumC6109na0.j0;
        if (cs instanceof C5678lr1) {
            c5678lr1 = (C5678lr1) cs;
            int i3 = c5678lr1.W;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c5678lr1.W = i3 - Integer.MIN_VALUE;
                Object obj = c5678lr1.U;
                EnumC7579tT enumC7579tT3 = EnumC7579tT.N;
                i = c5678lr1.W;
                C0589Fq2 c0589Fq2 = C0589Fq2.a;
                switch (i) {
                    case 0:
                        LX2.c(obj);
                        c5678lr1.Q = c1631Pr14;
                        c5678lr1.R = str29;
                        c5678lr1.W = 1;
                        obj = c1631Pr14.A(str29, c5678lr1);
                        if (obj == enumC7579tT3) {
                            return enumC7579tT3;
                        }
                        c6432os1 = (C6432os1) obj;
                        if (c6432os1 != null && c6432os1.b == 2 && c6432os1.h != 8) {
                            C1727Qp1 u = c1631Pr14.u();
                            c6859qa0 = (C6859qa0) u.N;
                            EnumC6109na0 enumC6109na024 = (EnumC6109na0) u.O;
                            if (c6859qa0 != null) {
                                if (enumC6109na024 == null) {
                                    enumC6109na024 = EnumC6109na0.T;
                                }
                                c5678lr1.Q = null;
                                c5678lr1.R = null;
                                c5678lr1.W = 2;
                                if (c1631Pr14.o(str29, enumC6109na024, "", c5678lr1) == enumC7579tT3) {
                                    return enumC7579tT3;
                                }
                            } else {
                                enumC6109na0 = enumC6109na023;
                                enumC6109na02 = enumC6109na020;
                                enumC6109na03 = enumC6109na021;
                                enumC6109na04 = enumC6109na022;
                                str2 = r112;
                                C7108ra0 c7108ra03 = new C7108ra0(c6432os1.d, c6432os1.g, c6432os1.c, c6432os1.f, c6432os1.e, c6432os1.o);
                                EnumC6109na0 a = c7108ra03.a(c6859qa0);
                                if (a != null) {
                                    c5678lr1.Q = null;
                                    c5678lr1.R = null;
                                    c5678lr1.W = 3;
                                    if (c1631Pr14.o(str29, a, "", c5678lr1) == enumC7579tT3) {
                                        return enumC7579tT3;
                                    }
                                } else if (c6432os1.w || !c1631Pr14.j()) {
                                    C0892Io1 c0892Io1 = C0892Io1.c0;
                                    c5678lr1.Q = c1631Pr14;
                                    c5678lr1.R = str29;
                                    c5678lr1.S = c6432os1;
                                    c5678lr1.T = c7108ra03;
                                    c5678lr1.W = 5;
                                    if (c1631Pr14.h(str29, c0892Io1, c5678lr1) != enumC7579tT3) {
                                        c1631Pr12 = c1631Pr14;
                                        c7108ra0 = c7108ra03;
                                        str3 = str29;
                                        r1 = c6432os1;
                                        File file4 = c1631Pr12.e;
                                        context = c1631Pr12.a;
                                        file = new File(file4, AbstractC5894mj.j(r1.g, ".part"));
                                        ?? q = c1631Pr12.q();
                                        c6178nr1 = new C6178nr1(c1631Pr12, str3, 0);
                                        q.getClass();
                                        str5 = c7108ra0.a;
                                        str6 = c7108ra0.a;
                                        try {
                                            try {
                                                parentFile = file.getParentFile();
                                                if (parentFile != null) {
                                                    parentFile.mkdirs();
                                                }
                                                exists = file.exists();
                                                str7 = str6;
                                                j = c7108ra0.c;
                                                if (exists) {
                                                    try {
                                                        if (file.length() > j) {
                                                            file.delete();
                                                        }
                                                    } catch (C2107Ug1 unused) {
                                                        c6432os12 = r1;
                                                        str8 = "";
                                                        file2 = file;
                                                        context2 = context;
                                                        c5678lr12 = c5678lr1;
                                                        enumC7579tT = enumC7579tT3;
                                                        str9 = str7;
                                                        r5 = enumC6109na02;
                                                        enumC6109na05 = enumC6109na03;
                                                        file = enumC6109na04;
                                                        r1 = str2;
                                                        str7 = str3;
                                                        str3 = r12;
                                                        c8666xo2 = new C8666xo2(EnumC6109na0.P, str9, null, 4);
                                                        str12 = r1;
                                                        str11 = str3;
                                                        enumC6109na07 = r5;
                                                        enumC6109na06 = file;
                                                        if (!(c8666xo2 instanceof C9166zo2)) {
                                                        }
                                                    }
                                                }
                                                c5678lr12 = c5678lr1;
                                                enumC7579tT = enumC7579tT3;
                                                try {
                                                    j2 = c7108ra0.c;
                                                    r5 = file.exists();
                                                    str8 = "";
                                                    try {
                                                        long m = BU2.m(r5 == 0 ? file.length() : 0L, 0L, j2);
                                                        context2 = context;
                                                        try {
                                                            c6432os12 = r1;
                                                            try {
                                                                try {
                                                                    try {
                                                                        randomAccessFile = new RandomAccessFile((File) file, "rw");
                                                                        try {
                                                                            randomAccessFile.seek(m);
                                                                            j3 = 0;
                                                                            str3 = str3;
                                                                            r4 = m;
                                                                            str15 = q;
                                                                            file = file;
                                                                            r12 = r12;
                                                                        } catch (Throwable th2) {
                                                                            th = th2;
                                                                        }
                                                                        while (true) {
                                                                            if (((Boolean) c6178nr1.a()).booleanValue()) {
                                                                                String str30 = str7;
                                                                                if (r4 >= j2) {
                                                                                    str7 = str3;
                                                                                    str17 = str5;
                                                                                    str18 = str15;
                                                                                    r3 = 0;
                                                                                } else {
                                                                                    str7 = str3;
                                                                                    try {
                                                                                        str17 = str5;
                                                                                        str18 = str15;
                                                                                        r3 = new AbstractC5553lM0(r4, Math.min(j2, r4 + 4194304) - 1);
                                                                                    } catch (Throwable th3) {
                                                                                        th = th3;
                                                                                        th = th;
                                                                                        throw th;
                                                                                    }
                                                                                }
                                                                                if (r3 == 0) {
                                                                                    try {
                                                                                        randomAccessFile.setLength(j);
                                                                                        try {
                                                                                            try {
                                                                                                PZ2.s(randomAccessFile, null);
                                                                                                String d = YQ2.d(new FileInputStream((File) file), c6178nr1);
                                                                                                if (d == null) {
                                                                                                    try {
                                                                                                        abstractC0061Ao2 = new C8666xo2(r12, str30, null, 4);
                                                                                                        break;
                                                                                                    } catch (IOException e) {
                                                                                                        e = e;
                                                                                                        file2 = file;
                                                                                                        str3 = r12;
                                                                                                        r5 = enumC6109na02;
                                                                                                        enumC6109na05 = enumC6109na03;
                                                                                                        file = enumC6109na04;
                                                                                                        r1 = str2;
                                                                                                        r12 = str17;
                                                                                                        c8666xo2 = new C8666xo2(EnumC6109na0.R, r12, e.getClass().getSimpleName());
                                                                                                        str12 = r1;
                                                                                                        str11 = str3;
                                                                                                        enumC6109na07 = r5;
                                                                                                        enumC6109na06 = file;
                                                                                                        if (!(c8666xo2 instanceof C9166zo2)) {
                                                                                                        }
                                                                                                    }
                                                                                                } else {
                                                                                                    try {
                                                                                                        if (d.equals(c7108ra0.d)) {
                                                                                                            str15 = str2;
                                                                                                            abstractC0061Ao22 = new C9166zo2(file);
                                                                                                        } else {
                                                                                                            file.delete();
                                                                                                            ?? r102 = str2;
                                                                                                            abstractC0061Ao22 = new C8666xo2(r102, str30, null, 4);
                                                                                                            str15 = r102;
                                                                                                        }
                                                                                                        str30 = str15;
                                                                                                        file2 = file;
                                                                                                        str11 = r12;
                                                                                                        enumC6109na07 = enumC6109na02;
                                                                                                        enumC6109na05 = enumC6109na03;
                                                                                                        file = enumC6109na04;
                                                                                                        c8666xo2 = abstractC0061Ao22;
                                                                                                        str12 = str30;
                                                                                                        enumC6109na06 = file;
                                                                                                    } catch (C2107Ug1 unused2) {
                                                                                                        str9 = str30;
                                                                                                        r1 = str15;
                                                                                                        file2 = file;
                                                                                                        str3 = r12;
                                                                                                        r5 = enumC6109na02;
                                                                                                        enumC6109na05 = enumC6109na03;
                                                                                                        file = enumC6109na04;
                                                                                                        c8666xo2 = new C8666xo2(EnumC6109na0.P, str9, null, 4);
                                                                                                        str12 = r1;
                                                                                                        str11 = str3;
                                                                                                        enumC6109na07 = r5;
                                                                                                        enumC6109na06 = file;
                                                                                                        if (!(c8666xo2 instanceof C9166zo2)) {
                                                                                                        }
                                                                                                    } catch (IOException e2) {
                                                                                                        e = e2;
                                                                                                        r1 = str15;
                                                                                                        file2 = file;
                                                                                                        str3 = r12;
                                                                                                        r5 = enumC6109na02;
                                                                                                        enumC6109na05 = enumC6109na03;
                                                                                                        file = enumC6109na04;
                                                                                                        r12 = str17;
                                                                                                        c8666xo2 = new C8666xo2(EnumC6109na0.R, r12, e.getClass().getSimpleName());
                                                                                                        str12 = r1;
                                                                                                        str11 = str3;
                                                                                                        enumC6109na07 = r5;
                                                                                                        enumC6109na06 = file;
                                                                                                        if (!(c8666xo2 instanceof C9166zo2)) {
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            } catch (C2107Ug1 unused3) {
                                                                                                str9 = str30;
                                                                                                file2 = file;
                                                                                                str10 = r12;
                                                                                                r5 = enumC6109na02;
                                                                                                enumC6109na05 = enumC6109na03;
                                                                                                file = enumC6109na04;
                                                                                                str3 = str10;
                                                                                                r1 = str2;
                                                                                                c8666xo2 = new C8666xo2(EnumC6109na0.P, str9, null, 4);
                                                                                                str12 = r1;
                                                                                                str11 = str3;
                                                                                                enumC6109na07 = r5;
                                                                                                enumC6109na06 = file;
                                                                                                if (!(c8666xo2 instanceof C9166zo2)) {
                                                                                                }
                                                                                            }
                                                                                        } catch (IOException e3) {
                                                                                            e = e3;
                                                                                            str15 = str2;
                                                                                        }
                                                                                    } catch (Throwable th4) {
                                                                                        th = th4;
                                                                                    }
                                                                                } else {
                                                                                    try {
                                                                                        j4 = j;
                                                                                        r10 = str18;
                                                                                        try {
                                                                                            C1103Kp0 c1103Kp0 = (C1103Kp0) r10.d(new GR0((Object) r10, c7108ra0, (Object) r3, 13));
                                                                                            try {
                                                                                                i2 = c1103Kp0.a;
                                                                                                bArr = c1103Kp0.b;
                                                                                                c6178nr12 = c6178nr1;
                                                                                                r8 = 200;
                                                                                                r8 = 200;
                                                                                                r8 = 200;
                                                                                            } catch (Throwable th5) {
                                                                                                th = th5;
                                                                                                th = th;
                                                                                                throw th;
                                                                                            }
                                                                                        } catch (Throwable th6) {
                                                                                            th = th6;
                                                                                        }
                                                                                    } catch (Throwable th7) {
                                                                                        th = th7;
                                                                                    }
                                                                                    if (i2 == 200 || i2 == 206) {
                                                                                        String str31 = str17;
                                                                                        enumC6109na05 = enumC6109na03;
                                                                                        EnumC6109na0 enumC6109na025 = enumC6109na04;
                                                                                        try {
                                                                                            j5 = r3.N;
                                                                                            try {
                                                                                                length = bArr.length;
                                                                                            } catch (Throwable th8) {
                                                                                                th = th8;
                                                                                                enumC6109na012 = enumC6109na025;
                                                                                                th = th;
                                                                                                throw th;
                                                                                            }
                                                                                        } catch (Throwable th9) {
                                                                                            th = th9;
                                                                                            enumC6109na012 = enumC6109na025;
                                                                                        }
                                                                                        if (length <= 0) {
                                                                                            c7108ra02 = c7108ra0;
                                                                                            str19 = str30;
                                                                                        } else {
                                                                                            str19 = str30;
                                                                                            if (i2 == 200) {
                                                                                                c7108ra02 = c7108ra0;
                                                                                            } else if (i2 != 206) {
                                                                                                c7108ra02 = c7108ra0;
                                                                                            } else {
                                                                                                c7108ra02 = c7108ra0;
                                                                                                j5 = 0;
                                                                                            }
                                                                                            long j7 = length;
                                                                                            if (j5 < j7) {
                                                                                                file2 = file;
                                                                                                String str32 = r12;
                                                                                                try {
                                                                                                    min = Math.min(j7 - j5, j2 - r4);
                                                                                                } catch (Throwable th10) {
                                                                                                    th = th10;
                                                                                                    th = th;
                                                                                                    throw th;
                                                                                                }
                                                                                                if (min > 0) {
                                                                                                    c1727Qp1 = new C1727Qp1(Integer.valueOf((int) j5), Integer.valueOf((int) min));
                                                                                                    str3 = str32;
                                                                                                    if (c1727Qp1 == null) {
                                                                                                    }
                                                                                                    throw th;
                                                                                                }
                                                                                                str24 = str32;
                                                                                                c1727Qp1 = null;
                                                                                                str3 = str24;
                                                                                                if (c1727Qp1 == null) {
                                                                                                    try {
                                                                                                        str20 = str31;
                                                                                                        try {
                                                                                                            AbstractC0061Ao2 c8666xo22 = new C8666xo2(enumC6109na025, str20, "empty piece");
                                                                                                            try {
                                                                                                                PZ2.s(randomAccessFile, null);
                                                                                                                EnumC6109na0 enumC6109na026 = enumC6109na025;
                                                                                                                EnumC6109na0 enumC6109na027 = enumC6109na02;
                                                                                                                AbstractC0061Ao2 abstractC0061Ao25 = c8666xo22;
                                                                                                                String str33 = str3;
                                                                                                                break;
                                                                                                            } catch (C2107Ug1 unused4) {
                                                                                                                file = enumC6109na025;
                                                                                                                r5 = enumC6109na02;
                                                                                                                str9 = str19;
                                                                                                                str3 = str3;
                                                                                                                r1 = str2;
                                                                                                                c8666xo2 = new C8666xo2(EnumC6109na0.P, str9, null, 4);
                                                                                                                str12 = r1;
                                                                                                                str11 = str3;
                                                                                                                enumC6109na07 = r5;
                                                                                                                enumC6109na06 = file;
                                                                                                                if (!(c8666xo2 instanceof C9166zo2)) {
                                                                                                                }
                                                                                                            } catch (IOException e4) {
                                                                                                                e = e4;
                                                                                                                file = enumC6109na025;
                                                                                                                r12 = str20;
                                                                                                                r5 = enumC6109na02;
                                                                                                                r1 = str2;
                                                                                                                c8666xo2 = new C8666xo2(EnumC6109na0.R, r12, e.getClass().getSimpleName());
                                                                                                                str12 = r1;
                                                                                                                str11 = str3;
                                                                                                                enumC6109na07 = r5;
                                                                                                                enumC6109na06 = file;
                                                                                                                if (!(c8666xo2 instanceof C9166zo2)) {
                                                                                                                }
                                                                                                            }
                                                                                                        } catch (Throwable th11) {
                                                                                                            th = th11;
                                                                                                            th = th;
                                                                                                            throw th;
                                                                                                        }
                                                                                                    } catch (Throwable th12) {
                                                                                                        th = th12;
                                                                                                        str20 = str31;
                                                                                                    }
                                                                                                } else {
                                                                                                    try {
                                                                                                        int intValue = ((Number) c1727Qp1.N).intValue();
                                                                                                        int intValue2 = ((Number) c1727Qp1.O).intValue();
                                                                                                        try {
                                                                                                            try {
                                                                                                                randomAccessFile.write(bArr, intValue, intValue2);
                                                                                                                long i4 = BU2.i(r4 + intValue2, j2);
                                                                                                                long currentTimeMillis = System.currentTimeMillis();
                                                                                                                if (currentTimeMillis - j3 > 700) {
                                                                                                                    str22 = str19;
                                                                                                                    enumC6109na011 = enumC6109na025;
                                                                                                                    str21 = str31;
                                                                                                                    j6 = i4;
                                                                                                                    str23 = str2;
                                                                                                                    try {
                                                                                                                        KX2.d(c1631Pr12.b, null, 0, new C5928mr1(c1631Pr12, str7, i4, null), 3);
                                                                                                                        j3 = currentTimeMillis;
                                                                                                                    } catch (Throwable th13) {
                                                                                                                        th = th13;
                                                                                                                        th = th;
                                                                                                                        throw th;
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    j6 = i4;
                                                                                                                    enumC6109na011 = enumC6109na025;
                                                                                                                    str21 = str31;
                                                                                                                    str22 = str19;
                                                                                                                    str23 = str2;
                                                                                                                }
                                                                                                                c7108ra0 = c7108ra02;
                                                                                                                str2 = str23;
                                                                                                                enumC6109na04 = enumC6109na011;
                                                                                                                str5 = str21;
                                                                                                                j = j4;
                                                                                                                str15 = r10;
                                                                                                                c6178nr1 = c6178nr12;
                                                                                                                enumC6109na03 = enumC6109na05;
                                                                                                                file = file2;
                                                                                                                r4 = j6;
                                                                                                                r12 = str3;
                                                                                                                str3 = str7;
                                                                                                                str7 = str22;
                                                                                                            } catch (Throwable th14) {
                                                                                                                th = th14;
                                                                                                            }
                                                                                                        } catch (IOException e5) {
                                                                                                            enumC6109na06 = enumC6109na025;
                                                                                                            str12 = str2;
                                                                                                            try {
                                                                                                                EnumC6109na0 enumC6109na028 = enumC6109na02;
                                                                                                                try {
                                                                                                                    AbstractC0061Ao2 c8666xo23 = new C8666xo2(enumC6109na028, str31, e5.getClass().getSimpleName());
                                                                                                                    PZ2.s(randomAccessFile, null);
                                                                                                                    c8666xo2 = c8666xo23;
                                                                                                                    str11 = str3;
                                                                                                                    enumC6109na07 = enumC6109na028;
                                                                                                                } catch (Throwable th15) {
                                                                                                                    th = th15;
                                                                                                                    th = th;
                                                                                                                    throw th;
                                                                                                                }
                                                                                                            } catch (Throwable th16) {
                                                                                                                th = th16;
                                                                                                            }
                                                                                                        }
                                                                                                    } catch (Throwable th17) {
                                                                                                        th = th17;
                                                                                                    }
                                                                                                }
                                                                                                throw th;
                                                                                            }
                                                                                        }
                                                                                        file2 = file;
                                                                                        str24 = r12;
                                                                                        c1727Qp1 = null;
                                                                                        str3 = str24;
                                                                                        if (c1727Qp1 == null) {
                                                                                        }
                                                                                        throw th;
                                                                                    }
                                                                                    try {
                                                                                        try {
                                                                                            if (i2 != 401) {
                                                                                                if (i2 == 409) {
                                                                                                    String str34 = str17;
                                                                                                    enumC6109na016 = enumC6109na03;
                                                                                                    r8 = enumC6109na04;
                                                                                                    AbstractC0061Ao2 c8666xo24 = new C8666xo2(r10.c(str34) ? enumC6109na0 : enumC6109na016, str30, null, 4);
                                                                                                    PZ2.s(randomAccessFile, null);
                                                                                                    abstractC0061Ao24 = c8666xo24;
                                                                                                    r4 = str34;
                                                                                                } else if (i2 != 403) {
                                                                                                    if (i2 != 404) {
                                                                                                        try {
                                                                                                            str28 = str17;
                                                                                                            enumC6109na019 = enumC6109na04;
                                                                                                            try {
                                                                                                                AbstractC0061Ao2 c8666xo25 = new C8666xo2(enumC6109na019, str28, "data " + i2);
                                                                                                                try {
                                                                                                                    PZ2.s(randomAccessFile, null);
                                                                                                                    file2 = file;
                                                                                                                    str27 = r12;
                                                                                                                    enumC6109na018 = enumC6109na02;
                                                                                                                    enumC6109na05 = enumC6109na03;
                                                                                                                    abstractC0061Ao23 = c8666xo25;
                                                                                                                    enumC6109na017 = enumC6109na019;
                                                                                                                    str12 = str2;
                                                                                                                    enumC6109na06 = enumC6109na017;
                                                                                                                    c8666xo2 = abstractC0061Ao23;
                                                                                                                    str11 = str27;
                                                                                                                    enumC6109na07 = enumC6109na018;
                                                                                                                } catch (C2107Ug1 unused5) {
                                                                                                                    str9 = str30;
                                                                                                                    file2 = file;
                                                                                                                    str3 = r12;
                                                                                                                    r5 = enumC6109na02;
                                                                                                                    enumC6109na05 = enumC6109na03;
                                                                                                                    enumC6109na014 = enumC6109na019;
                                                                                                                    r1 = str2;
                                                                                                                    file = enumC6109na014;
                                                                                                                    c8666xo2 = new C8666xo2(EnumC6109na0.P, str9, null, 4);
                                                                                                                    str12 = r1;
                                                                                                                    str11 = str3;
                                                                                                                    enumC6109na07 = r5;
                                                                                                                    enumC6109na06 = file;
                                                                                                                    if (!(c8666xo2 instanceof C9166zo2)) {
                                                                                                                    }
                                                                                                                } catch (IOException e6) {
                                                                                                                    e = e6;
                                                                                                                    file2 = file;
                                                                                                                    str3 = r12;
                                                                                                                    r5 = enumC6109na02;
                                                                                                                    enumC6109na05 = enumC6109na03;
                                                                                                                    str25 = str28;
                                                                                                                    enumC6109na013 = enumC6109na019;
                                                                                                                    r1 = str2;
                                                                                                                    r12 = str25;
                                                                                                                    file = enumC6109na013;
                                                                                                                    c8666xo2 = new C8666xo2(EnumC6109na0.R, r12, e.getClass().getSimpleName());
                                                                                                                    str12 = r1;
                                                                                                                    str11 = str3;
                                                                                                                    enumC6109na07 = r5;
                                                                                                                    enumC6109na06 = file;
                                                                                                                    if (!(c8666xo2 instanceof C9166zo2)) {
                                                                                                                    }
                                                                                                                }
                                                                                                            } catch (Throwable th18) {
                                                                                                                th = th18;
                                                                                                                str26 = str28;
                                                                                                                enumC6109na015 = enumC6109na019;
                                                                                                                enumC6109na012 = enumC6109na015;
                                                                                                                th = th;
                                                                                                                throw th;
                                                                                                            }
                                                                                                        } catch (Throwable th19) {
                                                                                                            th = th19;
                                                                                                            str28 = str17;
                                                                                                            enumC6109na019 = enumC6109na04;
                                                                                                        }
                                                                                                    } else {
                                                                                                        r4 = str17;
                                                                                                        r8 = enumC6109na04;
                                                                                                        try {
                                                                                                            enumC6109na016 = enumC6109na03;
                                                                                                            AbstractC0061Ao2 c8666xo26 = new C8666xo2(enumC6109na016, str30, null, 4);
                                                                                                            PZ2.s(randomAccessFile, null);
                                                                                                            abstractC0061Ao24 = c8666xo26;
                                                                                                            r4 = r4;
                                                                                                            r8 = r8;
                                                                                                        } catch (Throwable th20) {
                                                                                                            th = th20;
                                                                                                            r3 = enumC6109na03;
                                                                                                            str26 = r4;
                                                                                                            enumC6109na015 = r8;
                                                                                                            enumC6109na012 = enumC6109na015;
                                                                                                            th = th;
                                                                                                            throw th;
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                                enumC6109na05 = enumC6109na016;
                                                                                                file2 = file;
                                                                                                r3 = r12;
                                                                                                enumC6109na018 = enumC6109na02;
                                                                                                abstractC0061Ao23 = abstractC0061Ao24;
                                                                                                str27 = r3;
                                                                                                enumC6109na017 = r8;
                                                                                                str12 = str2;
                                                                                                enumC6109na06 = enumC6109na017;
                                                                                                c8666xo2 = abstractC0061Ao23;
                                                                                                str11 = str27;
                                                                                                enumC6109na07 = enumC6109na018;
                                                                                            }
                                                                                            r4 = str17;
                                                                                            enumC6109na016 = enumC6109na03;
                                                                                            r8 = enumC6109na04;
                                                                                            AbstractC0061Ao2 c8666xo27 = new C8666xo2(EnumC6109na0.Q, str30, null, 4);
                                                                                            PZ2.s(randomAccessFile, null);
                                                                                            abstractC0061Ao24 = c8666xo27;
                                                                                            enumC6109na05 = enumC6109na016;
                                                                                            file2 = file;
                                                                                            r3 = r12;
                                                                                            enumC6109na018 = enumC6109na02;
                                                                                            abstractC0061Ao23 = abstractC0061Ao24;
                                                                                            str27 = r3;
                                                                                            enumC6109na017 = r8;
                                                                                            str12 = str2;
                                                                                            enumC6109na06 = enumC6109na017;
                                                                                            c8666xo2 = abstractC0061Ao23;
                                                                                            str11 = str27;
                                                                                            enumC6109na07 = enumC6109na018;
                                                                                        } catch (Throwable th21) {
                                                                                            th = th21;
                                                                                        }
                                                                                    } catch (C2107Ug1 unused6) {
                                                                                        str9 = str30;
                                                                                        enumC6109na05 = r3;
                                                                                        file2 = file;
                                                                                        str3 = r12;
                                                                                        r5 = enumC6109na02;
                                                                                        enumC6109na014 = r8;
                                                                                    } catch (IOException e7) {
                                                                                        e = e7;
                                                                                        enumC6109na05 = r3;
                                                                                        file2 = file;
                                                                                        str3 = r12;
                                                                                        r5 = enumC6109na02;
                                                                                        str25 = r4;
                                                                                        enumC6109na013 = r8;
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                try {
                                                                                    str16 = str7;
                                                                                    try {
                                                                                        AbstractC0061Ao2 c8666xo28 = new C8666xo2(r12, str16, null, 4);
                                                                                        try {
                                                                                            PZ2.s(randomAccessFile, null);
                                                                                            str7 = str3;
                                                                                            abstractC0061Ao2 = c8666xo28;
                                                                                            break;
                                                                                        } catch (C2107Ug1 unused7) {
                                                                                            str7 = str3;
                                                                                            str9 = str16;
                                                                                            file2 = file;
                                                                                            str10 = r12;
                                                                                            r5 = enumC6109na02;
                                                                                            enumC6109na05 = enumC6109na03;
                                                                                            file = enumC6109na04;
                                                                                            str3 = str10;
                                                                                            r1 = str2;
                                                                                            c8666xo2 = new C8666xo2(EnumC6109na0.P, str9, null, 4);
                                                                                            str12 = r1;
                                                                                            str11 = str3;
                                                                                            enumC6109na07 = r5;
                                                                                            enumC6109na06 = file;
                                                                                            if (!(c8666xo2 instanceof C9166zo2)) {
                                                                                            }
                                                                                        }
                                                                                    } catch (Throwable th22) {
                                                                                        th = th22;
                                                                                        th = th;
                                                                                        try {
                                                                                            throw th;
                                                                                        } catch (Throwable th23) {
                                                                                            PZ2.s(randomAccessFile, th);
                                                                                            throw th23;
                                                                                        }
                                                                                    }
                                                                                } catch (Throwable th24) {
                                                                                    th = th24;
                                                                                    str16 = str7;
                                                                                }
                                                                            }
                                                                        }
                                                                    } catch (IOException e8) {
                                                                        e = e8;
                                                                        str7 = str3;
                                                                        file2 = file;
                                                                        str3 = r12;
                                                                        r5 = enumC6109na02;
                                                                        enumC6109na05 = enumC6109na03;
                                                                        file = enumC6109na04;
                                                                        r1 = str2;
                                                                        r12 = str5;
                                                                        c8666xo2 = new C8666xo2(EnumC6109na0.R, r12, e.getClass().getSimpleName());
                                                                        str12 = r1;
                                                                        str11 = str3;
                                                                        enumC6109na07 = r5;
                                                                        enumC6109na06 = file;
                                                                        if (!(c8666xo2 instanceof C9166zo2)) {
                                                                        }
                                                                    }
                                                                } catch (C2107Ug1 unused8) {
                                                                    file2 = file;
                                                                    str9 = str7;
                                                                    r5 = enumC6109na02;
                                                                    enumC6109na05 = enumC6109na03;
                                                                    file = enumC6109na04;
                                                                    r1 = str2;
                                                                    str7 = str3;
                                                                    str3 = r12;
                                                                    c8666xo2 = new C8666xo2(EnumC6109na0.P, str9, null, 4);
                                                                    str12 = r1;
                                                                    str11 = str3;
                                                                    enumC6109na07 = r5;
                                                                    enumC6109na06 = file;
                                                                    if (!(c8666xo2 instanceof C9166zo2)) {
                                                                    }
                                                                }
                                                            } catch (C2107Ug1 unused9) {
                                                            } catch (IOException e9) {
                                                                e = e9;
                                                            }
                                                        } catch (C2107Ug1 unused10) {
                                                            c6432os12 = r1;
                                                        } catch (IOException e10) {
                                                            e = e10;
                                                            c6432os12 = r1;
                                                        }
                                                    } catch (C2107Ug1 unused11) {
                                                        c6432os12 = r1;
                                                        file2 = file;
                                                        context2 = context;
                                                        str9 = str7;
                                                        r5 = enumC6109na02;
                                                        enumC6109na05 = enumC6109na03;
                                                        file = enumC6109na04;
                                                        r1 = str2;
                                                        str7 = str3;
                                                        str3 = r12;
                                                        c8666xo2 = new C8666xo2(EnumC6109na0.P, str9, null, 4);
                                                        str12 = r1;
                                                        str11 = str3;
                                                        enumC6109na07 = r5;
                                                        enumC6109na06 = file;
                                                        if (!(c8666xo2 instanceof C9166zo2)) {
                                                        }
                                                    } catch (IOException e11) {
                                                        e = e11;
                                                        c6432os12 = r1;
                                                        str7 = str3;
                                                        file2 = file;
                                                        str3 = r12;
                                                        context2 = context;
                                                        r5 = enumC6109na02;
                                                        enumC6109na05 = enumC6109na03;
                                                        file = enumC6109na04;
                                                        r1 = str2;
                                                        r12 = str5;
                                                        c8666xo2 = new C8666xo2(EnumC6109na0.R, r12, e.getClass().getSimpleName());
                                                        str12 = r1;
                                                        str11 = str3;
                                                        enumC6109na07 = r5;
                                                        enumC6109na06 = file;
                                                        if (!(c8666xo2 instanceof C9166zo2)) {
                                                        }
                                                    }
                                                } catch (C2107Ug1 unused12) {
                                                    c6432os12 = r1;
                                                    str8 = "";
                                                } catch (IOException e12) {
                                                    e = e12;
                                                    c6432os12 = r1;
                                                    str7 = str3;
                                                    str8 = "";
                                                }
                                            } catch (IOException e13) {
                                                e = e13;
                                                c6432os12 = r1;
                                                str7 = str3;
                                                str8 = "";
                                                file2 = file;
                                                str3 = r12;
                                                context2 = context;
                                                c5678lr12 = c5678lr1;
                                                enumC7579tT = enumC7579tT3;
                                            }
                                        } catch (C2107Ug1 unused13) {
                                            c6432os12 = r1;
                                            str7 = str3;
                                            str8 = "";
                                            str9 = str6;
                                            file2 = file;
                                            str10 = r12;
                                            context2 = context;
                                            c5678lr12 = c5678lr1;
                                            enumC7579tT = enumC7579tT3;
                                        }
                                        if (!(c8666xo2 instanceof C9166zo2)) {
                                            File file5 = ((C9166zo2) c8666xo2).a;
                                            c6432os13 = c6432os12;
                                            String I = C3841eW2.I(c6432os13.c);
                                            String str35 = c6432os13.e;
                                            if (AbstractC2396Xa2.p(str35)) {
                                                str13 = str8;
                                                str35 = MimeTypeMap.getSingleton().getMimeTypeFromExtension(AbstractC1564Pa2.j0(I, '.', str13).toLowerCase(Locale.ROOT));
                                                if (str35 == null) {
                                                    str35 = "application/octet-stream";
                                                }
                                            } else {
                                                str13 = str8;
                                            }
                                            try {
                                            } catch (Exception e14) {
                                                e = e14;
                                                context3 = context2;
                                                enumC6109na06 = null;
                                                File file6 = W5.a;
                                                W5.c("PCFILE save failed ".concat(e.getClass().getSimpleName()));
                                                c3924er1 = null;
                                                enumC6109na09 = enumC6109na06;
                                                c3924er12 = c3924er1;
                                                r11 = enumC6109na09;
                                                if (c3924er12 != null) {
                                                }
                                                return enumC7579tT2;
                                            }
                                            if (Build.VERSION.SDK_INT >= 29) {
                                                ContentResolver contentResolver = context2.getContentResolver();
                                                ContentValues contentValues = new ContentValues();
                                                contentValues.put("_display_name", I);
                                                contentValues.put("mime_type", str35);
                                                contentValues.put("relative_path", Environment.DIRECTORY_DOWNLOADS + "/Maya PC");
                                                contentValues.put("is_pending", (Integer) 1);
                                                uri = MediaStore.Downloads.EXTERNAL_CONTENT_URI;
                                                Uri insert = contentResolver.insert(uri, contentValues);
                                                if (insert != null) {
                                                    OutputStream openOutputStream = contentResolver.openOutputStream(insert);
                                                    if (openOutputStream != null) {
                                                        try {
                                                            FileInputStream fileInputStream2 = new FileInputStream(file5);
                                                            try {
                                                                TX2.d(fileInputStream2, openOutputStream);
                                                                PZ2.s(fileInputStream2, null);
                                                                PZ2.s(openOutputStream, null);
                                                                contentValues.clear();
                                                                contentValues.put("is_pending", (Integer) 0);
                                                                contentResolver.update(insert, contentValues, null, null);
                                                                Cursor query = contentResolver.query(insert, new String[]{"_display_name"}, null, null, null);
                                                                if (query != null) {
                                                                    try {
                                                                        String string = query.moveToFirst() ? query.getString(0) : null;
                                                                        PZ2.s(query, null);
                                                                        if (string != null) {
                                                                            I = string;
                                                                        }
                                                                    } finally {
                                                                    }
                                                                }
                                                                c3924er1 = new C3924er1(I, Environment.DIRECTORY_DOWNLOADS + "/Maya PC/" + I, insert.toString());
                                                                context3 = context2;
                                                                enumC6109na09 = null;
                                                                c3924er12 = c3924er1;
                                                                r11 = enumC6109na09;
                                                            } finally {
                                                            }
                                                        } finally {
                                                        }
                                                    } else {
                                                        contentResolver.delete(insert, null, null);
                                                    }
                                                }
                                                context3 = context2;
                                                c3924er12 = null;
                                                r11 = 0;
                                            } else {
                                                context3 = context2;
                                                try {
                                                    externalFilesDir = context3.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS);
                                                } catch (Exception e15) {
                                                    e = e15;
                                                    enumC6109na06 = null;
                                                    File file62 = W5.a;
                                                    W5.c("PCFILE save failed ".concat(e.getClass().getSimpleName()));
                                                    c3924er1 = null;
                                                    enumC6109na09 = enumC6109na06;
                                                    c3924er12 = c3924er1;
                                                    r11 = enumC6109na09;
                                                    if (c3924er12 != null) {
                                                    }
                                                    return enumC7579tT2;
                                                }
                                                if (externalFilesDir == null) {
                                                    c3924er12 = null;
                                                    r11 = 0;
                                                } else {
                                                    try {
                                                        File file7 = new File(externalFilesDir, "Maya PC");
                                                        file7.mkdirs();
                                                        p = C3841eW2.p(I, new ZY(file7, 2));
                                                        file3 = new File(file7, p);
                                                        fileInputStream = new FileInputStream(file5);
                                                    } catch (Exception e16) {
                                                        e = e16;
                                                        File file622 = W5.a;
                                                        W5.c("PCFILE save failed ".concat(e.getClass().getSimpleName()));
                                                        c3924er1 = null;
                                                        enumC6109na09 = enumC6109na06;
                                                        c3924er12 = c3924er1;
                                                        r11 = enumC6109na09;
                                                        if (c3924er12 != null) {
                                                        }
                                                        return enumC7579tT2;
                                                    }
                                                    try {
                                                        FileOutputStream fileOutputStream = new FileOutputStream(file3);
                                                        try {
                                                            TX2.d(fileInputStream, fileOutputStream);
                                                            PZ2.s(fileOutputStream, null);
                                                            PZ2.s(fileInputStream, null);
                                                            try {
                                                                rk13 = FileProvider.d(context3, context3.getPackageName() + ".fileprovider", file3).toString();
                                                            } catch (Throwable th25) {
                                                                rk13 = new RK1(th25);
                                                            }
                                                            if (rk13 instanceof RK1) {
                                                                rk13 = str13;
                                                            }
                                                            String str36 = (String) rk13;
                                                            String absolutePath = file3.getAbsolutePath();
                                                            try {
                                                                rk14 = Environment.getExternalStorageDirectory().getAbsolutePath();
                                                            } catch (Throwable th26) {
                                                                rk14 = new RK1(th26);
                                                            }
                                                            if (rk14 instanceof RK1) {
                                                                rk14 = str13;
                                                            }
                                                            String replace = absolutePath.replace('\\', '/');
                                                            String replace2 = ((String) rk14).replace('\\', '/');
                                                            char[] cArr = new char[1];
                                                            cArr[0] = '/';
                                                            String v0 = AbstractC1564Pa2.v0(replace2, cArr);
                                                            if (v0.length() <= 0 || !AbstractC2396Xa2.u(replace, v0.concat("/"), false)) {
                                                                enumC6109na010 = null;
                                                                enumC6109na010 = null;
                                                                int L = AbstractC1564Pa2.L(replace, "Android/data/", 0, false, 6);
                                                                substring = L >= 0 ? replace.substring(L) : AbstractC1564Pa2.j0(replace, '/', replace);
                                                            } else {
                                                                substring = AbstractC1564Pa2.X(v0.concat("/"), replace);
                                                                enumC6109na010 = null;
                                                            }
                                                            c3924er1 = new C3924er1(p, substring, str36);
                                                            enumC6109na09 = enumC6109na010;
                                                            c3924er12 = c3924er1;
                                                            r11 = enumC6109na09;
                                                        } catch (Throwable th27) {
                                                            enumC6109na06 = null;
                                                            try {
                                                                throw th27;
                                                            } catch (Throwable th28) {
                                                                try {
                                                                    PZ2.s(fileOutputStream, th27);
                                                                    throw th28;
                                                                } catch (Throwable th29) {
                                                                    th = th29;
                                                                    Throwable th30 = th;
                                                                    try {
                                                                        throw th30;
                                                                    } catch (Throwable th31) {
                                                                        PZ2.s(fileInputStream, th30);
                                                                        throw th31;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    } catch (Throwable th32) {
                                                        th = th32;
                                                        enumC6109na06 = null;
                                                    }
                                                }
                                            }
                                            if (c3924er12 != null) {
                                                try {
                                                    rk1 = Boolean.valueOf(context3.getFilesDir().getUsableSpace() < 33554432 ? true : r11 == true ? 1 : 0);
                                                } catch (Throwable th33) {
                                                    rk1 = new RK1(th33);
                                                }
                                                Boolean bool = Boolean.FALSE;
                                                boolean z = rk1 instanceof RK1;
                                                Object obj2 = rk1;
                                                if (z) {
                                                    obj2 = bool;
                                                }
                                                EnumC6109na0 enumC6109na029 = ((Boolean) obj2).booleanValue() ? enumC6109na07 : EnumC6109na0.e0;
                                                C5678lr1 c5678lr13 = c5678lr12;
                                                c5678lr13.Q = null;
                                                c5678lr13.R = null;
                                                c5678lr13.S = null;
                                                c5678lr13.T = null;
                                                c5678lr13.W = 6;
                                                enumC7579tT2 = enumC7579tT;
                                                break;
                                            } else {
                                                String str37 = str7;
                                                c5678lr1 = c5678lr12;
                                                enumC7579tT2 = enumC7579tT;
                                                file5.delete();
                                                C1839Rr1 q2 = c1631Pr12.q();
                                                String str38 = c6432os13.g;
                                                q2.getClass();
                                                try {
                                                    int i5 = ((C1103Kp0) q2.d(new C1735Qr1(q2, str38, 1))).a;
                                                    boolean z2 = r11;
                                                    if (200 <= i5) {
                                                        z2 = r11;
                                                        if (i5 < 300) {
                                                            z2 = true;
                                                        }
                                                    }
                                                    rk12 = Boolean.valueOf(z2);
                                                } catch (Throwable th34) {
                                                    rk12 = new RK1(th34);
                                                }
                                                Boolean bool2 = Boolean.FALSE;
                                                boolean z3 = rk12 instanceof RK1;
                                                Object obj3 = rk12;
                                                if (z3) {
                                                    obj3 = bool2;
                                                }
                                                L7 l7 = new L7(str37, c1631Pr12, c3924er12, 13);
                                                c5678lr1.Q = c1631Pr12;
                                                c5678lr1.R = str37;
                                                c5678lr1.S = c6432os13;
                                                c5678lr1.T = c3924er12;
                                                c5678lr1.W = 7;
                                                Object m2 = c1631Pr12.m(l7, c5678lr1);
                                                if (m2 != enumC7579tT2) {
                                                    c1631Pr13 = c1631Pr12;
                                                    obj = m2;
                                                    c3924er13 = c3924er12;
                                                    str14 = str37;
                                                    c6432os14 = (C6432os1) obj;
                                                    File file8 = W5.a;
                                                    W5.c("PCFILE saved ".concat(AbstractC1564Pa2.p0(8, str14)));
                                                    if (D(c1631Pr13, c6432os13.q, c6432os13.g, true, c3924er13.a, null, c3924er13.b, 16)) {
                                                        C0892Io1 c0892Io12 = C0892Io1.d0;
                                                        c5678lr1.Q = c1631Pr13;
                                                        c5678lr1.R = c6432os14;
                                                        c5678lr1.S = null;
                                                        c5678lr1.T = null;
                                                        c5678lr1.W = 8;
                                                        if (c1631Pr13.h(str14, c0892Io12, c5678lr1) != enumC7579tT2) {
                                                            c6432os15 = c6432os14;
                                                            c6432os14 = c6432os15;
                                                        }
                                                    }
                                                    if (c6432os14 != null) {
                                                        c1631Pr13.F(c6432os14);
                                                    }
                                                }
                                            }
                                            return enumC7579tT2;
                                        }
                                        String str39 = str7;
                                        C5678lr1 c5678lr14 = c5678lr12;
                                        enumC7579tT2 = enumC7579tT;
                                        if (!(c8666xo2 instanceof C8666xo2)) {
                                            c5678lr14.Q = null;
                                            c5678lr14.R = null;
                                            c5678lr14.S = null;
                                            c5678lr14.T = null;
                                            c5678lr14.W = 11;
                                            break;
                                        } else {
                                            C8666xo2 c8666xo29 = (C8666xo2) c8666xo2;
                                            EnumC6109na0 enumC6109na030 = c8666xo29.a;
                                            if (enumC6109na030 != str11 && enumC6109na030 != str12 && enumC6109na030 != enumC6109na05) {
                                                enumC6109na08 = enumC6109na0;
                                                break;
                                            } else {
                                                enumC6109na08 = enumC6109na0;
                                            }
                                            file2.delete();
                                            if (enumC6109na030 != enumC6109na08) {
                                                c5678lr14.Q = null;
                                                c5678lr14.R = null;
                                                c5678lr14.S = null;
                                                c5678lr14.T = null;
                                                c5678lr14.W = 10;
                                                break;
                                            } else {
                                                c5678lr14.Q = null;
                                                c5678lr14.R = null;
                                                c5678lr14.S = null;
                                                c5678lr14.T = null;
                                                c5678lr14.W = 9;
                                                File file9 = W5.a;
                                                AbstractC8195vw.v("PCFILE ", AbstractC1564Pa2.p0(8, str39), " taken by another device of this account: no ack, nothing said");
                                                Object h = c1631Pr12.h(str39, C0892Io1.l0, c5678lr14);
                                                if (h != enumC7579tT2) {
                                                    h = c0589Fq2;
                                                    break;
                                                }
                                            }
                                        }
                                    } else {
                                        return enumC7579tT3;
                                    }
                                } else {
                                    C0892Io1 c0892Io13 = C0892Io1.b0;
                                    c5678lr1.Q = str29;
                                    c5678lr1.R = null;
                                    c5678lr1.W = 4;
                                    if (c1631Pr14.h(str29, c0892Io13, c5678lr1) == enumC7579tT3) {
                                        return enumC7579tT3;
                                    }
                                    str4 = str29;
                                    File file10 = W5.a;
                                    W5.c("PCFILE waits for Data Saver ".concat(AbstractC1564Pa2.p0(8, str4)));
                                }
                            }
                        }
                        return c0589Fq2;
                    case 1:
                        String str40 = (String) c5678lr1.R;
                        C1631Pr1 c1631Pr15 = (C1631Pr1) c5678lr1.Q;
                        LX2.c(obj);
                        str29 = str40;
                        c1631Pr14 = c1631Pr15;
                        c6432os1 = (C6432os1) obj;
                        if (c6432os1 != null) {
                            C1727Qp1 u2 = c1631Pr14.u();
                            c6859qa0 = (C6859qa0) u2.N;
                            EnumC6109na0 enumC6109na0242 = (EnumC6109na0) u2.O;
                            if (c6859qa0 != null) {
                            }
                            break;
                        }
                        return c0589Fq2;
                    case 2:
                    case 3:
                    case 6:
                    case 9:
                    case 10:
                    case 11:
                        LX2.c(obj);
                        return c0589Fq2;
                    case 4:
                        str4 = (String) c5678lr1.Q;
                        LX2.c(obj);
                        File file102 = W5.a;
                        W5.c("PCFILE waits for Data Saver ".concat(AbstractC1564Pa2.p0(8, str4)));
                        return c0589Fq2;
                    case 5:
                        c7108ra0 = (C7108ra0) c5678lr1.T;
                        C6432os1 c6432os16 = c5678lr1.S;
                        String str41 = (String) c5678lr1.R;
                        C1631Pr1 c1631Pr16 = (C1631Pr1) c5678lr1.Q;
                        LX2.c(obj);
                        c1631Pr12 = c1631Pr16;
                        enumC6109na02 = enumC6109na020;
                        enumC6109na03 = enumC6109na021;
                        enumC6109na04 = enumC6109na022;
                        str2 = r112;
                        enumC6109na0 = enumC6109na023;
                        r1 = c6432os16;
                        str3 = str41;
                        File file42 = c1631Pr12.e;
                        context = c1631Pr12.a;
                        file = new File(file42, AbstractC5894mj.j(r1.g, ".part"));
                        ?? q3 = c1631Pr12.q();
                        c6178nr1 = new C6178nr1(c1631Pr12, str3, 0);
                        q3.getClass();
                        str5 = c7108ra0.a;
                        str6 = c7108ra0.a;
                        parentFile = file.getParentFile();
                        if (parentFile != null) {
                        }
                        exists = file.exists();
                        str7 = str6;
                        j = c7108ra0.c;
                        if (exists) {
                        }
                        c5678lr12 = c5678lr1;
                        enumC7579tT = enumC7579tT3;
                        j2 = c7108ra0.c;
                        r5 = file.exists();
                        str8 = "";
                        long m3 = BU2.m(r5 == 0 ? file.length() : 0L, 0L, j2);
                        context2 = context;
                        c6432os12 = r1;
                        randomAccessFile = new RandomAccessFile((File) file, "rw");
                        randomAccessFile.seek(m3);
                        j3 = 0;
                        str3 = str3;
                        r4 = m3;
                        str15 = q3;
                        file = file;
                        r12 = r12;
                        while (true) {
                            if (((Boolean) c6178nr1.a()).booleanValue()) {
                            }
                            c7108ra0 = c7108ra02;
                            str2 = str23;
                            enumC6109na04 = enumC6109na011;
                            str5 = str21;
                            j = j4;
                            str15 = r10;
                            c6178nr1 = c6178nr12;
                            enumC6109na03 = enumC6109na05;
                            file = file2;
                            r4 = j6;
                            r12 = str3;
                            str3 = str7;
                            str7 = str22;
                        }
                        if (!(c8666xo2 instanceof C9166zo2)) {
                        }
                        break;
                    case 7:
                        c3924er13 = (C3924er1) c5678lr1.T;
                        C6432os1 c6432os17 = c5678lr1.S;
                        str14 = (String) c5678lr1.R;
                        C1631Pr1 c1631Pr17 = (C1631Pr1) c5678lr1.Q;
                        LX2.c(obj);
                        enumC7579tT2 = enumC7579tT3;
                        c6432os13 = c6432os17;
                        c1631Pr13 = c1631Pr17;
                        c6432os14 = (C6432os1) obj;
                        File file82 = W5.a;
                        W5.c("PCFILE saved ".concat(AbstractC1564Pa2.p0(8, str14)));
                        if (D(c1631Pr13, c6432os13.q, c6432os13.g, true, c3924er13.a, null, c3924er13.b, 16)) {
                        }
                        if (c6432os14 != null) {
                        }
                        return c0589Fq2;
                    case 8:
                        c6432os15 = (C6432os1) c5678lr1.R;
                        c1631Pr13 = (C1631Pr1) c5678lr1.Q;
                        LX2.c(obj);
                        c6432os14 = c6432os15;
                        if (c6432os14 != null) {
                        }
                        return c0589Fq2;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        c5678lr1 = new C5678lr1(c1631Pr14, cs);
        Object obj4 = c5678lr1.U;
        EnumC7579tT enumC7579tT32 = EnumC7579tT.N;
        i = c5678lr1.W;
        C0589Fq2 c0589Fq22 = C0589Fq2.a;
        switch (i) {
        }
    }

    public static final C6682ps1 c(C1631Pr1 c1631Pr1) {
        int i;
        C6682ps1 c6682ps1 = c1631Pr1.g;
        if (c6682ps1 == null) {
            C1074Ki c = T03.c(c1631Pr1.d, C0892Io1.h0);
            c1631Pr1.h = T03.d(c);
            String str = c.a;
            if (str == null || (c6682ps1 = AbstractC5325kR2.h(str)) == null) {
                c6682ps1 = new C6682ps1();
            }
            long currentTimeMillis = System.currentTimeMillis();
            LinkedHashMap linkedHashMap = c6682ps1.a;
            boolean z = false;
            for (Map.Entry entry : SK.q0(linkedHashMap.entrySet())) {
                String str2 = (String) entry.getKey();
                C6432os1 c6432os1 = (C6432os1) entry.getValue();
                if (c6432os1.b == 1 && ((i = c6432os1.h) == 1 || i == 2)) {
                    LinkedHashMap linkedHashMap2 = linkedHashMap;
                    linkedHashMap2.put(str2, C6432os1.a(c6432os1, 0L, null, null, 9, 0L, EnumC6109na0.i0, null, null, null, null, null, currentTimeMillis, false, false, false, false, 7601535));
                    linkedHashMap = linkedHashMap2;
                    z = true;
                } else {
                    linkedHashMap = linkedHashMap;
                }
            }
            LinkedHashMap linkedHashMap3 = linkedHashMap;
            ArrayList arrayList = new ArrayList();
            for (C6432os1 c6432os12 : SK.q0(linkedHashMap3.values())) {
                if (!AbstractC2628Zg2.b(c6432os12.h) && currentTimeMillis - c6432os12.s > 259200000) {
                    linkedHashMap3.remove(c6432os12.a);
                    arrayList.add(c6432os12);
                }
            }
            int size = linkedHashMap3.size() - 30;
            if (size > 0) {
                Collection values = linkedHashMap3.values();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : values) {
                    if (!AbstractC2628Zg2.b(((C6432os1) obj).h)) {
                        arrayList2.add(obj);
                    }
                }
                for (C6432os1 c6432os13 : SK.l0(SK.k0(arrayList2, new C8403wl1(5)), size)) {
                    linkedHashMap3.remove(c6432os13.a);
                    arrayList.add(c6432os13);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C6432os1 c6432os14 = (C6432os1) it.next();
                if (c6432os14.b == 2) {
                    String str3 = c6432os14.g;
                    if (!AbstractC2396Xa2.p(str3)) {
                        try {
                            new File(c1631Pr1.e, str3 + ".part").delete();
                        } catch (Throwable unused) {
                        }
                    }
                }
                c1631Pr1.i(c6432os14);
            }
            if (z || (!arrayList.isEmpty())) {
                c1631Pr1.B(c6682ps1);
            }
            c1631Pr1.g = c6682ps1;
        }
        return c6682ps1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x00dc, code lost:
    
        if ((r15 - r6) < 86400000) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0104, code lost:
    
        r1 = r9.n;
        r6 = new java.lang.Integer(1);
        r7 = defpackage.C0384Dr1.V;
        r1 = (java.lang.Integer) r1.merge(r12, r6, new defpackage.C3423cr1(0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0119, code lost:
    
        if (r1 != null) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x011b, code lost:
    
        r1 = new java.lang.Integer(1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0120, code lost:
    
        r1 = r1.intValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0125, code lost:
    
        if (r1 > 5) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0127, code lost:
    
        r6 = defpackage.W5.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0129, code lost:
    
        if (r14 == null) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x012b, code lost:
    
        r6 = r14.N;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x012f, code lost:
    
        defpackage.W5.c("PCFILE auto-retry " + defpackage.AbstractC2628Zg2.c(r10) + " " + r6 + " n=" + r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0154, code lost:
    
        if (r10 != 1) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0156, code lost:
    
        r9.t(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x015a, code lost:
    
        r9.s(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x012e, code lost:
    
        r6 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0102, code lost:
    
        if ((r15 - r6) < 7200000) goto L57;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object d(C1631Pr1 c1631Pr1, boolean z, CS cs) {
        C0280Cr1 c0280Cr1;
        int i;
        long currentTimeMillis;
        boolean z2;
        C1631Pr1 c1631Pr12;
        boolean z3;
        Iterator it;
        long j;
        C1631Pr1 c1631Pr13 = c1631Pr1;
        c1631Pr1.getClass();
        if (cs instanceof C0280Cr1) {
            c0280Cr1 = (C0280Cr1) cs;
            int i2 = c0280Cr1.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0280Cr1.W = i2 - Integer.MIN_VALUE;
                Object obj = c0280Cr1.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c0280Cr1.W;
                int i3 = 2;
                if (i != 0) {
                    LX2.c(obj);
                    currentTimeMillis = System.currentTimeMillis();
                    MF0 mf0 = MF0.Z;
                    c0280Cr1.Q = c1631Pr13;
                    z2 = z;
                    c0280Cr1.S = z2;
                    c0280Cr1.T = currentTimeMillis;
                    c0280Cr1.W = 1;
                    obj = c1631Pr13.m(mf0, c0280Cr1);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        currentTimeMillis = c0280Cr1.T;
                        z3 = c0280Cr1.S;
                        it = c0280Cr1.R;
                        c1631Pr12 = c0280Cr1.Q;
                        LX2.c(obj);
                        while (it.hasNext()) {
                            C6432os1 c6432os1 = (C6432os1) it.next();
                            if (!c1631Pr12.k.containsKey(c6432os1.a)) {
                                int i4 = c6432os1.b;
                                int i5 = c6432os1.h;
                                String str = c6432os1.a;
                                if (i4 == i3 && i5 == 7) {
                                    c1631Pr12.s(str);
                                } else if (i4 == i3 && i5 == 6) {
                                    c1631Pr12.s(str);
                                } else if (z3) {
                                    if (i4 == 1 && i5 == 3) {
                                        c0280Cr1.Q = c1631Pr12;
                                        c0280Cr1.R = it;
                                        c0280Cr1.S = z3;
                                        c0280Cr1.T = currentTimeMillis;
                                        c0280Cr1.W = i3;
                                        if (c1631Pr12.v(str, c0280Cr1) == enumC7579tT) {
                                            return enumC7579tT;
                                        }
                                    } else if (i5 == 9) {
                                        int C = AbstractC8195vw.C(i4);
                                        EnumC6109na0 enumC6109na0 = EnumC6109na0.R;
                                        EnumC6109na0 enumC6109na02 = c6432os1.j;
                                        long j2 = currentTimeMillis;
                                        long j3 = c6432os1.r;
                                        if (C == 0) {
                                            j = j2;
                                            if (SK.D(AbstractC7835uU1.h(enumC6109na0, EnumC6109na0.i0, EnumC6109na0.g0), enumC6109na02)) {
                                            }
                                            currentTimeMillis = j;
                                            i3 = 2;
                                        } else {
                                            if (C != 1) {
                                                throw new RuntimeException();
                                            }
                                            j = j2;
                                            if (enumC6109na02 == enumC6109na0) {
                                            }
                                            currentTimeMillis = j;
                                            i3 = 2;
                                        }
                                    }
                                }
                            }
                            j = currentTimeMillis;
                            currentTimeMillis = j;
                            i3 = 2;
                        }
                        return C0589Fq2.a;
                    }
                    currentTimeMillis = c0280Cr1.T;
                    boolean z4 = c0280Cr1.S;
                    C1631Pr1 c1631Pr14 = c0280Cr1.Q;
                    LX2.c(obj);
                    z2 = z4;
                    c1631Pr13 = c1631Pr14;
                }
                c1631Pr12 = c1631Pr13;
                z3 = z2;
                it = ((List) obj).iterator();
                while (it.hasNext()) {
                }
                return C0589Fq2.a;
            }
        }
        c0280Cr1 = new C0280Cr1(c1631Pr13, cs);
        Object obj2 = c0280Cr1.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c0280Cr1.W;
        int i32 = 2;
        if (i != 0) {
        }
        c1631Pr12 = c1631Pr13;
        z3 = z2;
        it = ((List) obj2).iterator();
        while (it.hasNext()) {
        }
        return C0589Fq2.a;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x0030. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:11:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:40:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:79:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x012b  */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object, TG1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object e(C1631Pr1 c1631Pr1, String str, CS cs) {
        C1008Jr1 c1008Jr1;
        int i;
        C6432os1 c6432os1;
        C1631Pr1 c1631Pr12;
        String str2;
        C6432os1 c6432os12;
        InputStream y;
        String str3;
        EnumC6109na0 enumC6109na0;
        TG1 tg1;
        String str4;
        C6859qa0 c6859qa0;
        Object rk1;
        Object A;
        C6859qa0 c6859qa02;
        String str5;
        TG1 tg12;
        String str6;
        C6432os1 c6432os13;
        AbstractC0061Ao2 f;
        String str7;
        Object A2;
        C1631Pr1 c1631Pr13;
        C1631Pr1 c1631Pr14;
        String str8;
        C1631Pr1 c1631Pr15;
        C1631Pr1 c1631Pr16;
        String str9;
        C8666xo2 c8666xo2;
        EnumC6109na0 enumC6109na02;
        C1631Pr1 c1631Pr17 = c1631Pr1;
        String str10 = str;
        int i2 = 2;
        int i3 = 1;
        c1631Pr1.getClass();
        if (cs instanceof C1008Jr1) {
            c1008Jr1 = (C1008Jr1) cs;
            int i4 = c1008Jr1.X;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c1008Jr1.X = i4 - Integer.MIN_VALUE;
                Object obj = c1008Jr1.V;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c1008Jr1.X;
                EnumC6109na0 enumC6109na03 = EnumC6109na0.f0;
                C0589Fq2 c0589Fq2 = C0589Fq2.a;
                switch (i) {
                    case 0:
                        LX2.c(obj);
                        c1008Jr1.Q = c1631Pr17;
                        c1008Jr1.R = str10;
                        c1008Jr1.X = 1;
                        obj = c1631Pr17.A(str10, c1008Jr1);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c6432os1 = (C6432os1) obj;
                        if (c6432os1 != null) {
                            C0892Io1 c0892Io1 = C0892Io1.m0;
                            c1008Jr1.Q = c1631Pr17;
                            c1008Jr1.R = str10;
                            c1008Jr1.S = c6432os1;
                            c1008Jr1.X = 2;
                            if (c1631Pr17.h(str10, c0892Io1, c1008Jr1) == enumC7579tT) {
                                return enumC7579tT;
                            }
                            c1631Pr12 = c1631Pr17;
                            str2 = str10;
                            c6432os12 = c6432os1;
                            ?? obj2 = new Object();
                            y = c1631Pr12.y(c6432os12);
                            if (y == null) {
                                try {
                                    rk1 = YQ2.d(new C1423Nr1(y, obj2), new C6178nr1(c1631Pr12, str2, 2));
                                } catch (Throwable th) {
                                    rk1 = new RK1(th);
                                }
                                if (rk1 instanceof RK1) {
                                    rk1 = null;
                                }
                                str3 = (String) rk1;
                            } else {
                                str3 = null;
                            }
                            if (!c1631Pr12.l.contains(str2)) {
                                c1008Jr1.Q = null;
                                c1008Jr1.R = null;
                                c1008Jr1.S = null;
                                c1008Jr1.X = 3;
                                if (c1631Pr12.p(str2, enumC6109na03, "", c1008Jr1) == enumC7579tT) {
                                    return enumC7579tT;
                                }
                            } else if (str3 == null) {
                                EnumC6109na0 enumC6109na04 = EnumC6109na0.b0;
                                c1008Jr1.Q = null;
                                c1008Jr1.R = null;
                                c1008Jr1.S = null;
                                c1008Jr1.X = 4;
                                if (c1631Pr12.p(str2, enumC6109na04, "", c1008Jr1) == enumC7579tT) {
                                    return enumC7579tT;
                                }
                            } else if (obj2.N <= 0) {
                                EnumC6109na0 enumC6109na05 = EnumC6109na0.c0;
                                c1008Jr1.Q = null;
                                c1008Jr1.R = null;
                                c1008Jr1.S = null;
                                c1008Jr1.X = 5;
                                if (c1631Pr12.p(str2, enumC6109na05, "", c1008Jr1) == enumC7579tT) {
                                    return enumC7579tT;
                                }
                            } else {
                                C1727Qp1 u = c1631Pr12.u();
                                C6859qa0 c6859qa03 = (C6859qa0) u.N;
                                EnumC6109na0 enumC6109na06 = (EnumC6109na0) u.O;
                                if (c6859qa03 == null) {
                                    if (enumC6109na06 == null) {
                                        enumC6109na06 = EnumC6109na0.T;
                                    }
                                    c1008Jr1.Q = null;
                                    c1008Jr1.R = null;
                                    c1008Jr1.S = null;
                                    c1008Jr1.X = 6;
                                    if (c1631Pr12.p(str2, enumC6109na06, "", c1008Jr1) == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                } else {
                                    enumC6109na0 = enumC6109na03;
                                    if (obj2.N > c6859qa03.a) {
                                        EnumC6109na0 enumC6109na07 = EnumC6109na0.U;
                                        c1008Jr1.Q = null;
                                        c1008Jr1.R = null;
                                        c1008Jr1.S = null;
                                        c1008Jr1.X = 7;
                                        if (c1631Pr12.p(str2, enumC6109na07, "", c1008Jr1) == enumC7579tT) {
                                            return enumC7579tT;
                                        }
                                    } else {
                                        C6916qo1 c6916qo1 = new C6916qo1(i3, obj2, str3);
                                        c1008Jr1.Q = c1631Pr12;
                                        c1008Jr1.R = str2;
                                        c1008Jr1.S = obj2;
                                        c1008Jr1.T = str3;
                                        c1008Jr1.U = c6859qa03;
                                        c1008Jr1.X = 8;
                                        if (c1631Pr12.h(str2, c6916qo1, c1008Jr1) == enumC7579tT) {
                                            return enumC7579tT;
                                        }
                                        tg1 = obj2;
                                        str4 = str3;
                                        c6859qa0 = c6859qa03;
                                        c1008Jr1.Q = c1631Pr12;
                                        c1008Jr1.R = str2;
                                        c1008Jr1.S = tg1;
                                        c1008Jr1.T = str4;
                                        c1008Jr1.U = c6859qa0;
                                        c1008Jr1.X = 9;
                                        A = c1631Pr12.A(str2, c1008Jr1);
                                        if (A != enumC7579tT) {
                                            return enumC7579tT;
                                        }
                                        c6859qa02 = c6859qa0;
                                        str5 = str4;
                                        tg12 = tg1;
                                        obj = A;
                                        str6 = str2;
                                        c6432os13 = (C6432os1) obj;
                                        if (c6432os13 != null) {
                                            C1527Or1 c1527Or1 = new C1527Or1(c6432os13, tg12, c1631Pr12);
                                            Object obj3 = new Object();
                                            C1839Rr1 q = c1631Pr12.q();
                                            String str11 = c6432os13.g;
                                            f = q.f(c1527Or1, str5, c6859qa02, AbstractC2396Xa2.p(str11) ? null : str11, new L7(obj3, c1631Pr12, str6, 16), new C6178nr1(c1631Pr12, str6, 1), new C6916qo1(i2, c1631Pr12, str6));
                                            if (!(f instanceof C8916yo2)) {
                                                EnumC6109na0 enumC6109na08 = enumC6109na0;
                                                if (f instanceof C8666xo2) {
                                                    C8666xo2 c8666xo22 = (C8666xo2) f;
                                                    if (c8666xo22.a == enumC6109na08) {
                                                        String str12 = c8666xo22.b;
                                                        if (str12 == null) {
                                                            c1008Jr1.Q = c1631Pr12;
                                                            c1008Jr1.R = str6;
                                                            c1008Jr1.S = f;
                                                            c1008Jr1.T = null;
                                                            c1008Jr1.U = null;
                                                            c1008Jr1.X = 14;
                                                            A2 = c1631Pr12.A(str6, c1008Jr1);
                                                            if (A2 == enumC7579tT) {
                                                                return enumC7579tT;
                                                            }
                                                            c1631Pr13 = c1631Pr12;
                                                            C6432os1 c6432os14 = (C6432os1) A2;
                                                            String str13 = c6432os14 == null ? c6432os14.g : null;
                                                            str7 = str13 != null ? str13 : "";
                                                            c1631Pr12 = c1631Pr13;
                                                            if (!AbstractC2396Xa2.p(str7)) {
                                                                c1631Pr12.q().a(str7);
                                                            }
                                                        } else {
                                                            str7 = str12;
                                                            if (!AbstractC2396Xa2.p(str7)) {
                                                            }
                                                        }
                                                    }
                                                    c1631Pr16 = c1631Pr12;
                                                    str9 = ((C8666xo2) f).b;
                                                    if (str9 != null) {
                                                        C3334cV0 c3334cV0 = new C3334cV0(str9, 8);
                                                        c1008Jr1.Q = c1631Pr16;
                                                        c1008Jr1.R = str6;
                                                        c1008Jr1.S = f;
                                                        c1008Jr1.T = null;
                                                        c1008Jr1.U = null;
                                                        c1008Jr1.X = 15;
                                                        if (c1631Pr16.h(str6, c3334cV0, c1008Jr1) == enumC7579tT) {
                                                            return enumC7579tT;
                                                        }
                                                    }
                                                    c8666xo2 = (C8666xo2) f;
                                                    enumC6109na02 = c8666xo2.a;
                                                    c1008Jr1.Q = null;
                                                    c1008Jr1.R = null;
                                                    c1008Jr1.S = null;
                                                    c1008Jr1.T = null;
                                                    c1008Jr1.U = null;
                                                    c1008Jr1.X = 16;
                                                    if (c1631Pr16.p(str6, enumC6109na02, c8666xo2.c, c1008Jr1) == enumC7579tT) {
                                                        return enumC7579tT;
                                                    }
                                                } else {
                                                    EnumC6109na0 enumC6109na09 = EnumC6109na0.X;
                                                    c1008Jr1.Q = null;
                                                    c1008Jr1.R = null;
                                                    c1008Jr1.S = null;
                                                    c1008Jr1.T = null;
                                                    c1008Jr1.U = null;
                                                    c1008Jr1.X = 17;
                                                    if (c1631Pr12.p(str6, enumC6109na09, "unexpected", c1008Jr1) == enumC7579tT) {
                                                        return enumC7579tT;
                                                    }
                                                }
                                            } else if (c1631Pr12.l.contains(str6)) {
                                                c1631Pr12.q().a(((C8916yo2) f).a);
                                                C1112Kr1 c1112Kr1 = new C1112Kr1(f, 0);
                                                c1008Jr1.Q = c1631Pr12;
                                                c1008Jr1.R = str6;
                                                c1008Jr1.S = null;
                                                c1008Jr1.T = null;
                                                c1008Jr1.U = null;
                                                c1008Jr1.X = 10;
                                                if (c1631Pr12.h(str6, c1112Kr1, c1008Jr1) == enumC7579tT) {
                                                    return enumC7579tT;
                                                }
                                                str8 = str6;
                                                c1631Pr15 = c1631Pr12;
                                                c1008Jr1.Q = null;
                                                c1008Jr1.R = null;
                                                c1008Jr1.X = 11;
                                                if (c1631Pr15.p(str8, enumC6109na0, "", c1008Jr1) == enumC7579tT) {
                                                    return enumC7579tT;
                                                }
                                            } else {
                                                C1112Kr1 c1112Kr12 = new C1112Kr1(f, 1);
                                                c1008Jr1.Q = c1631Pr12;
                                                c1008Jr1.R = str6;
                                                c1008Jr1.S = f;
                                                c1008Jr1.T = null;
                                                c1008Jr1.U = null;
                                                c1008Jr1.X = 12;
                                                if (c1631Pr12.h(str6, c1112Kr12, c1008Jr1) == enumC7579tT) {
                                                    return enumC7579tT;
                                                }
                                                c1631Pr14 = c1631Pr12;
                                                File file = W5.a;
                                                IB0.l("PCFILE uploaded ", str6, " file=", ((C8916yo2) f).a);
                                                c1008Jr1.Q = null;
                                                c1008Jr1.R = null;
                                                c1008Jr1.S = null;
                                                c1008Jr1.X = 13;
                                                if (c1631Pr14.v(str6, c1008Jr1) == enumC7579tT) {
                                                    return enumC7579tT;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        return c0589Fq2;
                    case 1:
                        String str14 = c1008Jr1.R;
                        C1631Pr1 c1631Pr18 = c1008Jr1.Q;
                        LX2.c(obj);
                        str10 = str14;
                        c1631Pr17 = c1631Pr18;
                        c6432os1 = (C6432os1) obj;
                        if (c6432os1 != null) {
                        }
                        return c0589Fq2;
                    case 2:
                        c6432os12 = (C6432os1) c1008Jr1.S;
                        String str15 = c1008Jr1.R;
                        C1631Pr1 c1631Pr19 = c1008Jr1.Q;
                        LX2.c(obj);
                        str2 = str15;
                        c1631Pr12 = c1631Pr19;
                        ?? obj22 = new Object();
                        y = c1631Pr12.y(c6432os12);
                        if (y == null) {
                        }
                        if (!c1631Pr12.l.contains(str2)) {
                        }
                        return c0589Fq2;
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 11:
                    case TYPE_UINT32_VALUE:
                    case 16:
                    case TYPE_SINT32_VALUE:
                        LX2.c(obj);
                        return c0589Fq2;
                    case 8:
                        c6859qa0 = c1008Jr1.U;
                        str4 = c1008Jr1.T;
                        TG1 tg13 = (TG1) c1008Jr1.S;
                        str2 = c1008Jr1.R;
                        c1631Pr12 = c1008Jr1.Q;
                        LX2.c(obj);
                        tg1 = tg13;
                        enumC6109na0 = enumC6109na03;
                        c1008Jr1.Q = c1631Pr12;
                        c1008Jr1.R = str2;
                        c1008Jr1.S = tg1;
                        c1008Jr1.T = str4;
                        c1008Jr1.U = c6859qa0;
                        c1008Jr1.X = 9;
                        A = c1631Pr12.A(str2, c1008Jr1);
                        if (A != enumC7579tT) {
                        }
                        break;
                    case 9:
                        C6859qa0 c6859qa04 = c1008Jr1.U;
                        String str16 = c1008Jr1.T;
                        TG1 tg14 = (TG1) c1008Jr1.S;
                        str2 = c1008Jr1.R;
                        c1631Pr12 = c1008Jr1.Q;
                        LX2.c(obj);
                        c6859qa02 = c6859qa04;
                        str5 = str16;
                        tg12 = tg14;
                        enumC6109na0 = enumC6109na03;
                        str6 = str2;
                        c6432os13 = (C6432os1) obj;
                        if (c6432os13 != null) {
                        }
                        return c0589Fq2;
                    case 10:
                        str8 = c1008Jr1.R;
                        c1631Pr15 = c1008Jr1.Q;
                        LX2.c(obj);
                        enumC6109na0 = enumC6109na03;
                        c1008Jr1.Q = null;
                        c1008Jr1.R = null;
                        c1008Jr1.X = 11;
                        if (c1631Pr15.p(str8, enumC6109na0, "", c1008Jr1) == enumC7579tT) {
                        }
                        return c0589Fq2;
                    case 12:
                        f = (AbstractC0061Ao2) c1008Jr1.S;
                        str6 = c1008Jr1.R;
                        c1631Pr14 = c1008Jr1.Q;
                        LX2.c(obj);
                        File file2 = W5.a;
                        IB0.l("PCFILE uploaded ", str6, " file=", ((C8916yo2) f).a);
                        c1008Jr1.Q = null;
                        c1008Jr1.R = null;
                        c1008Jr1.S = null;
                        c1008Jr1.X = 13;
                        if (c1631Pr14.v(str6, c1008Jr1) == enumC7579tT) {
                        }
                        return c0589Fq2;
                    case TYPE_ENUM_VALUE:
                        f = (AbstractC0061Ao2) c1008Jr1.S;
                        str6 = c1008Jr1.R;
                        c1631Pr13 = c1008Jr1.Q;
                        LX2.c(obj);
                        A2 = obj;
                        C6432os1 c6432os142 = (C6432os1) A2;
                        if (c6432os142 == null) {
                        }
                        if (str13 != null) {
                        }
                        c1631Pr12 = c1631Pr13;
                        if (!AbstractC2396Xa2.p(str7)) {
                        }
                        c1631Pr16 = c1631Pr12;
                        str9 = ((C8666xo2) f).b;
                        if (str9 != null) {
                        }
                        c8666xo2 = (C8666xo2) f;
                        enumC6109na02 = c8666xo2.a;
                        c1008Jr1.Q = null;
                        c1008Jr1.R = null;
                        c1008Jr1.S = null;
                        c1008Jr1.T = null;
                        c1008Jr1.U = null;
                        c1008Jr1.X = 16;
                        if (c1631Pr16.p(str6, enumC6109na02, c8666xo2.c, c1008Jr1) == enumC7579tT) {
                        }
                        return c0589Fq2;
                    case 15:
                        f = (AbstractC0061Ao2) c1008Jr1.S;
                        str6 = c1008Jr1.R;
                        c1631Pr16 = c1008Jr1.Q;
                        LX2.c(obj);
                        c8666xo2 = (C8666xo2) f;
                        enumC6109na02 = c8666xo2.a;
                        c1008Jr1.Q = null;
                        c1008Jr1.R = null;
                        c1008Jr1.S = null;
                        c1008Jr1.T = null;
                        c1008Jr1.U = null;
                        c1008Jr1.X = 16;
                        if (c1631Pr16.p(str6, enumC6109na02, c8666xo2.c, c1008Jr1) == enumC7579tT) {
                        }
                        return c0589Fq2;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        c1008Jr1 = new C1008Jr1(c1631Pr17, cs);
        Object obj4 = c1008Jr1.V;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c1008Jr1.X;
        EnumC6109na0 enumC6109na032 = EnumC6109na0.f0;
        C0589Fq2 c0589Fq22 = C0589Fq2.a;
        switch (i) {
        }
    }

    public final Object A(String str, DS ds) {
        return m(new C4909in(str, 10), ds);
    }

    public final void B(C6682ps1 c6682ps1) {
        String str;
        boolean z = this.h;
        LinkedHashMap linkedHashMap = c6682ps1.a;
        boolean isEmpty = SK.q0(linkedHashMap.values()).isEmpty();
        if (z && isEmpty) {
            return;
        }
        File file = this.d;
        JSONArray jSONArray = new JSONArray();
        for (C6432os1 c6432os1 : linkedHashMap.values()) {
            JSONObject put = new JSONObject().put("id", c6432os1.a).put("dir", AbstractC2628Zg2.c(c6432os1.b)).put("name", c6432os1.c).put("size", c6432os1.d).put("mime", c6432os1.e).put("sha", c6432os1.f).put("file_id", c6432os1.g).put("stage", AbstractC2628Zg2.d(c6432os1.h)).put("done", c6432os1.i);
            EnumC6109na0 enumC6109na0 = c6432os1.j;
            if (enumC6109na0 == null || (str = enumC6109na0.N) == null) {
                str = "";
            }
            jSONArray.put(put.put("failure", str).put("detail", c6432os1.k).put("saved_as", c6432os1.l).put("where", c6432os1.m).put("open_uri", c6432os1.n).put("note", c6432os1.o).put("source", c6432os1.p).put("from", c6432os1.q).put("started", c6432os1.r).put("updated", c6432os1.s).put("told", c6432os1.t).put("acked", c6432os1.u).put("hidden", c6432os1.v).put("force", c6432os1.w));
        }
        if (AbstractC4084fU2.j(file, new JSONObject().put("v", 1).put("rows", jSONArray).toString())) {
            this.h = false;
        } else {
            W5.c("PCFILE store write failed");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object C(C3673dr1 c3673dr1, String str, CS cs) {
        C0592Fr1 c0592Fr1;
        int i;
        C1631Pr1 c1631Pr1;
        C3673dr1 c3673dr12;
        String str2;
        if (cs instanceof C0592Fr1) {
            c0592Fr1 = (C0592Fr1) cs;
            int i2 = c0592Fr1.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0592Fr1.V = i2 - Integer.MIN_VALUE;
                Object obj = c0592Fr1.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c0592Fr1.V;
                if (i != 0) {
                    LX2.c(obj);
                    String concat = "out-".concat(AbstractC1564Pa2.p0(12, AbstractC2396Xa2.s(UUID.randomUUID().toString(), "-", "", false)));
                    L7 l7 = new L7(c3673dr1, str, concat, 15);
                    c0592Fr1.Q = this;
                    c0592Fr1.R = c3673dr1;
                    c0592Fr1.S = concat;
                    c0592Fr1.V = 1;
                    if (m(l7, c0592Fr1) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c1631Pr1 = this;
                    c3673dr12 = c3673dr1;
                    str2 = concat;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str2 = c0592Fr1.S;
                    c3673dr12 = c0592Fr1.R;
                    c1631Pr1 = c0592Fr1.Q;
                    LX2.c(obj);
                }
                File file = W5.a;
                W5.c("PCFILE send start " + str2 + " size=" + c3673dr12.d);
                c1631Pr1.t(str2);
                return str2;
            }
        }
        c0592Fr1 = new C0592Fr1(this, cs);
        Object obj2 = c0592Fr1.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c0592Fr1.V;
        if (i != 0) {
        }
        File file2 = W5.a;
        W5.c("PCFILE send start " + str2 + " size=" + c3673dr12.d);
        c1631Pr1.t(str2);
        return str2;
    }

    public final void E() {
        if (this.q.compareAndSet(false, true)) {
            C0696Gr1 c0696Gr1 = new C0696Gr1(this, null);
            AS as = this.b;
            KX2.d(as, null, 0, c0696Gr1, 3);
            KX2.d(as, null, 0, new C0800Hr1(this, null), 3);
        }
    }

    public final void F(C6432os1 c6432os1) {
        Context context = this.a;
        int i = c6432os1.h;
        String str = c6432os1.a;
        String str2 = c6432os1.c;
        if (i != 8) {
            String H = q13.H(100, AbstractC2396Xa2.p(str2) ? "file" : str2);
            EnumC6109na0 enumC6109na0 = c6432os1.j;
            AbstractC4574hR2.d(context, AbstractC3830eU.k("PC ne ek file bheji (", H, ") par phone pe nahi aa payi: ", C0493Es2.h(enumC6109na0)), AbstractC8320wQ2.h(context, R.string.system_pcwork_file_in_failed, new Object[0]), AbstractC8320wQ2.h(context, R.string.system_pcwork_file_reason, str2, n(enumC6109na0)), AbstractC5894mj.s("file-", str));
            return;
        }
        String str3 = c6432os1.o;
        String g = AbstractC2396Xa2.p(str3) ^ true ? AbstractC1815Rl1.g(" PC ka note: ", q13.H(200, str3), ".") : "";
        String str4 = c6432os1.l;
        String str5 = AbstractC2396Xa2.p(str4) ? str2 : str4;
        String H2 = q13.H(100, AbstractC2396Xa2.p(str5) ? "file" : str5);
        long j = c6432os1.d;
        String format = j >= 1048576 ? String.format(Locale.US, "%.1f MB", Arrays.copyOf(new Object[]{Double.valueOf(j / 1048576.0d)}, 1)) : AbstractC5894mj.g(Math.max(1L, j / 1024), " KB");
        String str6 = c6432os1.m;
        String str7 = AbstractC2396Xa2.p(str6) ? "Download/Maya PC" : str6;
        StringBuilder o = AbstractC8195vw.o("PC se ek file aayi aur check ho gayi: ", H2, " (", format, "). Phone me yahan rakhi hai: ");
        o.append((Object) str7);
        o.append(".");
        o.append(g);
        String sb = o.toString();
        String h = AbstractC8320wQ2.h(context, R.string.system_pcwork_file_in, new Object[0]);
        if (!AbstractC2396Xa2.p(str4)) {
            str2 = str4;
        }
        String n0 = AbstractC1564Pa2.n0(str6, '/', str6);
        if (!AbstractC2396Xa2.p(n0)) {
            str6 = n0;
        }
        AbstractC4574hR2.d(context, sb, h, AbstractC8320wQ2.h(context, R.string.system_pcwork_file_in_body, str2, str6), AbstractC5894mj.s("file-", str));
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void G(C6432os1 c6432os1) {
        String str;
        Context context = this.a;
        int i = c6432os1.h;
        String str2 = c6432os1.a;
        String str3 = c6432os1.c;
        if (i != 5) {
            EnumC6109na0 enumC6109na0 = EnumC6109na0.h0;
            EnumC6109na0 enumC6109na02 = c6432os1.j;
            if (enumC6109na02 == enumC6109na0) {
                String str4 = c6432os1.k;
                if (!AbstractC2396Xa2.p(str4)) {
                    str = AbstractC5894mj.s(" PC ne kaha: ", q13.H(200, str4));
                    AbstractC4574hR2.d(context, AbstractC2628Zg2.l(q13.H(100, AbstractC2396Xa2.p(str3) ? "file" : str3), " PC tak nahi ja payi: ", C0493Es2.h(enumC6109na02), str), AbstractC8320wQ2.h(context, R.string.system_pcwork_file_out_failed, new Object[0]), AbstractC8320wQ2.h(context, R.string.system_pcwork_file_reason, str3, n(enumC6109na02)), AbstractC5894mj.s("file-", str2));
                    return;
                }
            }
            str = "";
            AbstractC4574hR2.d(context, AbstractC2628Zg2.l(q13.H(100, AbstractC2396Xa2.p(str3) ? "file" : str3), " PC tak nahi ja payi: ", C0493Es2.h(enumC6109na02), str), AbstractC8320wQ2.h(context, R.string.system_pcwork_file_out_failed, new Object[0]), AbstractC8320wQ2.h(context, R.string.system_pcwork_file_reason, str3, n(enumC6109na02)), AbstractC5894mj.s("file-", str2));
            return;
        }
        String H = q13.H(100, AbstractC2396Xa2.p(str3) ? "file" : str3);
        String str5 = c6432os1.m;
        boolean z = !AbstractC2396Xa2.p(str5);
        String str6 = c6432os1.l;
        String str7 = ".";
        if (z) {
            str7 = AbstractC1815Rl1.g(". PC pe yahan rakhi hai: ", q13.H(300, str5), ".");
        } else if (!AbstractC2396Xa2.p(str6)) {
            str7 = AbstractC1815Rl1.g(" (PC pe naam: ", q13.H(100, AbstractC2396Xa2.p(str6) ? "file" : str6), ", Downloads/Maya Phone folder me).");
        }
        String j = AbstractC3830eU.j(H, " PC pe pahunch gayi", str7);
        String h = AbstractC8320wQ2.h(context, R.string.system_pcwork_file_out_done, new Object[0]);
        if (!AbstractC2396Xa2.p(str6)) {
            str3 = str6;
        }
        AbstractC4574hR2.d(context, j, h, str3, AbstractC5894mj.s("file-", str2));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x006a A[PHI: r10
      0x006a: PHI (r10v6 java.lang.Object) = (r10v5 java.lang.Object), (r10v1 java.lang.Object) binds: [B:17:0x0067, B:10:0x0027] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0069 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(String str, long j, CS cs) {
        C4677hr1 c4677hr1;
        int i;
        C1631Pr1 c1631Pr1;
        if (cs instanceof C4677hr1) {
            c4677hr1 = (C4677hr1) cs;
            int i2 = c4677hr1.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4677hr1.U = i2 - Integer.MIN_VALUE;
                Object obj = c4677hr1.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c4677hr1.U;
                if (i != 0) {
                    LX2.c(obj);
                    this.m.add(str);
                    C5177jr1 c5177jr1 = new C5177jr1(this, str, null);
                    c4677hr1.Q = this;
                    c4677hr1.R = str;
                    c4677hr1.U = 1;
                    if (AbstractC6067nP2.e(j, c5177jr1, c4677hr1) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c1631Pr1 = this;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            LX2.c(obj);
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = c4677hr1.R;
                    c1631Pr1 = c4677hr1.Q;
                    LX2.c(obj);
                }
                K8 k8 = new K8(28, c1631Pr1, str);
                c4677hr1.Q = null;
                c4677hr1.R = null;
                c4677hr1.U = 2;
                obj = c1631Pr1.m(k8, c4677hr1);
                return obj != enumC7579tT ? enumC7579tT : obj;
            }
        }
        c4677hr1 = new C4677hr1(this, cs);
        Object obj2 = c4677hr1.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c4677hr1.U;
        if (i != 0) {
        }
        K8 k82 = new K8(28, c1631Pr1, str);
        c4677hr1.Q = null;
        c4677hr1.R = null;
        c4677hr1.U = 2;
        obj2 = c1631Pr1.m(k82, c4677hr1);
        if (obj2 != enumC7579tT2) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x006f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(String str, CS cs) {
        C5428kr1 c5428kr1;
        int i;
        C1631Pr1 c1631Pr1;
        C6432os1 c6432os1;
        String str2 = str;
        if (cs instanceof C5428kr1) {
            c5428kr1 = (C5428kr1) cs;
            int i2 = c5428kr1.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c5428kr1.U = i2 - Integer.MIN_VALUE;
                Object obj = c5428kr1.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c5428kr1.U;
                C0589Fq2 c0589Fq2 = C0589Fq2.a;
                if (i != 0) {
                    LX2.c(obj);
                    c5428kr1.Q = this;
                    c5428kr1.R = str2;
                    c5428kr1.U = 1;
                    obj = A(str2, c5428kr1);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c1631Pr1 = this;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            LX2.c(obj);
                        }
                        if (i == 3) {
                            LX2.c(obj);
                        }
                        if (i == 4) {
                            LX2.c(obj);
                        }
                        if (i != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        LX2.c(obj);
                        return c0589Fq2;
                    }
                    str2 = c5428kr1.R;
                    c1631Pr1 = c5428kr1.Q;
                    LX2.c(obj);
                }
                c6432os1 = (C6432os1) obj;
                if (c6432os1 != null) {
                    return c0589Fq2;
                }
                c1631Pr1.l.add(str2);
                if (c1631Pr1.k.containsKey(str2)) {
                    return c0589Fq2;
                }
                EnumC6109na0 enumC6109na0 = EnumC6109na0.f0;
                int i3 = c6432os1.h;
                int i4 = c6432os1.b;
                if (i4 == 1 && (i3 == 3 || i3 == 4)) {
                    String str3 = c6432os1.g;
                    if (true ^ AbstractC2396Xa2.p(str3)) {
                        c1631Pr1.q().a(str3);
                    }
                    c5428kr1.Q = null;
                    c5428kr1.R = null;
                    c5428kr1.U = 2;
                    return c1631Pr1.p(str2, enumC6109na0, "", c5428kr1) == enumC7579tT ? enumC7579tT : c0589Fq2;
                }
                if (i4 == 2 && i3 == 6) {
                    c5428kr1.Q = null;
                    c5428kr1.R = null;
                    c5428kr1.U = 3;
                    return c1631Pr1.o(str2, enumC6109na0, "", c5428kr1) == enumC7579tT ? enumC7579tT : c0589Fq2;
                }
                if (AbstractC2628Zg2.b(i3)) {
                    c5428kr1.Q = null;
                    c5428kr1.R = null;
                    if (i4 == 1) {
                        c5428kr1.U = 4;
                        return c1631Pr1.p(str2, enumC6109na0, "", c5428kr1) == enumC7579tT ? enumC7579tT : c0589Fq2;
                    }
                    c5428kr1.U = 5;
                    if (c1631Pr1.o(str2, enumC6109na0, "", c5428kr1) == enumC7579tT) {
                        return enumC7579tT;
                    }
                }
                return c0589Fq2;
            }
        }
        c5428kr1 = new C5428kr1(this, cs);
        Object obj2 = c5428kr1.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c5428kr1.U;
        C0589Fq2 c0589Fq22 = C0589Fq2.a;
        if (i != 0) {
        }
        c6432os1 = (C6432os1) obj2;
        if (c6432os1 != null) {
        }
    }

    public final Object h(String str, InterfaceC0543Ff0 interfaceC0543Ff0, CS cs) {
        Object m = m(new K8(29, str, interfaceC0543Ff0), cs);
        return m == EnumC7579tT.N ? m : C0589Fq2.a;
    }

    public final void i(C6432os1 c6432os1) {
        Object rk1;
        int i = c6432os1.b;
        String str = c6432os1.p;
        if (i != 1) {
            return;
        }
        try {
            rk1 = Uri.parse(str).getPath();
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        String str2 = (String) rk1;
        if (str2 != null && TX2.b(Uri.parse(str).getScheme(), "file") && AbstractC2396Xa2.u(str2, this.f.getAbsolutePath(), false)) {
            try {
                new File(str2).delete();
                File parentFile = new File(str2).getParentFile();
                if (parentFile != null) {
                    File[] listFiles = parentFile.listFiles();
                    File file = (listFiles == null || listFiles.length == 0) ? parentFile : null;
                    if (file != null) {
                        file.delete();
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    public final boolean j() {
        Object rk1;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) this.a.getSystemService("connectivity");
            rk1 = Boolean.valueOf(connectivityManager.isActiveNetworkMetered() && connectivityManager.getRestrictBackgroundStatus() == 3);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Object obj = Boolean.FALSE;
        if (rk1 instanceof RK1) {
            rk1 = obj;
        }
        return ((Boolean) rk1).booleanValue();
    }

    public final C3673dr1 k(Uri uri) {
        Object rk1;
        long j;
        String str;
        try {
            boolean b = TX2.b(uri.getScheme(), "file");
            Context context = this.a;
            if (b) {
                String path = uri.getPath();
                if (path == null) {
                    return null;
                }
                File file = new File(path);
                if (!file.isFile()) {
                    return null;
                }
                str = file.getName();
                j = file.length();
            } else {
                Cursor query = context.getContentResolver().query(uri, new String[]{"_display_name", "_size"}, null, null, null);
                j = -1;
                if (query != null) {
                    try {
                        if (query.moveToFirst()) {
                            str = query.getString(0);
                            if (str == null) {
                                str = "";
                            }
                            if (!query.isNull(1)) {
                                j = query.getLong(1);
                            }
                        } else {
                            str = "";
                        }
                        PZ2.s(query, null);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            PZ2.s(query, th);
                            throw th2;
                        }
                    }
                } else {
                    str = "";
                }
            }
            long j2 = j;
            String type = TX2.b(uri.getScheme(), "file") ? null : context.getContentResolver().getType(uri);
            if (type == null && (type = MimeTypeMap.getSingleton().getMimeTypeFromExtension(AbstractC1564Pa2.j0(str, '.', "").toLowerCase(Locale.ROOT))) == null) {
                type = "application/octet-stream";
            }
            rk1 = new C3673dr1(uri.toString(), j2, AbstractC2396Xa2.p(str) ? "file" : str, type);
        } catch (Throwable th3) {
            rk1 = new RK1(th3);
        }
        return (C3673dr1) (rk1 instanceof RK1 ? null : rk1);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(String str, CS cs) {
        C6678pr1 c6678pr1;
        int i;
        C1631Pr1 c1631Pr1;
        if (cs instanceof C6678pr1) {
            c6678pr1 = (C6678pr1) cs;
            int i2 = c6678pr1.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c6678pr1.U = i2 - Integer.MIN_VALUE;
                Object obj = c6678pr1.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c6678pr1.U;
                if (i != 0) {
                    LX2.c(obj);
                    C0892Io1 c0892Io1 = C0892Io1.e0;
                    c6678pr1.Q = this;
                    c6678pr1.R = str;
                    c6678pr1.U = 1;
                    if (h(str, c0892Io1, c6678pr1) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c1631Pr1 = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = c6678pr1.R;
                    c1631Pr1 = c6678pr1.Q;
                    LX2.c(obj);
                }
                c1631Pr1.s(str);
                return C0589Fq2.a;
            }
        }
        c6678pr1 = new C6678pr1(this, cs);
        Object obj2 = c6678pr1.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c6678pr1.U;
        if (i != 0) {
        }
        c1631Pr1.s(str);
        return C0589Fq2.a;
    }

    public final Object m(InterfaceC0959Jf0 interfaceC0959Jf0, CS cs) {
        return KX2.h(AbstractC7349sY.b, new C6928qr1(this, interfaceC0959Jf0, null), cs);
    }

    public final String n(EnumC6109na0 enumC6109na0) {
        int i;
        switch (enumC6109na0 == null ? -1 : AbstractC4426gr1.a[enumC6109na0.ordinal()]) {
            case NnApiDelegate.Options.EXECUTION_PREFERENCE_UNDEFINED /* -1 */:
                i = R.string.toolsui_pcwork_why_unknown;
                break;
            case 0:
            default:
                throw new RuntimeException();
            case 1:
                i = R.string.toolsui_pcwork_why_not_linked;
                break;
            case 2:
                i = R.string.toolsui_pcwork_why_auth;
                break;
            case 3:
                i = R.string.toolsui_pcwork_why_network;
                break;
            case 4:
                i = R.string.toolsui_pcwork_why_not_deployed;
                break;
            case 5:
                i = R.string.toolsui_pcwork_why_no_limits;
                break;
            case 6:
                i = R.string.toolsui_pcwork_why_too_big;
                break;
            case 7:
                i = R.string.toolsui_pcwork_why_account_full;
                break;
            case 8:
                i = R.string.toolsui_pcwork_why_server_full;
                break;
            case 9:
                i = R.string.toolsui_pcwork_why_refused;
                break;
            case 10:
                i = R.string.toolsui_pcwork_why_hash;
                break;
            case 11:
                i = R.string.toolsui_pcwork_why_gone;
                break;
            case 12:
                i = R.string.toolsui_pcwork_why_bad_offer;
                break;
            case TYPE_UINT32_VALUE:
                i = R.string.toolsui_pcwork_why_unreadable;
                break;
            case TYPE_ENUM_VALUE:
                i = R.string.toolsui_pcwork_why_empty;
                break;
            case 15:
                i = R.string.toolsui_pcwork_why_no_space;
                break;
            case 16:
                i = R.string.toolsui_pcwork_why_save_failed;
                break;
            case TYPE_SINT32_VALUE:
                i = R.string.toolsui_pcwork_why_cancelled;
                break;
            case TYPE_SINT64_VALUE:
                i = R.string.toolsui_pcwork_why_relay;
                break;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                i = R.string.toolsui_pcwork_why_pc_refused;
                break;
            case 20:
                i = R.string.toolsui_pcwork_why_interrupted;
                break;
            case 21:
                i = R.string.toolsui_pcwork_why_taken_elsewhere;
                break;
        }
        return AbstractC8320wQ2.h(this.a, i, new Object[0]);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0117 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00bb A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object o(String str, EnumC6109na0 enumC6109na0, String str2, CS cs) {
        C7177rr1 c7177rr1;
        int i;
        C1631Pr1 c1631Pr1;
        C6432os1 c6432os1;
        String str3;
        C6432os1 c6432os12;
        Object obj;
        C1631Pr1 c1631Pr12;
        C6432os1 c6432os13;
        C6432os1 c6432os14;
        String str4 = str;
        EnumC6109na0 enumC6109na02 = enumC6109na0;
        String str5 = str2;
        if (cs instanceof C7177rr1) {
            c7177rr1 = (C7177rr1) cs;
            int i2 = c7177rr1.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c7177rr1.W = i2 - Integer.MIN_VALUE;
                Object obj2 = c7177rr1.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c7177rr1.W;
                EnumC6109na0 enumC6109na03 = EnumC6109na0.f0;
                C0589Fq2 c0589Fq2 = C0589Fq2.a;
                if (i != 0) {
                    LX2.c(obj2);
                    File file = W5.a;
                    StringBuilder o = AbstractC8195vw.o("PCFILE receive failed ", AbstractC1564Pa2.p0(8, str4), " ", enumC6109na02.N, " ");
                    o.append(str5);
                    W5.c(AbstractC1564Pa2.s0(o.toString()).toString());
                    c7177rr1.Q = this;
                    c7177rr1.R = str4;
                    c7177rr1.S = enumC6109na02;
                    c7177rr1.T = str5;
                    c7177rr1.W = 1;
                    obj2 = A(str4, c7177rr1);
                    if (obj2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c1631Pr1 = this;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            c6432os14 = (C6432os1) c7177rr1.S;
                            enumC6109na02 = (EnumC6109na0) c7177rr1.R;
                            c1631Pr12 = c7177rr1.Q;
                            LX2.c(obj2);
                            c6432os13 = c6432os14;
                            if (enumC6109na02 != enumC6109na03 && c6432os13 != null) {
                                c1631Pr12.F(c6432os13);
                            }
                            return c0589Fq2;
                        }
                        c6432os12 = (C6432os1) c7177rr1.T;
                        enumC6109na02 = (EnumC6109na0) c7177rr1.S;
                        String str6 = (String) c7177rr1.R;
                        C1631Pr1 c1631Pr13 = c7177rr1.Q;
                        LX2.c(obj2);
                        str3 = str6;
                        c1631Pr12 = c1631Pr13;
                        obj = obj2;
                        c6432os13 = (C6432os1) obj;
                        if (enumC6109na02 != EnumC6109na0.R) {
                            if (D(c1631Pr12, c6432os12.q, c6432os12.g, false, null, enumC6109na02 == enumC6109na03 ? "Phone pe cancel kar diya." : C0493Es2.h(enumC6109na02), null, 40)) {
                                C0892Io1 c0892Io1 = C0892Io1.f0;
                                c7177rr1.Q = c1631Pr12;
                                c7177rr1.R = enumC6109na02;
                                c7177rr1.S = c6432os13;
                                c7177rr1.T = null;
                                c7177rr1.W = 3;
                                if (c1631Pr12.h(str3, c0892Io1, c7177rr1) == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                c6432os14 = c6432os13;
                                c6432os13 = c6432os14;
                            }
                        }
                        if (enumC6109na02 != enumC6109na03) {
                            c1631Pr12.F(c6432os13);
                        }
                        return c0589Fq2;
                    }
                    String str7 = (String) c7177rr1.T;
                    enumC6109na02 = (EnumC6109na0) c7177rr1.S;
                    String str8 = (String) c7177rr1.R;
                    c1631Pr1 = c7177rr1.Q;
                    LX2.c(obj2);
                    str5 = str7;
                    str4 = str8;
                }
                c6432os1 = (C6432os1) obj2;
                if (c6432os1 != null) {
                    return c0589Fq2;
                }
                C7677tr1 c7677tr1 = new C7677tr1(str4, enumC6109na02, c1631Pr1, str5);
                c7177rr1.Q = c1631Pr1;
                c7177rr1.R = str4;
                c7177rr1.S = enumC6109na02;
                c7177rr1.T = c6432os1;
                c7177rr1.W = 2;
                Object m = c1631Pr1.m(c7677tr1, c7177rr1);
                if (m == enumC7579tT) {
                    return enumC7579tT;
                }
                str3 = str4;
                c6432os12 = c6432os1;
                C1631Pr1 c1631Pr14 = c1631Pr1;
                obj = m;
                c1631Pr12 = c1631Pr14;
                c6432os13 = (C6432os1) obj;
                if (enumC6109na02 != EnumC6109na0.R) {
                }
                if (enumC6109na02 != enumC6109na03) {
                }
                return c0589Fq2;
            }
        }
        c7177rr1 = new C7177rr1(this, cs);
        Object obj22 = c7177rr1.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c7177rr1.W;
        EnumC6109na0 enumC6109na032 = EnumC6109na0.f0;
        C0589Fq2 c0589Fq22 = C0589Fq2.a;
        if (i != 0) {
        }
        c6432os1 = (C6432os1) obj22;
        if (c6432os1 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object p(String str, EnumC6109na0 enumC6109na0, String str2, CS cs) {
        C7927ur1 c7927ur1;
        int i;
        C1631Pr1 c1631Pr1;
        C6432os1 c6432os1;
        if (cs instanceof C7927ur1) {
            c7927ur1 = (C7927ur1) cs;
            int i2 = c7927ur1.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c7927ur1.T = i2 - Integer.MIN_VALUE;
                Object obj = c7927ur1.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c7927ur1.T;
                if (i != 0) {
                    LX2.c(obj);
                    File file = W5.a;
                    StringBuilder o = AbstractC8195vw.o("PCFILE send failed ", str, " ", enumC6109na0.N, " ");
                    o.append(str2);
                    W5.c(AbstractC1564Pa2.s0(o.toString()).toString());
                    C7677tr1 c7677tr1 = new C7677tr1(str, this, enumC6109na0, str2);
                    c7927ur1.Q = this;
                    c7927ur1.T = 1;
                    obj = m(c7677tr1, c7927ur1);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c1631Pr1 = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c1631Pr1 = c7927ur1.Q;
                    LX2.c(obj);
                }
                c6432os1 = (C6432os1) obj;
                if (c6432os1 != null) {
                    c1631Pr1.G(c6432os1);
                }
                return C0589Fq2.a;
            }
        }
        c7927ur1 = new C7927ur1(this, cs);
        Object obj2 = c7927ur1.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c7927ur1.T;
        if (i != 0) {
        }
        c6432os1 = (C6432os1) obj2;
        if (c6432os1 != null) {
        }
        return C0589Fq2.a;
    }

    public final C1839Rr1 q() {
        return (C1839Rr1) this.r.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0071 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object r(String str, CS cs) {
        C8177vr1 c8177vr1;
        EnumC7579tT enumC7579tT;
        int i;
        C0589Fq2 c0589Fq2;
        C1631Pr1 c1631Pr1;
        C6432os1 c6432os1;
        C0892Io1 c0892Io1;
        C6432os1 c6432os12;
        C1631Pr1 c1631Pr12;
        if (cs instanceof C8177vr1) {
            c8177vr1 = (C8177vr1) cs;
            int i2 = c8177vr1.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c8177vr1.U = i2 - Integer.MIN_VALUE;
                Object obj = c8177vr1.S;
                enumC7579tT = EnumC7579tT.N;
                i = c8177vr1.U;
                c0589Fq2 = C0589Fq2.a;
                if (i != 0) {
                    LX2.c(obj);
                    c8177vr1.Q = this;
                    c8177vr1.R = str;
                    c8177vr1.U = 1;
                    obj = A(str, c8177vr1);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c1631Pr1 = this;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c6432os12 = (C6432os1) c8177vr1.R;
                        c1631Pr12 = c8177vr1.Q;
                        LX2.c(obj);
                        c1631Pr12.i(c6432os12);
                        return c0589Fq2;
                    }
                    str = (String) c8177vr1.R;
                    c1631Pr1 = c8177vr1.Q;
                    LX2.c(obj);
                }
                c6432os1 = (C6432os1) obj;
                if (c6432os1 != null || AbstractC2628Zg2.b(c6432os1.h)) {
                    return c0589Fq2;
                }
                c0892Io1 = C0892Io1.g0;
                c8177vr1.Q = c1631Pr1;
                c8177vr1.R = c6432os1;
                c8177vr1.U = 2;
                if (c1631Pr1.h(str, c0892Io1, c8177vr1) != enumC7579tT) {
                    return enumC7579tT;
                }
                c6432os12 = c6432os1;
                c1631Pr12 = c1631Pr1;
                c1631Pr12.i(c6432os12);
                return c0589Fq2;
            }
        }
        c8177vr1 = new C8177vr1(this, cs);
        Object obj2 = c8177vr1.S;
        enumC7579tT = EnumC7579tT.N;
        i = c8177vr1.U;
        c0589Fq2 = C0589Fq2.a;
        if (i != 0) {
        }
        c6432os1 = (C6432os1) obj2;
        if (c6432os1 != null) {
            return c0589Fq2;
        }
        c0892Io1 = C0892Io1.g0;
        c8177vr1.Q = c1631Pr1;
        c8177vr1.R = c6432os1;
        c8177vr1.U = 2;
        if (c1631Pr1.h(str, c0892Io1, c8177vr1) != enumC7579tT) {
        }
    }

    public final void s(String str) {
        ConcurrentHashMap concurrentHashMap = this.k;
        if (concurrentHashMap.containsKey(str)) {
            return;
        }
        this.l.remove(str);
        concurrentHashMap.put(str, KX2.d(this.b, null, 0, new C8427wr1(this, str, null), 3));
    }

    public final void t(String str) {
        ConcurrentHashMap concurrentHashMap = this.k;
        if (concurrentHashMap.containsKey(str)) {
            return;
        }
        this.l.remove(str);
        concurrentHashMap.put(str, KX2.d(this.b, null, 0, new C8677xr1(this, str, null), 3));
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C1727Qp1 u() {
        C1727Qp1 c1727Qp1;
        C6859qa0 c6859qa0;
        C6859qa0 c6859qa02 = this.p;
        if (c6859qa02 != null && System.currentTimeMillis() - this.o < 600000) {
            return new C1727Qp1(c6859qa02, null);
        }
        C1839Rr1 q = q();
        q.getClass();
        try {
            C1103Kp0 c1103Kp0 = (C1103Kp0) q.d(new C7450sx0(q, 21));
            int i = c1103Kp0.a;
            if (i != 200) {
                c1727Qp1 = (i == 401 || i == 403) ? new C1727Qp1(null, EnumC6109na0.Q) : i != 404 ? new C1727Qp1(null, EnumC6109na0.X) : new C1727Qp1(null, EnumC6109na0.S);
            } else {
                JSONObject b = c1103Kp0.b();
                if (b != null) {
                    long optLong = b.optLong("max_bytes", 0L);
                    long optLong2 = b.optLong("chunk_bytes", 0L);
                    if (optLong > 0 && optLong2 > 0) {
                        c6859qa0 = new C6859qa0((int) BU2.i(optLong2, 2147483647L), optLong, b.optLong("ttl_sec", 0L), b.optLong("user_quota_bytes", 0L));
                        c1727Qp1 = c6859qa0 == null ? new C1727Qp1(c6859qa0, null) : new C1727Qp1(null, EnumC6109na0.T);
                    }
                }
                c6859qa0 = null;
                if (c6859qa0 == null) {
                }
            }
        } catch (C2107Ug1 unused) {
            c1727Qp1 = new C1727Qp1(null, EnumC6109na0.P);
        } catch (IOException unused2) {
            c1727Qp1 = new C1727Qp1(null, EnumC6109na0.R);
        }
        C6859qa0 c6859qa03 = (C6859qa0) c1727Qp1.N;
        EnumC6109na0 enumC6109na0 = (EnumC6109na0) c1727Qp1.O;
        if (c6859qa03 != null) {
            this.p = c6859qa03;
            this.o = System.currentTimeMillis();
        }
        return new C1727Qp1(c6859qa03, enumC6109na0);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0103 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object v(String str, CS cs) {
        C8927yr1 c8927yr1;
        EnumC7579tT enumC7579tT;
        int i;
        C0589Fq2 c0589Fq2;
        C1631Pr1 c1631Pr1;
        C6432os1 c6432os1;
        String str2;
        C1310Mp0 c1310Mp0;
        C0892Io1 c0892Io1;
        if (cs instanceof C8927yr1) {
            c8927yr1 = (C8927yr1) cs;
            int i2 = c8927yr1.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c8927yr1.U = i2 - Integer.MIN_VALUE;
                Object obj = c8927yr1.S;
                enumC7579tT = EnumC7579tT.N;
                i = c8927yr1.U;
                c0589Fq2 = C0589Fq2.a;
                if (i != 0) {
                    LX2.c(obj);
                    c8927yr1.Q = this;
                    c8927yr1.R = str;
                    c8927yr1.U = 1;
                    obj = A(str, c8927yr1);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c1631Pr1 = this;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            str = (String) c8927yr1.Q;
                            LX2.c(obj);
                            File file = W5.a;
                            YK1.d("PCFILE offered ", str);
                            return c0589Fq2;
                        }
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        str = (String) c8927yr1.Q;
                        LX2.c(obj);
                        File file2 = W5.a;
                        YK1.d("PCFILE offer waits for the relay ", str);
                        return c0589Fq2;
                    }
                    str = c8927yr1.R;
                    c1631Pr1 = (C1631Pr1) c8927yr1.Q;
                    LX2.c(obj);
                }
                c6432os1 = (C6432os1) obj;
                if (c6432os1 != null || AbstractC2396Xa2.p(c6432os1.g)) {
                    return c0589Fq2;
                }
                JSONObject put = new JSONObject().put("file_id", c6432os1.g).put("name", c6432os1.c).put("size", c6432os1.d).put("sha256", c6432os1.f);
                str2 = c6432os1.e;
                if (AbstractC2396Xa2.p(str2)) {
                    str2 = "application/octet-stream";
                }
                JSONObject put2 = put.put("mime", str2);
                if (true ^ AbstractC2396Xa2.p(c6432os1.o)) {
                    put2.put("note", c6432os1.o);
                }
                c1310Mp0 = C3534dI1.X;
                if (c1310Mp0.v(c1631Pr1.a).v || !c1310Mp0.v(c1631Pr1.a).C(AbstractC8195vw.A("to_platform", "pc", "type", "file.offer").put("payload", put2))) {
                    c0892Io1 = C0892Io1.j0;
                    c8927yr1.Q = str;
                    c8927yr1.R = null;
                    c8927yr1.U = 3;
                    if (c1631Pr1.h(str, c0892Io1, c8927yr1) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    File file22 = W5.a;
                    YK1.d("PCFILE offer waits for the relay ", str);
                    return c0589Fq2;
                }
                C0892Io1 c0892Io12 = C0892Io1.i0;
                c8927yr1.Q = str;
                c8927yr1.R = null;
                c8927yr1.U = 2;
                if (c1631Pr1.h(str, c0892Io12, c8927yr1) == enumC7579tT) {
                    return enumC7579tT;
                }
                File file3 = W5.a;
                YK1.d("PCFILE offered ", str);
                return c0589Fq2;
            }
        }
        c8927yr1 = new C8927yr1(this, cs);
        Object obj2 = c8927yr1.S;
        enumC7579tT = EnumC7579tT.N;
        i = c8927yr1.U;
        c0589Fq2 = C0589Fq2.a;
        if (i != 0) {
        }
        c6432os1 = (C6432os1) obj2;
        if (c6432os1 != null) {
            return c0589Fq2;
        }
        JSONObject put3 = new JSONObject().put("file_id", c6432os1.g).put("name", c6432os1.c).put("size", c6432os1.d).put("sha256", c6432os1.f);
        str2 = c6432os1.e;
        if (AbstractC2396Xa2.p(str2)) {
        }
        JSONObject put22 = put3.put("mime", str2);
        if (true ^ AbstractC2396Xa2.p(c6432os1.o)) {
        }
        c1310Mp0 = C3534dI1.X;
        if (c1310Mp0.v(c1631Pr1.a).v) {
        }
        c0892Io1 = C0892Io1.j0;
        c8927yr1.Q = str;
        c8927yr1.R = null;
        c8927yr1.U = 3;
        if (c1631Pr1.h(str, c0892Io1, c8927yr1) == enumC7579tT) {
        }
        File file222 = W5.a;
        YK1.d("PCFILE offer waits for the relay ", str);
        return c0589Fq2;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00cf A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object w(JSONObject jSONObject, CS cs) {
        C9177zr1 c9177zr1;
        int i;
        String lowerCase;
        C1631Pr1 c1631Pr1;
        boolean z;
        C6432os1 c6432os1;
        C1631Pr1 c1631Pr12;
        C1631Pr1 c1631Pr13;
        C1631Pr1 c1631Pr14;
        C6432os1 c6432os12;
        if (cs instanceof C9177zr1) {
            c9177zr1 = (C9177zr1) cs;
            int i2 = c9177zr1.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c9177zr1.V = i2 - Integer.MIN_VALUE;
                Object obj = c9177zr1.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c9177zr1.V;
                C0589Fq2 c0589Fq2 = C0589Fq2.a;
                if (i != 0) {
                    lowerCase = AT0.h(obj, jSONObject, "file_id").toLowerCase(Locale.ROOT);
                    if (lowerCase.length() == 0) {
                        return c0589Fq2;
                    }
                    boolean optBoolean = jSONObject.optBoolean("ok", false);
                    C2561Yq c2561Yq = new C2561Yq(jSONObject, lowerCase, optBoolean, this);
                    c9177zr1.Q = this;
                    c9177zr1.R = lowerCase;
                    c9177zr1.S = optBoolean;
                    c9177zr1.V = 1;
                    Object m = m(c2561Yq, c9177zr1);
                    if (m == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c1631Pr1 = this;
                    obj = m;
                    z = optBoolean;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            c1631Pr14 = c9177zr1.Q;
                            LX2.c(obj);
                            c6432os12 = (C6432os1) obj;
                            if (c6432os12 != null) {
                                c1631Pr14.i(c6432os12);
                            }
                            return c0589Fq2;
                        }
                        c1631Pr12 = (C1631Pr1) c9177zr1.R;
                        c1631Pr13 = c9177zr1.Q;
                        LX2.c(obj);
                        c9177zr1.Q = c1631Pr13;
                        c9177zr1.R = null;
                        c9177zr1.V = 3;
                        obj = c1631Pr12.A((String) obj, c9177zr1);
                        if (obj != enumC7579tT) {
                            return enumC7579tT;
                        }
                        c1631Pr14 = c1631Pr13;
                        c6432os12 = (C6432os1) obj;
                        if (c6432os12 != null) {
                        }
                        return c0589Fq2;
                    }
                    z = c9177zr1.S;
                    lowerCase = (String) c9177zr1.R;
                    c1631Pr1 = c9177zr1.Q;
                    LX2.c(obj);
                }
                c6432os1 = (C6432os1) obj;
                File file = W5.a;
                W5.c("PCFILE ack " + lowerCase + " ok=" + z);
                if (c6432os1 != null) {
                    c1631Pr1.G(c6432os1);
                }
                if (z) {
                    c9177zr1.Q = c1631Pr1;
                    c9177zr1.R = c1631Pr1;
                    c9177zr1.V = 2;
                    c1631Pr1.getClass();
                    obj = c1631Pr1.m(new C4909in(lowerCase, 9), c9177zr1);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c1631Pr12 = c1631Pr1;
                    c1631Pr13 = c1631Pr12;
                    c9177zr1.Q = c1631Pr13;
                    c9177zr1.R = null;
                    c9177zr1.V = 3;
                    obj = c1631Pr12.A((String) obj, c9177zr1);
                    if (obj != enumC7579tT) {
                    }
                }
                return c0589Fq2;
            }
        }
        c9177zr1 = new C9177zr1(this, cs);
        Object obj2 = c9177zr1.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c9177zr1.V;
        C0589Fq2 c0589Fq22 = C0589Fq2.a;
        if (i != 0) {
        }
        c6432os1 = (C6432os1) obj2;
        File file2 = W5.a;
        W5.c("PCFILE ack " + lowerCase + " ok=" + z);
        if (c6432os1 != null) {
        }
        if (z) {
        }
        return c0589Fq22;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object x(CS cs, Object obj, JSONObject jSONObject) {
        C0072Ar1 c0072Ar1;
        int i;
        C7108ra0 c7108ra0;
        String str;
        C1631Pr1 c1631Pr1;
        AbstractC5892mi1 abstractC5892mi1;
        C1631Pr1 c1631Pr12;
        C6432os1 c6432os1;
        if (cs instanceof C0072Ar1) {
            c0072Ar1 = (C0072Ar1) cs;
            int i2 = c0072Ar1.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0072Ar1.V = i2 - Integer.MIN_VALUE;
                Object obj2 = c0072Ar1.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c0072Ar1.V;
                if (i != 0) {
                    LX2.c(obj2);
                    String k = AbstractC8195vw.k("file_id", jSONObject);
                    Locale locale = Locale.ROOT;
                    c7108ra0 = new C7108ra0(jSONObject.optLong("size", 0L), k.toLowerCase(locale), jSONObject.isNull("name") ? "" : jSONObject.optString("name"), AbstractC1564Pa2.s0(jSONObject.optString("sha256")).toString().toLowerCase(locale), AbstractC8195vw.k("mime", jSONObject), jSONObject.isNull("note") ? "" : AbstractC1564Pa2.p0(300, AbstractC1564Pa2.s0(jSONObject.optString("note")).toString()));
                    String obj3 = obj != null ? obj.toString() : null;
                    str = obj3 == null ? "" : obj3;
                    L7 l7 = new L7(c7108ra0, this, str, 14);
                    c0072Ar1.Q = this;
                    c0072Ar1.R = c7108ra0;
                    c0072Ar1.S = str;
                    c0072Ar1.V = 1;
                    obj2 = m(l7, c0072Ar1);
                    if (obj2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c1631Pr1 = this;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c1631Pr12 = c0072Ar1.Q;
                        LX2.c(obj2);
                        c6432os1 = (C6432os1) obj2;
                        if (c6432os1 != null) {
                            c1631Pr12.F(c6432os1);
                        }
                        return C0589Fq2.a;
                    }
                    str = c0072Ar1.S;
                    c7108ra0 = c0072Ar1.R;
                    c1631Pr1 = c0072Ar1.Q;
                    LX2.c(obj2);
                }
                String str2 = str;
                abstractC5892mi1 = (AbstractC5892mi1) obj2;
                File file = W5.a;
                String p0 = AbstractC1564Pa2.p0(8, c7108ra0.a);
                String simpleName = abstractC5892mi1.getClass().getSimpleName();
                StringBuilder g = AbstractC8232w42.g("PCFILE offer in ", p0, " size=");
                g.append(c7108ra0.c);
                g.append(" -> ");
                g.append(simpleName);
                W5.c(g.toString());
                if (!(abstractC5892mi1 instanceof C5392ki1)) {
                    c1631Pr1.s(((C5392ki1) abstractC5892mi1).a);
                } else if (abstractC5892mi1 instanceof C4891ii1) {
                    C4891ii1 c4891ii1 = (C4891ii1) abstractC5892mi1;
                    D(c1631Pr1, str2, c7108ra0.a, true, c4891ii1.a, null, c4891ii1.b, 16);
                } else if (abstractC5892mi1 instanceof C5141ji1) {
                    D(c1631Pr1, str2, c7108ra0.a, false, null, C0493Es2.h(((C5141ji1) abstractC5892mi1).a), null, 40);
                    C0176Br1 c0176Br1 = new C0176Br1(0, c1631Pr1, c7108ra0);
                    c0072Ar1.Q = c1631Pr1;
                    c0072Ar1.R = null;
                    c0072Ar1.S = null;
                    c0072Ar1.V = 2;
                    obj2 = c1631Pr1.m(c0176Br1, c0072Ar1);
                    if (obj2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c1631Pr12 = c1631Pr1;
                    c6432os1 = (C6432os1) obj2;
                    if (c6432os1 != null) {
                    }
                } else {
                    abstractC5892mi1.equals(C5642li1.a);
                }
                return C0589Fq2.a;
            }
        }
        c0072Ar1 = new C0072Ar1(this, cs);
        Object obj22 = c0072Ar1.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c0072Ar1.V;
        if (i != 0) {
        }
        String str22 = str;
        abstractC5892mi1 = (AbstractC5892mi1) obj22;
        File file2 = W5.a;
        String p02 = AbstractC1564Pa2.p0(8, c7108ra0.a);
        String simpleName2 = abstractC5892mi1.getClass().getSimpleName();
        StringBuilder g2 = AbstractC8232w42.g("PCFILE offer in ", p02, " size=");
        g2.append(c7108ra0.c);
        g2.append(" -> ");
        g2.append(simpleName2);
        W5.c(g2.toString());
        if (!(abstractC5892mi1 instanceof C5392ki1)) {
        }
        return C0589Fq2.a;
    }

    public final InputStream y(C6432os1 c6432os1) {
        Object rk1;
        try {
            Uri parse = Uri.parse(c6432os1.p);
            rk1 = TX2.b(parse.getScheme(), "file") ? new FileInputStream(new File(parse.getPath())) : this.a.getContentResolver().openInputStream(parse);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        return (InputStream) rk1;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object z(String str, CS cs) {
        C0488Er1 c0488Er1;
        int i;
        C0589Fq2 c0589Fq2;
        C1631Pr1 c1631Pr1;
        C6432os1 c6432os1;
        C1631Pr1 c1631Pr12;
        if (cs instanceof C0488Er1) {
            c0488Er1 = (C0488Er1) cs;
            int i2 = c0488Er1.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0488Er1.U = i2 - Integer.MIN_VALUE;
                Object obj = c0488Er1.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c0488Er1.U;
                c0589Fq2 = C0589Fq2.a;
                if (i != 0) {
                    LX2.c(obj);
                    c0488Er1.Q = this;
                    c0488Er1.R = str;
                    c0488Er1.U = 1;
                    obj = A(str, c0488Er1);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c1631Pr1 = this;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        str = c0488Er1.R;
                        c1631Pr12 = c0488Er1.Q;
                        LX2.c(obj);
                        c1631Pr12.s(str);
                        return c0589Fq2;
                    }
                    str = c0488Er1.R;
                    c1631Pr1 = c0488Er1.Q;
                    LX2.c(obj);
                }
                c6432os1 = (C6432os1) obj;
                if (c6432os1 != null || c6432os1.h != 9) {
                    return c0589Fq2;
                }
                c1631Pr1.n.remove(str);
                if (c6432os1.b != 1) {
                    c1631Pr1.t(str);
                    return c0589Fq2;
                }
                C0892Io1 c0892Io1 = C0892Io1.k0;
                c0488Er1.Q = c1631Pr1;
                c0488Er1.R = str;
                c0488Er1.U = 2;
                if (c1631Pr1.h(str, c0892Io1, c0488Er1) == enumC7579tT) {
                    return enumC7579tT;
                }
                c1631Pr12 = c1631Pr1;
                c1631Pr12.s(str);
                return c0589Fq2;
            }
        }
        c0488Er1 = new C0488Er1(this, cs);
        Object obj2 = c0488Er1.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c0488Er1.U;
        c0589Fq2 = C0589Fq2.a;
        if (i != 0) {
        }
        c6432os1 = (C6432os1) obj2;
        if (c6432os1 != null) {
            return c0589Fq2;
        }
        c1631Pr1.n.remove(str);
        if (c6432os1.b != 1) {
        }
    }
}
