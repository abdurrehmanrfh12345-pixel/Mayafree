package defpackage;

import android.content.ContentValues;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.media.MediaMuxer;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Base64;
import android.util.Size;
import android.util.TypedValue;
import android.view.Surface;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import com.google.crypto.tink.subtle.Base64;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;

/* renamed from: Fi1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0556Fi1 implements InterfaceC2310Wf0, W30, GM1, InterfaceC3804eN1, X30 {
    public final /* synthetic */ int N;
    public Object O;
    public Object P;
    public Object Q;

    public static C0556Fi1 r(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2) {
        return new C0556Fi1(context, context.obtainStyledAttributes(attributeSet, iArr, i, i2));
    }

    public static void t(C0556Fi1 c0556Fi1, String str, String str2, int i, Integer num, String str3, TQ1 tq1, List list, String str4, EnumC2336Wl2 enumC2336Wl2, int i2, int i3) {
        Integer num2 = (i3 & 8) != 0 ? null : num;
        String str5 = (i3 & 16) != 0 ? null : str3;
        int i4 = i3 & 64;
        H30 h30 = H30.N;
        List list2 = i4 != 0 ? h30 : list;
        String str6 = (i3 & 128) != 0 ? null : str4;
        EnumC2336Wl2 enumC2336Wl22 = (i3 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? null : enumC2336Wl2;
        int i5 = (i3 & 512) != 0 ? 1 : i2;
        ((HashMap) c0556Fi1.P).put(str, str2);
        ((HashMap) c0556Fi1.Q).put(str, tq1);
        ((ArrayList) c0556Fi1.O).add(new AU1(str, 1, i, num2, h30, str5, str2, tq1, list2, str6, enumC2336Wl22, i5, null, null, 0, 28672));
    }

    public static void y(C0556Fi1 c0556Fi1, String str, String str2, int i, Integer num, List list, TQ1 tq1, List list2, String str3, EnumC2336Wl2 enumC2336Wl2, EnumC4949ix0 enumC4949ix0, int i2) {
        Integer num2 = (i2 & 8) != 0 ? null : num;
        int i3 = i2 & 16;
        H30 h30 = H30.N;
        List list3 = i3 != 0 ? h30 : list;
        TQ1 tq12 = (i2 & 32) != 0 ? null : tq1;
        List list4 = (i2 & 64) != 0 ? h30 : list2;
        String str4 = (i2 & 128) != 0 ? null : str3;
        EnumC2336Wl2 enumC2336Wl22 = (i2 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? null : enumC2336Wl2;
        EnumC4949ix0 enumC4949ix02 = (i2 & 1024) != 0 ? null : enumC4949ix0;
        String str5 = (String) ((HashMap) c0556Fi1.P).get(str2);
        if (str5 != null) {
            ((ArrayList) c0556Fi1.O).add(new AU1(str, 2, i, num2, list3, str2, str5, tq12 == null ? (TQ1) CP0.c(str2, (HashMap) c0556Fi1.Q) : tq12, list4, str4, enumC2336Wl22, 1, enumC4949ix02, null, 0, 24576));
            return;
        }
        throw new IllegalStateException(("setting " + str + " is on page " + str2 + ", which is not defined above it").toString());
    }

    public C3869ed2 A(C1501Ol c1501Ol) {
        C2300Wc2 c2300Wc2;
        int i = 0;
        AbstractC2811aP2.a();
        this.Q = new HashMap();
        Iterator it = c1501Ol.b.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            c2300Wc2 = c1501Ol.a;
            if (!hasNext) {
                break;
            }
            C1605Pl c1605Pl = (C1605Pl) it.next();
            C3869ed2 c3869ed2 = (C3869ed2) this.Q;
            Rect rect = c1605Pl.d;
            Matrix matrix = new Matrix(c2300Wc2.b);
            RectF rectF = new RectF(rect);
            RectF rectF2 = AbstractC0373Do2.a;
            float f = 0;
            Size size = c1605Pl.e;
            RectF rectF3 = new RectF(f, f, size.getWidth(), size.getHeight());
            int i2 = c1605Pl.f;
            boolean z = c1605Pl.g;
            matrix.postConcat(AbstractC0373Do2.a(rectF, rectF3, i2, z));
            AbstractC9082zT2.e(AbstractC0373Do2.d(AbstractC0373Do2.f(new Size(rect.width(), rect.height()), i2), false, size));
            C1476Oe2 a = c2300Wc2.g.a();
            a.O = size;
            c3869ed2.put(c1605Pl, new C2300Wc2(c1605Pl.b, c1605Pl.c, a.g(), matrix, false, new Rect(0, 0, size.getWidth(), size.getHeight()), c2300Wc2.i - i2, -1, c2300Wc2.e != z));
        }
        C3869ed2 c3869ed22 = (C3869ed2) this.Q;
        C5373kd2 c = c2300Wc2.c((InterfaceC1030Jx) this.P);
        c.c(AbstractC7102rY2.n(), new N2(c3869ed22, 27));
        C3087bW c3087bW = (C3087bW) this.O;
        if (c3087bW.e.get()) {
            c.d();
        } else {
            c3087bW.b(new D7(23, c3087bW, c), new ZV(c, i));
        }
        for (Map.Entry entry : ((C3869ed2) this.Q).entrySet()) {
            f(c2300Wc2, entry);
            ((C2300Wc2) entry.getValue()).a(new RunnableC3221c3(this, c2300Wc2, entry, 18));
        }
        return (C3869ed2) this.Q;
    }

    public void B() {
        C4306gN1 c4306gN1 = (C4306gN1) this.O;
        LinkedHashMap linkedHashMap = c4306gN1.c;
        String str = (String) this.Q;
        List list = (List) linkedHashMap.remove(str);
        if (list != null) {
            list.remove((InterfaceC0439Ef0) this.P);
        }
        if (list == null || !(!list.isEmpty())) {
            return;
        }
        c4306gN1.c.put(str, list);
    }

    @Override // defpackage.X30
    public /* bridge */ /* synthetic */ X30 a(Class cls, InterfaceC2527Yh1 interfaceC2527Yh1) {
        ((HashMap) this.O).put(cls, interfaceC2527Yh1);
        ((HashMap) this.P).remove(cls);
        return this;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.Object, in1] */
    @Override // defpackage.GM1
    public Object apply(Object obj) {
        long insert;
        Object obj2 = null;
        switch (this.N) {
            case 4:
                Cursor cursor = (Cursor) obj;
                C7230s40 c7230s40 = IM1.R;
                while (cursor.moveToNext()) {
                    long j = cursor.getLong(0);
                    boolean z = cursor.getInt(7) != 0;
                    ?? obj3 = new Object();
                    obj3.f = new HashMap();
                    String string = cursor.getString(1);
                    if (string == null) {
                        throw new NullPointerException("Null transportName");
                    }
                    obj3.a = string;
                    obj3.d = Long.valueOf(cursor.getLong(2));
                    obj3.e = Long.valueOf(cursor.getLong(3));
                    if (z) {
                        String string2 = cursor.getString(4);
                        obj3.c = new R30(string2 == null ? IM1.R : new C7230s40(string2), cursor.getBlob(5));
                    } else {
                        String string3 = cursor.getString(4);
                        C7230s40 c7230s402 = string3 == null ? IM1.R : new C7230s40(string3);
                        Cursor query = ((IM1) this.O).c().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j)}, null, null, "sequence_num");
                        try {
                            C7230s40 c7230s403 = IM1.R;
                            ArrayList arrayList = new ArrayList();
                            int i = 0;
                            while (query.moveToNext()) {
                                byte[] blob = query.getBlob(0);
                                arrayList.add(blob);
                                i += blob.length;
                            }
                            byte[] bArr = new byte[i];
                            int i2 = 0;
                            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                                byte[] bArr2 = (byte[]) arrayList.get(i3);
                                System.arraycopy(bArr2, 0, bArr, i2, bArr2.length);
                                i2 += bArr2.length;
                            }
                            query.close();
                            obj3.c = new R30(c7230s402, bArr);
                        } catch (Throwable th) {
                            query.close();
                            throw th;
                        }
                    }
                    if (!cursor.isNull(6)) {
                        obj3.b = Integer.valueOf(cursor.getInt(6));
                    }
                    ((List) this.P).add(new C8901yl(j, (C2125Ul) this.Q, obj3.f()));
                    obj2 = null;
                }
                return obj2;
            default:
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                C7230s40 c7230s404 = IM1.R;
                IM1 im1 = (IM1) this.O;
                long simpleQueryForLong = im1.c().compileStatement("PRAGMA page_size").simpleQueryForLong() * im1.c().compileStatement("PRAGMA page_count").simpleQueryForLong();
                C4651hl c4651hl = im1.Q;
                if (simpleQueryForLong >= c4651hl.a) {
                    return -1L;
                }
                C2125Ul c2125Ul = (C2125Ul) this.P;
                Long d = IM1.d(sQLiteDatabase, c2125Ul);
                if (d != null) {
                    insert = d.longValue();
                } else {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("backend_name", c2125Ul.a);
                    contentValues.put("priority", Integer.valueOf(AbstractC8013vC1.a(c2125Ul.c)));
                    contentValues.put("next_request_ms", (Integer) 0);
                    byte[] bArr3 = c2125Ul.b;
                    if (bArr3 != null) {
                        contentValues.put("extras", Base64.encodeToString(bArr3, 0));
                    }
                    insert = sQLiteDatabase.insert("transport_contexts", null, contentValues);
                }
                C4400gl c4400gl = (C4400gl) this.Q;
                byte[] bArr4 = c4400gl.c.b;
                int length = bArr4.length;
                int i4 = c4651hl.e;
                boolean z2 = length <= i4;
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("context_id", Long.valueOf(insert));
                contentValues2.put("transport_name", c4400gl.a);
                contentValues2.put("timestamp_ms", Long.valueOf(c4400gl.d));
                contentValues2.put("uptime_ms", Long.valueOf(c4400gl.e));
                contentValues2.put("payload_encoding", c4400gl.c.a.a);
                contentValues2.put("code", c4400gl.b);
                contentValues2.put("num_attempts", (Integer) 0);
                contentValues2.put("inline", Boolean.valueOf(z2));
                contentValues2.put("payload", z2 ? bArr4 : new byte[0]);
                long insert2 = sQLiteDatabase.insert("events", null, contentValues2);
                if (!z2) {
                    int ceil = (int) Math.ceil(bArr4.length / i4);
                    for (int i5 = 1; i5 <= ceil; i5++) {
                        byte[] copyOfRange = Arrays.copyOfRange(bArr4, (i5 - 1) * i4, Math.min(i5 * i4, bArr4.length));
                        ContentValues contentValues3 = new ContentValues();
                        contentValues3.put("event_id", Long.valueOf(insert2));
                        contentValues3.put("sequence_num", Integer.valueOf(i5));
                        contentValues3.put("bytes", copyOfRange);
                        sQLiteDatabase.insert("event_payloads", null, contentValues3);
                    }
                }
                for (Map.Entry entry : Collections.unmodifiableMap(c4400gl.f).entrySet()) {
                    ContentValues contentValues4 = new ContentValues();
                    contentValues4.put("event_id", Long.valueOf(insert2));
                    contentValues4.put("name", (String) entry.getKey());
                    contentValues4.put("value", (String) entry.getValue());
                    sQLiteDatabase.insert("event_metadata", null, contentValues4);
                }
                return Long.valueOf(insert2);
        }
    }

    public void b(List list) {
        ((ArrayList) this.O).add(new AU1("menu.browser", 3, R.string.toolsui_browser_menu, null, null, null, null, TQ1.z0, list, null, null, 0, null, null, 1, 15992));
    }

    @Override // defpackage.W30
    public void c(O30 o30) {
        EF1 ef1 = (EF1) this.Q;
        MediaMuxer mediaMuxer = ef1.y;
        C0358Dl c0358Dl = (C0358Dl) this.P;
        if (mediaMuxer != null) {
            try {
                ef1.I(o30, c0358Dl);
                o30.close();
                return;
            } catch (Throwable th) {
                try {
                    o30.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (ef1.o) {
            o30.close();
            return;
        }
        O30 o302 = ef1.P;
        if (o302 != null) {
            o302.close();
            ef1.P = null;
        }
        if (!o30.e0()) {
            C5731m40 c5731m40 = ef1.B;
            c5731m40.h.execute(new RunnableC2725a40(c5731m40, 3));
            o30.close();
        } else {
            ef1.P = o30;
            if (ef1.m() && ef1.Q.c()) {
                return;
            }
            ef1.A(c0358Dl);
        }
    }

    @Override // defpackage.W30
    public void d(N2 n2) {
        ((EF1) this.Q).C = n2;
    }

    @Override // defpackage.InterfaceC2310Wf0
    public void e(Object obj) {
        switch (this.N) {
            case 2:
                ((C4262gC1) this.Q).e = null;
                return;
            default:
                OJ2.h(true, (InterfaceFutureC8790yJ0) this.O, (C2165Uv) this.P, AbstractC7102rY2.k());
                return;
        }
    }

    public void f(C2300Wc2 c2300Wc2, Map.Entry entry) {
        final C2300Wc2 c2300Wc22 = (C2300Wc2) entry.getValue();
        final Size size = c2300Wc2.g.a;
        final int i = ((C1605Pl) entry.getKey()).c;
        final Rect rect = ((C1605Pl) entry.getKey()).d;
        final int i2 = ((C1605Pl) entry.getKey()).f;
        final boolean z = ((C1605Pl) entry.getKey()).g;
        final InterfaceC1030Jx interfaceC1030Jx = c2300Wc2.c ? (InterfaceC1030Jx) this.P : null;
        c2300Wc22.getClass();
        AbstractC2811aP2.a();
        c2300Wc22.b();
        AbstractC9082zT2.h("Consumer can only be linked once.", !c2300Wc22.k);
        c2300Wc22.k = true;
        final C2196Vc2 c2196Vc2 = c2300Wc22.m;
        OJ2.a(OJ2.j(c2196Vc2.c(), new InterfaceC0138Bi() { // from class: Uc2
            @Override // defpackage.InterfaceC0138Bi
            public final InterfaceFutureC8790yJ0 apply(Object obj) {
                C2196Vc2 c2196Vc22 = c2196Vc2;
                Surface surface = (Surface) obj;
                C2300Wc2 c2300Wc23 = C2300Wc2.this;
                c2300Wc23.getClass();
                surface.getClass();
                try {
                    c2196Vc22.d();
                    C3619dd2 c3619dd2 = new C3619dd2(surface, i, c2300Wc23.g.a, size, rect, i2, z, interfaceC1030Jx);
                    c3619dd2.W.O.a(new WB1(c2196Vc22, 8), AbstractC7102rY2.k());
                    c2300Wc23.j = c3619dd2;
                    return OJ2.f(c3619dd2);
                } catch (C4591hW e) {
                    return new C5196jw0(e, 1);
                }
            }
        }, AbstractC7102rY2.n()), new C0123Be0(this, 29), AbstractC7102rY2.n());
    }

    public Object g() {
        long id = Thread.currentThread().getId();
        if (id == S2.a) {
            return this.Q;
        }
        C0569Fl2 c0569Fl2 = (C0569Fl2) ((AtomicReference) this.O).get();
        int a = c0569Fl2.a(id);
        if (a >= 0) {
            return c0569Fl2.c[a];
        }
        return null;
    }

    @Override // defpackage.W30
    public void h(N30 n30) {
        ((C2165Uv) this.O).c(n30);
    }

    @Override // defpackage.W30
    public void i() {
        ((C2165Uv) this.O).b(null);
    }

    public ColorStateList j(int i) {
        int resourceId;
        ColorStateList i2;
        TypedArray typedArray = (TypedArray) this.P;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (i2 = AbstractC9082zT2.i((Context) this.O, resourceId)) == null) ? typedArray.getColorStateList(i) : i2;
    }

    public Drawable k(int i) {
        int resourceId;
        TypedArray typedArray = (TypedArray) this.P;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0) ? typedArray.getDrawable(i) : AbstractC9082zT2.j((Context) this.O, resourceId);
    }

    public Typeface l(int i, int i2, Cif cif) {
        int resourceId = ((TypedArray) this.P).getResourceId(i, 0);
        if (resourceId == 0) {
            return null;
        }
        if (((TypedValue) this.Q) == null) {
            this.Q = new TypedValue();
        }
        TypedValue typedValue = (TypedValue) this.Q;
        ThreadLocal threadLocal = AbstractC8795yK1.a;
        Context context = (Context) this.O;
        if (context.isRestricted()) {
            return null;
        }
        return AbstractC8795yK1.b(context, resourceId, typedValue, i2, cif, true);
    }

    public C2452Xo2 m(C7230s40 c7230s40, InterfaceC0685Go2 interfaceC0685Go2) {
        Set set = (Set) this.O;
        if (set.contains(c7230s40)) {
            return new C2452Xo2((C2125Ul) this.P, c7230s40, interfaceC0685Go2, (C2556Yo2) this.Q);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", c7230s40, set));
    }

    public AbstractC0089Av2 n(WF wf, String str) {
        boolean isInstance;
        AbstractC0089Av2 a;
        C0609Fv2 c0609Fv2 = (C0609Fv2) this.O;
        AbstractC0089Av2 abstractC0089Av2 = (AbstractC0089Av2) c0609Fv2.a.get(str);
        Map map = WF.b;
        Class cls = wf.a;
        Integer num = (Integer) map.get(cls);
        if (num != null) {
            isInstance = AbstractC1416Np2.n(num.intValue(), abstractC0089Av2);
        } else {
            if (cls.isPrimitive()) {
                cls = AbstractC5102jY2.d(AbstractC5784mH1.a(cls));
            }
            isInstance = cls.isInstance(abstractC0089Av2);
        }
        InterfaceC0401Dv2 interfaceC0401Dv2 = (InterfaceC0401Dv2) this.P;
        if (isInstance) {
            if (interfaceC0401Dv2 instanceof C7307sN1) {
                ((C7307sN1) interfaceC0401Dv2).e(abstractC0089Av2);
            }
            return abstractC0089Av2;
        }
        C5872md1 c5872md1 = new C5872md1((CP2) this.Q);
        c5872md1.y(C0767Hj0.k0, str);
        try {
            try {
                a = interfaceC0401Dv2.c(wf, c5872md1);
            } catch (AbstractMethodError unused) {
                a = interfaceC0401Dv2.a(wf.a());
            }
        } catch (AbstractMethodError unused2) {
            a = interfaceC0401Dv2.b(wf.a(), c5872md1);
        }
        AbstractC0089Av2 abstractC0089Av22 = (AbstractC0089Av2) c0609Fv2.a.put(str, a);
        if (abstractC0089Av22 != null) {
            abstractC0089Av22.b();
        }
        return a;
    }

    @Override // defpackage.InterfaceC2310Wf0
    public void o(Throwable th) {
        switch (this.N) {
            case 2:
                ((C4262gC1) this.Q).e = null;
                List list = (List) this.O;
                if (list.isEmpty()) {
                    return;
                }
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((InterfaceC0822Hx) this.P).n((AbstractC3195bx) it.next());
                }
                list.clear();
                return;
            default:
                boolean z = th instanceof CancellationException;
                C2165Uv c2165Uv = (C2165Uv) this.P;
                if (z) {
                    AbstractC9082zT2.h(null, c2165Uv.c(new RuntimeException(AbstractC6454oy.g(new StringBuilder(), (String) this.Q, " cancelled."), th)));
                    return;
                } else {
                    c2165Uv.b(null);
                    return;
                }
        }
    }

    public long[] p(String str, List list) {
        C0377Dp2 c0377Dp2 = (C0377Dp2) this.O;
        int[] a = c0377Dp2.a(str);
        List J = a.length <= 64 ? AbstractC6140ni.J(a) : AbstractC6140ni.J(a).subList(a.length - 64, a.length);
        if (J.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList(160);
        arrayList.add(0);
        for (C8670xp2 c8670xp2 : SK.m0(2, list)) {
            int[] a2 = c0377Dp2.a(c8670xp2.b);
            List J2 = a2.length <= 32 ? AbstractC6140ni.J(a2) : AbstractC6140ni.J(a2).subList(a2.length - 32, a2.length);
            if (!J2.isEmpty()) {
                for (int i : (int[]) (c8670xp2.a ? this.P : this.Q)) {
                    arrayList.add(Integer.valueOf(i));
                }
                arrayList.addAll(J2);
                arrayList.add(2);
            }
        }
        arrayList.add(2);
        arrayList.addAll(J);
        arrayList.add(2);
        int size = arrayList.size();
        long[] jArr = new long[size];
        for (int i2 = 0; i2 < size; i2++) {
            jArr[i2] = ((Number) arrayList.get(i2)).intValue();
        }
        return jArr;
    }

    public boolean q() {
        C0556Fi1 c0556Fi1;
        return ((J92) this.O).getValue() != this.Q || ((c0556Fi1 = (C0556Fi1) this.P) != null && c0556Fi1.q());
    }

    public C1103Kp0 s(String str, String str2, byte[] bArr, String str3, Map map, String str4) {
        RJ1 rj1;
        if (bArr != null) {
            Pattern pattern = C5744m71.d;
            C5744m71 c = AbstractC7583tU.c(str3 == null ? "application/octet-stream" : str3);
            int length = bArr.length;
            AbstractC1013Js2.c(bArr.length, 0, length);
            rj1 = new RJ1(c, length, bArr, 0);
        } else if (str.equals("POST") || str.equals("PUT")) {
            Pattern pattern2 = C5744m71.d;
            C5744m71 c2 = AbstractC7583tU.c("application/json");
            long j = 0;
            AbstractC1013Js2.c(j, j, j);
            rj1 = new RJ1(c2, 0, new byte[0], 0);
        } else {
            rj1 = null;
        }
        OJ1 oj1 = new OJ1();
        oj1.f(AbstractC1564Pa2.v0((String) ((InterfaceC0439Ef0) this.P).a(), '/') + str2);
        oj1.c.p("Authorization", "Bearer ".concat(str4));
        for (Map.Entry entry : map.entrySet()) {
            oj1.c((String) entry.getKey(), (String) entry.getValue());
        }
        oj1.d(str, rj1);
        JK1 f = ((C0868Ii1) this.O).b(oj1.a()).f();
        C0675Gm0 c0675Gm0 = f.S;
        try {
            YE1 ye1 = f.T;
            byte[] d = ye1 != null ? ye1.d() : new byte[0];
            HashMap hashMap = new HashMap();
            c0675Gm0.getClass();
            TreeSet treeSet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
            int size = c0675Gm0.size();
            for (int i = 0; i < size; i++) {
                treeSet.add(c0675Gm0.e(i));
            }
            for (String str5 : Collections.unmodifiableSet(treeSet)) {
                String d2 = c0675Gm0.d(str5);
                if (d2 == null) {
                    d2 = null;
                }
                if (d2 != null) {
                    hashMap.put(str5.toLowerCase(Locale.ROOT), d2);
                }
            }
            C1103Kp0 c1103Kp0 = new C1103Kp0(f.Q, d);
            PZ2.s(f, null);
            return c1103Kp0;
        } finally {
        }
    }

    public void u(EnumC5787mI0 enumC5787mI0) {
        RunnableC8445ww runnableC8445ww = (RunnableC8445ww) this.Q;
        if (runnableC8445ww != null) {
            runnableC8445ww.run();
        }
        RunnableC8445ww runnableC8445ww2 = new RunnableC8445ww((BI0) this.O, enumC5787mI0);
        this.Q = runnableC8445ww2;
        ((Handler) this.P).postAtFrontOfQueue(runnableC8445ww2);
    }

    public void v() {
        ((TypedArray) this.P).recycle();
    }

    public void w() {
        C3087bW c3087bW = (C3087bW) this.O;
        if (!c3087bW.e.getAndSet(true)) {
            c3087bW.b(new Q9(c3087bW, 21), new RunnableC4695hw(0));
        }
        AbstractC7102rY2.n().execute(new WB1(this, 9));
    }

    public void x(Object obj) {
        boolean z;
        long id = Thread.currentThread().getId();
        if (id == S2.a) {
            this.Q = obj;
            return;
        }
        synchronized (this.P) {
            C0569Fl2 c0569Fl2 = (C0569Fl2) ((AtomicReference) this.O).get();
            int a = c0569Fl2.a(id);
            if (a < 0) {
                z = false;
            } else {
                c0569Fl2.c[a] = obj;
                z = true;
            }
            if (z) {
                return;
            }
            ((AtomicReference) this.O).set(c0569Fl2.b(id, obj));
        }
    }

    public void z(String str, int i, EnumC2204Ve2 enumC2204Ve2, TQ1 tq1, List list) {
        ((ArrayList) this.O).add(new AU1(str, 4, i, null, null, null, null, tq1, list, null, null, 0, null, enumC2204Ve2, 0, 24184));
    }

    public /* synthetic */ C0556Fi1(Object obj, Object obj2, Object obj3, int i) {
        this.N = i;
        this.O = obj;
        this.P = obj2;
        this.Q = obj3;
    }

    public /* synthetic */ C0556Fi1(Object obj, Object obj2, Object obj3, int i, boolean z) {
        this.N = i;
        this.Q = obj;
        this.O = obj2;
        this.P = obj3;
    }

    public C0556Fi1(InterfaceC9036zI0 interfaceC9036zI0) {
        this.N = 7;
        this.O = new BI0(interfaceC9036zI0);
        this.P = new Handler();
    }

    public C0556Fi1(Context context, TypedArray typedArray) {
        this.N = 13;
        this.O = context;
        this.P = typedArray;
    }

    public C0556Fi1(InterfaceC1030Jx interfaceC1030Jx, C3087bW c3087bW) {
        this.N = 11;
        this.P = interfaceC1030Jx;
        this.O = c3087bW;
    }

    public C0556Fi1(C4306gN1 c4306gN1, String str, InterfaceC0439Ef0 interfaceC0439Ef0) {
        this.N = 6;
        this.O = c4306gN1;
        this.Q = str;
        this.P = interfaceC0439Ef0;
    }

    public C0556Fi1(C0377Dp2 c0377Dp2) {
        this.N = 15;
        this.O = c0377Dp2;
        this.P = c0377Dp2.a("maya");
        this.Q = c0377Dp2.a("user");
    }

    public C0556Fi1(InterfaceC2919aq2 interfaceC2919aq2, C0556Fi1 c0556Fi1) {
        this.N = 16;
        this.O = interfaceC2919aq2;
        this.P = c0556Fi1;
        this.Q = interfaceC2919aq2.getValue();
    }

    public C0556Fi1(int i) {
        this.N = i;
        switch (i) {
            case 9:
                this.O = new AtomicReference(RP2.a);
                this.P = new Object();
                return;
            case TYPE_SINT32_VALUE:
                this.O = new WeakHashMap();
                this.P = new WeakHashMap();
                this.Q = new WeakHashMap();
                return;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                this.O = new HashMap();
                this.P = new HashMap();
                this.Q = C7504tA0.d;
                return;
            default:
                this.O = new ArrayList();
                this.P = new HashMap();
                this.Q = new HashMap();
                return;
        }
    }
}
