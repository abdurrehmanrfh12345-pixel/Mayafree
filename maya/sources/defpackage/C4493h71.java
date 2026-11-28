package defpackage;

import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: h71, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4493h71 {
    public static final List b = TK.m("application/pdf", "application/msword", "application/vnd.openxmlformats-officedocument.wordprocessingml.document", "application/vnd.ms-excel", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet", "application/vnd.ms-powerpoint", "application/vnd.openxmlformats-officedocument.presentationml.presentation", "text/plain");
    public static final List c = TK.m("application/zip", "application/x-zip-compressed", "application/x-zip", "multipart/x-zip");
    public final Context a;

    public C4493h71(Context context) {
        this.a = context;
    }

    public static C1727Qp1 g(ArrayList arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        String R = SK.R(arrayList, " OR ", null, null, new C3334cV0(), 30);
        ArrayList arrayList2 = new ArrayList(UK.t(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add("%" + AbstractC2396Xa2.s((String) it.next(), "%", "", false) + "%");
        }
        return new C1727Qp1(AbstractC1815Rl1.g("(", R, ")"), (String[]) arrayList2.toArray(new String[0]));
    }

    public final ArrayList a(EnumC3991f71 enumC3991f71, ArrayList arrayList, int i) {
        int ordinal = enumC3991f71.ordinal();
        EnumC3991f71 enumC3991f712 = EnumC3991f71.N;
        if (ordinal == 0) {
            return k(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, enumC3991f712, arrayList, i);
        }
        EnumC3991f71 enumC3991f713 = EnumC3991f71.O;
        if (ordinal == 1) {
            return k(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, enumC3991f713, arrayList, i);
        }
        EnumC3991f71 enumC3991f714 = EnumC3991f71.P;
        if (ordinal == 2) {
            return k(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, enumC3991f714, arrayList, i);
        }
        EnumC3991f71 enumC3991f715 = EnumC3991f71.Q;
        List list = b;
        if (ordinal == 3) {
            return i(list, enumC3991f715, arrayList, i);
        }
        List list2 = c;
        if (ordinal == 4) {
            return i(list2, EnumC3991f71.R, arrayList, i);
        }
        if (ordinal != 5) {
            throw new RuntimeException();
        }
        return SK.d0(i(SK.d0(list2, list), enumC3991f715, arrayList, i), SK.d0(k(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, enumC3991f714, arrayList, i), SK.d0(k(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, enumC3991f713, arrayList, i), k(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, enumC3991f712, arrayList, i))));
    }

    public final List b(String str, EnumC3991f71 enumC3991f71, int i) {
        String obj = AbstractC1564Pa2.s0(str).toString();
        int l = BU2.l(i, 1, 50);
        if (obj.length() == 0) {
            return SK.l0(SK.k0(a(enumC3991f71, null, l), new C4528hG0(15)), l);
        }
        List<String> p = AbstractC8195vw.p("\\s+", 0, obj);
        ArrayList arrayList = new ArrayList(UK.t(p, 10));
        for (String str2 : p) {
            arrayList.add(AbstractC1564Pa2.n0(str2, '.', str2));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((String) next).length() >= 2) {
                arrayList2.add(next);
            }
        }
        List<C4242g71> a = arrayList2.isEmpty() ? H30.N : a(enumC3991f71, arrayList2, 200);
        if (a.isEmpty()) {
            a = a(enumC3991f71, null, 500);
        }
        ArrayList arrayList3 = new ArrayList(UK.t(a, 10));
        for (C4242g71 c4242g71 : a) {
            String str3 = c4242g71.a;
            arrayList3.add(new C1727Qp1(c4242g71, Float.valueOf(AbstractC8824yR2.l(new WW(obj, 8), AbstractC1564Pa2.n0(str3, '.', str3)))));
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            Object next2 = it2.next();
            if (((Number) ((C1727Qp1) next2).O).floatValue() >= 0.55f) {
                arrayList4.add(next2);
            }
        }
        List k0 = SK.k0(arrayList4, new C7107ra(new C4528hG0(14), 15));
        ArrayList arrayList5 = new ArrayList(UK.t(k0, 10));
        Iterator it3 = k0.iterator();
        while (it3.hasNext()) {
            arrayList5.add((C4242g71) ((C1727Qp1) it3.next()).N);
        }
        return SK.l0(arrayList5, l);
    }

    public final C4242g71 c(String str, EnumC3991f71 enumC3991f71) {
        return (C4242g71) SK.M(b(str, enumC3991f71, 1));
    }

    public final boolean d() {
        return RQ2.b(this.a, Build.VERSION.SDK_INT >= 33 ? "android.permission.READ_MEDIA_IMAGES" : "android.permission.READ_EXTERNAL_STORAGE") == 0;
    }

    public final C4242g71 e(String str) {
        Object rk1;
        Object rk12;
        String obj = AbstractC1564Pa2.s0(str).toString();
        if (obj.length() == 0) {
            return null;
        }
        if (AbstractC2396Xa2.u(obj, "content://", false)) {
            return f(Uri.parse(obj));
        }
        String e = V61.e(obj);
        if (e == null) {
            return null;
        }
        C4242g71 l = l(e);
        if (l != null) {
            return l;
        }
        try {
            rk1 = Boolean.valueOf(new File(e).isFile());
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Object obj2 = Boolean.FALSE;
        if (rk1 instanceof RK1) {
            rk1 = obj2;
        }
        if (!((Boolean) rk1).booleanValue()) {
            return null;
        }
        final AtomicReference atomicReference = new AtomicReference();
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        try {
            MediaScannerConnection.scanFile(this.a, new String[]{e}, null, new MediaScannerConnection.OnScanCompletedListener() { // from class: e71
                @Override // android.media.MediaScannerConnection.OnScanCompletedListener
                public final void onScanCompleted(String str2, Uri uri) {
                    atomicReference.set(uri);
                    countDownLatch.countDown();
                }
            });
            rk12 = C0589Fq2.a;
        } catch (Throwable th2) {
            rk12 = new RK1(th2);
        }
        if (SK1.a(rk12) != null) {
            return null;
        }
        countDownLatch.await(3000L, TimeUnit.MILLISECONDS);
        C4242g71 l2 = l(e);
        if (l2 != null) {
            return l2;
        }
        Uri uri = (Uri) atomicReference.get();
        if (uri != null) {
            return f(uri);
        }
        return null;
    }

    public final C4242g71 f(Uri uri) {
        C4242g71 c4242g71;
        String str;
        Context context = this.a;
        try {
            Cursor query = context.getContentResolver().query(uri, new String[]{"_display_name", "mime_type"}, null, null, null);
            if (query == null) {
                return null;
            }
            try {
                if (query.moveToFirst()) {
                    String string = query.getString(0);
                    if (string == null) {
                        string = "screenshot.png";
                    }
                    String str2 = string;
                    EnumC3991f71 enumC3991f71 = EnumC3991f71.N;
                    String string2 = query.getString(1);
                    if (string2 == null) {
                        String type = context.getContentResolver().getType(uri);
                        if (type == null) {
                            type = "image/*";
                        }
                        str = type;
                    } else {
                        str = string2;
                    }
                    c4242g71 = new C4242g71(str2, uri, enumC3991f71, str, System.currentTimeMillis() / 1000);
                } else {
                    c4242g71 = null;
                }
                PZ2.s(query, null);
                return c4242g71;
            } finally {
            }
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00bc, code lost:
    
        if (r14 == null) goto L38;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C4242g71 h(long j) {
        Uri uri;
        Throwable th;
        int columnIndex;
        String str;
        String string;
        Uri uri2 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        boolean z = Build.VERSION.SDK_INT >= 29;
        C5040jJ0 c5040jJ0 = new C5040jJ0();
        c5040jJ0.add("_id");
        c5040jJ0.add("_display_name");
        c5040jJ0.add("mime_type");
        c5040jJ0.add("date_added");
        c5040jJ0.add("bucket_display_name");
        if (z) {
            c5040jJ0.add("relative_path");
        }
        try {
            uri = uri2;
            try {
                Cursor query = this.a.getContentResolver().query(uri, (String[]) AbstractC4716i03.e(c5040jJ0).toArray(new String[0]), "date_added >= ?", new String[]{String.valueOf(j)}, "date_added DESC");
                try {
                    if (query != null) {
                        try {
                            int columnIndexOrThrow = query.getColumnIndexOrThrow("_id");
                            int columnIndexOrThrow2 = query.getColumnIndexOrThrow("_display_name");
                            int columnIndexOrThrow3 = query.getColumnIndexOrThrow("mime_type");
                            int columnIndexOrThrow4 = query.getColumnIndexOrThrow("date_added");
                            int columnIndex2 = query.getColumnIndex("bucket_display_name");
                            if (z) {
                                try {
                                    columnIndex = query.getColumnIndex("relative_path");
                                } catch (Throwable th2) {
                                    th = th2;
                                    uri = null;
                                    try {
                                        throw th;
                                    } catch (Throwable th3) {
                                        PZ2.s(query, th);
                                        throw th3;
                                    }
                                }
                            } else {
                                columnIndex = -1;
                            }
                            C4242g71 c4242g71 = null;
                            while (query.moveToNext()) {
                                String string2 = query.getString(columnIndexOrThrow2);
                                if (string2 != null) {
                                    Uri withAppendedId = ContentUris.withAppendedId(uri2, query.getLong(columnIndexOrThrow));
                                    EnumC3991f71 enumC3991f71 = EnumC3991f71.N;
                                    String string3 = query.getString(columnIndexOrThrow3);
                                    if (string3 == null) {
                                        string3 = "image/*";
                                    }
                                    C4242g71 c4242g712 = new C4242g71(string2, withAppendedId, enumC3991f71, string3, query.getLong(columnIndexOrThrow4));
                                    if (c4242g71 == null) {
                                        c4242g71 = c4242g712;
                                    }
                                    String str2 = "";
                                    if (columnIndex2 >= 0) {
                                        str = query.getString(columnIndex2);
                                    }
                                    str = "";
                                    if (columnIndex >= 0 && (string = query.getString(columnIndex)) != null) {
                                        str2 = string;
                                    }
                                    if (AbstractC1564Pa2.x(str, "screenshot", true) || AbstractC1564Pa2.x(str2, "screenshot", true) || AbstractC1564Pa2.x(string2, "screenshot", true) || AbstractC1564Pa2.x(string2, "screen_", true)) {
                                        PZ2.s(query, null);
                                        return c4242g712;
                                    }
                                }
                            }
                            PZ2.s(query, null);
                            return c4242g71;
                        } catch (Throwable th4) {
                            uri = null;
                            th = th4;
                        }
                    }
                } catch (Exception unused) {
                }
            } catch (Exception unused2) {
            }
            uri = null;
        } catch (Exception unused3) {
            uri = null;
        }
        return uri;
    }

    public final ArrayList i(List list, EnumC3991f71 enumC3991f71, ArrayList arrayList, int i) {
        String[] strArr;
        ArrayList arrayList2 = new ArrayList();
        Uri contentUri = MediaStore.Files.getContentUri("external");
        String[] strArr2 = {"_id", "_display_name", "mime_type", "date_modified"};
        String g = AbstractC1815Rl1.g("(", SK.R(list, " OR ", null, null, P31.p0, 30), ")");
        C1727Qp1 g2 = g(arrayList);
        if (g2 != null) {
            StringBuilder i2 = AbstractC1815Rl1.i(g, " AND ");
            i2.append(g2.N);
            g = i2.toString();
        }
        try {
            Cursor j = j(contentUri, strArr2, g, (String[]) SK.d0((g2 == null || (strArr = (String[]) g2.O) == null) ? H30.N : AbstractC6140ni.K(strArr), list).toArray(new String[0]), i);
            if (j != null) {
                try {
                    int columnIndexOrThrow = j.getColumnIndexOrThrow("_id");
                    int columnIndexOrThrow2 = j.getColumnIndexOrThrow("_display_name");
                    int columnIndexOrThrow3 = j.getColumnIndexOrThrow("mime_type");
                    int columnIndexOrThrow4 = j.getColumnIndexOrThrow("date_modified");
                    while (j.moveToNext()) {
                        long j2 = j.getLong(columnIndexOrThrow);
                        String string = j.getString(columnIndexOrThrow2);
                        if (string != null) {
                            String string2 = j.getString(columnIndexOrThrow3);
                            if (string2 == null) {
                                string2 = "*/*";
                            }
                            String str = string2;
                            Uri uri = contentUri;
                            arrayList2.add(new C4242g71(string, ContentUris.withAppendedId(contentUri, j2), c.contains(str) ? EnumC3991f71.R : enumC3991f71, str, j.getLong(columnIndexOrThrow4)));
                            contentUri = uri;
                        }
                    }
                    PZ2.s(j, null);
                } finally {
                }
            }
        } catch (Exception unused) {
        }
        return arrayList2;
    }

    public final Cursor j(Uri uri, String[] strArr, String str, String[] strArr2, int i) {
        int i2 = Build.VERSION.SDK_INT;
        Context context = this.a;
        if (i2 < 30) {
            return context.getContentResolver().query(uri, strArr, str, strArr2, AbstractC4244g8.j("date_modified DESC LIMIT ", i));
        }
        Bundle bundle = new Bundle();
        if (str != null) {
            bundle.putString("android:query-arg-sql-selection", str);
        }
        if (strArr2 != null) {
            bundle.putStringArray("android:query-arg-sql-selection-args", strArr2);
        }
        bundle.putStringArray("android:query-arg-sort-columns", new String[]{"date_modified"});
        bundle.putInt("android:query-arg-sort-direction", 1);
        bundle.putInt("android:query-arg-limit", i);
        return context.getContentResolver().query(uri, strArr, bundle, null);
    }

    public final ArrayList k(Uri uri, EnumC3991f71 enumC3991f71, ArrayList arrayList, int i) {
        String str;
        ArrayList arrayList2 = new ArrayList();
        String[] strArr = {"_id", "_display_name", "mime_type", "date_modified"};
        C1727Qp1 g = g(arrayList);
        if (g != null) {
            try {
                str = (String) g.N;
            } catch (Exception unused) {
            }
        } else {
            str = null;
        }
        Cursor j = j(uri, strArr, str, g != null ? (String[]) g.O : null, i);
        if (j != null) {
            try {
                int columnIndexOrThrow = j.getColumnIndexOrThrow("_id");
                int columnIndexOrThrow2 = j.getColumnIndexOrThrow("_display_name");
                int columnIndexOrThrow3 = j.getColumnIndexOrThrow("mime_type");
                int columnIndexOrThrow4 = j.getColumnIndexOrThrow("date_modified");
                while (j.moveToNext()) {
                    long j2 = j.getLong(columnIndexOrThrow);
                    String string = j.getString(columnIndexOrThrow2);
                    if (string != null) {
                        Uri withAppendedId = ContentUris.withAppendedId(uri, j2);
                        String string2 = j.getString(columnIndexOrThrow3);
                        if (string2 == null) {
                            string2 = "*/*";
                        }
                        arrayList2.add(new C4242g71(string, withAppendedId, enumC3991f71, string2, j.getLong(columnIndexOrThrow4)));
                    }
                }
                PZ2.s(j, null);
            } finally {
            }
        }
        return arrayList2;
    }

    public final C4242g71 l(String str) {
        C4242g71 c4242g71;
        try {
            Uri contentUri = MediaStore.Files.getContentUri("external");
            Cursor query = this.a.getContentResolver().query(contentUri, new String[]{"_id", "_display_name", "mime_type", "media_type", "date_modified"}, "_data=?", new String[]{str}, null);
            if (query == null) {
                return null;
            }
            try {
                if (query.moveToFirst()) {
                    long j = query.getLong(0);
                    String string = query.getString(1);
                    if (string == null) {
                        string = AbstractC1564Pa2.j0(str, '/', str);
                    }
                    String string2 = query.getString(2);
                    if (string2 == null) {
                        string2 = V61.d(string);
                    }
                    int i = query.getInt(3);
                    C1727Qp1 c1727Qp1 = i != 1 ? i != 2 ? i != 3 ? new C1727Qp1(contentUri, EnumC3991f71.Q) : new C1727Qp1(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, EnumC3991f71.O) : new C1727Qp1(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, EnumC3991f71.P) : new C1727Qp1(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, EnumC3991f71.N);
                    c4242g71 = new C4242g71(string, ContentUris.withAppendedId((Uri) c1727Qp1.N, j), (EnumC3991f71) c1727Qp1.O, string2, query.getLong(4));
                } else {
                    c4242g71 = null;
                }
                PZ2.s(query, null);
                return c4242g71;
            } finally {
            }
        } catch (Exception unused) {
            return null;
        }
    }
}
