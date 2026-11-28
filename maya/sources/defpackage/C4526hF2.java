package defpackage;

import android.app.Notification;
import android.app.RemoteInput;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.LocaleList;
import android.os.Trace;
import android.text.Editable;
import android.text.Selection;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Rational;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowManager;
import androidx.core.graphics.drawable.IconCompat;
import androidx.security.crypto.MasterKey;
import androidx.work.impl.WorkDatabase;
import com.getmaya.android.R;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: hF2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4526hF2 implements InterfaceC6231o40, X30, InterfaceC3430ct0, InterfaceC7376se2, InterfaceC2269Vv {
    public static volatile C4526hF2 R;
    public static volatile C4526hF2 V;
    public static volatile C4526hF2 X;
    public final /* synthetic */ int N;
    public Object O;
    public Object P;
    public Object Q;
    public static final Object S = new Object();
    public static final C0574Fn T = new C0574Fn(0);
    public static final q13 U = new Object();
    public static final C2366Wt0 W = new C2366Wt0(18);
    public static final C7504tA0 Y = new C7504tA0(4);

    public /* synthetic */ C4526hF2(Object obj, Object obj2, Object obj3, int i) {
        this.N = i;
        this.O = obj;
        this.P = obj2;
        this.Q = obj3;
    }

    public static void I(C4526hF2 c4526hF2, C7045rK1 c7045rK1, C2856ab c2856ab, Object obj) {
        c4526hF2.getClass();
        c2856ab.getClass();
        C0762Hi c0762Hi = new C0762Hi(c7045rK1);
        synchronized (((C5435kt0) c4526hF2.Q)) {
            try {
                if (obj == null) {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static C7337sV L(C4526hF2 c4526hF2, C7053rM1 c7053rM1, boolean z, float f, int i, boolean z2, String str) {
        Long l;
        long j;
        String str2 = "";
        c4526hF2.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        synchronized (c4526hF2.P) {
            Iterator it = c4526hF2.G().iterator();
            if (it.hasNext()) {
                Long valueOf = Long.valueOf(((C7337sV) it.next()).a);
                while (it.hasNext()) {
                    Long valueOf2 = Long.valueOf(((C7337sV) it.next()).a);
                    if (valueOf.compareTo(valueOf2) < 0) {
                        valueOf = valueOf2;
                    }
                }
                l = valueOf;
            } else {
                l = null;
            }
            long longValue = l != null ? l.longValue() : 0L;
            j = currentTimeMillis > longValue ? currentTimeMillis : longValue + 1;
        }
        C7337sV c7337sV = new C7337sV(j, currentTimeMillis, c7053rM1.g.name(), c7053rM1.a, c7053rM1.b, c7053rM1.c, c7053rM1.d, c7053rM1.e, c7053rM1.h, z, f, i, c7053rM1.i, z2, str, c7053rM1.j, str2, 131072);
        synchronized (c4526hF2.P) {
            try {
                List G = c4526hF2.G();
                G.add(c7337sV);
                while (G.size() > 200) {
                    G.remove(0);
                }
                c4526hF2.P(G);
            } catch (Throwable th) {
                throw th;
            }
        }
        return c7337sV;
    }

    public static boolean k(Editable editable, KeyEvent keyEvent, boolean z) {
        C2248Vp2[] c2248Vp2Arr;
        if (!KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            return false;
        }
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (c2248Vp2Arr = (C2248Vp2[]) editable.getSpans(selectionStart, selectionEnd, C2248Vp2.class)) != null && c2248Vp2Arr.length > 0) {
            for (C2248Vp2 c2248Vp2 : c2248Vp2Arr) {
                int spanStart = editable.getSpanStart(c2248Vp2);
                int spanEnd = editable.getSpanEnd(c2248Vp2);
                if ((z && spanStart == selectionStart) || ((!z && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                    editable.delete(spanStart, spanEnd);
                    return true;
                }
            }
        }
        return false;
    }

    public static C4526hF2 y(Context context) {
        if (R == null) {
            synchronized (S) {
                try {
                    if (R == null) {
                        R = new C4526hF2(context, 1);
                    }
                } finally {
                }
            }
        }
        return R;
    }

    public InterfaceC6481p40 A(int i) {
        C3898el c3898el;
        int i2;
        String str;
        int i3;
        int i4;
        int i5;
        C3898el c3898el2;
        C3648dl e;
        HashMap hashMap = (HashMap) this.Q;
        if (hashMap.containsKey(Integer.valueOf(i))) {
            return (InterfaceC6481p40) hashMap.get(Integer.valueOf(i));
        }
        InterfaceC6231o40 interfaceC6231o40 = (InterfaceC6231o40) this.O;
        if (!interfaceC6231o40.d(i)) {
            return null;
        }
        InterfaceC6481p40 b = interfaceC6231o40.b(i);
        if (b != null) {
            ArrayList arrayList = new ArrayList(b.c());
            Iterator it = b.c().iterator();
            while (true) {
                if (!it.hasNext()) {
                    c3898el = null;
                    break;
                }
                c3898el = (C3898el) it.next();
                if (c3898el.j == 0) {
                    break;
                }
            }
            if (c3898el == null) {
                c3898el2 = null;
            } else {
                if (1 != c3898el.j) {
                    i2 = 5;
                    str = "video/hevc";
                    i3 = 2;
                } else {
                    i2 = c3898el.a;
                    str = c3898el.b;
                    i3 = c3898el.g;
                }
                String str2 = str;
                int i6 = i3;
                int i7 = i2;
                int i8 = c3898el.c;
                int i9 = c3898el.h;
                if (10 == i9) {
                    i4 = i6;
                    i5 = i8;
                } else {
                    i4 = i6;
                    int doubleValue = (int) (new Rational(10, i9).doubleValue() * i8);
                    if (YZ2.a(3, "BackupHdrProfileEncoderProfilesProvider")) {
                        String.format("Base Bitrate(%dbps) * Bit Depth Ratio (%d / %d) = %d", Integer.valueOf(i8), 10, Integer.valueOf(i9), Integer.valueOf(doubleValue));
                    }
                    i5 = doubleValue;
                }
                c3898el2 = new C3898el(i7, str2, i5, c3898el.d, c3898el.e, c3898el.f, i4, 10, c3898el.i, 1);
            }
            C3898el c3898el3 = (C3898el) ((InterfaceC1478Of0) this.P).apply(c3898el2);
            if (c3898el3 != null) {
                arrayList.add(c3898el3);
            }
            if (!arrayList.isEmpty()) {
                e = C3648dl.e(b.d(), b.a(), arrayList, b.b());
                hashMap.put(Integer.valueOf(i), e);
                return e;
            }
        }
        e = null;
        hashMap.put(Integer.valueOf(i), e);
        return e;
    }

    public InterfaceC6481p40 B(int i) {
        Set set;
        HashMap hashMap = (HashMap) this.Q;
        if (hashMap.containsKey(Integer.valueOf(i))) {
            return (InterfaceC6481p40) hashMap.get(Integer.valueOf(i));
        }
        InterfaceC6231o40 interfaceC6231o40 = (InterfaceC6231o40) this.O;
        C3648dl c3648dl = null;
        if (interfaceC6231o40.d(i)) {
            InterfaceC6481p40 b = interfaceC6231o40.b(i);
            if (b != null) {
                ArrayList arrayList = new ArrayList();
                for (C3898el c3898el : b.c()) {
                    HashMap hashMap2 = Y10.a;
                    V10 v10 = (V10) this.P;
                    Set set2 = (Set) hashMap2.get(Integer.valueOf(v10.b));
                    if (set2 != null && set2.contains(Integer.valueOf(c3898el.h)) && (set = (Set) Y10.b.get(Integer.valueOf(v10.a))) != null && set.contains(Integer.valueOf(c3898el.j))) {
                        arrayList.add(c3898el);
                    }
                }
                if (!arrayList.isEmpty()) {
                    c3648dl = C3648dl.e(b.d(), b.a(), arrayList, b.b());
                }
            }
            hashMap.put(Integer.valueOf(i), c3648dl);
        }
        return c3648dl;
    }

    public long C() {
        return ((C3954ez) this.Q).N.d;
    }

    public void D(String str) {
        ((Number) ((InterfaceC0439Ef0) this.O).a()).longValue();
        ((C0779Hm0) this.Q).getClass();
        List d0 = AbstractC1564Pa2.d0(str.toLowerCase(Locale.ROOT), new char[]{' ', '\n', '\t'}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : d0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        if (size != 0) {
            if (size == 1) {
                int i = GE2.l;
                AbstractC4084fU2.c((String) arrayList.get(0));
            } else {
                int i2 = GE2.l;
                AbstractC4084fU2.c((String) AbstractC6454oy.d(arrayList, 2));
                AbstractC4084fU2.c((String) arrayList.get(arrayList.size() - 1));
            }
        }
    }

    public boolean E(CharSequence charSequence, int i, int i2, C2144Up2 c2144Up2) {
        if ((c2144Up2.c & 3) == 0) {
            InterfaceC4225g30 interfaceC4225g30 = (InterfaceC4225g30) this.Q;
            E91 c = c2144Up2.c();
            int a = c.a(8);
            if (a != 0) {
                ((ByteBuffer) c.Q).getShort(a + c.N);
            }
            IV iv = (IV) interfaceC4225g30;
            iv.getClass();
            ThreadLocal threadLocal = IV.b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i < i2) {
                sb.append(charSequence.charAt(i));
                i++;
            }
            TextPaint textPaint = iv.a;
            String sb2 = sb.toString();
            int i3 = AbstractC1415Np1.a;
            boolean a2 = AbstractC1311Mp1.a(textPaint, sb2);
            int i4 = c2144Up2.c & 4;
            c2144Up2.c = a2 ? i4 | 2 : i4 | 1;
        }
        return (c2144Up2.c & 3) == 2;
    }

    public ArrayList F() {
        ArrayList arrayList;
        synchronized (this.Q) {
            JSONObject K = K();
            C2980b50 c2980b50 = ED2.a0;
            arrayList = new ArrayList();
            c2980b50.getClass();
            C2957b0 c2957b0 = new C2957b0(c2980b50, 0);
            while (c2957b0.hasNext()) {
                ED2 ed2 = (ED2) c2957b0.next();
                JSONObject optJSONObject = K.optJSONObject(ed2.N);
                DD2 dd2 = null;
                if (optJSONObject != null) {
                    String optString = optJSONObject.optString("s");
                    if (!AbstractC2396Xa2.p(optString) && new File((File) this.O, ed2.a()).exists()) {
                        dd2 = new DD2(ed2, optString, optJSONObject.optLong("at"));
                    }
                }
                if (dd2 != null) {
                    arrayList.add(dd2);
                }
            }
        }
        return arrayList;
    }

    public List G() {
        ArrayList arrayList;
        int i;
        int i2;
        long j;
        String str;
        AT at;
        int i3;
        ArrayList arrayList2;
        HashSet hashSet;
        int i4;
        Object rk1;
        Object rk12;
        AT at2;
        List list = (List) this.Q;
        if (list != null) {
            return list;
        }
        ArrayList arrayList3 = new ArrayList();
        File file = (File) this.O;
        try {
            if (file.exists()) {
                JSONArray jSONArray = new JSONArray(AbstractC1250Ma0.k(file));
                int length = jSONArray.length();
                int i5 = 0;
                while (i5 < length) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i5);
                    long optLong = jSONObject.optLong("id");
                    long optLong2 = jSONObject.optLong("ts");
                    String optString = jSONObject.optString("regime", "SOLO");
                    try {
                        rk1 = EnumC6804qM1.valueOf(jSONObject.optString("action", "SUPPRESS"));
                    } catch (Throwable th) {
                        rk1 = new RK1(th);
                    }
                    Object obj = EnumC6804qM1.SUPPRESS;
                    if (rk1 instanceof RK1) {
                        rk1 = obj;
                    }
                    EnumC6804qM1 enumC6804qM1 = (EnumC6804qM1) rk1;
                    JSONArray jSONArray2 = jSONArray;
                    float optDouble = (float) jSONObject.optDouble("pDirect", 0.0d);
                    int i6 = length;
                    int i7 = i5;
                    float optDouble2 = (float) jSONObject.optDouble("alpha", 0.0d);
                    arrayList = arrayList3;
                    try {
                        float optDouble3 = (float) jSONObject.optDouble("pFinal", 0.0d);
                        float optDouble4 = (float) jSONObject.optDouble("tau", 0.0d);
                        float optDouble5 = (float) jSONObject.optDouble("e", 0.0d);
                        i = 0;
                        try {
                            boolean optBoolean = jSONObject.optBoolean("owner", false);
                            float optDouble6 = (float) jSONObject.optDouble("name", 0.0d);
                            int optInt = jSONObject.optInt("dur", 0);
                            boolean optBoolean2 = jSONObject.optBoolean("hard", false);
                            boolean optBoolean3 = jSONObject.optBoolean("gist", false);
                            String optString2 = jSONObject.optString("scorer", "");
                            String optString3 = jSONObject.optString("reason", "");
                            String optString4 = jSONObject.optString("snippet", "");
                            String optString5 = jSONObject.optString("fix", "");
                            if (optString5.length() <= 0) {
                                optString5 = null;
                            }
                            if (optString5 != null) {
                                try {
                                    rk12 = AT.valueOf(optString5);
                                } catch (Throwable th2) {
                                    rk12 = new RK1(th2);
                                }
                                if (rk12 instanceof RK1) {
                                    rk12 = null;
                                }
                                at2 = (AT) rk12;
                            } else {
                                at2 = null;
                            }
                            arrayList.add(new C7337sV(optLong, optLong2, optString, enumC6804qM1, optDouble, optDouble2, optDouble3, optDouble4, optDouble5, optBoolean, optDouble6, optInt, optBoolean2, optBoolean3, optString2, optString3, optString4, at2));
                            arrayList3 = arrayList;
                            jSONArray = jSONArray2;
                            length = i6;
                            i5 = i7 + 1;
                        } catch (Exception unused) {
                        }
                    } catch (Exception unused2) {
                    }
                }
            }
        } catch (Exception unused3) {
        }
        arrayList = arrayList3;
        i = 0;
        HashSet hashSet2 = new HashSet(arrayList.size());
        int size = arrayList.size();
        long j2 = 0;
        int i8 = i;
        while (i8 < size) {
            C7337sV c7337sV = (C7337sV) arrayList.get(i8);
            if (hashSet2.add(Long.valueOf(c7337sV.a))) {
                long j3 = c7337sV.a;
                if (j3 > j2) {
                    j2 = j3;
                }
                i2 = size;
                j = j2;
                arrayList2 = arrayList;
                hashSet = hashSet2;
                i4 = i;
                i3 = i8;
            } else {
                long j4 = j2 + 1;
                long j5 = (262142 & 1) != 0 ? c7337sV.a : j4;
                long j6 = c7337sV.b;
                String str2 = c7337sV.c;
                EnumC6804qM1 enumC6804qM12 = c7337sV.d;
                float f = c7337sV.e;
                float f2 = c7337sV.f;
                float f3 = c7337sV.g;
                float f4 = c7337sV.h;
                float f5 = c7337sV.i;
                i2 = size;
                boolean z = c7337sV.j;
                HashSet hashSet3 = hashSet2;
                float f6 = c7337sV.k;
                j = j4;
                int i9 = c7337sV.l;
                boolean z2 = c7337sV.m;
                int i10 = i8;
                boolean z3 = c7337sV.n;
                ArrayList arrayList4 = arrayList;
                String str3 = c7337sV.o;
                String str4 = c7337sV.p;
                String str5 = c7337sV.q;
                if ((262142 & 131072) != 0) {
                    str = str5;
                    at = c7337sV.r;
                } else {
                    str = str5;
                    at = null;
                }
                c7337sV.getClass();
                C7337sV c7337sV2 = new C7337sV(j5, j6, str2, enumC6804qM12, f, f2, f3, f4, f5, z, f6, i9, z2, z3, str3, str4, str, at);
                i3 = i10;
                arrayList2 = arrayList4;
                arrayList2.set(i3, c7337sV2);
                hashSet = hashSet3;
                hashSet.add(Long.valueOf(j));
                i4 = 1;
            }
            i8 = i3 + 1;
            i = i4;
            arrayList = arrayList2;
            hashSet2 = hashSet;
            size = i2;
            j2 = j;
        }
        ArrayList arrayList5 = arrayList;
        this.Q = arrayList5;
        if (i != 0) {
            P(arrayList5);
        }
        return arrayList5;
    }

    public Object H(CharSequence charSequence, int i, int i2, int i3, boolean z, InterfaceC7226s30 interfaceC7226s30) {
        char c;
        G91 g91 = null;
        C7726u30 c7726u30 = new C7726u30((G91) ((C1476Oe2) this.P).Q, false, null);
        int codePointAt = Character.codePointAt(charSequence, i);
        int i4 = 0;
        boolean z2 = true;
        int i5 = i;
        int i6 = i5;
        while (i5 < i2 && i4 < i3 && z2) {
            SparseArray sparseArray = ((G91) c7726u30.f).a;
            G91 g912 = sparseArray == null ? g91 : (G91) sparseArray.get(codePointAt);
            if (c7726u30.b == 2) {
                if (g912 != null) {
                    c7726u30.f = g912;
                    c7726u30.d++;
                } else {
                    if (codePointAt == 65038) {
                        c7726u30.c();
                    } else if (codePointAt != 65039) {
                        G91 g913 = (G91) c7726u30.f;
                        if (g913.b != null) {
                            if (c7726u30.d != 1) {
                                c7726u30.g = g913;
                                c7726u30.c();
                            } else if (c7726u30.d()) {
                                c7726u30.g = (G91) c7726u30.f;
                                c7726u30.c();
                            } else {
                                c7726u30.c();
                            }
                            c = 3;
                        } else {
                            c7726u30.c();
                        }
                    }
                    c = 1;
                }
                c = 2;
            } else if (g912 == null) {
                c7726u30.c();
                c = 1;
            } else {
                c7726u30.b = 2;
                c7726u30.f = g912;
                c7726u30.d = 1;
                c = 2;
            }
            c7726u30.c = codePointAt;
            if (c != 1) {
                if (c == 2) {
                    int charCount = Character.charCount(codePointAt) + i5;
                    if (charCount < i2) {
                        codePointAt = Character.codePointAt(charSequence, charCount);
                    }
                    i5 = charCount;
                } else if (c == 3) {
                    if (z || !E(charSequence, i6, i5, ((G91) c7726u30.g).b)) {
                        z2 = interfaceC7226s30.d(charSequence, i6, i5, ((G91) c7726u30.g).b);
                        i4++;
                    }
                }
                g91 = null;
            } else {
                i5 = Character.charCount(Character.codePointAt(charSequence, i6)) + i6;
                if (i5 < i2) {
                    codePointAt = Character.codePointAt(charSequence, i5);
                }
            }
            i6 = i5;
            g91 = null;
        }
        if (c7726u30.b == 2 && ((G91) c7726u30.f).b != null && ((c7726u30.d > 1 || c7726u30.d()) && i4 < i3 && z2 && (z || !E(charSequence, i6, i5, ((G91) c7726u30.f).b)))) {
            interfaceC7226s30.d(charSequence, i6, i5, ((G91) c7726u30.f).b);
        }
        return interfaceC7226s30.b();
    }

    public String J(ED2 ed2) {
        Object rk1;
        String str;
        synchronized (this.Q) {
            File file = new File((File) this.O, ed2.a());
            if (file.exists()) {
                try {
                    rk1 = AbstractC1250Ma0.k(file);
                } catch (Throwable th) {
                    rk1 = new RK1(th);
                }
                if (rk1 instanceof RK1) {
                    rk1 = "";
                }
                str = (String) rk1;
            } else {
                str = "";
            }
        }
        return str;
    }

    public JSONObject K() {
        Object rk1;
        File file = (File) this.P;
        try {
            rk1 = file.exists() ? new JSONObject(AbstractC1250Ma0.k(file)) : new JSONObject();
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (SK1.a(rk1) != null) {
            rk1 = new JSONObject();
        }
        return (JSONObject) rk1;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object M(String str, String str2, String str3, String str4, CS cs) {
        SY sy;
        int i;
        if (cs instanceof SY) {
            sy = (SY) cs;
            int i2 = sy.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                sy.S = i2 - Integer.MIN_VALUE;
                Object obj = sy.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = sy.S;
                if (i != 0) {
                    LX2.c(obj);
                    C6909qm2 c6909qm2 = C6909qm2.a;
                    String c = C6909qm2.c("documentRevise", new C1727Qp1("title", str2), new C1727Qp1("kind", str), new C1727Qp1("instructions", str4), new C1727Qp1("current", str3));
                    if (c == null) {
                        return OY.b;
                    }
                    String h = AbstractC1668Qa2.h(c);
                    sy.S = 1;
                    obj = KX2.h(AbstractC7349sY.b, new RY(this, h, null), sy);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                String str5 = (String) obj;
                return str5 == null ? new PY(str5) : OY.a;
            }
        }
        sy = new SY(this, cs);
        Object obj2 = sy.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = sy.S;
        if (i != 0) {
        }
        String str52 = (String) obj2;
        if (str52 == null) {
        }
    }

    public void N(float[] fArr, float[] fArr2, boolean z) {
        for (int i = 0; i < 512; i++) {
            int i2 = ((int[]) this.O)[i];
            if (i2 > i) {
                float f = fArr[i];
                fArr[i] = fArr[i2];
                fArr[i2] = f;
                float f2 = fArr2[i];
                fArr2[i] = fArr2[i2];
                fArr2[i2] = f2;
            }
        }
        for (int i3 = 2; i3 <= 512; i3 <<= 1) {
            int i4 = i3 / 2;
            int i5 = 512 / i3;
            for (int i6 = 0; i6 < 512; i6 += i3) {
                for (int i7 = 0; i7 < i4; i7++) {
                    int i8 = i7 * i5;
                    float f3 = ((float[]) this.P)[i8];
                    float[] fArr3 = (float[]) this.Q;
                    float f4 = z ? -fArr3[i8] : fArr3[i8];
                    int i9 = i6 + i7;
                    int i10 = i9 + i4;
                    float f5 = fArr[i10];
                    float f6 = fArr2[i10];
                    float f7 = (f5 * f3) - (f6 * f4);
                    float f8 = (f6 * f3) + (f5 * f4);
                    fArr[i10] = fArr[i9] - f7;
                    fArr2[i10] = fArr2[i9] - f8;
                    fArr[i9] = fArr[i9] + f7;
                    fArr2[i9] = fArr2[i9] + f8;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x007e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object O(C7045rK1 c7045rK1, C2856ab c2856ab, Z6 z6, CS cs) {
        C0866Ii c0866Ii;
        int i;
        boolean z;
        C4526hF2 c4526hF2;
        C0762Hi c0762Hi;
        if (cs instanceof C0866Ii) {
            c0866Ii = (C0866Ii) cs;
            int i2 = c0866Ii.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0866Ii.V = i2 - Integer.MIN_VALUE;
                Object obj = c0866Ii.T;
                Object obj2 = EnumC7579tT.N;
                i = c0866Ii.V;
                if (i != 0) {
                    LX2.c(obj);
                    c2856ab.getClass();
                    C0762Hi c0762Hi2 = new C0762Hi(c7045rK1);
                    synchronized (((C5435kt0) this.Q)) {
                        try {
                            C0658Gi c0658Gi = (C0658Gi) ((C3164bp0) this.O).b(c0762Hi2);
                            if (c0658Gi == null) {
                                c0658Gi = (C0658Gi) ((YY1) this.P).a(c0762Hi2);
                            }
                            if (c0658Gi != null) {
                                return c0658Gi.a;
                            }
                            c0866Ii.Q = this;
                            c0866Ii.R = c0762Hi2;
                            z = false;
                            c0866Ii.S = false;
                            c0866Ii.V = 1;
                            Object l = z6.l(c0866Ii);
                            if (l == obj2) {
                                return obj2;
                            }
                            c4526hF2 = this;
                            obj = l;
                            c0762Hi = c0762Hi2;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    z = c0866Ii.S;
                    c0762Hi = c0866Ii.R;
                    c4526hF2 = c0866Ii.Q;
                    LX2.c(obj);
                }
                synchronized (((C5435kt0) c4526hF2.Q)) {
                    if (obj == null) {
                        ((YY1) c4526hF2.P).d(c0762Hi, new C0658Gi(null));
                    } else if (z) {
                        ((YY1) c4526hF2.P).d(c0762Hi, new C0658Gi(obj));
                    } else {
                        ((C3164bp0) c4526hF2.O).e(c0762Hi, new C0658Gi(obj));
                    }
                }
                return obj;
            }
        }
        c0866Ii = new C0866Ii(this, cs);
        Object obj3 = c0866Ii.T;
        Object obj22 = EnumC7579tT.N;
        i = c0866Ii.V;
        if (i != 0) {
        }
        synchronized (((C5435kt0) c4526hF2.Q)) {
        }
    }

    public void P(List list) {
        this.Q = list;
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C7337sV c7337sV = (C7337sV) it.next();
                JSONObject jSONObject = new JSONObject();
                long j = c7337sV.a;
                String str = c7337sV.q;
                jSONObject.put("id", j);
                jSONObject.put("ts", c7337sV.b);
                jSONObject.put("regime", c7337sV.c);
                jSONObject.put("action", c7337sV.d.name());
                jSONObject.put("pDirect", c7337sV.e);
                jSONObject.put("alpha", c7337sV.f);
                jSONObject.put("pFinal", c7337sV.g);
                jSONObject.put("tau", c7337sV.h);
                jSONObject.put("e", c7337sV.i);
                jSONObject.put("owner", c7337sV.j);
                jSONObject.put("name", c7337sV.k);
                jSONObject.put("dur", c7337sV.l);
                if (c7337sV.m) {
                    jSONObject.put("hard", true);
                }
                if (c7337sV.n) {
                    jSONObject.put("gist", true);
                }
                jSONObject.put("scorer", c7337sV.o);
                jSONObject.put("reason", c7337sV.p);
                if (str.length() > 0) {
                    jSONObject.put("snippet", str);
                }
                AT at = c7337sV.r;
                if (at != null) {
                    jSONObject.put("fix", at.name());
                }
                jSONArray.put(jSONObject);
            }
            AbstractC1250Ma0.o((File) this.O, jSONArray.toString());
        } catch (Exception unused) {
        }
    }

    public void Q(InterfaceC2489Xy interfaceC2489Xy) {
        ((C3954ez) this.Q).N.c = interfaceC2489Xy;
    }

    public void R(PW pw) {
        ((C3954ez) this.Q).N.a = pw;
    }

    public void S(C1183Lj0 c1183Lj0) {
        this.P = c1183Lj0;
    }

    public void T(HD0 hd0) {
        ((C3954ez) this.Q).N.b = hd0;
    }

    public void U(long j) {
        ((C3954ez) this.Q).N.d = j;
    }

    public void V(C5744m71 c5744m71) {
        if (TX2.b(c5744m71.b, "multipart")) {
            this.P = c5744m71;
        } else {
            throw new IllegalArgumentException(("multipart != " + c5744m71).toString());
        }
    }

    @Override // defpackage.X30
    public /* bridge */ /* synthetic */ X30 a(Class cls, InterfaceC2527Yh1 interfaceC2527Yh1) {
        ((HashMap) this.O).put(cls, interfaceC2527Yh1);
        ((HashMap) this.P).remove(cls);
        return this;
    }

    @Override // defpackage.InterfaceC6231o40
    public InterfaceC6481p40 b(int i) {
        switch (this.N) {
            case 2:
                return A(i);
            default:
                return B(i);
        }
    }

    @Override // defpackage.InterfaceC7376se2
    public Object c() {
        SV sv = (SV) this.O;
        IM1 im1 = (IM1) sv.d;
        im1.getClass();
        C2125Ul c2125Ul = (C2125Ul) this.P;
        EnumC7763uC1 enumC7763uC1 = c2125Ul.c;
        C4400gl c4400gl = (C4400gl) this.Q;
        String str = c4400gl.a;
        new StringBuilder("Storing event with priority=").append(enumC7763uC1);
        ((Long) im1.g(new C0556Fi1(im1, c2125Ul, c4400gl, 5))).getClass();
        sv.a.a(c2125Ul, 1, false);
        return null;
    }

    @Override // defpackage.InterfaceC6231o40
    public boolean d(int i) {
        switch (this.N) {
            case 2:
                return ((InterfaceC6231o40) this.O).d(i) && A(i) != null;
            default:
                return ((InterfaceC6231o40) this.O).d(i) && B(i) != null;
        }
    }

    public void e(String str, String str2) {
        byte[] bytes = str2.getBytes(GC.a);
        int length = bytes.length;
        AbstractC1013Js2.c(bytes.length, 0, length);
        ((ArrayList) this.Q).add(KJ2.b(str, null, new RJ1(null, length, bytes, 0)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v6, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r21v1 */
    /* JADX WARN: Type inference failed for: r21v2 */
    /* JADX WARN: Type inference failed for: r21v3 */
    public void f(long j, List list, boolean z) {
        long[] jArr;
        boolean z2;
        long[] jArr2;
        boolean z3;
        int i;
        C7383sg1 c7383sg1;
        C7383sg1 c7383sg12;
        C2253Vr c2253Vr = (C2253Vr) this.P;
        C7871ud1 c7871ud1 = (C7871ud1) this.Q;
        c7871ud1.e = 0;
        long[] jArr3 = c7871ud1.a;
        char c = 7;
        if (jArr3 != VN1.a) {
            AbstractC6140ni.s(jArr3, -9187201950435737472L);
            long[] jArr4 = c7871ud1.a;
            int i2 = c7871ud1.d;
            int i3 = i2 >> 3;
            long j2 = 255 << ((i2 & 7) << 3);
            jArr4[i3] = ((~j2) & jArr4[i3]) | j2;
        }
        Arrays.fill(c7871ud1.c, 0, c7871ud1.d, (Object) null);
        c7871ud1.f = VN1.c(c7871ud1.d) - c7871ud1.e;
        int size = list.size();
        boolean z4 = true;
        C2253Vr c2253Vr2 = c2253Vr;
        boolean z5 = true;
        for (int i4 = 0; i4 < size; i4++) {
            AbstractC0112Bb1 abstractC0112Bb1 = (AbstractC0112Bb1) list.get(i4);
            if (z5) {
                C2199Vd1 c2199Vd1 = c2253Vr2.a;
                int i5 = c2199Vd1.P;
                if (i5 > 0) {
                    ?? r15 = c2199Vd1.N;
                    int i6 = 0;
                    while (true) {
                        c7383sg12 = r15[i6];
                        if (TX2.b(((C7383sg1) c7383sg12).b, abstractC0112Bb1)) {
                            break;
                        }
                        int i7 = i6 + 1;
                        if (i7 >= i5) {
                            break;
                        } else {
                            i6 = i7;
                        }
                    }
                }
                c7383sg12 = 0;
                c7383sg1 = c7383sg12;
                if (c7383sg1 != null) {
                    c7383sg1.h = true;
                    c7383sg1.c.a(j);
                    Object e = c7871ud1.e(j);
                    if (e == null) {
                        e = new C9121zd1();
                        int c2 = c7871ud1.c(j);
                        c7871ud1.b[c2] = j;
                        c7871ud1.c[c2] = e;
                    }
                    ((C9121zd1) e).a(c7383sg1);
                    c2253Vr2 = c7383sg1;
                } else {
                    z5 = false;
                }
            }
            c7383sg1 = new C7383sg1(abstractC0112Bb1);
            c7383sg1.c.a(j);
            Object e2 = c7871ud1.e(j);
            if (e2 == null) {
                e2 = new C9121zd1();
                int c3 = c7871ud1.c(j);
                c7871ud1.b[c3] = j;
                c7871ud1.c[c3] = e2;
            }
            ((C9121zd1) e2).a(c7383sg1);
            c2253Vr2.a.c(c7383sg1);
            c2253Vr2 = c7383sg1;
        }
        if (!z) {
            return;
        }
        long[] jArr5 = c7871ud1.b;
        Object[] objArr = c7871ud1.c;
        long[] jArr6 = c7871ud1.a;
        int length = jArr6.length - 2;
        if (length < 0) {
            return;
        }
        int i8 = 0;
        while (true) {
            long j3 = jArr6[i8];
            if ((((~j3) << c) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i9 = 8;
                int i10 = 8 - ((~(i8 - length)) >>> 31);
                int i11 = 0;
                while (i11 < i10) {
                    if ((j3 & 255) < 128) {
                        int i12 = (i8 << 3) + i11;
                        long j4 = jArr5[i12];
                        C9121zd1 c9121zd1 = (C9121zd1) objArr[i12];
                        C2199Vd1 c2199Vd12 = c2253Vr.a;
                        int i13 = c2199Vd12.P;
                        if (i13 > 0) {
                            Object[] objArr2 = c2199Vd12.N;
                            int i14 = 0;
                            while (true) {
                                ((C7383sg1) objArr2[i14]).i(j4, c9121zd1);
                                jArr2 = jArr5;
                                z3 = true;
                                int i15 = i14 + 1;
                                if (i15 >= i13) {
                                    break;
                                }
                                i14 = i15;
                                jArr5 = jArr2;
                            }
                        } else {
                            jArr2 = jArr5;
                            z3 = true;
                        }
                        i = 8;
                    } else {
                        jArr2 = jArr5;
                        z3 = z4;
                        i = i9;
                    }
                    j3 >>= i;
                    i11++;
                    z4 = z3;
                    i9 = i;
                    jArr5 = jArr2;
                }
                jArr = jArr5;
                z2 = z4;
                if (i10 != i9) {
                    return;
                }
            } else {
                jArr = jArr5;
                z2 = z4;
            }
            if (i8 == length) {
                return;
            }
            i8++;
            z4 = z2;
            jArr5 = jArr;
            c = 7;
        }
    }

    public C7401sl g() {
        String str = ((C2645Zl) this.O) == null ? " videoSpec" : "";
        if (((C1393Nk) this.P) == null) {
            str = str.concat(" audioSpec");
        }
        if (((Integer) this.Q) == null) {
            str = AbstractC5894mj.j(str, " outputFormat");
        }
        if (str.isEmpty()) {
            return new C7401sl((C2645Zl) this.O, (C1393Nk) this.P, ((Integer) this.Q).intValue());
        }
        throw new IllegalStateException("Missing required properties:".concat(str));
    }

    public C2866ad1 h() {
        ArrayList arrayList = (ArrayList) this.Q;
        if (!arrayList.isEmpty()) {
            return new C2866ad1((C2677Zt) this.O, (C5744m71) this.P, AbstractC1013Js2.x(arrayList));
        }
        throw new IllegalStateException("Multipart body must have at least one part.".toString());
    }

    public ArrayList i() {
        ArrayList arrayList;
        synchronized (this.P) {
            List G = G();
            arrayList = new ArrayList();
            for (Object obj : G) {
                if (((C7337sV) obj).r != null) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }

    public void j(String str) {
        WorkDatabase workDatabase = (WorkDatabase) this.O;
        workDatabase.b();
        C1372Ne2 c1372Ne2 = (C1372Ne2) this.P;
        C0747He0 a = c1372Ne2.a();
        if (str == null) {
            a.B(1);
        } else {
            a.q(1, str);
        }
        workDatabase.c();
        try {
            a.d();
            workDatabase.p();
        } finally {
            workDatabase.k();
            c1372Ne2.e(a);
        }
    }

    public void l(Bundle bundle) {
        HashSet hashSet;
        String string = ((Context) this.Q).getString(R.string.androidx_startup);
        if (bundle != null) {
            try {
                HashSet hashSet2 = new HashSet();
                Iterator<String> it = bundle.keySet().iterator();
                while (true) {
                    boolean hasNext = it.hasNext();
                    hashSet = (HashSet) this.P;
                    if (!hasNext) {
                        break;
                    }
                    String next = it.next();
                    if (string.equals(bundle.getString(next, null))) {
                        Class<?> cls = Class.forName(next);
                        if (InterfaceC4449gx0.class.isAssignableFrom(cls)) {
                            hashSet.add(cls);
                        }
                    }
                }
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    o((Class) it2.next(), hashSet2);
                }
            } catch (ClassNotFoundException e) {
                throw new RuntimeException(e);
            }
        }
    }

    @Override // defpackage.InterfaceC3430ct0
    public void m(C4182ft0 c4182ft0) {
        ((InterfaceC1761Qy) this.O).k(new C1134Kx(AbstractC5894mj.s("Photo capture fail: ", c4182ft0.getMessage()), null, false));
    }

    public boolean n(C4862ib c4862ib, boolean z) {
        boolean z2;
        boolean z3;
        C2253Vr c2253Vr = (C2253Vr) this.P;
        if (!c2253Vr.a((C6553pM0) c4862ib.P, (GD0) this.O, c4862ib, z)) {
            return false;
        }
        C2199Vd1 c2199Vd1 = c2253Vr.a;
        int i = c2199Vd1.P;
        if (i > 0) {
            Object[] objArr = c2199Vd1.N;
            int i2 = 0;
            z2 = false;
            do {
                z2 = ((C7383sg1) objArr[i2]).h(c4862ib, z) || z2;
                i2++;
            } while (i2 < i);
        } else {
            z2 = false;
        }
        int i3 = c2199Vd1.P;
        if (i3 > 0) {
            Object[] objArr2 = c2199Vd1.N;
            int i4 = 0;
            z3 = false;
            do {
                z3 = ((C7383sg1) objArr2[i4]).g(c4862ib) || z3;
                i4++;
            } while (i4 < i3);
        } else {
            z3 = false;
        }
        c2253Vr.c(c4862ib);
        return z3 || z2;
    }

    public Object o(Class cls, HashSet hashSet) {
        Object obj;
        if (NP2.a()) {
            try {
                Trace.beginSection(cls.getSimpleName());
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
        if (hashSet.contains(cls)) {
            throw new IllegalStateException("Cannot initialize " + cls.getName() + ". Cycle detected.");
        }
        HashMap hashMap = (HashMap) this.O;
        if (hashMap.containsKey(cls)) {
            obj = hashMap.get(cls);
        } else {
            hashSet.add(cls);
            try {
                InterfaceC4449gx0 interfaceC4449gx0 = (InterfaceC4449gx0) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> a = interfaceC4449gx0.a();
                if (!a.isEmpty()) {
                    for (Class cls2 : a) {
                        if (!hashMap.containsKey(cls2)) {
                            o(cls2, hashSet);
                        }
                    }
                }
                obj = interfaceC4449gx0.b((Context) this.Q);
                hashSet.remove(cls);
                hashMap.put(cls, obj);
            } catch (Throwable th2) {
                throw new RuntimeException(th2);
            }
        }
        Trace.endSection();
        return obj;
    }

    @Override // defpackage.InterfaceC2269Vv
    public Object p(C2165Uv c2165Uv) {
        c2165Uv.a(new RunnableC3353ca(this, 6), AbstractC7102rY2.k());
        ((RunnableScheduledFutureC3402cm0) this.Q).N.set(c2165Uv);
        return "HandlerScheduledFuture-" + ((Callable) this.P).toString();
    }

    public String q(boolean z) {
        StringBuilder sb = (StringBuilder) this.O;
        String sb2 = sb.toString();
        StringBuilder sb3 = new StringBuilder(sb2.length());
        int length = sb2.length();
        int i = 0;
        while (true) {
            if (i >= sb2.length()) {
                break;
            }
            char charAt = sb2.charAt(i);
            if (charAt == '[') {
                AbstractC8828yS2 e = AbstractC2422Xh0.e(sb2, i, z);
                boolean z2 = e instanceof C2110Uh0;
                LinkedHashSet linkedHashSet = (LinkedHashSet) this.P;
                if (z2) {
                    C2110Uh0 c2110Uh0 = (C2110Uh0) e;
                    linkedHashSet.add(c2110Uh0.b);
                    i = AbstractC2422Xh0.a(sb2, c2110Uh0.a, sb3, (Character) this.Q);
                } else {
                    if (e.equals(C2214Vh0.b)) {
                        length = i;
                        break;
                    }
                    if (e instanceof C2006Th0) {
                        String str = ((C2006Th0) e).a;
                        if (str.length() > 0) {
                            linkedHashSet.add(str);
                        }
                        length = sb2.length();
                    } else {
                        e.equals(C2214Vh0.a);
                    }
                }
            }
            sb3.append(charAt);
            i++;
        }
        sb.setLength(0);
        if (length < sb2.length()) {
            sb.append((CharSequence) sb2, length, sb2.length());
        }
        if (sb3.length() > 0) {
            this.Q = Character.valueOf(AbstractC1564Pa2.N(sb3));
        }
        return sb3.toString();
    }

    @Override // defpackage.InterfaceC3430ct0
    public void r(C0123Be0 c0123Be0) {
        ((C3699dy) this.P).getClass();
        String concat = C3699dy.d((String) this.Q).concat(" camera se photo le li aur gallery (Pictures/Maya) me save kar di 📸");
        Uri uri = (Uri) c0123Be0.O;
        ((InterfaceC1761Qy) this.O).k(new C1134Kx(concat, uri != null ? uri.toString() : null, true));
    }

    public void s() {
        throw new IllegalStateException("FragmentManager has not been attached to a host.");
    }

    public InterfaceC2489Xy t() {
        return ((C3954ez) this.Q).N.c;
    }

    public String toString() {
        switch (this.N) {
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                StringBuilder sb = new StringBuilder(128);
                sb.append("FragmentManager{");
                sb.append(Integer.toHexString(System.identityHashCode(this)));
                sb.append(" in ");
                sb.append("null");
                sb.append("}}");
                return sb.toString();
            case 28:
                StringBuilder sb2 = new StringBuilder("NavDeepLinkRequest{");
                Uri uri = (Uri) this.O;
                if (uri != null) {
                    sb2.append(" uri=");
                    sb2.append(String.valueOf(uri));
                }
                String str = (String) this.P;
                if (str != null) {
                    sb2.append(" action=");
                    sb2.append(str);
                }
                String str2 = (String) this.Q;
                if (str2 != null) {
                    sb2.append(" mimetype=");
                    sb2.append(str2);
                }
                sb2.append(" }");
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public C8298wL0 u() {
        LocaleList localeList = LocaleList.getDefault();
        synchronized (((C5435kt0) this.Q)) {
            try {
                C8298wL0 c8298wL0 = (C8298wL0) this.P;
                if (c8298wL0 != null && localeList == ((LocaleList) this.O)) {
                    return c8298wL0;
                }
                int size = localeList.size();
                ArrayList arrayList = new ArrayList(size);
                for (int i = 0; i < size; i++) {
                    arrayList.add(new C8048vL0(localeList.get(i)));
                }
                C8298wL0 c8298wL02 = new C8298wL0(arrayList);
                this.O = localeList;
                this.P = c8298wL02;
                return c8298wL02;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public PW v() {
        return ((C3954ez) this.Q).N.a;
    }

    public C8624xe0 w() {
        return (C8624xe0) this.Q;
    }

    public C1183Lj0 x() {
        return (C1183Lj0) this.P;
    }

    public HD0 z() {
        return ((C3954ez) this.Q).N.b;
    }

    /* JADX WARN: Type inference failed for: r11v3, types: [YY1, java.lang.Object] */
    public C4526hF2(int i) {
        this.N = i;
        switch (i) {
            case 7:
                this.Q = new C5435kt0(15);
                return;
            case 8:
                this.O = new C3164bp0(16);
                ?? obj = new Object();
                obj.a = AbstractC2787aJ2.a;
                obj.b = AbstractC2787aJ2.b;
                obj.c = 0;
                this.P = obj;
                this.Q = new C5435kt0(15);
                return;
            case 9:
                return;
            case TYPE_ENUM_VALUE:
                float[] fArr = new float[MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE];
                for (int i2 = 0; i2 < 256; i2++) {
                    fArr[i2] = (float) Math.cos((i2 * (-6.283185307179586d)) / 512);
                }
                this.P = fArr;
                float[] fArr2 = new float[MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE];
                for (int i3 = 0; i3 < 256; i3++) {
                    fArr2[i3] = (float) Math.sin((i3 * (-6.283185307179586d)) / 512);
                }
                this.Q = fArr2;
                if (Integer.bitCount(512) == 1) {
                    int numberOfTrailingZeros = Integer.numberOfTrailingZeros(512);
                    int[] iArr = new int[512];
                    for (int i4 = 0; i4 < 512; i4++) {
                        iArr[i4] = Integer.reverse(i4) >>> (32 - numberOfTrailingZeros);
                    }
                    this.O = iArr;
                    return;
                }
                throw new IllegalArgumentException("FFT size must be a power of two".toString());
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                this.O = new ArrayList();
                new C7363sb1();
                new X70(this, 1);
                this.P = new AtomicInteger();
                Collections.synchronizedMap(new HashMap());
                Collections.synchronizedMap(new HashMap());
                Collections.synchronizedMap(new HashMap());
                new UG(this);
                new CopyOnWriteArrayList();
                this.Q = new Object();
                new ArrayDeque();
                new RunnableC3353ca(this, 4);
                return;
            case 21:
                this.O = new StringBuilder();
                this.P = new LinkedHashSet();
                return;
            case 27:
                String uuid = UUID.randomUUID().toString();
                C2677Zt c2677Zt = new C2677Zt(uuid.getBytes(GC.a));
                c2677Zt.P = uuid;
                this.O = c2677Zt;
                this.P = C2866ad1.f;
                this.Q = new ArrayList();
                return;
            default:
                this.O = new HashMap();
                this.P = new HashMap();
                this.Q = Y;
                return;
        }
    }

    public C4526hF2(String str, ArrayList arrayList) {
        this.N = 16;
        this.O = str;
        this.P = arrayList.isEmpty() ? AbstractC3532dI.a : arrayList;
        C0764Hi1 c0764Hi1 = new C0764Hi1();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c0764Hi1.b(20L, timeUnit);
        this.Q = AbstractC8195vw.d(c0764Hi1, 90L, timeUnit, c0764Hi1);
    }

    public C4526hF2(WorkDatabase workDatabase) {
        this.N = 0;
        this.O = workDatabase;
        new VW(workDatabase, 4);
        this.P = new C1372Ne2(workDatabase, 2);
        this.Q = new C1372Ne2(workDatabase, 3);
    }

    public C4526hF2(GD0 gd0) {
        this.N = 24;
        this.O = gd0;
        this.P = new C2253Vr(1);
        this.Q = new C7871ud1(10);
    }

    public C4526hF2(InterfaceC6231o40 interfaceC6231o40, V10 v10) {
        this.N = 17;
        this.Q = new HashMap();
        this.O = interfaceC6231o40;
        this.P = v10;
    }

    public C4526hF2(W7 w7) {
        this.N = 6;
        String b = w7.b("resultCut");
        String b2 = w7.b("resultStub");
        String b3 = w7.b("photoGone");
        this.O = b;
        this.P = b2;
        this.Q = b3;
    }

    public C4526hF2(View view) {
        this.N = 25;
        this.O = view;
        this.P = AbstractC3102bZ2.d(new C8461x(this, 29));
        this.Q = new C2258Vs0(view);
    }

    public C4526hF2(C3954ez c3954ez) {
        this.N = 12;
        this.Q = c3954ez;
        this.O = new CP(this, 15);
    }

    /* JADX WARN: Type inference failed for: r6v29 */
    /* JADX WARN: Type inference failed for: r6v30, types: [java.lang.Throwable, android.app.Notification$BubbleMetadata] */
    /* JADX WARN: Type inference failed for: r6v31 */
    public C4526hF2(C6888qh1 c6888qh1) {
        ?? r6;
        Bundle bundle;
        Bundle[] bundleArr;
        ArrayList arrayList;
        int i;
        ArrayList arrayList2;
        Bundle bundle2;
        int i2;
        this.N = 29;
        new ArrayList();
        this.Q = new Bundle();
        this.P = c6888qh1;
        Context context = c6888qh1.a;
        Notification.Builder a = AbstractC8137vh1.a(context, c6888qh1.s);
        this.O = a;
        Notification notification = c6888qh1.v;
        int i3 = 0;
        a.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(c6888qh1.e).setContentText(c6888qh1.f).setContentInfo(null).setContentIntent(c6888qh1.g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setNumber(c6888qh1.i).setProgress(0, 0, false);
        IconCompat iconCompat = c6888qh1.h;
        AbstractC7637th1.b(a, iconCompat == null ? null : AbstractC0179Bs0.c(iconCompat, context));
        a.setSubText(c6888qh1.m).setUsesChronometer(false).setPriority(c6888qh1.j);
        Iterator it = c6888qh1.b.iterator();
        while (it.hasNext()) {
            C6638ph1 c6638ph1 = (C6638ph1) it.next();
            if (c6638ph1.b == null && (i2 = c6638ph1.h) != 0) {
                c6638ph1.b = IconCompat.a(i2);
            }
            IconCompat iconCompat2 = c6638ph1.b;
            Notification.Action.Builder a2 = AbstractC7637th1.a(iconCompat2 != null ? AbstractC0179Bs0.c(iconCompat2, null) : null, c6638ph1.i, c6638ph1.j);
            QI1[] qi1Arr = c6638ph1.c;
            if (qi1Arr != null) {
                int length = qi1Arr.length;
                RemoteInput[] remoteInputArr = new RemoteInput[length];
                if (qi1Arr.length > 0) {
                    QI1 qi1 = qi1Arr[0];
                    throw null;
                }
                for (int i4 = 0; i4 < length; i4++) {
                    AbstractC7137rh1.c(a2, remoteInputArr[i4]);
                }
            }
            Bundle bundle3 = c6638ph1.a;
            if (bundle3 != null) {
                bundle2 = new Bundle(bundle3);
            } else {
                bundle2 = new Bundle();
            }
            boolean z = c6638ph1.d;
            bundle2.putBoolean("android.support.allowGeneratedReplies", z);
            int i5 = Build.VERSION.SDK_INT;
            AbstractC7887uh1.a(a2, z);
            int i6 = c6638ph1.f;
            bundle2.putInt("android.support.action.semanticAction", i6);
            if (i5 >= 28) {
                AbstractC8387wh1.b(a2, i6);
            }
            if (i5 >= 29) {
                AbstractC8637xh1.c(a2, c6638ph1.g);
            }
            if (i5 >= 31) {
                AbstractC8887yh1.a(a2, c6638ph1.k);
            }
            bundle2.putBoolean("android.support.action.showsUserInterface", c6638ph1.e);
            AbstractC7137rh1.b(a2, bundle2);
            AbstractC7137rh1.a((Notification.Builder) this.O, AbstractC7137rh1.d(a2));
        }
        Bundle bundle4 = c6888qh1.p;
        if (bundle4 != null) {
            ((Bundle) this.Q).putAll(bundle4);
        }
        int i7 = Build.VERSION.SDK_INT;
        ((Notification.Builder) this.O).setShowWhen(c6888qh1.k);
        AbstractC7137rh1.i((Notification.Builder) this.O, c6888qh1.n);
        AbstractC7137rh1.g((Notification.Builder) this.O, null);
        AbstractC7137rh1.j((Notification.Builder) this.O, null);
        AbstractC7137rh1.h((Notification.Builder) this.O, false);
        AbstractC7387sh1.b((Notification.Builder) this.O, c6888qh1.o);
        AbstractC7387sh1.c((Notification.Builder) this.O, 0);
        AbstractC7387sh1.f((Notification.Builder) this.O, c6888qh1.q);
        AbstractC7387sh1.d((Notification.Builder) this.O, c6888qh1.r);
        AbstractC7387sh1.e((Notification.Builder) this.O, notification.sound, notification.audioAttributes);
        ArrayList arrayList3 = c6888qh1.x;
        ArrayList arrayList4 = c6888qh1.c;
        if (i7 < 28) {
            if (arrayList4 == null) {
                arrayList2 = null;
            } else {
                arrayList2 = new ArrayList(arrayList4.size());
                Iterator it2 = arrayList4.iterator();
                if (it2.hasNext()) {
                    AbstractC8232w42.l(it2.next());
                    throw null;
                }
            }
            if (arrayList2 != null) {
                if (arrayList3 == null) {
                    arrayList3 = arrayList2;
                } else {
                    C5890mi c5890mi = new C5890mi(arrayList3.size() + arrayList2.size());
                    c5890mi.addAll(arrayList2);
                    c5890mi.addAll(arrayList3);
                    arrayList3 = new ArrayList(c5890mi);
                }
            }
        }
        if (arrayList3 != null && !arrayList3.isEmpty()) {
            Iterator it3 = arrayList3.iterator();
            while (it3.hasNext()) {
                AbstractC7387sh1.a((Notification.Builder) this.O, (String) it3.next());
            }
        }
        ArrayList arrayList5 = c6888qh1.d;
        if (arrayList5.size() > 0) {
            if (c6888qh1.p == null) {
                c6888qh1.p = new Bundle();
            }
            Bundle bundle5 = c6888qh1.p.getBundle("android.car.EXTENSIONS");
            bundle5 = bundle5 == null ? new Bundle() : bundle5;
            Bundle bundle6 = new Bundle(bundle5);
            Bundle bundle7 = new Bundle();
            int i8 = 0;
            while (i8 < arrayList5.size()) {
                String num = Integer.toString(i8);
                C6638ph1 c6638ph12 = (C6638ph1) arrayList5.get(i8);
                Bundle bundle8 = new Bundle();
                if (c6638ph12.b == null && (i = c6638ph12.h) != 0) {
                    c6638ph12.b = IconCompat.a(i);
                }
                IconCompat iconCompat3 = c6638ph12.b;
                bundle8.putInt("icon", iconCompat3 != null ? iconCompat3.b() : i3);
                bundle8.putCharSequence("title", c6638ph12.i);
                bundle8.putParcelable("actionIntent", c6638ph12.j);
                Bundle bundle9 = c6638ph12.a;
                if (bundle9 != null) {
                    bundle = new Bundle(bundle9);
                } else {
                    bundle = new Bundle();
                }
                bundle.putBoolean("android.support.allowGeneratedReplies", c6638ph12.d);
                bundle8.putBundle("extras", bundle);
                QI1[] qi1Arr2 = c6638ph12.c;
                if (qi1Arr2 == null) {
                    arrayList = arrayList5;
                    bundleArr = null;
                } else {
                    bundleArr = new Bundle[qi1Arr2.length];
                    arrayList = arrayList5;
                    if (qi1Arr2.length > 0) {
                        QI1 qi12 = qi1Arr2[0];
                        new Bundle();
                        throw null;
                    }
                }
                bundle8.putParcelableArray("remoteInputs", bundleArr);
                bundle8.putBoolean("showsUserInterface", c6638ph12.e);
                bundle8.putInt("semanticAction", c6638ph12.f);
                bundle7.putBundle(num, bundle8);
                i8++;
                arrayList5 = arrayList;
                i3 = 0;
            }
            bundle5.putBundle("invisible_actions", bundle7);
            bundle6.putBundle("invisible_actions", bundle7);
            if (c6888qh1.p == null) {
                c6888qh1.p = new Bundle();
            }
            c6888qh1.p.putBundle("android.car.EXTENSIONS", bundle5);
            ((Bundle) this.Q).putBundle("android.car.EXTENSIONS", bundle6);
        }
        int i9 = Build.VERSION.SDK_INT;
        ((Notification.Builder) this.O).setExtras(c6888qh1.p);
        AbstractC7887uh1.e((Notification.Builder) this.O, null);
        AbstractC8137vh1.b((Notification.Builder) this.O, 0);
        AbstractC8137vh1.e((Notification.Builder) this.O, null);
        AbstractC8137vh1.f((Notification.Builder) this.O, null);
        AbstractC8137vh1.g((Notification.Builder) this.O, c6888qh1.t);
        AbstractC8137vh1.d((Notification.Builder) this.O, 0);
        if (TextUtils.isEmpty(c6888qh1.s)) {
            r6 = 0;
        } else {
            r6 = 0;
            ((Notification.Builder) this.O).setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
        }
        if (i9 >= 28) {
            Iterator it4 = arrayList4.iterator();
            if (it4.hasNext()) {
                AbstractC8232w42.l(it4.next());
                throw r6;
            }
        }
        if (i9 >= 29) {
            AbstractC8637xh1.a((Notification.Builder) this.O, c6888qh1.u);
            AbstractC8637xh1.b((Notification.Builder) this.O, r6);
        }
        if (c6888qh1.w) {
            ((C6888qh1) this.P).getClass();
            ((Notification.Builder) this.O).setVibrate(null);
            ((Notification.Builder) this.O).setSound(null);
            int i10 = notification.defaults & (-4);
            notification.defaults = i10;
            ((Notification.Builder) this.O).setDefaults(i10);
            ((C6888qh1) this.P).getClass();
            if (TextUtils.isEmpty(null)) {
                AbstractC7137rh1.g((Notification.Builder) this.O, "silent");
            }
            AbstractC8137vh1.d((Notification.Builder) this.O, 1);
        }
    }

    public C4526hF2(Context context, int i) {
        this.N = i;
        switch (i) {
            case 3:
                File file = new File(context.getFilesDir(), "msa");
                file.mkdirs();
                this.O = new File(file, "decisions.json");
                this.P = new Object();
                return;
            case 4:
                File file2 = new File(context.getFilesDir(), "wiki");
                this.O = file2;
                this.P = new File(file2, "index.json");
                this.Q = new Object();
                return;
            case 26:
                this.O = context;
                this.P = (WindowManager) context.getSystemService("window");
                return;
            default:
                this.Q = context.getApplicationContext();
                this.P = new HashSet();
                this.O = new HashMap();
                return;
        }
    }

    public C4526hF2(InterfaceC6231o40 interfaceC6231o40) {
        this.N = 2;
        C0574Fn c0574Fn = T;
        this.Q = new HashMap();
        this.O = interfaceC6231o40;
        this.P = c0574Fn;
    }

    public C4526hF2(C1476Oe2 c1476Oe2, C7562tO2 c7562tO2, InterfaceC4225g30 interfaceC4225g30, Set set) {
        this.N = 18;
        this.O = c7562tO2;
        this.P = c1476Oe2;
        this.Q = interfaceC4225g30;
        if (set.isEmpty()) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            int[] iArr = (int[]) it.next();
            String str = new String(iArr, 0, iArr.length);
            H(str, 0, str.length(), 1, true, new C5366kc(str));
        }
    }

    public C4526hF2(RunnableScheduledFutureC3402cm0 runnableScheduledFutureC3402cm0, Handler handler, Callable callable) {
        this.N = 22;
        this.Q = runnableScheduledFutureC3402cm0;
        this.O = handler;
        this.P = callable;
    }

    public C4526hF2(InterfaceC0439Ef0 interfaceC0439Ef0) {
        this.N = 23;
        C0995Jo0 c0995Jo0 = C0995Jo0.W;
        int i = AbstractC2604Za2.a;
        this.O = interfaceC0439Ef0;
        this.P = c0995Jo0;
        this.Q = new Object();
    }
}
