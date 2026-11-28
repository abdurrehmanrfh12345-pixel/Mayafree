package defpackage;

import java.util.ArrayList;
import java.util.Base64;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class PQ2 {
    public static C1854Rv0 a;

    /* JADX WARN: Code restructure failed: missing block: B:69:0x0035, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C1882Sc0 a(C1882Sc0 c1882Sc0) {
        int ordinal = c1882Sc0.R0().ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                AbstractC0112Bb1 abstractC0112Bb1 = c1882Sc0.N;
                if (!abstractC0112Bb1.Z) {
                    throw new IllegalStateException("visitChildren called on an unattached node".toString());
                }
                C2199Vd1 c2199Vd1 = new C2199Vd1(new AbstractC0112Bb1[16]);
                AbstractC0112Bb1 abstractC0112Bb12 = abstractC0112Bb1.S;
                if (abstractC0112Bb12 == null) {
                    AbstractC4793iJ2.a(c2199Vd1, abstractC0112Bb1);
                } else {
                    c2199Vd1.c(abstractC0112Bb12);
                }
                while (c2199Vd1.m()) {
                    AbstractC0112Bb1 abstractC0112Bb13 = (AbstractC0112Bb1) c2199Vd1.o(c2199Vd1.P - 1);
                    if ((abstractC0112Bb13.Q & 1024) == 0) {
                        AbstractC4793iJ2.a(c2199Vd1, abstractC0112Bb13);
                    } else {
                        while (true) {
                            if (abstractC0112Bb13 == null) {
                                break;
                            }
                            if ((abstractC0112Bb13.P & 1024) != 0) {
                                C2199Vd1 c2199Vd12 = null;
                                while (abstractC0112Bb13 != null) {
                                    if (abstractC0112Bb13 instanceof C1882Sc0) {
                                        C1882Sc0 a2 = a((C1882Sc0) abstractC0112Bb13);
                                        if (a2 != null) {
                                            return a2;
                                        }
                                    } else if ((abstractC0112Bb13.P & 1024) != 0 && (abstractC0112Bb13 instanceof AbstractC9091zW)) {
                                        int i = 0;
                                        for (AbstractC0112Bb1 abstractC0112Bb14 = ((AbstractC9091zW) abstractC0112Bb13).b0; abstractC0112Bb14 != null; abstractC0112Bb14 = abstractC0112Bb14.S) {
                                            if ((abstractC0112Bb14.P & 1024) != 0) {
                                                i++;
                                                if (i == 1) {
                                                    abstractC0112Bb13 = abstractC0112Bb14;
                                                } else {
                                                    if (c2199Vd12 == null) {
                                                        c2199Vd12 = new C2199Vd1(new AbstractC0112Bb1[16]);
                                                    }
                                                    if (abstractC0112Bb13 != null) {
                                                        c2199Vd12.c(abstractC0112Bb13);
                                                        abstractC0112Bb13 = null;
                                                    }
                                                    c2199Vd12.c(abstractC0112Bb14);
                                                }
                                            }
                                        }
                                        if (i == 1) {
                                        }
                                    }
                                    abstractC0112Bb13 = AbstractC4793iJ2.b(c2199Vd12);
                                }
                            } else {
                                abstractC0112Bb13 = abstractC0112Bb13.S;
                            }
                        }
                    }
                }
                return null;
            }
            if (ordinal != 2) {
                if (ordinal == 3) {
                    return null;
                }
                throw new RuntimeException();
            }
        }
        return c1882Sc0;
    }

    public static final WF1 b(C1882Sc0 c1882Sc0) {
        AbstractC8883yg1 abstractC8883yg1 = c1882Sc0.U;
        return abstractC8883yg1 != null ? IY2.d(abstractC8883yg1).N(abstractC8883yg1, false) : WF1.e;
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x001e, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C1882Sc0 c(C1882Sc0 c1882Sc0) {
        int ordinal;
        AbstractC0112Bb1 abstractC0112Bb1 = c1882Sc0.N;
        boolean z = abstractC0112Bb1.Z;
        if (!z) {
            return null;
        }
        if (!z) {
            throw new IllegalStateException("visitChildren called on an unattached node".toString());
        }
        C2199Vd1 c2199Vd1 = new C2199Vd1(new AbstractC0112Bb1[16]);
        AbstractC0112Bb1 abstractC0112Bb12 = abstractC0112Bb1.S;
        if (abstractC0112Bb12 == null) {
            AbstractC4793iJ2.a(c2199Vd1, abstractC0112Bb1);
        } else {
            c2199Vd1.c(abstractC0112Bb12);
        }
        while (c2199Vd1.m()) {
            AbstractC0112Bb1 abstractC0112Bb13 = (AbstractC0112Bb1) c2199Vd1.o(c2199Vd1.P - 1);
            if ((abstractC0112Bb13.Q & 1024) == 0) {
                AbstractC4793iJ2.a(c2199Vd1, abstractC0112Bb13);
            } else {
                while (true) {
                    if (abstractC0112Bb13 == null) {
                        break;
                    }
                    if ((abstractC0112Bb13.P & 1024) != 0) {
                        C2199Vd1 c2199Vd12 = null;
                        while (abstractC0112Bb13 != null) {
                            if (abstractC0112Bb13 instanceof C1882Sc0) {
                                C1882Sc0 c1882Sc02 = (C1882Sc0) abstractC0112Bb13;
                                if (c1882Sc02.N.Z && ((ordinal = c1882Sc02.R0().ordinal()) == 0 || ordinal == 1 || ordinal == 2)) {
                                    return c1882Sc02;
                                }
                            } else if ((abstractC0112Bb13.P & 1024) != 0 && (abstractC0112Bb13 instanceof AbstractC9091zW)) {
                                int i = 0;
                                for (AbstractC0112Bb1 abstractC0112Bb14 = ((AbstractC9091zW) abstractC0112Bb13).b0; abstractC0112Bb14 != null; abstractC0112Bb14 = abstractC0112Bb14.S) {
                                    if ((abstractC0112Bb14.P & 1024) != 0) {
                                        i++;
                                        if (i == 1) {
                                            abstractC0112Bb13 = abstractC0112Bb14;
                                        } else {
                                            if (c2199Vd12 == null) {
                                                c2199Vd12 = new C2199Vd1(new AbstractC0112Bb1[16]);
                                            }
                                            if (abstractC0112Bb13 != null) {
                                                c2199Vd12.c(abstractC0112Bb13);
                                                abstractC0112Bb13 = null;
                                            }
                                            c2199Vd12.c(abstractC0112Bb14);
                                        }
                                    }
                                }
                                if (i == 1) {
                                }
                            }
                            abstractC0112Bb13 = AbstractC4793iJ2.b(c2199Vd12);
                        }
                    } else {
                        abstractC0112Bb13 = abstractC0112Bb13.S;
                    }
                }
            }
        }
        return null;
    }

    public static final boolean d(C1882Sc0 c1882Sc0) {
        UD0 ud0;
        AbstractC8883yg1 abstractC8883yg1;
        UD0 ud02;
        AbstractC8883yg1 abstractC8883yg12 = c1882Sc0.U;
        return (abstractC8883yg12 == null || (ud0 = abstractC8883yg12.Y) == null || !ud0.F() || (abstractC8883yg1 = c1882Sc0.U) == null || (ud02 = abstractC8883yg1.Y) == null || !ud02.E()) ? false : true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x01a3, code lost:
    
        if (r10.equals("upstream") == false) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:?, code lost:
    
        return new defpackage.C5679lr2(3, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x01eb, code lost:
    
        if (r10.equals("internal") == false) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x0232, code lost:
    
        if (r10.equals("banned") == false) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x024a, code lost:
    
        r1 = new defpackage.C5429kr2(2, r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x023b, code lost:
    
        if (r10.equals("suspended") == false) goto L154;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:119:0x0198. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static AbstractC5929mr2 e(String str, int i, boolean z) {
        Object rk1;
        AbstractC5929mr2 c5429kr2;
        RK1 rk12;
        Long l;
        JSONObject optJSONObject;
        Map map;
        Object rk13;
        JSONArray optJSONArray;
        List list;
        Object rk14;
        try {
            rk1 = new JSONObject(str);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        JSONObject jSONObject = (JSONObject) rk1;
        if (i == 200) {
            if (!z || jSONObject == null || !jSONObject.optBoolean("ok")) {
                return new C5679lr2(1, "a 200 that is not the relay's");
            }
            try {
                rk12 = Base64.getDecoder().decode(jSONObject.optString("wrap"));
            } catch (Throwable th2) {
                rk12 = new RK1(th2);
            }
            boolean z2 = rk12 instanceof RK1;
            RK1 rk15 = rk12;
            if (z2) {
                rk15 = null;
            }
            byte[] bArr = (byte[]) rk15;
            if (bArr == null || bArr.length != 32) {
                return new C5679lr2(3, "no usable wrap in the reply");
            }
            int optInt = jSONObject.optInt("rules_version", 0);
            String optString = jSONObject.optString("rules_id");
            JSONObject optJSONObject2 = jSONObject.optJSONObject("rules");
            String jSONObject2 = optJSONObject2 != null ? optJSONObject2.toString() : null;
            long optLong = jSONObject.optLong("expires_in", 0L);
            if (jSONObject.has("grace_s")) {
                long optLong2 = jSONObject.optLong("grace_s", -1L);
                Long valueOf = Long.valueOf(optLong2);
                if (optLong2 >= 0) {
                    l = valueOf;
                    String optString2 = jSONObject.optString("tier");
                    optJSONObject = jSONObject.optJSONObject("packs");
                    if (optJSONObject != null) {
                        map = I30.N;
                    } else {
                        Map linkedHashMap = new LinkedHashMap();
                        Iterator<String> keys = optJSONObject.keys();
                        while (keys.hasNext()) {
                            String next = keys.next();
                            try {
                                rk13 = Base64.getDecoder().decode(optJSONObject.optString(next));
                            } catch (Throwable th3) {
                                rk13 = new RK1(th3);
                            }
                            if (rk13 instanceof RK1) {
                                rk13 = null;
                            }
                            byte[] bArr2 = (byte[]) rk13;
                            if (bArr2 != null && (!AbstractC2396Xa2.p(next)) && bArr2.length == 32) {
                                linkedHashMap.put(next, bArr2);
                            }
                        }
                        map = linkedHashMap;
                    }
                    optJSONArray = jSONObject.optJSONArray("wrap_prev");
                    if (optJSONArray != null) {
                        list = H30.N;
                    } else {
                        ArrayList arrayList = new ArrayList();
                        int min = Math.min(optJSONArray.length(), 8);
                        for (int i2 = 0; i2 < min; i2++) {
                            try {
                                rk14 = Base64.getDecoder().decode(optJSONArray.optString(i2));
                            } catch (Throwable th4) {
                                rk14 = new RK1(th4);
                            }
                            if (rk14 instanceof RK1) {
                                rk14 = null;
                            }
                            byte[] bArr3 = (byte[]) rk14;
                            if (bArr3 != null && bArr3.length == 32) {
                                arrayList.add(bArr3);
                            }
                        }
                        list = arrayList;
                    }
                    return new C5178jr2(bArr, optInt, optString, jSONObject2, optLong, l, optString2, map, list);
                }
            }
            l = null;
            String optString22 = jSONObject.optString("tier");
            optJSONObject = jSONObject.optJSONObject("packs");
            if (optJSONObject != null) {
            }
            optJSONArray = jSONObject.optJSONArray("wrap_prev");
            if (optJSONArray != null) {
            }
            return new C5178jr2(bArr, optInt, optString, jSONObject2, optLong, l, optString22, map, list);
        }
        if (!z) {
            if (i == 429) {
                return new C5679lr2(2, "http 429");
            }
            return i >= 500 ? new C5679lr2(3, AbstractC4244g8.j("http ", i)) : new C5679lr2(1, AbstractC5894mj.i("http ", i, ", not the relay"));
        }
        String optString3 = jSONObject != null ? jSONObject.optString("error") : null;
        if (optString3 == null) {
            optString3 = "";
        }
        String optString4 = jSONObject != null ? jSONObject.optString("reason") : null;
        if (optString4 == null) {
            optString4 = "";
        }
        switch (optString3.hashCode()) {
            case -1661628965:
                break;
            case -1396343010:
                break;
            case -934606801:
                if (optString3.equals("not_licensed")) {
                    return new C5429kr2(1, optString4);
                }
                return new C5429kr2(6, AbstractC1564Pa2.p0(40, optString3));
            case 0:
                if (optString3.equals("")) {
                    if (i != 429) {
                        return new C5679lr2(3, AbstractC4244g8.j("http ", i));
                    }
                    c5429kr2 = new C5679lr2(2, "http 429");
                    return c5429kr2;
                }
                return new C5429kr2(6, AbstractC1564Pa2.p0(40, optString3));
            case 3035641:
                if (optString3.equals("busy")) {
                    c5429kr2 = new C5679lr2(2, optString3);
                    return c5429kr2;
                }
                return new C5429kr2(6, AbstractC1564Pa2.p0(40, optString3));
            case 570410685:
                break;
            case 1090001563:
                if (optString3.equals("clock_skew")) {
                    return new C5429kr2(jSONObject != null ? jSONObject.optLong("server_time", 0L) : 0L, 4, "");
                }
                return new C5429kr2(6, AbstractC1564Pa2.p0(40, optString3));
            case 1615526678:
                if (optString3.equals("not_found")) {
                    return new C5429kr2(3, "route");
                }
                return new C5429kr2(6, AbstractC1564Pa2.p0(40, optString3));
            case 1729671978:
                if (optString3.equals("not_configured")) {
                    return new C5429kr2(3, optString4);
                }
                return new C5429kr2(6, AbstractC1564Pa2.p0(40, optString3));
            case 1769520603:
                break;
            default:
                return new C5429kr2(6, AbstractC1564Pa2.p0(40, optString3));
        }
    }
}
