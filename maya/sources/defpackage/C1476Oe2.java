package defpackage;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Typeface;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.MediaMuxer;
import android.net.Uri;
import android.util.Range;
import android.util.Size;
import androidx.security.crypto.MasterKey;
import androidx.work.impl.WorkDatabase;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.io.File;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: Oe2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1476Oe2 implements W30, InterfaceC0809Ht2 {
    public static final C2566Yr0 S = new Object();
    public static volatile C1476Oe2 T;
    public final /* synthetic */ int N;
    public Object O;
    public Object P;
    public Object Q;
    public Object R;

    public /* synthetic */ C1476Oe2(int i) {
        this.N = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0079 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Serializable A(CS cs) {
        C6877qe2 c6877qe2;
        EnumC7579tT enumC7579tT;
        int i;
        C1476Oe2 c1476Oe2;
        Object w;
        int i2;
        try {
            if (cs instanceof C6877qe2) {
                c6877qe2 = (C6877qe2) cs;
                int i3 = c6877qe2.U;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    c6877qe2.U = i3 - Integer.MIN_VALUE;
                    Object obj = c6877qe2.S;
                    enumC7579tT = EnumC7579tT.N;
                    i = c6877qe2.U;
                    if (i != 0) {
                        LX2.c(obj);
                        if (!((C4971j2) this.O).i()) {
                            return new C1727Qp1(new Integer(0), new Integer(0));
                        }
                        c6877qe2.Q = this;
                        c6877qe2.U = 1;
                        obj = x(c6877qe2);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c1476Oe2 = this;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            i2 = c6877qe2.R;
                            LX2.c(obj);
                            return new C1727Qp1(new Integer(i2), new Integer(((Number) obj).intValue()));
                        }
                        c1476Oe2 = c6877qe2.Q;
                        LX2.c(obj);
                    }
                    int intValue = ((Number) obj).intValue();
                    c6877qe2.Q = null;
                    c6877qe2.R = intValue;
                    c6877qe2.U = 2;
                    w = c1476Oe2.w(c6877qe2);
                    if (w != enumC7579tT) {
                        return enumC7579tT;
                    }
                    i2 = intValue;
                    obj = w;
                    return new C1727Qp1(new Integer(i2), new Integer(((Number) obj).intValue()));
                }
            }
            if (i != 0) {
            }
            int intValue2 = ((Number) obj).intValue();
            c6877qe2.Q = null;
            c6877qe2.R = intValue2;
            c6877qe2.U = 2;
            w = c1476Oe2.w(c6877qe2);
            if (w != enumC7579tT) {
            }
        } catch (Exception e) {
            e.getMessage();
            return new C1727Qp1(new Integer(0), new Integer(0));
        }
        c6877qe2 = new C6877qe2(this, cs);
        Object obj2 = c6877qe2.S;
        enumC7579tT = EnumC7579tT.N;
        i = c6877qe2.U;
    }

    @Override // defpackage.InterfaceC0601Ft2
    public long b(AbstractC7869ud abstractC7869ud, AbstractC7869ud abstractC7869ud2, AbstractC7869ud abstractC7869ud3) {
        Iterator it = BU2.v(0, abstractC7869ud.b()).iterator();
        long j = 0;
        while (((C8954yy0) it).P) {
            int a = ((AbstractC7704ty0) it).a();
            j = Math.max(j, ((InterfaceC8119vd) this.O).get(a).b(abstractC7869ud.a(a), abstractC7869ud2.a(a), abstractC7869ud3.a(a)));
        }
        return j;
    }

    @Override // defpackage.W30
    public void c(O30 o30) {
        EF1 ef1 = (EF1) this.R;
        if (ef1.Z == 3) {
            o30.close();
            throw new AssertionError("Audio is not enabled but audio encoded data is being produced.");
        }
        MediaMuxer mediaMuxer = ef1.y;
        C0358Dl c0358Dl = (C0358Dl) this.Q;
        if (mediaMuxer == null) {
            if (!ef1.o) {
                ef1.Q.b(new C2153Us(o30));
                if (ef1.P != null) {
                    ef1.A(c0358Dl);
                }
            }
            o30.close();
            return;
        }
        try {
            ef1.H(o30, c0358Dl);
            o30.close();
        } catch (Throwable th) {
            try {
                o30.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // defpackage.W30
    public void d(N2 n2) {
        ((EF1) this.R).E = n2;
    }

    public C1289Mk e() {
        String str = ((Integer) this.O) == null ? " audioSource" : "";
        if (((Integer) this.P) == null) {
            str = str.concat(" sampleRate");
        }
        if (((Integer) this.Q) == null) {
            str = AbstractC5894mj.j(str, " channelCount");
        }
        if (((Integer) this.R) == null) {
            str = AbstractC5894mj.j(str, " audioFormat");
        }
        if (!str.isEmpty()) {
            throw new IllegalStateException("Missing required properties:".concat(str));
        }
        int intValue = ((Integer) this.O).intValue();
        int intValue2 = ((Integer) this.P).intValue();
        int intValue3 = ((Integer) this.Q).intValue();
        int intValue4 = ((Integer) this.R).intValue();
        C1289Mk c1289Mk = new C1289Mk(intValue, intValue2, intValue3, intValue4);
        String str2 = intValue == -1 ? " audioSource" : "";
        if (intValue2 <= 0) {
            str2 = str2.concat(" sampleRate");
        }
        if (intValue3 <= 0) {
            str2 = AbstractC5894mj.j(str2, " channelCount");
        }
        if (intValue4 == -1) {
            str2 = AbstractC5894mj.j(str2, " audioFormat");
        }
        if (str2.isEmpty()) {
            return c1289Mk;
        }
        throw new IllegalArgumentException("Required settings missing or non-positive:".concat(str2));
    }

    public C1086Kl g() {
        String str = ((Size) this.O) == null ? " resolution" : "";
        if (((V10) this.P) == null) {
            str = str.concat(" dynamicRange");
        }
        if (((Range) this.Q) == null) {
            str = AbstractC5894mj.j(str, " expectedFrameRateRange");
        }
        if (str.isEmpty()) {
            return new C1086Kl((Size) this.O, (V10) this.P, (Range) this.Q, (InterfaceC5814mP) this.R);
        }
        throw new IllegalStateException("Missing required properties:".concat(str));
    }

    @Override // defpackage.W30
    public void h(N30 n30) {
        if (((EF1) this.R).R == null) {
            ((PQ) this.P).a(n30);
        }
    }

    @Override // defpackage.W30
    public void i() {
        ((C2165Uv) this.O).b(null);
    }

    public C2645Zl j() {
        String str = ((WW) this.O) == null ? " qualitySelector" : "";
        if (((Range) this.P) == null) {
            str = str.concat(" frameRate");
        }
        if (((Range) this.Q) == null) {
            str = AbstractC5894mj.j(str, " bitrate");
        }
        if (((Integer) this.R) == null) {
            str = AbstractC5894mj.j(str, " aspectRatio");
        }
        if (str.isEmpty()) {
            return new C2645Zl((WW) this.O, (Range) this.P, (Range) this.Q, ((Integer) this.R).intValue());
        }
        throw new IllegalStateException("Missing required properties:".concat(str));
    }

    public void k() {
        ((BY) this.R).a();
        ((InterfaceC1974Sz0) this.Q).g(null);
        ((C5004jA0) ((ML) this.P)).g(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object l(CS cs) {
        GU gu;
        int i;
        C1476Oe2 c1476Oe2;
        AU au;
        if (cs instanceof GU) {
            gu = (GU) cs;
            int i2 = gu.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                gu.T = i2 - Integer.MIN_VALUE;
                Object obj = gu.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = gu.T;
                if (i != 0) {
                    LX2.c(obj);
                    List list = (List) this.Q;
                    C4838iV c4838iV = (C4838iV) this.R;
                    if (list == null || list.isEmpty()) {
                        gu.Q = this;
                        gu.T = 1;
                        obj = C4838iV.e(c4838iV, false, gu);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c1476Oe2 = this;
                        au = (AU) obj;
                    } else {
                        C4103fZ1 f = c4838iV.f();
                        JU ju = new JU(c4838iV, this, null);
                        gu.Q = this;
                        gu.T = 2;
                        obj = f.b(ju, gu);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c1476Oe2 = this;
                        au = (AU) obj;
                    }
                } else if (i == 1) {
                    c1476Oe2 = gu.Q;
                    LX2.c(obj);
                    au = (AU) obj;
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c1476Oe2 = gu.Q;
                    LX2.c(obj);
                    au = (AU) obj;
                }
                ((C4838iV) c1476Oe2.R).T.G(au);
                return C0589Fq2.a;
            }
        }
        gu = new GU(this, cs);
        Object obj2 = gu.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = gu.T;
        if (i != 0) {
        }
        ((C4838iV) c1476Oe2.R).T.G(au);
        return C0589Fq2.a;
    }

    @Override // defpackage.InterfaceC0601Ft2
    public AbstractC7869ud m(long j, AbstractC7869ud abstractC7869ud, AbstractC7869ud abstractC7869ud2, AbstractC7869ud abstractC7869ud3) {
        if (((AbstractC7869ud) this.Q) == null) {
            this.Q = abstractC7869ud3.c();
        }
        AbstractC7869ud abstractC7869ud4 = (AbstractC7869ud) this.Q;
        if (abstractC7869ud4 == null) {
            abstractC7869ud4 = null;
        }
        int b = abstractC7869ud4.b();
        for (int i = 0; i < b; i++) {
            AbstractC7869ud abstractC7869ud5 = (AbstractC7869ud) this.Q;
            if (abstractC7869ud5 == null) {
                abstractC7869ud5 = null;
            }
            abstractC7869ud5.e(((InterfaceC8119vd) this.O).get(i).d(abstractC7869ud.a(i), abstractC7869ud2.a(i), abstractC7869ud3.a(i), j), i);
        }
        AbstractC7869ud abstractC7869ud6 = (AbstractC7869ud) this.Q;
        if (abstractC7869ud6 == null) {
            return null;
        }
        return abstractC7869ud6;
    }

    @Override // defpackage.InterfaceC0601Ft2
    public AbstractC7869ud o(long j, AbstractC7869ud abstractC7869ud, AbstractC7869ud abstractC7869ud2, AbstractC7869ud abstractC7869ud3) {
        if (((AbstractC7869ud) this.P) == null) {
            this.P = abstractC7869ud.c();
        }
        AbstractC7869ud abstractC7869ud4 = (AbstractC7869ud) this.P;
        if (abstractC7869ud4 == null) {
            abstractC7869ud4 = null;
        }
        int b = abstractC7869ud4.b();
        for (int i = 0; i < b; i++) {
            AbstractC7869ud abstractC7869ud5 = (AbstractC7869ud) this.P;
            if (abstractC7869ud5 == null) {
                abstractC7869ud5 = null;
            }
            abstractC7869ud5.e(((InterfaceC8119vd) this.O).get(i).c(abstractC7869ud.a(i), abstractC7869ud2.a(i), abstractC7869ud3.a(i), j), i);
        }
        AbstractC7869ud abstractC7869ud6 = (AbstractC7869ud) this.P;
        if (abstractC7869ud6 == null) {
            return null;
        }
        return abstractC7869ud6;
    }

    @Override // defpackage.InterfaceC0601Ft2
    public AbstractC7869ud p(AbstractC7869ud abstractC7869ud, AbstractC7869ud abstractC7869ud2, AbstractC7869ud abstractC7869ud3) {
        if (((AbstractC7869ud) this.R) == null) {
            this.R = abstractC7869ud3.c();
        }
        AbstractC7869ud abstractC7869ud4 = (AbstractC7869ud) this.R;
        if (abstractC7869ud4 == null) {
            abstractC7869ud4 = null;
        }
        int b = abstractC7869ud4.b();
        for (int i = 0; i < b; i++) {
            AbstractC7869ud abstractC7869ud5 = (AbstractC7869ud) this.R;
            if (abstractC7869ud5 == null) {
                abstractC7869ud5 = null;
            }
            abstractC7869ud5.e(((InterfaceC8119vd) this.O).get(i).e(abstractC7869ud.a(i), abstractC7869ud2.a(i), abstractC7869ud3.a(i)), i);
        }
        AbstractC7869ud abstractC7869ud6 = (AbstractC7869ud) this.R;
        if (abstractC7869ud6 == null) {
            return null;
        }
        return abstractC7869ud6;
    }

    public Size[] q(int i) {
        HashMap hashMap = (HashMap) this.Q;
        if (hashMap.containsKey(Integer.valueOf(i))) {
            if (((Size[]) hashMap.get(Integer.valueOf(i))) == null) {
                return null;
            }
            return (Size[]) ((Size[]) hashMap.get(Integer.valueOf(i))).clone();
        }
        Size[] outputSizes = ((StreamConfigurationMap) ((C2258Vs0) this.O).O).getOutputSizes(i);
        if (outputSizes == null || outputSizes.length == 0) {
            return outputSizes;
        }
        Size[] c = ((WW) this.P).c(outputSizes, i);
        hashMap.put(Integer.valueOf(i), c);
        return (Size[]) c.clone();
    }

    public C1268Me2 r(SE2 se2) {
        C2798aM1 g = C2798aM1.g(2, "SELECT * FROM SystemIdInfo WHERE work_spec_id=? AND generation=?");
        String str = se2.a;
        if (str == null) {
            g.B(1);
        } else {
            g.q(1, str);
        }
        g.b0(2, se2.b);
        WorkDatabase workDatabase = (WorkDatabase) this.O;
        workDatabase.b();
        C1268Me2 c1268Me2 = null;
        String string = null;
        Cursor n = workDatabase.n(g, null);
        try {
            int g2 = ZE2.g(n, "work_spec_id");
            int g3 = ZE2.g(n, "generation");
            int g4 = ZE2.g(n, "system_id");
            if (n.moveToFirst()) {
                if (!n.isNull(g2)) {
                    string = n.getString(g2);
                }
                c1268Me2 = new C1268Me2(string, n.getInt(g3), n.getInt(g4));
            }
            return c1268Me2;
        } finally {
            n.close();
            g.m();
        }
    }

    public AbstractC7869ud s(long j, AbstractC7869ud abstractC7869ud, AbstractC7869ud abstractC7869ud2) {
        if (((AbstractC7869ud) this.Q) == null) {
            this.Q = abstractC7869ud.c();
        }
        AbstractC7869ud abstractC7869ud3 = (AbstractC7869ud) this.Q;
        if (abstractC7869ud3 == null) {
            abstractC7869ud3 = null;
        }
        int b = abstractC7869ud3.b();
        for (int i = 0; i < b; i++) {
            AbstractC7869ud abstractC7869ud4 = (AbstractC7869ud) this.Q;
            if (abstractC7869ud4 == null) {
                abstractC7869ud4 = null;
            }
            abstractC7869ud.getClass();
            long j2 = j / 1000000;
            C8862yb0 a = ((C9112zb0) ((C0123Be0) this.O).O).a(abstractC7869ud2.a(i));
            long j3 = a.c;
            abstractC7869ud4.e((((Math.signum(a.a) * AbstractC2497Ya.a(j3 > 0 ? ((float) j2) / ((float) j3) : 1.0f).b) * a.b) / ((float) j3)) * 1000.0f, i);
        }
        AbstractC7869ud abstractC7869ud5 = (AbstractC7869ud) this.Q;
        if (abstractC7869ud5 == null) {
            return null;
        }
        return abstractC7869ud5;
    }

    public long[] t(String str, List list) {
        C0377Dp2 c0377Dp2 = (C0377Dp2) this.O;
        int[] a = c0377Dp2.a(str);
        if (a.length == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList(MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE);
        arrayList.add(0);
        Y2 y2 = (Y2) this.P;
        for (C8670xp2 c8670xp2 : SK.m0(y2.a, list)) {
            int[] a2 = c0377Dp2.a(c8670xp2.b);
            if (a2.length != 0) {
                for (int i : (int[]) (c8670xp2.a ? this.Q : this.R)) {
                    arrayList.add(Integer.valueOf(i));
                }
                int length = a2.length;
                for (int max = Math.max(0, a2.length - y2.b); max < length; max++) {
                    arrayList.add(Integer.valueOf(a2[max]));
                }
                arrayList.add(2);
            }
        }
        arrayList.add(2);
        int min = Math.min(a.length, y2.c);
        for (int i2 = 0; i2 < min; i2++) {
            arrayList.add(Integer.valueOf(a[i2]));
        }
        arrayList.add(2);
        int size = arrayList.size();
        long[] jArr = new long[size];
        for (int i3 = 0; i3 < size; i3++) {
            jArr[i3] = ((Number) arrayList.get(i3)).intValue();
        }
        return jArr;
    }

    public String toString() {
        switch (this.N) {
            case 9:
                return "OutputFileOptions{mFile=null, mContentResolver=" + ((ContentResolver) this.O) + ", mSaveCollection=" + ((Uri) this.P) + ", mContentValues=" + ((ContentValues) this.Q) + ", mOutputStream=null, mMetadata=" + ((C3180bt0) this.R) + "}";
            default:
                return super.toString();
        }
    }

    public void u(C1268Me2 c1268Me2) {
        WorkDatabase workDatabase = (WorkDatabase) this.O;
        workDatabase.b();
        workDatabase.c();
        try {
            ((VW) this.P).g(c1268Me2);
            workDatabase.p();
        } finally {
            workDatabase.k();
        }
    }

    public JSONObject v() {
        synchronized (this.R) {
            try {
                try {
                    String str = T03.c((File) this.Q, C7002r92.b0).a;
                    if (str != null) {
                        JSONObject jSONObject = new JSONObject(str);
                        if (!jSONObject.has("known")) {
                            jSONObject.put("known", new JSONObject());
                        }
                        if (!jSONObject.has("last_pull_ts")) {
                            jSONObject.put("last_pull_ts", 0.0d);
                        }
                        return jSONObject;
                    }
                } catch (Exception e) {
                    e.getMessage();
                }
                return new JSONObject().put("last_pull_ts", 0.0d).put("known", new JSONObject());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object w(CS cs) {
        C6377oe2 c6377oe2;
        int i;
        JSONObject v;
        C1476Oe2 c1476Oe2;
        double d;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        int i2;
        C1476Oe2 c1476Oe22;
        boolean z;
        if (cs instanceof C6377oe2) {
            c6377oe2 = (C6377oe2) cs;
            int i3 = c6377oe2.V;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c6377oe2.V = i3 - Integer.MIN_VALUE;
                Object obj = c6377oe2.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c6377oe2.V;
                String str = "last_pull_ts";
                if (i != 0) {
                    LX2.c(obj);
                    v = v();
                    double optDouble = v.optDouble("last_pull_ts", 0.0d);
                    c6377oe2.Q = this;
                    c6377oe2.R = v;
                    c6377oe2.S = optDouble;
                    c6377oe2.V = 1;
                    C3841eW2 c3841eW2 = C4971j2.f;
                    C4971j2 c4971j2 = (C4971j2) this.O;
                    c4971j2.getClass();
                    obj = KX2.h(AbstractC7349sY.b, new R1(c4971j2, "GET", "/sync/facts?since=" + optDouble, null, null), c6377oe2);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c1476Oe2 = this;
                    d = optDouble;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    d = c6377oe2.S;
                    v = c6377oe2.R;
                    c1476Oe2 = c6377oe2.Q;
                    LX2.c(obj);
                }
                jSONObject = (JSONObject) obj;
                if (jSONObject != null) {
                    return new Integer(0);
                }
                JSONObject jSONObject3 = v.getJSONObject("known");
                ArrayList arrayList = new ArrayList();
                HashSet hashSet = new HashSet();
                JSONArray optJSONArray = jSONObject.optJSONArray("facts");
                if (optJSONArray == null) {
                    optJSONArray = new JSONArray();
                }
                int length = optJSONArray.length();
                int i4 = 0;
                while (i4 < length) {
                    JSONObject jSONObject4 = optJSONArray.getJSONObject(i4);
                    String optString = jSONObject4.optString("fact_id");
                    JSONObject jSONObject5 = jSONObject;
                    JSONArray jSONArray = optJSONArray;
                    int i5 = length;
                    double optDouble2 = jSONObject4.optDouble("updated_at", 0.0d);
                    String str2 = str;
                    double d2 = d;
                    double optDouble3 = jSONObject4.optDouble("created_at", 0.0d);
                    if (jSONObject4.optBoolean("deleted", false)) {
                        Long l = AbstractC2292Wa2.l(optString);
                        if (l != null) {
                            jSONObject2 = v;
                            hashSet.add(new Long(l.longValue()));
                        } else {
                            jSONObject2 = v;
                        }
                        jSONObject3.put(optString, new JSONObject().put("updated_at", optDouble2).put("created_at", optDouble3).put("deleted", true));
                    } else {
                        jSONObject2 = v;
                        Long l2 = AbstractC2292Wa2.l(optString);
                        if (l2 != null) {
                            long longValue = l2.longValue();
                            String optString2 = jSONObject4.optString("text");
                            String optString3 = jSONObject4.optString("category", "general");
                            i2 = i4;
                            c1476Oe22 = c1476Oe2;
                            arrayList.add(new O71(longValue, optString2, optString3.length() == 0 ? "general" : optString3, (long) (1000 * optDouble3), jSONObject4.optString("source", ""), null, 0, null, 0L, 0L, 0, null, 0L, null, 262112));
                            z = false;
                            JSONObject put = new JSONObject().put("updated_at", optDouble2).put("created_at", optDouble3).put("deleted", false);
                            long j = -3750763034362895579L;
                            for (int i6 = 0; i6 < AbstractC3830eU.j(((O71) SK.S(arrayList)).b, "\u001f", ((O71) SK.S(arrayList)).c).length(); i6++) {
                                j = (j ^ r2.charAt(i6)) * 1099511628211L;
                            }
                            jSONObject3.put(optString, put.put("fp", Long.toHexString(j)));
                            i4 = i2 + 1;
                            c1476Oe2 = c1476Oe22;
                            jSONObject = jSONObject5;
                            str = str2;
                            optJSONArray = jSONArray;
                            length = i5;
                            d = d2;
                            v = jSONObject2;
                        }
                    }
                    i2 = i4;
                    c1476Oe22 = c1476Oe2;
                    z = false;
                    i4 = i2 + 1;
                    c1476Oe2 = c1476Oe22;
                    jSONObject = jSONObject5;
                    str = str2;
                    optJSONArray = jSONArray;
                    length = i5;
                    d = d2;
                    v = jSONObject2;
                }
                JSONObject jSONObject6 = jSONObject;
                int c = ((Z71) c1476Oe2.P).c(arrayList, hashSet);
                v.put(str, jSONObject6.optDouble("server_ts", d));
                synchronized (c1476Oe2.R) {
                    AbstractC4084fU2.j((File) c1476Oe2.Q, v.toString());
                }
                return new Integer(c);
            }
        }
        c6377oe2 = new C6377oe2(this, cs);
        Object obj2 = c6377oe2.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c6377oe2.V;
        String str3 = "last_pull_ts";
        if (i != 0) {
        }
        jSONObject = (JSONObject) obj2;
        if (jSONObject != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object x(CS cs) {
        C6627pe2 c6627pe2;
        int i;
        String str;
        String str2;
        JSONObject jSONObject;
        C5877me2 c5877me2;
        C1476Oe2 c1476Oe2;
        JSONObject jSONObject2;
        if (cs instanceof C6627pe2) {
            c6627pe2 = (C6627pe2) cs;
            int i2 = c6627pe2.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c6627pe2.V = i2 - Integer.MIN_VALUE;
                Object obj = c6627pe2.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c6627pe2.V;
                String str3 = "fp";
                String str4 = "known";
                String str5 = "updated_at";
                if (i != 0) {
                    LX2.c(obj);
                    JSONObject v = v();
                    JSONObject jSONObject3 = v.getJSONObject("known");
                    double currentTimeMillis = System.currentTimeMillis() / 1000.0d;
                    List s = ((Z71) this.P).s();
                    HashMap hashMap = new HashMap();
                    Iterator<String> keys = jSONObject3.keys();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        Iterator<String> it = keys;
                        JSONObject optJSONObject = jSONObject3.optJSONObject(next);
                        if (optJSONObject == null) {
                            keys = it;
                        } else {
                            JSONObject jSONObject4 = jSONObject3;
                            EnumC7579tT enumC7579tT2 = enumC7579tT;
                            JSONObject jSONObject5 = v;
                            hashMap.put(next, new C5627le2(optJSONObject.optDouble("updated_at", 0.0d), optJSONObject.optDouble("created_at", 0.0d), optJSONObject.optBoolean("deleted", false), optJSONObject.has("fp") ? optJSONObject.optString("fp") : null));
                            keys = it;
                            jSONObject3 = jSONObject4;
                            enumC7579tT = enumC7579tT2;
                            v = jSONObject5;
                        }
                    }
                    EnumC7579tT enumC7579tT3 = enumC7579tT;
                    JSONObject jSONObject6 = v;
                    HashMap hashMap2 = new HashMap(hashMap);
                    ArrayList arrayList = new ArrayList();
                    HashSet hashSet = new HashSet(s.size());
                    Iterator it2 = s.iterator();
                    while (it2.hasNext()) {
                        O71 o71 = (O71) it2.next();
                        String str6 = str3;
                        String str7 = str4;
                        long j = o71.a;
                        if (j != 0) {
                            String valueOf = String.valueOf(j);
                            hashSet.add(valueOf);
                            C6627pe2 c6627pe22 = c6627pe2;
                            double d = o71.d / 1000.0d;
                            Iterator it3 = it2;
                            String str8 = o71.b + "\u001f" + o71.c;
                            int length = str8.length();
                            long j2 = -3750763034362895579L;
                            int i3 = 0;
                            while (i3 < length) {
                                j2 = (j2 ^ str8.charAt(i3)) * 1099511628211L;
                                i3++;
                                length = length;
                                str8 = str8;
                                str5 = str5;
                            }
                            String str9 = str5;
                            String hexString = Long.toHexString(j2);
                            C5627le2 c5627le2 = (C5627le2) hashMap.get(valueOf);
                            if (c5627le2 == null || c5627le2.c || !TX2.b(c5627le2.d, hexString)) {
                                hashMap2.put(valueOf, new C5627le2(currentTimeMillis, d, false, hexString));
                                String str10 = o71.e;
                                if (str10.length() == 0) {
                                    str10 = "android";
                                }
                                arrayList.add(new C6127ne2(valueOf, o71.b, o71.c, d, currentTimeMillis, false, str10));
                            }
                            str4 = str7;
                            it2 = it3;
                            str3 = str6;
                            c6627pe2 = c6627pe22;
                            str5 = str9;
                        } else {
                            str3 = str6;
                            str4 = str7;
                        }
                    }
                    C6627pe2 c6627pe23 = c6627pe2;
                    str = str3;
                    str2 = str4;
                    String str11 = str5;
                    for (Map.Entry entry : hashMap.entrySet()) {
                        String str12 = (String) entry.getKey();
                        C5627le2 c5627le22 = (C5627le2) entry.getValue();
                        if (!hashSet.contains(str12) && !c5627le22.c) {
                            hashMap2.put(str12, new C5627le2(currentTimeMillis, c5627le22.b, true, c5627le22.d));
                            arrayList.add(new C6127ne2(str12, "", "", c5627le22.b, currentTimeMillis, true, ""));
                        }
                    }
                    C5877me2 c5877me22 = new C5877me2(arrayList, hashMap2);
                    if (arrayList.isEmpty()) {
                        return new Integer(0);
                    }
                    JSONArray jSONArray = new JSONArray();
                    Iterator it4 = arrayList.iterator();
                    while (it4.hasNext()) {
                        C6127ne2 c6127ne2 = (C6127ne2) it4.next();
                        String str13 = str11;
                        JSONObject put = new JSONObject().put("fact_id", c6127ne2.a).put("text", c6127ne2.b).put("created_at", c6127ne2.d).put(str13, c6127ne2.e);
                        boolean z = c6127ne2.f;
                        JSONObject put2 = put.put("deleted", z);
                        if (!z) {
                            put2.put("category", c6127ne2.c).put("source", c6127ne2.g);
                        }
                        jSONArray.put(put2);
                        str11 = str13;
                    }
                    str5 = str11;
                    JSONObject put3 = new JSONObject().put("facts", jSONArray);
                    c6627pe23.Q = this;
                    c6627pe23.R = jSONObject6;
                    c6627pe23.S = c5877me22;
                    c6627pe23.V = 1;
                    C4971j2 c4971j2 = (C4971j2) this.O;
                    c4971j2.getClass();
                    obj = KX2.h(AbstractC7349sY.b, new R1(c4971j2, "POST", "/sync/facts", put3, null), c6627pe23);
                    if (obj == enumC7579tT3) {
                        return enumC7579tT3;
                    }
                    jSONObject = jSONObject6;
                    c5877me2 = c5877me22;
                    c1476Oe2 = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c5877me2 = c6627pe2.S;
                    jSONObject = c6627pe2.R;
                    C1476Oe2 c1476Oe22 = c6627pe2.Q;
                    LX2.c(obj);
                    str = "fp";
                    str2 = "known";
                    c1476Oe2 = c1476Oe22;
                }
                jSONObject2 = (JSONObject) obj;
                if (jSONObject2 != null) {
                    return new Integer(0);
                }
                Map map = c5877me2.b;
                c1476Oe2.getClass();
                JSONObject jSONObject7 = new JSONObject();
                for (Map.Entry entry2 : map.entrySet()) {
                    String str14 = (String) entry2.getKey();
                    C5627le2 c5627le23 = (C5627le2) entry2.getValue();
                    JSONObject put4 = new JSONObject().put(str5, c5627le23.a).put("created_at", c5627le23.b).put("deleted", c5627le23.c);
                    String str15 = c5627le23.d;
                    String str16 = str;
                    if (str15 != null) {
                        put4.put(str16, str15);
                    }
                    jSONObject7.put(str14, put4);
                    str = str16;
                }
                jSONObject.put(str2, jSONObject7);
                synchronized (c1476Oe2.R) {
                    AbstractC4084fU2.j((File) c1476Oe2.Q, jSONObject.toString());
                }
                return new Integer(jSONObject2.optInt("applied", 0));
            }
        }
        c6627pe2 = new C6627pe2(this, cs);
        Object obj2 = c6627pe2.T;
        EnumC7579tT enumC7579tT4 = EnumC7579tT.N;
        i = c6627pe2.V;
        String str32 = "fp";
        String str42 = "known";
        String str52 = "updated_at";
        if (i != 0) {
        }
        jSONObject2 = (JSONObject) obj2;
        if (jSONObject2 != null) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0074 A[Catch: all -> 0x0090, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0090, blocks: (B:25:0x0064, B:29:0x0074), top: B:24:0x0064 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* JADX WARN: Type inference failed for: r2v5, types: [ee1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object y(CS cs) {
        DM1 dm1;
        int i;
        C4625he1 c4625he1;
        C1476Oe2 c1476Oe2;
        InterfaceC3872ee1 interfaceC3872ee1;
        Throwable th;
        C1476Oe2 c1476Oe22;
        try {
            if (cs instanceof DM1) {
                dm1 = (DM1) cs;
                int i2 = dm1.U;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    dm1.U = i2 - Integer.MIN_VALUE;
                    Object obj = dm1.S;
                    EnumC7579tT enumC7579tT = EnumC7579tT.N;
                    i = dm1.U;
                    C0589Fq2 c0589Fq2 = C0589Fq2.a;
                    if (i != 0) {
                        LX2.c(obj);
                        if (((NL) this.P).d0()) {
                            return c0589Fq2;
                        }
                        dm1.Q = this;
                        c4625he1 = (C4625he1) this.O;
                        dm1.R = c4625he1;
                        dm1.U = 1;
                        if (c4625he1.d(dm1, null) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c1476Oe2 = this;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            interfaceC3872ee1 = dm1.R;
                            c1476Oe22 = dm1.Q;
                            try {
                                LX2.c(obj);
                                ((NL) c1476Oe22.P).h0(c0589Fq2);
                                ((C4625he1) interfaceC3872ee1).f(null);
                                return c0589Fq2;
                            } catch (Throwable th2) {
                                th = th2;
                                ((C4625he1) interfaceC3872ee1).f(null);
                                throw th;
                            }
                        }
                        ?? r2 = dm1.R;
                        c1476Oe2 = dm1.Q;
                        LX2.c(obj);
                        c4625he1 = r2;
                    }
                    if (!((NL) c1476Oe2.P).d0()) {
                        c4625he1.f(null);
                        return c0589Fq2;
                    }
                    dm1.Q = c1476Oe2;
                    dm1.R = c4625he1;
                    dm1.U = 2;
                    if (c1476Oe2.l(dm1) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    interfaceC3872ee1 = c4625he1;
                    c1476Oe22 = c1476Oe2;
                    ((NL) c1476Oe22.P).h0(c0589Fq2);
                    ((C4625he1) interfaceC3872ee1).f(null);
                    return c0589Fq2;
                }
            }
            if (!((NL) c1476Oe2.P).d0()) {
            }
        } catch (Throwable th3) {
            interfaceC3872ee1 = c4625he1;
            th = th3;
            ((C4625he1) interfaceC3872ee1).f(null);
            throw th;
        }
        dm1 = new DM1(this, cs);
        Object obj2 = dm1.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = dm1.U;
        C0589Fq2 c0589Fq22 = C0589Fq2.a;
        if (i != 0) {
        }
    }

    public void z(WW ww) {
        if (ww == null) {
            throw new NullPointerException("Null qualitySelector");
        }
        this.O = ww;
    }

    public /* synthetic */ C1476Oe2(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.N = i;
        this.O = obj;
        this.P = obj2;
        this.Q = obj3;
        this.R = obj4;
    }

    public C1476Oe2(C6961qz2 c6961qz2) {
        this.N = 20;
        B82 b82 = B82.c;
        this.O = c6961qz2;
        this.P = b82;
        float[][] fArr = new float[32];
        for (int i = 0; i < 32; i++) {
            fArr[i] = new float[96];
        }
        this.Q = new float[][][]{fArr};
        this.R = new float[][]{new float[4]};
    }

    public C1476Oe2(Context context) {
        this.N = 1;
        this.O = C4971j2.f.t(context);
        this.P = Z71.r.l(context);
        this.Q = new File(context.getFilesDir(), "sync_meta.json");
        this.R = new Object();
    }

    public C1476Oe2(InterfaceC7329sT interfaceC7329sT, I i, C4085fV c4085fV) {
        this.N = 15;
        this.O = interfaceC7329sT;
        this.P = c4085fV;
        this.Q = AbstractC5607lZ2.a(Reader.READ_DONE, 0, 6);
        this.R = new CP(10);
        InterfaceC1974Sz0 interfaceC1974Sz0 = (InterfaceC1974Sz0) interfaceC7329sT.i().P(C1779Rc1.S);
        if (interfaceC1974Sz0 != null) {
            interfaceC1974Sz0.V(new C8036vI0(i, this));
        }
    }

    public C1476Oe2(WorkDatabase workDatabase) {
        this.N = 0;
        this.O = workDatabase;
        this.P = new VW(workDatabase, 2);
        this.Q = new C1372Ne2(workDatabase, 0);
        this.R = new C1372Ne2(workDatabase, 1);
    }

    public C1476Oe2(StreamConfigurationMap streamConfigurationMap, WW ww) {
        this.N = 16;
        this.Q = new HashMap();
        this.R = new HashMap();
        new HashMap();
        this.O = new C2258Vs0(streamConfigurationMap, 21);
        this.P = ww;
    }

    public C1476Oe2(AE2 ae2, CE2 ce2, BB1 bb1) {
        this.N = 10;
        this.O = ae2;
        this.P = "";
        this.Q = ce2;
        this.R = bb1;
    }

    public C1476Oe2(Typeface typeface, F91 f91) {
        int i;
        int i2;
        this.N = 12;
        this.R = typeface;
        this.O = f91;
        this.Q = new G91(1024);
        int a = f91.a(6);
        if (a != 0) {
            int i3 = a + f91.N;
            i = ((ByteBuffer) f91.Q).getInt(((ByteBuffer) f91.Q).getInt(i3) + i3);
        } else {
            i = 0;
        }
        this.P = new char[i * 2];
        int a2 = f91.a(6);
        if (a2 != 0) {
            int i4 = a2 + f91.N;
            i2 = ((ByteBuffer) f91.Q).getInt(((ByteBuffer) f91.Q).getInt(i4) + i4);
        } else {
            i2 = 0;
        }
        for (int i5 = 0; i5 < i2; i5++) {
            C2144Up2 c2144Up2 = new C2144Up2(this, i5);
            E91 c = c2144Up2.c();
            int a3 = c.a(4);
            Character.toChars(a3 != 0 ? ((ByteBuffer) c.Q).getInt(a3 + c.N) : 0, (char[]) this.P, i5 * 2);
            AbstractC9082zT2.d("invalid metadata codepoint length", c2144Up2.b() > 0);
            ((G91) this.Q).a(c2144Up2, 0, c2144Up2.b() - 1);
        }
    }

    public C1476Oe2(C0377Dp2 c0377Dp2, Y2 y2) {
        this.N = 2;
        this.O = c0377Dp2;
        this.P = y2;
        this.Q = c0377Dp2.a("maya");
        this.R = c0377Dp2.a("user");
    }

    public C1476Oe2(C0123Be0 c0123Be0) {
        this.N = 18;
        this.O = c0123Be0;
        c0123Be0.getClass();
    }

    public C1476Oe2(C4838iV c4838iV, List list) {
        this.N = 8;
        this.R = c4838iV;
        this.O = SN2.a();
        this.P = AbstractC6717q03.a();
        this.Q = SK.q0(list);
    }

    public C1476Oe2(InterfaceC8119vd interfaceC8119vd) {
        this.N = 17;
        this.O = interfaceC8119vd;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1476Oe2(InterfaceC0215Cb0 interfaceC0215Cb0) {
        this(new C9126ze2(interfaceC0215Cb0, 5));
        this.N = 17;
    }

    public C1476Oe2(ContentResolver contentResolver, Uri uri, ContentValues contentValues) {
        this.N = 9;
        this.O = contentResolver;
        this.P = uri;
        this.Q = contentValues;
        this.R = new C3180bt0(0);
    }

    public C1476Oe2(EF1 ef1, C2165Uv c2165Uv, C8953yy c8953yy, C0358Dl c0358Dl) {
        this.N = 13;
        this.R = ef1;
        this.O = c2165Uv;
        this.P = c8953yy;
        this.Q = c0358Dl;
    }
}
