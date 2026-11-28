package defpackage;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* renamed from: zd0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9120zd0 {
    public static final C9120zd0 a = new Object();
    public static final M92 b;
    public static final ME1 c;
    public static final AS d;
    public static volatile F82 e;
    public static volatile C6121nd0 f;
    public static final ArrayList g;
    public static final Object h;

    /* JADX WARN: Type inference failed for: r0v0, types: [zd0, java.lang.Object] */
    static {
        M92 b2 = AbstractC8066vP2.b(C7870ud0.a);
        b = b2;
        c = new ME1(b2);
        d = AbstractC5815mP0.a(AbstractC6588pV.c(AbstractC5565lP0.a(), AbstractC7349sY.a));
        g = new ArrayList();
        h = new Object();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:220|221|(7:224|225|226|227|(2:229|230)(1:232)|231|222)|242|243|(5:246|(1:248)(1:255)|(3:250|251|252)(1:254)|253|244)|256|257|258|259) */
    /* JADX WARN: Can't wrap try/catch for region: R(13:97|98|100|101|102|103|104|84|85|(1:87)|88|(3:90|91|92)|(1:96)) */
    /* JADX WARN: Can't wrap try/catch for region: R(17:22|(2:24|(2:29|30))(1:268)|32|(2:34|(2:36|(8:38|39|(5:41|(1:43)(8:179|180|(6:191|192|(1:194)(1:198)|195|196|197)(1:182)|183|184|(1:186)|187|(1:189)(1:190))|(1:45)(2:62|(8:64|65|66|67|(1:69)|70|(1:72)(10:74|75|(4:77|78|79|(14:97|98|99|100|101|102|103|104|84|85|(1:87)|88|(3:90|91|92)|(1:96))(2:81|82))(1:131)|83|84|85|(0)|88|(0)|(0))|73)(9:138|139|140|(8:150|151|152|153|154|155|156|157)(1:142)|143|144|(1:146)|147|(1:149)))|46|(1:61)(2:48|(1:50)(1:60)))(1:211)|51|52|(1:54)|55|(2:57|58)(4:59|11|12|(2:274|275)(0))))(1:266))(1:267)|212|213|(1:215)(10:220|221|(7:224|225|226|227|(2:229|230)(1:232)|231|222)|242|243|(5:246|(1:248)(1:255)|(3:250|251|252)(1:254)|253|244)|256|257|258|259)|216|(1:218)|219|39|(0)(0)|51|52|(0)|55|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0556, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0589, code lost:
    
        r0 = new defpackage.RK1(r0);
        r29 = r29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:239:0x042c, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:241:0x0435, code lost:
    
        r0 = new defpackage.RK1(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:264:0x0432, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:265:0x0433, code lost:
    
        r22 = r3;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0639  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0440  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x070c  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x045d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0622  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0688  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x06cb  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x06ce  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0630  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0595  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x059e  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x05a4  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0037  */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.Object, SG1] */
    /* JADX WARN: Type inference failed for: r10v21, types: [QG1] */
    /* JADX WARN: Type inference failed for: r10v27, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r13v0, types: [xd0] */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r15v0, types: [java.lang.Object, SG1] */
    /* JADX WARN: Type inference failed for: r22v11, types: [QG1] */
    /* JADX WARN: Type inference failed for: r23v0 */
    /* JADX WARN: Type inference failed for: r23v1 */
    /* JADX WARN: Type inference failed for: r23v2, types: [android.content.ContentResolver] */
    /* JADX WARN: Type inference failed for: r23v3 */
    /* JADX WARN: Type inference failed for: r23v4 */
    /* JADX WARN: Type inference failed for: r23v5 */
    /* JADX WARN: Type inference failed for: r23v6 */
    /* JADX WARN: Type inference failed for: r23v7 */
    /* JADX WARN: Type inference failed for: r23v8 */
    /* JADX WARN: Type inference failed for: r24v0 */
    /* JADX WARN: Type inference failed for: r24v2 */
    /* JADX WARN: Type inference failed for: r24v3, types: [android.net.Uri] */
    /* JADX WARN: Type inference failed for: r24v4 */
    /* JADX WARN: Type inference failed for: r24v5 */
    /* JADX WARN: Type inference failed for: r24v6 */
    /* JADX WARN: Type inference failed for: r24v7 */
    /* JADX WARN: Type inference failed for: r24v8 */
    /* JADX WARN: Type inference failed for: r25v0, types: [java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r25v1 */
    /* JADX WARN: Type inference failed for: r25v2 */
    /* JADX WARN: Type inference failed for: r25v3 */
    /* JADX WARN: Type inference failed for: r25v4 */
    /* JADX WARN: Type inference failed for: r25v5 */
    /* JADX WARN: Type inference failed for: r25v7 */
    /* JADX WARN: Type inference failed for: r25v8 */
    /* JADX WARN: Type inference failed for: r29v12 */
    /* JADX WARN: Type inference failed for: r29v14, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r29v34 */
    /* JADX WARN: Type inference failed for: r29v35 */
    /* JADX WARN: Type inference failed for: r29v8 */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, SG1] */
    /* JADX WARN: Type inference failed for: r7v13, types: [QG1] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Object, SG1] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x06ce -> B:11:0x06d9). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(Context context, C6121nd0 c6121nd0, CS cs) {
        DS ds;
        int i;
        String str;
        C8620xd0 c8620xd0;
        ?? r24;
        ?? r23;
        C3629dg0 c3629dg0;
        int i2;
        String str2;
        int i3;
        boolean z;
        String str3;
        String str4;
        String str5;
        Context context2;
        SG1 sg1;
        SG1 sg12;
        Object obj;
        ArrayList arrayList;
        D70 d70;
        C9120zd0 c9120zd0;
        HashMap hashMap;
        C8620xd0 c8620xd02;
        SG1 sg13;
        SG1 sg14;
        EnumC7579tT enumC7579tT;
        String str6;
        C6121nd0 c6121nd02;
        Iterator it;
        int i4;
        Cursor query;
        Throwable th;
        long j;
        int i5;
        Uri withAppendedId;
        int i6;
        String str7;
        ?? r29;
        Object obj2;
        String str8;
        F82 f82;
        Object obj3;
        String str9;
        String str10;
        ArrayList arrayList2;
        Object rk1;
        List list;
        D70 d702;
        HashMap hashMap2;
        String str11;
        Object obj4;
        String str12;
        String str13;
        C8620xd0 c8620xd03;
        Object rk12;
        HashMap hashMap3;
        boolean z2;
        Object valueOf;
        HashMap hashMap4;
        int i7;
        Object rk13;
        FileOutputStream fileOutputStream;
        boolean z3;
        Object rk14;
        Object rk15;
        HashMap hashMap5;
        boolean booleanValue;
        HashMap hashMap6;
        HashMap hashMap7;
        boolean z4;
        HashMap hashMap8;
        Context context3 = context;
        C6121nd0 c6121nd03 = c6121nd0;
        C9120zd0 c9120zd02 = a;
        Object obj5 = H30.N;
        if (cs instanceof C8620xd0) {
            C8620xd0 c8620xd04 = (C8620xd0) cs;
            int i8 = c8620xd04.f0;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                c8620xd04.f0 = i8 - Integer.MIN_VALUE;
                ds = c8620xd04;
                ?? r13 = ds;
                Object obj6 = r13.e0;
                EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
                i = r13.f0;
                String str14 = "mime_type";
                String str15 = "yunet640-sfacew8-v1";
                if (i != 0) {
                    LX2.c(obj6);
                    ?? obj7 = new Object();
                    ?? obj8 = new Object();
                    ?? obj9 = new Object();
                    ?? obj10 = new Object();
                    int i9 = Build.VERSION.SDK_INT;
                    if (i9 < 34 ? i9 < 33 ? RQ2.b(context3, "android.permission.READ_EXTERNAL_STORAGE") != 0 : RQ2.b(context3, "android.permission.READ_MEDIA_IMAGES") != 0 : !(RQ2.b(context3, "android.permission.READ_MEDIA_IMAGES") == 0 || RQ2.b(context3, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED") == 0)) {
                        return c(c6121nd0, obj7, obj8, obj9, obj10, 1);
                    }
                    C5751m90 c5751m90 = C5751m90.a;
                    C5751m90.e(context);
                    ArrayList c2 = C5751m90.c();
                    if (!c2.isEmpty()) {
                        Iterator it2 = c2.iterator();
                        while (it2.hasNext()) {
                            if (TX2.b(((N80) it2.next()).a, c6121nd03.b)) {
                                D70 b2 = D70.m.b(context3);
                                if (b2 == null) {
                                    Y80.c(context);
                                    return c(c6121nd0, obj7, obj8, obj9, obj10, 2);
                                }
                                Uri uri = AbstractC3867ed0.a;
                                long j2 = c6121nd03.a.a;
                                ArrayList arrayList3 = new ArrayList();
                                ?? r25 = {"_id", "date_modified", "_display_name", "mime_type"};
                                try {
                                    r23 = context.getContentResolver();
                                    r24 = AbstractC3867ed0.a;
                                    query = r23.query(r24, r25, "bucket_id = ?", new String[]{String.valueOf(j2)}, "date_added DESC");
                                } catch (Throwable unused) {
                                }
                                if (query != null) {
                                    try {
                                        int columnIndexOrThrow = query.getColumnIndexOrThrow("_id");
                                        int columnIndexOrThrow2 = query.getColumnIndexOrThrow("date_modified");
                                        r23 = "_id";
                                        try {
                                            int columnIndexOrThrow3 = query.getColumnIndexOrThrow("_display_name");
                                            r24 = "_display_name";
                                            try {
                                                int columnIndexOrThrow4 = query.getColumnIndexOrThrow("mime_type");
                                                while (query.moveToNext()) {
                                                    r25 = obj5;
                                                    c8620xd0 = r13;
                                                    try {
                                                        j = query.getLong(columnIndexOrThrow);
                                                        i5 = columnIndexOrThrow;
                                                        str = str14;
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        str = str14;
                                                    }
                                                    try {
                                                        withAppendedId = ContentUris.withAppendedId(AbstractC3867ed0.a, j);
                                                        long j3 = query.getLong(columnIndexOrThrow2);
                                                        String string = query.getString(columnIndexOrThrow3);
                                                        if (string == null) {
                                                            StringBuilder sb = new StringBuilder();
                                                            sb.append(j);
                                                            i6 = columnIndexOrThrow2;
                                                            sb.append(".jpg");
                                                            str7 = sb.toString();
                                                        } else {
                                                            i6 = columnIndexOrThrow2;
                                                            str7 = string;
                                                        }
                                                        String string2 = query.getString(columnIndexOrThrow4);
                                                        if (string2 == null) {
                                                            string2 = "image/jpeg";
                                                        }
                                                        arrayList3.add(new C3617dd0(j, withAppendedId, j3, str7, string2));
                                                        obj5 = r25;
                                                        r13 = c8620xd0;
                                                        columnIndexOrThrow = i5;
                                                        str14 = str;
                                                        columnIndexOrThrow2 = i6;
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                        th = th;
                                                        try {
                                                            throw th;
                                                        } catch (Throwable th4) {
                                                            PZ2.s(query, th);
                                                            throw th4;
                                                        }
                                                    }
                                                }
                                                str = str14;
                                                r25 = obj5;
                                                c8620xd0 = r13;
                                                PZ2.s(query, null);
                                                obj8.N = arrayList3.size();
                                                if (!arrayList3.isEmpty()) {
                                                    return c(c6121nd0, obj7, obj8, obj9, obj10, 6);
                                                }
                                                Uri uri2 = AbstractC3867ed0.a;
                                                obj10.N = AbstractC3867ed0.b(context3, c6121nd03.d).size();
                                                String g2 = HR2.g(c2);
                                                String str16 = AbstractC4084fU2.g(new File(context.getApplicationContext().getFilesDir(), "faces/folder_index.json"), C5501l90.i0).a;
                                                I30 i30 = I30.N;
                                                if (str16 == null || (c3629dg0 = HR2.d(str16)) == null) {
                                                    c3629dg0 = new C3629dg0("", i30);
                                                }
                                                if (!TX2.b(c3629dg0.a, "yunet640-sfacew8-v1")) {
                                                    c3629dg0 = new C3629dg0("yunet640-sfacew8-v1", i30);
                                                }
                                                HashMap hashMap9 = new HashMap(c3629dg0.b);
                                                Object obj11 = new Object();
                                                File file = W5.a;
                                                int i10 = obj8.N;
                                                if (arrayList3.isEmpty()) {
                                                    str2 = "yunet640-sfacew8-v1";
                                                    i2 = 0;
                                                } else {
                                                    Iterator it3 = arrayList3.iterator();
                                                    i2 = 0;
                                                    while (it3.hasNext()) {
                                                        C3617dd0 c3617dd0 = (C3617dd0) it3.next();
                                                        Iterator it4 = it3;
                                                        String str17 = str15;
                                                        C3879eg0 c3879eg0 = (C3879eg0) hashMap9.get(new Long(c3617dd0.a));
                                                        long j4 = c3617dd0.c;
                                                        if (c3879eg0 != null && c3879eg0.a == j4 && TX2.b(c3879eg0.b, g2)) {
                                                            z = false;
                                                            i3 = 1;
                                                        } else {
                                                            i3 = 1;
                                                            z = true;
                                                        }
                                                        if ((!z) && (i2 = i2 + i3) < 0) {
                                                            TK.r();
                                                            throw null;
                                                        }
                                                        it3 = it4;
                                                        str15 = str17;
                                                    }
                                                    str2 = str15;
                                                }
                                                W5.c("FACE folder scan start photos=" + i10 + " fresh=" + i2);
                                                M92 m92 = b;
                                                str3 = str2;
                                                str4 = r24;
                                                str5 = str;
                                                C8120vd0 c8120vd0 = new C8120vd0(c6121nd0, 0, obj8.N, obj9.N, obj10.N);
                                                m92.getClass();
                                                m92.j(null, c8120vd0);
                                                Iterator it5 = arrayList3.iterator();
                                                context2 = context;
                                                sg1 = obj10;
                                                sg12 = obj9;
                                                obj = obj11;
                                                arrayList = c2;
                                                d70 = b2;
                                                c9120zd0 = c9120zd02;
                                                hashMap = hashMap9;
                                                c8620xd02 = c8620xd0;
                                                sg13 = obj7;
                                                sg14 = obj8;
                                                enumC7579tT = enumC7579tT2;
                                                str6 = g2;
                                                c6121nd02 = c6121nd0;
                                                it = it5;
                                                i4 = 0;
                                                str8 = r23;
                                                obj2 = r25;
                                                r29 = withAppendedId;
                                                if (it.hasNext()) {
                                                }
                                            } catch (Throwable th5) {
                                                th = th5;
                                                str = str14;
                                                r25 = obj5;
                                                c8620xd0 = r13;
                                                th = th;
                                                throw th;
                                            }
                                        } catch (Throwable th6) {
                                            th = th6;
                                            r24 = "_display_name";
                                            str = str14;
                                            r25 = obj5;
                                            c8620xd0 = r13;
                                            th = th;
                                            throw th;
                                        }
                                    } catch (Throwable th7) {
                                        th = th7;
                                        r23 = "_id";
                                    }
                                }
                                r23 = "_id";
                                r24 = "_display_name";
                                str = "mime_type";
                                r25 = obj5;
                                c8620xd0 = r13;
                                obj8.N = arrayList3.size();
                                if (!arrayList3.isEmpty()) {
                                }
                            } else {
                                context3 = context;
                                c6121nd03 = c6121nd0;
                            }
                        }
                    }
                    return c(c6121nd0, obj7, obj8, obj9, obj10, 3);
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i11 = r13.d0;
                Iterator it6 = r13.c0;
                QG1 qg1 = r13.b0;
                HashMap hashMap10 = r13.a0;
                String str18 = r13.Z;
                D70 d703 = r13.Y;
                ?? r10 = r13.X;
                SG1 sg15 = r13.W;
                SG1 sg16 = r13.V;
                SG1 sg17 = r13.U;
                SG1 sg18 = r13.T;
                C6121nd0 c6121nd04 = r13.S;
                Context context4 = r13.R;
                C9120zd0 c9120zd03 = r13.Q;
                LX2.c(obj6);
                i4 = i11;
                String str19 = "_id";
                str4 = "_display_name";
                String str20 = "mime_type";
                D70 d704 = d703;
                Object obj12 = obj5;
                c8620xd02 = r13;
                sg1 = sg15;
                sg14 = sg17;
                sg13 = sg18;
                c6121nd02 = c6121nd04;
                sg12 = sg16;
                String str21 = str18;
                obj = qg1;
                arrayList = r10;
                it = it6;
                c9120zd0 = c9120zd03;
                context2 = context4;
                str3 = "yunet640-sfacew8-v1";
                EnumC7579tT enumC7579tT3 = enumC7579tT2;
                HashMap hashMap11 = hashMap10;
                enumC7579tT = enumC7579tT3;
                d70 = d704;
                hashMap = hashMap11;
                str6 = str21;
                str5 = str20;
                str8 = str19;
                obj2 = obj12;
                r29 = hashMap2;
                if (it.hasNext()) {
                    Object next = it.next();
                    Iterator it7 = it;
                    int i12 = i4 + 1;
                    if (i4 < 0) {
                        TK.s();
                        throw null;
                    }
                    C9120zd0 c9120zd04 = c9120zd0;
                    C3617dd0 c3617dd02 = (C3617dd0) next;
                    if (!AbstractC5815mP0.d(d) || ((f82 = e) != null && !f82.c())) {
                        SG1 sg19 = sg1;
                        SG1 sg110 = sg12;
                        d(context2, new C3629dg0(str3, hashMap));
                        return new C7620td0(c6121nd02, 5, sg13.N, sg14.N, sg110.N, sg19.N);
                    }
                    if (i4 % 20 == 0) {
                        C1617Po e2 = AbstractC3587dV2.e(context2);
                        obj3 = obj;
                        int i13 = e2.a;
                        str9 = str5;
                        if (1 <= i13 && i13 < 20 && !e2.a()) {
                            d(context2, new C3629dg0(str3, hashMap));
                            return c(c6121nd02, sg13, sg14, sg12, sg1, 4);
                        }
                    } else {
                        obj3 = obj;
                        str9 = str5;
                    }
                    C3879eg0 c3879eg02 = (C3879eg0) hashMap.get(new Long(c3617dd02.a));
                    long j5 = c3617dd02.c;
                    if (c3879eg02 != null) {
                        String str22 = str6;
                        if (c3879eg02.a == j5) {
                            str10 = str22;
                            if (TX2.b(c3879eg02.b, str10)) {
                                list = c3879eg02.c;
                                arrayList2 = arrayList;
                                if (list.contains(c6121nd02.b)) {
                                    sg12.N++;
                                    Uri uri3 = AbstractC3867ed0.a;
                                    String str23 = c6121nd02.d;
                                    int i14 = Build.VERSION.SDK_INT;
                                    String str24 = c3617dd02.d;
                                    if (i14 < 29) {
                                        z2 = new File(AbstractC3867ed0.a(str23), str24).exists();
                                        hashMap4 = r29;
                                    } else {
                                        try {
                                        } catch (Throwable th8) {
                                            rk12 = new RK1(th8);
                                            hashMap3 = r29;
                                        }
                                        r29 = "relative_path = ? AND _display_name = ?";
                                        Cursor query2 = context2.getContentResolver().query(AbstractC3867ed0.a, new String[]{str8}, "relative_path = ? AND _display_name = ?", new String[]{str23, str24}, null);
                                        if (query2 != null) {
                                            try {
                                                valueOf = Boolean.valueOf(query2.getCount() > 0);
                                                PZ2.s(query2, null);
                                            } finally {
                                            }
                                        } else {
                                            valueOf = null;
                                        }
                                        rk12 = valueOf;
                                        hashMap3 = "relative_path = ? AND _display_name = ?";
                                        if (rk12 instanceof RK1) {
                                            rk12 = null;
                                        }
                                        Boolean bool = (Boolean) rk12;
                                        if (bool != null) {
                                            z2 = bool.booleanValue();
                                            hashMap4 = hashMap3;
                                        } else {
                                            z2 = false;
                                            hashMap4 = hashMap3;
                                        }
                                    }
                                    if (z2) {
                                        d702 = d70;
                                        hashMap8 = hashMap;
                                        str11 = str10;
                                        str12 = str9;
                                        str13 = str4;
                                        i7 = 2;
                                    } else {
                                        int i15 = Build.VERSION.SDK_INT;
                                        Uri uri4 = c3617dd02.b;
                                        String str25 = c3617dd02.e;
                                        i7 = 3;
                                        if (i15 >= 29) {
                                            ContentResolver contentResolver = context2.getContentResolver();
                                            ContentValues contentValues = new ContentValues();
                                            str11 = str10;
                                            str13 = str4;
                                            contentValues.put(str13, str24);
                                            String str26 = str9;
                                            contentValues.put(str26, str25);
                                            contentValues.put("relative_path", str23);
                                            contentValues.put("is_pending", (Integer) 1);
                                            try {
                                            } catch (Throwable th9) {
                                                rk14 = new RK1(th9);
                                            }
                                            rk14 = contentResolver.insert(AbstractC3867ed0.a, contentValues);
                                            if (rk14 instanceof RK1) {
                                                rk14 = null;
                                            }
                                            Uri uri5 = (Uri) rk14;
                                            if (uri5 == null) {
                                                d702 = d70;
                                                hashMap5 = hashMap;
                                            } else {
                                                try {
                                                } catch (Throwable th10) {
                                                    th = th10;
                                                    d702 = d70;
                                                    hashMap4 = hashMap;
                                                }
                                                InputStream openInputStream = contentResolver.openInputStream(uri4);
                                                if (openInputStream != null) {
                                                    d702 = d70;
                                                    try {
                                                        OutputStream openOutputStream = contentResolver.openOutputStream(uri5);
                                                        if (openOutputStream != null) {
                                                            try {
                                                                try {
                                                                    TX2.d(openInputStream, openOutputStream);
                                                                    PZ2.s(openOutputStream, null);
                                                                    PZ2.s(openInputStream, null);
                                                                    ContentValues contentValues2 = new ContentValues();
                                                                    contentValues2.put("is_pending", (Integer) 0);
                                                                    contentResolver.update(uri5, contentValues2, null, null);
                                                                    z4 = true;
                                                                    hashMap7 = hashMap4;
                                                                    rk15 = Boolean.valueOf(z4);
                                                                    hashMap5 = hashMap7;
                                                                    Object obj13 = Boolean.FALSE;
                                                                    if (rk15 instanceof RK1) {
                                                                        rk15 = obj13;
                                                                    }
                                                                    booleanValue = ((Boolean) rk15).booleanValue();
                                                                    if (!booleanValue) {
                                                                        contentResolver.delete(uri5, null, null);
                                                                    }
                                                                    if (booleanValue) {
                                                                        i7 = 1;
                                                                    }
                                                                } catch (Throwable th11) {
                                                                    th = th11;
                                                                    Throwable th12 = th;
                                                                    try {
                                                                        throw th12;
                                                                    } catch (Throwable th13) {
                                                                        PZ2.s(openInputStream, th12);
                                                                        throw th13;
                                                                    }
                                                                }
                                                                hashMap4 = hashMap;
                                                            } catch (Throwable th14) {
                                                                hashMap4 = hashMap;
                                                                try {
                                                                    throw th14;
                                                                } catch (Throwable th15) {
                                                                    PZ2.s(openOutputStream, th14);
                                                                    throw th15;
                                                                }
                                                            }
                                                        } else {
                                                            hashMap6 = hashMap;
                                                            PZ2.s(openInputStream, null);
                                                        }
                                                    } catch (Throwable th16) {
                                                        th = th16;
                                                        hashMap4 = hashMap;
                                                    }
                                                } else {
                                                    d702 = d70;
                                                    hashMap6 = hashMap;
                                                }
                                                z4 = false;
                                                hashMap7 = hashMap6;
                                                rk15 = Boolean.valueOf(z4);
                                                hashMap5 = hashMap7;
                                                Object obj132 = Boolean.FALSE;
                                                if (rk15 instanceof RK1) {
                                                }
                                                booleanValue = ((Boolean) rk15).booleanValue();
                                                if (!booleanValue) {
                                                }
                                                if (booleanValue) {
                                                }
                                            }
                                            str12 = str26;
                                            hashMap8 = hashMap5;
                                        } else {
                                            d702 = d70;
                                            HashMap hashMap12 = hashMap;
                                            str11 = str10;
                                            str12 = str9;
                                            str13 = str4;
                                            File a2 = AbstractC3867ed0.a(str23);
                                            try {
                                            } catch (Throwable th17) {
                                                rk13 = new RK1(th17);
                                            }
                                            a2.mkdirs();
                                            File file2 = new File(a2, str24);
                                            InputStream openInputStream2 = context2.getContentResolver().openInputStream(uri4);
                                            if (openInputStream2 != null) {
                                                try {
                                                    try {
                                                        TX2.d(openInputStream2, fileOutputStream);
                                                        PZ2.s(fileOutputStream, null);
                                                        PZ2.s(openInputStream2, null);
                                                        MediaScannerConnection.scanFile(context2, new String[]{file2.getAbsolutePath()}, new String[]{str25}, null);
                                                        z3 = true;
                                                    } finally {
                                                    }
                                                } finally {
                                                }
                                                fileOutputStream = new FileOutputStream(file2);
                                            } else {
                                                z3 = false;
                                            }
                                            rk13 = Boolean.valueOf(z3);
                                            Object obj14 = Boolean.FALSE;
                                            if (rk13 instanceof RK1) {
                                                rk13 = obj14;
                                            }
                                            hashMap8 = hashMap12;
                                            if (((Boolean) rk13).booleanValue()) {
                                                i7 = 1;
                                                hashMap8 = hashMap12;
                                            }
                                        }
                                    }
                                    int C = AbstractC8195vw.C(i7);
                                    if (C == 0) {
                                        obj4 = obj3;
                                        sg1.N++;
                                        hashMap2 = hashMap8;
                                    } else if (C != 2) {
                                        obj4 = obj3;
                                        hashMap2 = hashMap8;
                                    } else {
                                        ?? r102 = obj3;
                                        r102.N = true;
                                        obj4 = r102;
                                        hashMap2 = hashMap8;
                                    }
                                } else {
                                    d702 = d70;
                                    hashMap2 = hashMap;
                                    str11 = str10;
                                    obj4 = obj3;
                                    str12 = str9;
                                    str13 = str4;
                                }
                                sg13.N = i12;
                                M92 m922 = b;
                                str4 = str13;
                                str20 = str12;
                                ArrayList arrayList4 = arrayList2;
                                ?? r22 = obj4;
                                hashMap11 = hashMap2;
                                SG1 sg111 = sg1;
                                SG1 sg112 = sg12;
                                C8120vd0 c8120vd02 = new C8120vd0(c6121nd02, i12, sg14.N, sg12.N, sg1.N);
                                m922.getClass();
                                m922.j(null, c8120vd02);
                                if (sg13.N % 25 == 0) {
                                    d(context2, new C3629dg0(str3, hashMap11));
                                }
                                c8620xd03 = c8620xd02;
                                c8620xd03.Q = c9120zd04;
                                c8620xd03.R = context2;
                                c8620xd03.S = c6121nd02;
                                c8620xd03.T = sg13;
                                c8620xd03.U = sg14;
                                c8620xd03.V = sg112;
                                c8620xd03.W = sg111;
                                c8620xd03.X = arrayList4;
                                d704 = d702;
                                c8620xd03.Y = d704;
                                String str27 = str11;
                                c8620xd03.Z = str27;
                                c8620xd03.a0 = hashMap11;
                                c8620xd03.b0 = r22;
                                it = it7;
                                c8620xd03.c0 = it;
                                c8620xd03.d0 = i12;
                                c8620xd03.f0 = 1;
                                enumC7579tT3 = enumC7579tT;
                                if (HU2.d(c8620xd03) != enumC7579tT3) {
                                    return enumC7579tT3;
                                }
                                c8620xd02 = c8620xd03;
                                c9120zd0 = c9120zd04;
                                i4 = i12;
                                obj = r22;
                                sg12 = sg112;
                                str21 = str27;
                                sg1 = sg111;
                                arrayList = arrayList4;
                                str19 = str8;
                                obj12 = obj2;
                                enumC7579tT = enumC7579tT3;
                                d70 = d704;
                                hashMap = hashMap11;
                                str6 = str21;
                                str5 = str20;
                                str8 = str19;
                                obj2 = obj12;
                                r29 = hashMap2;
                                if (it.hasNext()) {
                                    C3629dg0 c3629dg02 = new C3629dg0(str3, hashMap);
                                    c9120zd0.getClass();
                                    d(context2, c3629dg02);
                                    int i16 = sg14.N;
                                    int i17 = sg12.N;
                                    int i18 = sg1.N;
                                    boolean z5 = obj.N;
                                    C7370sd0 c7370sd0 = new C7370sd0(c6121nd02, i16, i17, i18, z5);
                                    File file3 = W5.a;
                                    StringBuilder p = AbstractC5894mj.p(i16, i17, "FACE folder scan done scanned=", " found=", " inAlbum=");
                                    p.append(i18);
                                    p.append(" copyFailed=");
                                    p.append(z5);
                                    W5.c(p.toString());
                                    M92 m923 = b;
                                    m923.getClass();
                                    m923.j(null, c7370sd0);
                                    return c7370sd0;
                                }
                            }
                        } else {
                            str10 = str22;
                        }
                    } else {
                        str10 = str6;
                    }
                    Bitmap o = C8356wZ2.o(context2, c3617dd02.b, 1024);
                    if (o == null) {
                        arrayList2 = arrayList;
                        rk1 = obj2;
                    } else {
                        try {
                            ArrayList b3 = D70.b(d70, o, arrayList);
                            ArrayList arrayList5 = new ArrayList();
                            Iterator it8 = b3.iterator();
                            while (it8.hasNext()) {
                                Object next2 = it8.next();
                                Iterator it9 = it8;
                                arrayList2 = arrayList;
                                try {
                                    if (((C70) next2).b.a == M80.N) {
                                        arrayList5.add(next2);
                                    }
                                    it8 = it9;
                                    arrayList = arrayList2;
                                } catch (Throwable th18) {
                                    th = th18;
                                    o.recycle();
                                    throw th;
                                }
                            }
                            arrayList2 = arrayList;
                            ArrayList arrayList6 = new ArrayList();
                            Iterator it10 = arrayList5.iterator();
                            while (it10.hasNext()) {
                                N80 n80 = ((C70) it10.next()).b.b;
                                String str28 = n80 != null ? n80.a : null;
                                if (str28 != null) {
                                    arrayList6.add(str28);
                                }
                            }
                            rk1 = SK.E(arrayList6);
                            o.recycle();
                        } catch (Throwable th19) {
                            th = th19;
                            arrayList2 = arrayList;
                        }
                    }
                    if (rk1 instanceof RK1) {
                        rk1 = obj2;
                    }
                    list = (List) rk1;
                    hashMap.put(new Long(c3617dd02.a), new C3879eg0(c3617dd02.c, str10, list));
                    if (list.contains(c6121nd02.b)) {
                    }
                    sg13.N = i12;
                    M92 m9222 = b;
                    str4 = str13;
                    str20 = str12;
                    ArrayList arrayList42 = arrayList2;
                    ?? r222 = obj4;
                    hashMap11 = hashMap2;
                    SG1 sg1112 = sg1;
                    SG1 sg1122 = sg12;
                    C8120vd0 c8120vd022 = new C8120vd0(c6121nd02, i12, sg14.N, sg12.N, sg1.N);
                    m9222.getClass();
                    m9222.j(null, c8120vd022);
                    if (sg13.N % 25 == 0) {
                    }
                    c8620xd03 = c8620xd02;
                    c8620xd03.Q = c9120zd04;
                    c8620xd03.R = context2;
                    c8620xd03.S = c6121nd02;
                    c8620xd03.T = sg13;
                    c8620xd03.U = sg14;
                    c8620xd03.V = sg1122;
                    c8620xd03.W = sg1112;
                    c8620xd03.X = arrayList42;
                    d704 = d702;
                    c8620xd03.Y = d704;
                    String str272 = str11;
                    c8620xd03.Z = str272;
                    c8620xd03.a0 = hashMap11;
                    c8620xd03.b0 = r222;
                    it = it7;
                    c8620xd03.c0 = it;
                    c8620xd03.d0 = i12;
                    c8620xd03.f0 = 1;
                    enumC7579tT3 = enumC7579tT;
                    if (HU2.d(c8620xd03) != enumC7579tT3) {
                    }
                }
            }
        }
        ds = new DS(cs);
        ?? r132 = ds;
        Object obj62 = r132.e0;
        EnumC7579tT enumC7579tT22 = EnumC7579tT.N;
        i = r132.f0;
        String str142 = "mime_type";
        String str152 = "yunet640-sfacew8-v1";
        if (i != 0) {
        }
    }

    public static void b(InterfaceC8370wd0 interfaceC8370wd0) {
        List q0;
        synchronized (h) {
            ArrayList arrayList = g;
            q0 = SK.q0(arrayList);
            arrayList.clear();
        }
        Iterator it = q0.iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC0543Ff0) it.next()).l(interfaceC8370wd0);
            } catch (Throwable unused) {
            }
        }
    }

    public static final C7620td0 c(C6121nd0 c6121nd0, SG1 sg1, SG1 sg12, SG1 sg13, SG1 sg14, int i) {
        C7620td0 c7620td0 = new C7620td0(c6121nd0, i, sg1.N, sg12.N, sg13.N, sg14.N);
        M92 m92 = b;
        m92.getClass();
        m92.j(null, c7620td0);
        return c7620td0;
    }

    public static void d(Context context, C3629dg0 c3629dg0) {
        File file = new File(context.getApplicationContext().getFilesDir(), "faces/folder_index.json");
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        AbstractC4084fU2.j(file, HR2.f(c3629dg0));
    }

    public static InterfaceC7120rd0 e(Context context, C6121nd0 c6121nd0, InterfaceC0543Ff0 interfaceC0543Ff0) {
        Context applicationContext = context.getApplicationContext();
        synchronized (h) {
            F82 f82 = e;
            if (f82 == null || !f82.c()) {
                g.add(interfaceC0543Ff0);
                f = c6121nd0;
                M92 m92 = b;
                C8120vd0 c8120vd0 = new C8120vd0(c6121nd0, 0, 0, 0, 0);
                m92.getClass();
                m92.j(null, c8120vd0);
                e = KX2.d(d, null, 0, new C8870yd0(applicationContext, c6121nd0, null), 3);
                return C6871qd0.a;
            }
            C6121nd0 c6121nd02 = f;
            if (c6121nd02 != null && c6121nd02.a.a == c6121nd0.a.a && TX2.b(c6121nd02.b, c6121nd0.b)) {
                g.add(interfaceC0543Ff0);
                return C6621pd0.a;
            }
            Object value = b.getValue();
            C8120vd0 c8120vd02 = value instanceof C8120vd0 ? (C8120vd0) value : null;
            if (c8120vd02 == null) {
                c8120vd02 = new C8120vd0(c6121nd02 == null ? c6121nd0 : c6121nd02, 0, 0, 0, 0);
            }
            return new C6371od0(c8120vd02);
        }
    }
}
